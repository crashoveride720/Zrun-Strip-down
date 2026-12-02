#!/usr/bin/env python3
"""Build a privacy-reduced ZRun variant while retaining badge BLE/media/OTA paths.

This patch removes ad entry points and ad SDK bytecode, disables EFS/UMeng
telemetry entry points, removes phone-mirroring/overlay/location permissions,
and trims manifest components that exist only for those features.
"""
from __future__ import annotations
import re
import sys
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
    gate = '    if-eqz v0, :cond_1'
    if body.count(gate) != 1:
        raise SystemExit(f'Expected one MyApp AdMob gate instruction, found {body.count(gate)}')
    body = body.replace(gate, '    goto :cond_1', 1)
    src = src[:m.start()] + body + src[m.end():]
    p.write_text(src)

    callback = unique_file(root, 'smali_classes5/com/zijun/zrun/MyApp$g.smali')
    csrc = callback.read_text()
    cm = get_method(csrc, 'onActivityResumed')
    crepl = '''.method public onActivityResumed(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method
'''
    callback.write_text(csrc[:cm.start()] + crepl + csrc[cm.end():])

def _stub_method_body(header: str) -> str:
    descriptor = header.rsplit(')', 1)[1].strip()
    if descriptor == 'V':
        return '    .locals 0\\n\\n    return-void\\n'
    if descriptor in ('J', 'D'):
        return '    .locals 2\\n\\n    const-wide/16 v0, 0x0\\n    return-wide v0\\n'
    if descriptor.startswith(('L', '[')):
        return '    .locals 1\\n\\n    const/4 v0, 0x0\\n    return-object v0\\n'
    return '    .locals 1\\n\\n    const/4 v0, 0x0\\n    return v0\\n'

def stub_methods(path: Path, names: set[str], required: set[str] = frozenset()) -> None:
    src = path.read_text()
    pattern = re.compile(r'(?ms)^\.method[^\\n]*\\b([A-Za-z0-9_$<>]+)\\([^)]*\\)[^\\n]*\\n.*?^\\.end method\\s*')
    matches = list(pattern.finditer(src))
    found = set()
    for m in reversed(matches):
        name = m.group(1)
        if name not in names:
            continue
        header = m.group(0).splitlines()[0]
        found.add(name)
        replacement = header + '\\n' + _stub_method_body(header) + '.end method\\n'
        src = src[:m.start()] + replacement + src[m.end():]
    missing = required - found
    if missing:
        raise SystemExit(f'{path}: expected telemetry methods not found: {sorted(missing)}')
    path.write_text(src)
    print(f'Disabled telemetry methods in {path.name}: {", ".join(sorted(found))}')

def patch_telemetry(root: Path) -> None:
    targets = [
        (root.rglob('EfsReporter.smali'), {'registerPerfCallback','flushRecordLogImmediately','getAllSdkConfig','getAllSdkConfigFromServer','refreshConfig','registerCallback','send','sendSyncImediatelly'}, {'send'}),
        (root.rglob('LaunchManager.smali'), {'init','isInit','onTraceApp','onTraceBegin','onTraceEnd','onTracePage','sendLaunchCache'}, {'init','onTraceApp','onTracePage'}),
        (root.rglob('MemLeakManager.smali'), {'init','isInit','setUMCustomInfo'}, {'init'}),
    ]
    for candidates, names, required in targets:
        files = list(candidates)
        if len(files) != 1:
            raise SystemExit(f'Expected one telemetry class file, found {len(files)}: {[str(x) for x in files]}')
        stub_methods(files[0], names, required)

