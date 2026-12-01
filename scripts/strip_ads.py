#!/usr/bin/env python3
"""Apply the first controlled ZRun strip: disable splash/app-open advertising.

This intentionally edits only the decoded Apktool tree. It does not remove shared
SDK classes or alter BLE, media, transfer, or OTA implementations.
"""
from __future__ import annotations

import re
import sys
from pathlib import Path
import xml.etree.ElementTree as ET

ANDROID_NS = "http://schemas.android.com/apk/res/android"
ET.register_namespace("android", ANDROID_NS)


def one_file(root: Path, predicate, label: str) -> Path:
    hits = [p for p in root.rglob("*.smali") if predicate(p.read_text(errors="replace"))]
    if len(hits) != 1:
        raise SystemExit(f"Expected exactly one {label} Smali file, found {len(hits)}")
    return hits[0]


def replace_method(path: Path, method_name: str, body_factory) -> None:
    source = path.read_text(errors="replace")
    pattern = re.compile(
        rf"(?ms)^\.method[^\n]*\b{re.escape(method_name)}\(\)V[^\n]*\n.*?^\.end method\s*"
    )
    matches = list(pattern.finditer(source))
    if len(matches) != 1:
        raise SystemExit(f"{path}: expected one {method_name}()V method, found {len(matches)}")
    match = matches[0]
    class_match = re.search(r"(?m)^\.class[^\n]*\s(L[^;]+;)$", source)
    if not class_match:
        raise SystemExit(f"{path}: cannot determine Smali class descriptor")
    descriptor = class_match.group(1)
    replacement = body_factory(descriptor, method_name)
    path.write_text(source[:match.start()] + replacement + source[match.end():])


def disable_splash_ads(root: Path) -> str:
    # JADX identifies the splash ad gate as m67155V(); route directly to the
    # original post-splash navigation method m67159Z().
    welcome = one_file(
        root,
        lambda s: bool(re.search(r"(?m)^\.method[^\n]*\bm67155V\(\)V", s))
        and bool(re.search(r"(?m)^\.method[^\n]*\bm67160a0\(\)V", s)),
        "WelcomeActivity",
    )

    def navigation_body(descriptor: str, method_name: str) -> str:
        return (
            f".method public final {method_name}()V\n"
            "    .locals 0\n"
            f"    invoke-virtual {{p0}}, {descriptor}->m67159Z()V\n"
            "    return-void\n"
            ".end method\n"
        )

    # Bypass both the consent-info request and the subsequent ad-loading path.
    replace_method(welcome, "m67160a0", navigation_body)
    replace_method(welcome, "m67155V", navigation_body)

    # MyApp.onCreate conditionally initializes AdMob and registers the
    # app-open-ad lifecycle callback when the zrun/google feature flag is true.
    myapp = one_file(
        root,
        lambda s: bool(re.search(r"(?m)^\.class[^\n]*Lcom/zijun/zrun/MyApp;", s)),
        "MyApp",
    )
    source = myapp.read_text(errors="replace")
    method_re = re.compile(r"(?ms)(^\.method[^\n]*\bonCreate\(\)V[^\n]*\n)(.*?)(^\.end method)")
    mm = list(method_re.finditer(source))
    if len(mm) != 1:
        raise SystemExit(f"{myapp}: expected one onCreate()V method, found {len(mm)}")
    body = mm[0].group(2)
    marker = body.find("->m93891Y")
    if marker < 0:
        raise SystemExit(f"{myapp}: expected original zrun/google ad feature gate was not found")
    invoke_line_start = body.rfind("\n", 0, marker) + 1
    lines_before = body[:invoke_line_start].splitlines(keepends=True)
    start_idx = None
    for i in range(len(lines_before) - 1, max(-1, len(lines_before) - 12), -1):
        if 'const-string' in lines_before[i] and '"zrun"' in lines_before[i]:
            start_idx = sum(len(x) for x in lines_before[:i])
            break
    if start_idx is None:
        raise SystemExit(f"{myapp}: could not locate start of zrun/google ad gate")
    branch = re.search(r"(?m)^\s*if-eqz\s+[^,]+,\s*(:cond_[A-Za-z0-9_]+)\s*$", body[marker:])
    if not branch:
        raise SystemExit(f"{myapp}: could not locate end of ad initialization branch")
    label = branch.group(1)
    label_match = re.search(rf"(?m)^{re.escape(label)}\s*$", body[marker:])
    if not label_match:
        raise SystemExit(f"{myapp}: could not locate ad branch target label {label}")
    branch_end_rel = marker + label_match.start()
    # Preserve the branch target label and following app initialization.
    body = body[:start_idx] + body[branch_end_rel:]
    new_method = mm[0].group(1) + body + mm[0].group(3)
    source = source[:mm[0].start()] + new_method + source[mm[0].end():]
    myapp.write_text(source)
    return f"Disabled splash/app-open ads in {welcome.relative_to(root)} and {myapp.relative_to(root)}"


def clean_manifest(root: Path) -> str:
    manifest = root / "AndroidManifest.xml"
    tree = ET.parse(manifest)
    app = tree.getroot().find("application")
    if app is None:
        raise SystemExit("Manifest has no application element")
    removed = []
    for node in list(tree.getroot()):
        if node.tag == "uses-permission":
            name = node.get(f"{{{ANDROID_NS}}}name", "")
            if name in {
                "com.google.android.gms.permission.AD_ID",
                "android.permission.ACCESS_ADSERVICES_AD_ID",
                "android.permission.ACCESS_ADSERVICES_ATTRIBUTION",
                "android.permission.ACCESS_ADSERVICES_TOPICS",
            }:
                tree.getroot().remove(node)
                removed.append(name)
    for node in list(app):
        if node.tag == "meta-data" and node.get(f"{{{ANDROID_NS}}}name") == "com.google.android.gms.ads.APPLICATION_ID":
            app.remove(node)
            removed.append("com.google.android.gms.ads.APPLICATION_ID")
    tree.write(manifest, encoding="utf-8", xml_declaration=True)
    return "Removed ad ID/attribution permissions and AdMob app ID metadata: " + ", ".join(removed)


def main() -> None:
    if len(sys.argv) != 2:
        raise SystemExit("Usage: strip_ads.py <apktool-decoded-directory>")
    root = Path(sys.argv[1]).resolve()
    if not (root / "AndroidManifest.xml").is_file():
        raise SystemExit(f"Not an Apktool decoded directory: {root}")
    print(disable_splash_ads(root))
    print(clean_manifest(root))
    print("Ad stripping patch applied; BLE/media/OTA code was not modified.")


if __name__ == "__main__":
    main()
