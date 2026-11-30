"""Re-render the store screenshots and the Play feature graphic.

Needs Python with Playwright and Chrome/Chromium, plus the Inter font.
Run from this folder:  python3 render.py
"""
import os
from playwright.sync_api import sync_playwright

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(os.path.dirname(HERE))
PLAY = os.path.join(ROOT, "android/fastlane/metadata/android/en-US/images")
IOS = os.path.join(ROOT, "ios/fastlane/screenshots/en-US")

JOBS = [  # page, query, viewport w, h, scale, output
    ("feature.html", "", 1024, 500, 1, f"{PLAY}/featureGraphic.png"),
    ("screen.html", "os=android&theme=light", 411, 822, 1080 / 411, f"{PLAY}/phoneScreenshots/1_thank_you.png"),
    ("screen.html", "os=android&theme=dark", 411, 822, 1080 / 411, f"{PLAY}/phoneScreenshots/2_dark_mode.png"),
    ("screen.html", "os=iphone&theme=light", 440, 956, 3, f"{IOS}/iphone_1_thank_you.png"),
    ("screen.html", "os=iphone&theme=dark", 440, 956, 3, f"{IOS}/iphone_2_dark_mode.png"),
    ("screen.html", "os=ipad&theme=light", 1032, 1376, 2, f"{IOS}/ipad_1_thank_you.png"),
    ("screen.html", "os=ipad&theme=dark", 1032, 1376, 2, f"{IOS}/ipad_2_dark_mode.png"),
]

with sync_playwright() as p:
    browser = p.chromium.launch()
    for page_file, query, w, h, scale, out in JOBS:
        page = browser.new_page(viewport={"width": w, "height": h}, device_scale_factor=scale)
        page.goto(f"file://{HERE}/{page_file}?{query}")
        page.wait_for_timeout(300)
        page.screenshot(path=out)
        page.close()
        print(out)
    browser.close()
