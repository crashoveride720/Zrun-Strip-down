#!/usr/bin/env python3
"""Disable ZRun's startup and app-resume App Open ad paths in an Apktool tree.

Privacy-policy/UMP consent and all device/BLE/media/file-transfer/OTA paths are
left intact. Only app-open-ad startup, loading, and lifecycle registration are
removed in this first patch.
"""
from __future__ import annotations
import re, sys
from pathlib import Path
import xml.etree.ElementTree as ET

ANDROID = '{http://schemas.android.com/apk/res/android}'
ET.register_namespace('android', 'http://schemas.android.com/apk/res/android')

def unique_file(root: Path, rel: str) -> Path:
    p = root / rel
    if not p.is_file():
        raise SystemExit(f'Missing expected decoded class: {rel}')
    return p

def get_method(src: str, name: str) -> re.Match:
    matches = list(re.finditer(r'(?ms)^\.method[^\n]*\b' + re.escape(name) + r'\([^)]*\)[^\n]*\n.*?^\.end method\s*', src))
    if len(matches) != 1:
        raise SystemExit(f'Expected exactly one {name} method, found {len(matches)}')
    return matches[0]

def patch_welcome(root: Path) -> None:
    p = unique_file(root, 'smali_classes5/com/zijun/zrun/ui/WelcomeActivity.smali')
    src = p.read_text()
    m = get_method(src, 'V')
    # V() is the AdMob app-open ad loader. Z() is the existing, guarded
    # post-splash router; retain the privacy-consent flow that calls V().
    replacement = '''.method public final V()V
    .locals 0

    invoke-virtual {p0}, Lcom/zijun/zrun/ui/WelcomeActivity;->Z()V

    return-void
.end method
'''
    p.write_text(src[:m.start()] + replacement + src[m.end():])

def patch_application(root: Path) -> None:
    p = unique_file(root, 'smali_classes5/com/zijun/zrun/MyApp.smali')
    src = p.read_text()
    m = get_method(src, 'onCreate')
    body = src[m.start():m.end()]
    # Keep the original branch and label structure byte-for-byte valid.
    # Force the existing feature-gate branch to skip the AdMob initialization
    # and MyApp$g lifecycle callback registration block.
    gate = '    if-eqz v0, :cond_1'
    if body.count(gate) != 1:
        raise SystemExit(f'Expected one MyApp AdMob gate instruction, found {body.count(gate)}')
    body = body.replace(gate, '    goto :cond_1', 1)
    src = src[:m.start()] + body + src[m.end():]
    p.write_text(src)

    # This is the dedicated app-open-ad lifecycle callback. Leave the class in
    # place (avoids changing unrelated class references) but make it inert.
    callback = unique_file(root, 'smali_classes5/com/zijun/zrun/MyApp$g.smali')
    csrc = callback.read_text()
    cm = get_method(csrc, 'onActivityResumed')
    crepl = '''.method public onActivityResumed(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method
'''
    callback.write_text(csrc[:cm.start()] + crepl + csrc[cm.end():])

def patch_manifest(root: Path) -> None:
    p = root / 'AndroidManifest.xml'
    tree = ET.parse(p)
    manifest = tree.getroot()
    app = manifest.find('application')
    if app is None:
        raise SystemExit('Manifest has no application element')
    removed=[]
    ad_perms = {
        'com.google.android.gms.permission.AD_ID',
        'android.permission.ACCESS_ADSERVICES_AD_ID',
        'android.permission.ACCESS_ADSERVICES_ATTRIBUTION',
        'android.permission.ACCESS_ADSERVICES_TOPICS',
    }
    for node in list(manifest):
        if node.tag == 'uses-permission' and node.get(ANDROID+'name') in ad_perms:
            removed.append(node.get(ANDROID+'name')); manifest.remove(node)
    for node in list(app):
        if node.tag == 'meta-data' and node.get(ANDROID+'name') == 'com.google.android.gms.ads.APPLICATION_ID':
            removed.append('com.google.android.gms.ads.APPLICATION_ID'); app.remove(node)
    tree.write(p, encoding='utf-8', xml_declaration=True)
    print('Removed ad manifest entries:', ', '.join(removed) if removed else 'none present')

def main():
    if len(sys.argv) != 2: raise SystemExit('Usage: strip_ads.py <apktool-decoded-directory>')
    root=Path(sys.argv[1]).resolve()
    if not (root/'AndroidManifest.xml').is_file(): raise SystemExit(f'Not an Apktool tree: {root}')
    patch_welcome(root); print('Patched WelcomeActivity.V(): splash proceeds without loading App Open Ad')
    patch_application(root); print('Removed MyApp AdMob initialization/lifecycle registration; disabled app-resume ad callback')
    # Keep the original binary manifest untouched in this startup smoke-test build.
    # Manifest-level ad metadata/permission cleanup will be reintroduced after launch is validated.
    print('Privacy consent and device/BLE/media/transfer/OTA code left unchanged.')
if __name__=='__main__': main()
