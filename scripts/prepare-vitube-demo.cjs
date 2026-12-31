#!/usr/bin/env node
'use strict';
// Reconstruct the approved HTML losslessly. No network or third-party packages.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const zlib = require('node:zlib');
const root = path.resolve(__dirname, '..');
const dir = path.join(root, 'docs', 'design', 'vitube-2.0');
const hash = b => crypto.createHash('sha256').update(b).digest('hex');
try {
  const args = process.argv.slice(2);
  if (args.some(a => a !== '--check')) throw new Error('Usage: node scripts/prepare-vitube-demo.cjs [--check]');
  const manifest = JSON.parse(fs.readFileSync(path.join(dir, 'manifest.json'), 'utf8'));
  const parts = manifest.parts.map(p => {
    if (!/^approved-demo\.part\d{2}\.b64$/.test(p.file)) throw new Error('Invalid part filename');
    // Git may convert LF to CRLF on Windows; canonical payload lines use LF.
    const data = Buffer.from(fs.readFileSync(path.join(dir, 'source', p.file), 'utf8').replace(/\r\n/g, '\n'));
    if (data.length !== p.bytes || hash(data) !== p.sha256) throw new Error(`Corrupt part: ${p.file}`);
    return data.toString('ascii').trim();
  });
  const encoded = parts.join('');
  if (!/^[A-Za-z0-9+/]*={0,2}$/.test(encoded)) throw new Error('Invalid base64 payload');
  const compressed = Buffer.from(encoded, 'base64');
  if (hash(compressed) !== manifest.gzip_sha256) throw new Error('Compressed payload checksum mismatch');
  const html = zlib.gunzipSync(compressed, {maxOutputLength: manifest.output_bytes + 1});
  if (html.length !== manifest.output_bytes || hash(html) !== manifest.output_sha256) throw new Error('HTML checksum mismatch');
  const output = path.join(dir, 'ViTube_2.0_demo_final.html');
  if (!args.includes('--check')) {
    if (fs.existsSync(output) && hash(fs.readFileSync(output)) !== manifest.output_sha256) {
      throw new Error('Existing HTML differs. Preserve/review it before replacing; no file was overwritten.');
    }
    if (!fs.existsSync(output)) fs.writeFileSync(output, html, {flag: 'wx'});
    console.log('Prepared: ' + output);
  }
  console.log('PASS: approved HTML SHA-256 ' + manifest.output_sha256);
} catch (error) {
  console.error('Design preparation failed: ' + error.message);
  process.exitCode = 1;
}
