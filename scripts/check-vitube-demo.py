#!/usr/bin/env python3
"""Reproduce browser-reference screenshots and limited mock UI checks.
Requires playwright and an installed Chromium browser. Does not test Android,
real streaming, persistent localStorage, native PiP, or storage permissions.
"""
import argparse
import hashlib
import json
import re
import subprocess
import sys
from pathlib import Path
from playwright.sync_api import sync_playwright

ROOT = Path(__file__).resolve().parents[1]
DESIGN = ROOT / 'docs/design/vitube-2.0'

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--browser', help='Optional path to Chromium executable')
    args = parser.parse_args()
    subprocess.run(['node', str(ROOT / 'scripts/prepare-vitube-demo.cjs')], check=True)
    html_path = DESIGN / 'ViTube_2.0_demo_final.html'
    html = html_path.read_text(encoding='utf-8')
    manifest = json.loads((DESIGN / 'manifest.json').read_text())
    assert hashlib.sha256(html_path.read_bytes()).hexdigest() == manifest['output_sha256']
    out = DESIGN / 'generated'
    out.mkdir(exist_ok=True)
    script = '\n'.join(re.findall(r'<script[^>]*>(.*?)</script>', html, flags=re.S | re.I))
    (out / 'demo-source.js').write_text(script, encoding='utf-8')
    subprocess.run(['node', '--check', str(out / 'demo-source.js')], check=True)
    errors, checks, shots = [], [], []
    with sync_playwright() as p:
        opts = {'headless': True, 'args': ['--no-sandbox', '--disable-dev-shm-usage']}
        if args.browser:
            opts['executable_path'] = args.browser
        browser = p.chromium.launch(**opts)
        page = browser.new_page(viewport={'width': 390, 'height': 844}, device_scale_factor=1)
        page.on('pageerror', lambda err: errors.append(str(err)))
        page.set_content(html, wait_until='domcontentloaded')
        page.wait_for_timeout(100)
        def check(name, predicate):
            result = bool(page.evaluate(predicate))
            checks.append({'test': name, 'passed': result})
            assert result, name
        def shot(name, setup=''):
            if setup:
                page.evaluate(setup)
            page.wait_for_timeout(80)
            page.locator('#app').screenshot(path=str(out / (name + '.png')))
            shots.append(name + '.png')
        check('home tabs: home/music/sub/live', "Array.from(document.querySelectorAll('#tabs button')).map(x=>x.dataset.val).join(',')==='home,music,sub,live'")
        shot('01-home')
        page.locator('#tabs [data-val="music"]').click()
        check('music branding active only in music context', "page==='music'&&isMusic()")
        shot('02-music')
        page.locator('#tabs [data-val="sub"]').click()
        check('subscriptions distinct from Music', "page==='sub'&&!isMusic()")
        shot('03-subscriptions')
        page.locator('#head [data-act="toggleSettings"]').click()
        check('settings opens from subscriptions', "page==='settings'")
        page.locator('#head [data-act="toggleSettings"]').click()
        check('settings second click returns to subscriptions', "page==='sub'")
        shot('04-live', "nav('live')")
        shot('05-library', "current=-1;playing=false;prefs.history=[0,1,2,3,4,5,6];prefs.positions=Object.fromEntries(prefs.history.map(i=>[i,{pos:60+i*5,context:'video'}]));nav('library')")
        shot('06-settings', "nav('settings')")
        shot('07-video', "play(0,'video');playing=false;pos=124;update()")
        check('no extra watching toolbar in video page', "!document.getElementById('main').innerText.includes('\u0110ANG XEM')")
        check('player directly below header', "Math.abs(document.getElementById('screen').getBoundingClientRect().top-document.getElementById('head').getBoundingClientRect().bottom)<=2")
        page.evaluate('seek(250)')
        check('seek state and slider agree', "Math.abs(pos-250)<1&&Math.abs(Number(document.getElementById('seek').value)-250)<1")
        b = page.locator('#screen').bounding_box()
        x, y = b['x'] + b['width'] * .85, b['y'] + b['height'] * .45
        page.mouse.click(x, y)
        page.wait_for_timeout(80)
        page.mouse.click(x, y)
        page.wait_for_timeout(100)
        check('double-tap right adds configured 10 seconds', 'Math.abs(pos-260)<1')
        page.evaluate('prefs.speed=1.25;playing=true;controls=false;update()')
        page.mouse.move(b['x'] + b['width'] * .15, y)
        page.mouse.down()
        page.wait_for_timeout(560)
        check('hold temporary 2x', 'holdActive&&effectiveSpeed()===2&&prefs.speed===1.25')
        shot('08-hold-2x')
        page.mouse.up()
        check('release restores 1.25x', '!holdActive&&effectiveSpeed()===1.25')
        page.evaluate("playing=false;controls=true;update();menu='video';renderMenu()")
        check('removed phone demo menu', "!document.getElementById('overlay').innerText.includes('m\u00e0n h\u00ecnh \u0111i\u1ec7n tho\u1ea1i')")
        shot('09-player-settings')
        shot('10-audio-tracks', "menu='audioTrack';renderMenu()")
        shot('11-music-player', "menu='';play(3,'music');playing=false;pos=48;update()")
        shot('12-pip', "play(0,'video');playing=false;nav('home')")
        shot('13-downloads', "current=-1;playing=false;prefs.downloads=[{id:'qa01',i:0,type:'video',q:'720p',size:42,progress:55,status:'paused'},{id:'qa02',i:3,type:'audio',q:'128 kbps',size:4.5,progress:100,status:'done'}];nav('downloads')")
        page.evaluate("menu='';play(items.findIndex(x=>x.type==='live'),'video');playing=false;seek(seekMax()-80);seek(pos+30)")
        check('live DVR can seek forward after rewinding', 'liveDelay()>=49&&liveDelay()<=52')
        page.evaluate('jumpLive();playing=false')
        check('return to live edge', 'atLive()')
        shot('14-live-player')
        for width in (360, 430):
            page.set_viewport_size({'width': width, 'height': 844})
            page.evaluate("current=-1;playing=false;nav('home')")
            check(f'no document horizontal overflow {width}px', 'document.documentElement.scrollWidth<=innerWidth')
            check(f'four equal tab widths {width}px', "(()=>{const w=Array.from(document.querySelectorAll('#tabs button')).map(b=>b.getBoundingClientRect().width);return w.length===4&&Math.max(...w)-Math.min(...w)<1})()")
            shot(f'home-{width}')
        browser_version = browser.version
        browser.close()
    report = {
        'scope': 'HTML mock UI only; not Android, live networking, OS PiP, file deletion, storage persistence or real media',
        'content_loading': 'Playwright set_content; file navigation blocked in this environment; no storage shim',
        'source_sha256': manifest['output_sha256'], 'browser': browser_version,
        'syntax_check': 'PASS', 'checks': checks, 'page_errors': errors,
        'screenshots': shots, 'android_build': 'NOT_RUN', 'android_runtime': 'NOT_RUN'
    }
    (out / 'browser-checks.json').write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding='utf-8')
    assert not errors, errors
    print(json.dumps({'checks_passed': len(checks), 'screenshots': len(shots), 'errors': errors}))
    return 0

if __name__ == '__main__':
    try:
        sys.exit(main())
    except Exception as exc:
        print('Reference checks failed: ' + str(exc), file=sys.stderr)
        sys.exit(1)
