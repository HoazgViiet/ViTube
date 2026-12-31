#!/usr/bin/env python3
"""Static regression checks for VI-018 repair batches.
Only verifies XML/source contracts. It is NOT a Kotlin compiler, unit test,
Android UI test, source/network test, or proof of feature completion.
"""
from pathlib import Path
import argparse
import json
import re
import sys
import xml.etree.ElementTree as ET

def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--root", type=Path, default=Path(__file__).resolve().parents[1])
    args = parser.parse_args()
    root = args.root.resolve()
    res = root / "app/src/main/res"
    java = root / "app/src/main/java/com/github/libretube"
    a = "{http://schemas.android.com/apk/res/android}"
    app = "{http://schemas.android.com/apk/res-auto}"
    results = []

    def check(name, condition):
        results.append({"name": name, "passed": bool(condition)})

    def text(path):
        return path.read_text(encoding="utf-8")

    def xml(relative):
        node = ET.fromstring(text(res / relative))
        check("XML parses: " + relative, True)
        return node

    try:
        menu = xml("menu/bottom_menu.xml")
        visible = [i for i in menu.findall("item") if i.get(a+"visible", "true") != "false"]
        check("Bottom navigation order", [i.get(a+"id") for i in visible] == [
            "@+id/homeFragment", "@+id/trendsFragment", "@+id/subscriptionsFragment", "@+id/libraryFragment"])
        check("Music label and icon", visible[1].get(a+"title") == "@string/music" and
              visible[1].get(a+"icon") == "@drawable/ic_vitube_music")
        xml("drawable/ic_vitube_music.xml")
        strings = xml("values-vi/vitube_navigation.xml")
        check("Vietnamese short subscriptions label",
              strings.find("string[@name='vitube_nav_subscriptions']").text == "\u0110\u0103ng k\u00fd")
        xml("values/vitube_navigation.xml")

        activity = xml("layout/activity_main.xml")
        bottom = next(n for n in activity.iter() if n.get(a+"id") == "@+id/bottomNav")
        check("All bottom labels visible", bottom.get(app+"labelVisibilityMode") == "labeled")
        check("No shifting selected bottom item", bottom.get(app+"itemHorizontalTranslationEnabled") == "false")
        navhelper = text(java/"helpers/NavBarHelper.kt")
        check("Legacy hidden tabs not applied", "fun hasTabs(): Boolean = true" in navhelper and
              "getDefaultNavBarItems(context).map { it.itemId to it.isVisible }" in navhelper)
        check("Invalid start index guarded", "getOrNull(savedIndex)" in navhelper)

        actions = xml("menu/action_bar.xml")
        settings = next(n for n in actions if n.get(a+"id") == "@+id/action_settings")
        check("Settings gear directly visible", settings.get(app+"showAsAction") == "always" and
              settings.get(a+"icon") == "@drawable/ic_vitube_settings")
        check("No Donate toolbar action", all(n.get(a+"id") != "@+id/action_donate" for n in actions))
        xml("drawable/ic_vitube_settings.xml")
        settings_actions = xml("menu/vitube_settings_actions.xml")
        check("Settings has a close gear", any(n.get(a+"id") == "@id/action_settings" for n in settings_actions))
        settings_code = text(java/"ui/activities/SettingsActivity.kt")
        check("Gear closes existing Settings activity", re.search(
            r"item\.itemId == R\.id\.action_settings[\s\S]*?finish\(\)", settings_code) is not None)
        check("Null callback Intent is safe", "intent.data ?: return" in settings_code)
        about = xml("layout/activity_about.xml")
        check("No Donate card", all(n.get(a+"id") != "@+id/donate" for n in about.iter()))
        check("No Donate event handler", "R.id.action_donate" not in text(java/"ui/activities/AbstractPlayerHostActivity.kt"))
        check("No deleted Donate binding", "binding.donate" not in text(java/"ui/activities/AboutActivity.kt"))

        for relative, primary, background in [
            ("values/vitube_theme.xml", "#C83B27", "#FAFAFA"),
            ("values-night/vitube_theme.xml", "#FF6247", "#111113"),
        ]:
            theme = xml(relative).find("style[@name='Theme.ViTube']")
            values = {i.get("name"): i.text for i in theme}
            check("Brand palette: "+relative,
                  values.get("colorPrimary") == primary and values.get("android:colorBackground") == background)

        nav = xml("navigation/nav.xml")
        live = next(
            n for n in nav.findall("fragment") if n.get(a+"id") == "@+id/liveDiscoveryFragment")
        check("Live destination separate", live.get(a+"name") ==
              "com.github.libretube.ui.fragments.LiveDiscoveryFragment")
        trends = text(java/"ui/fragments/TrendsFragment.kt")
        check("Music category deterministic", "discoveryCategory: TrendingCategory = TrendingCategory.MUSIC" in trends
              and "TRENDING_CATEGORY" not in trends)
        check("Live category deterministic", "TrendingCategory.LIVE" in text(java/"ui/fragments/LiveDiscoveryFragment.kt"))
        home = text(java/"ui/fragments/HomeFragment.kt")
        check("Home Live button opens Live destination", re.search(
            r"binding\.liveTab\.setOnClickListener\s*\{\s*findNavController\(\)\.navigate\(R\.id\.liveDiscoveryFragment\)", home) is not None)
        check("Home no longer mutates shared Music/Live preference", "TRENDING_CATEGORY" not in home)
        appearance = xml("xml/appearance_settings.xml")
        check("Legacy navbar hide/reorder UI removed", all(n.get(app+"key") != "navbar_items" for n in appearance.iter()))
        vm = text(java/"ui/models/TrendsViewModel.kt")
        check("Requests tracked per category", "categoryJobs[category]?.cancel()" in vm and "currentJob" not in vm)
        check("Map publication is synchronous", "trendingStates.postValue" not in vm and "trendingVideos.postValue" not in vm)
        check("Requests tied to view lifecycle", "viewLifecycleOwner.repeatOnLifecycle" in trends)
        check("No duplicate eager request", "viewModel.fetchTrending(requireContext(), category)\n        viewLifecycleOwner" not in trends)
        loader = text(java/"ui/models/ContentLoadState.kt")
        check("Timeout/cancellation separated", "withTimeoutOrNull<ContentLoadState<T>>" in loader and
              "catch (cancelled: CancellationException)" in loader and "throw cancelled" in loader)
        all_code = "\n".join((home, trends, vm, loader))
        check("No malformed Android R reference", re.search(r"\bR\.(?:id|array|string|drawable|layout)/", all_code) is None)
    except (OSError, ET.ParseError, StopIteration, AttributeError, IndexError) as error:
        results.append({"name": "Unable to inspect source", "passed": False, "error": str(error)})
    passed = sum(x["passed"] for x in results)
    print(json.dumps({"scope": "STATIC_ONLY", "passed": passed, "total": len(results), "checks": results}, indent=2))
    return 0 if passed == len(results) else 1

if __name__ == "__main__":
    sys.exit(main())