def patch_manifest(root: Path) -> None:
    p = root / 'AndroidManifest.xml'
    tree = ET.parse(p)
    manifest = tree.getroot()
    app = manifest.find('application')
    if app is None:
        raise SystemExit('Manifest has no application element')

    # Permissions unrelated to badge BLE, local media selection/transfer,
    # firmware downloads, and the connected-device foreground service.
    remove_permissions = {
        'android.permission.READ_CONTACTS',
        'android.permission.CAMERA',
        'android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS',
        'android.permission.READ_PHONE_STATE',
        'android.permission.READ_SMS',
        'android.permission.RECEIVE_SMS',
        'android.permission.ANSWER_PHONE_CALLS',
        'android.permission.READ_PHONE_NUMBERS',
        'android.permission.READ_CALL_LOG',
        'android.permission.FOREGROUND_SERVICE_REMOTE_MESSAGING',
        'android.permission.FOREGROUND_SERVICE_LOCATION',
        'android.permission.ACTIVITY_RECOGNITION',
        'android.permission.FOREGROUND_SERVICE_HEALTH',
        'android.permission.USE_FULL_SCREEN_INTENT',
        'android.permission.SYSTEM_ALERT_WINDOW',
        'android.permission.RECORD_AUDIO',
        'android.permission.ACCESS_GPS',
        'android.permission.HIGH_SAMPLING_RATE_SENSORS',
        'android.permission.BIND_NOTIFICATION_LISTENER_SERVICE',
        'com.google.android.gms.permission.AD_ID',
        'android.permission.ACCESS_ADSERVICES_AD_ID',
        'android.permission.ACCESS_ADSERVICES_ATTRIBUTION',
        'android.permission.ACCESS_ADSERVICES_TOPICS',
    }
    removed_permissions = []
    for node in list(manifest):
        if node.tag == 'uses-permission':
            name = node.get(ANDROID + 'name')
            if name in remove_permissions:
                removed_permissions.append(name)
                manifest.remove(node)
            elif name in ('android.permission.ACCESS_COARSE_LOCATION','android.permission.ACCESS_FINE_LOCATION'):
                # Legacy Android (<= API 30) BLE scanning only; no location
                # permission prompt on modern Android versions.
                node.set(ANDROID + 'maxSdkVersion', '30')

    # Components used solely by ads, notification mirroring, overlay prompts,
    # EFS memory telemetry, or Baidu background location collection.
    remove_components = {
        'com.google.android.gms.ads.AdActivity',
        'com.google.android.gms.ads.OutOfContextTestingActivity',
        'com.google.android.gms.ads.NotificationHandlerActivity',
        'com.google.android.gms.ads.MobileAdsInitProvider',
        'com.google.android.gms.ads.AdService',
        'com.zijun.zrun.core.services.NotificationReceiver',
        'com.zijun.zrun.core.services.SliderVerificationReminderService',
        'com.baidu.location.f',
        'com.efs.sdk.memleaksdk.monitor.UMonitorService',
    }
    removed_components = []
    for node in list(app):
        name = node.get(ANDROID + 'name')
        if name in remove_components:
            removed_components.append(name)
            app.remove(node)
            continue
        if node.tag == 'meta-data' and name in {
            'com.google.android.gms.ads.APPLICATION_ID',
            'com.google.android.gms.ads.flag.OPTIMIZE_AD_LOADING',
            'com.google.android.gms.ads.flag.OPTIMIZE_INITIALIZATION',
            'com.baidu.lbsapi.API_KEY',
        }:
            removed_components.append(name)
            app.remove(node)

    # Stop the app from backing up potentially sensitive app data to cloud
    # device backup. This does not affect local app operation.
    app.set(ANDROID + 'allowBackup', 'false')

    tree.write(p, encoding='utf-8', xml_declaration=True)
    print('Removed permissions:', ', '.join(sorted(removed_permissions)))
    print('Removed manifest components/metadata:', ', '.join(sorted(removed_components)))
    print('Legacy location permissions limited to API 30 for old BLE compatibility.')

def remove_ad_bytecode(root: Path) -> None:
    removed = 0
    for smali_root in root.glob('smali*'):
        for rel in (
            Path('com/google/android/gms/ads'),
            Path('com/google/android/gms/internal/ads'),
        ):
            target = smali_root / rel
            if target.exists():
                count = sum(1 for x in target.rglob('*.smali'))
                import shutil
                shutil.rmtree(target)
                removed += count
    print(f'Removed AdMob bytecode files: {removed}')
    if removed == 0:
        raise SystemExit('Expected AdMob bytecode was not found; refusing to claim SDK removal.')

def main():
    if len(sys.argv) != 2:
        raise SystemExit('Usage: strip_ads.py <apktool-decoded-directory>')
    root = Path(sys.argv[1]).resolve()
    if not (root / 'AndroidManifest.xml').is_file():
        raise SystemExit(f'Not an Apktool tree: {root}')
    patch_welcome(root)
    print('Disabled WelcomeActivity App Open ad loader.')
    patch_application(root)
    print('Disabled MyApp AdMob initialization and app-resume ad callback.')
    patch_telemetry(root)
    print('Disabled EFS/UMeng performance, launch, memory-leak telemetry entry points.')
    patch_manifest(root)
    remove_ad_bytecode(root)
    print('Badge BLE, media picker/transfer, Internet, Wi-Fi, and firmware code left in place.')

if __name__ == '__main__':
    main()
