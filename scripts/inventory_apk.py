#!/usr/bin/env python3
"""Reproducible structural inventory for the original ZRun APK (no modification)."""
import argparse, csv, hashlib, json, re, struct, zipfile
from pathlib import Path

p=argparse.ArgumentParser()
p.add_argument("apk")
p.add_argument("--out",default="reports")
a=p.parse_args()
apk=Path(a.apk); out=Path(a.out); out.mkdir(parents=True,exist_ok=True)

def sha(b): return hashlib.sha256(b).hexdigest()
def uleb(b,o):
    v=s=0
    while True:
        x=b[o]; o+=1; v|=(x&127)<<s
        if not x&128: return v,o
        s+=7
def u16len(b,o):
    n=struct.unpack_from("<H",b,o)[0]; o+=2
    if n&0x8000: n=((n&0x7fff)<<16)|struct.unpack_from("<H",b,o)[0]; o+=2
    return n,o
def axml_strings(data):
    if len(data)<8 or data[:2]!=b"\x03\x00": return []
    off=8; result=[]
    while off+8<=len(data):
        typ,hs,size=struct.unpack_from("<HHI",data,off)
        if size<8 or off+size>len(data): break
        if typ==1:
            count,_,flags,strings_start,_=struct.unpack_from("<IIIII",data,off+8)
            for i in range(count):
                q=off+strings_start+struct.unpack_from("<I",data,off+hs+i*4)[0]
                try:
                    if flags&0x100:
                        _,q=uleb(data,q); n,q=uleb(data,q)
                        value=data[q:q+n].decode("utf-8","replace")
                    else:
                        n,q=u16len(data,q)
                        value=data[q:q+n*2].decode("utf-16le","replace")
                    result.append(value)
                except Exception: result.append("")
            break
        off+=size
    return result

with zipfile.ZipFile(apk) as z:
    infos=z.infolist()
    entries=[{"path":x.filename,"size":x.file_size,"compressed_size":x.compress_size,
              "compression":x.compress_type,"crc32":f"{x.CRC:08x}"} for x in infos]
    names={x.filename for x in infos}
    manifest=z.read("AndroidManifest.xml") if "AndroidManifest.xml" in names else b""
    mstrings=axml_strings(manifest)
    (out/"manifest-strings.txt").write_text("\n".join(mstrings)+"\n")
    dex_rows=[]; all_strings=[]
    for x in infos:
        if not re.fullmatch(r"classes(\d*)\.dex",Path(x.filename).name): continue
        b=z.read(x)
        size,header,endian=struct.unpack_from("<III",b,32)
        count,offset=struct.unpack_from("<II",b,56)
        decoded=0
        for i in range(count):
            so=struct.unpack_from("<I",b,offset+i*4)[0]
            try:
                _,q=uleb(b,so); end=b.index(b"\0",q)
                value=b[q:end].decode("utf-8","replace")
                all_strings.append((x.filename,value)); decoded+=1
            except Exception: pass
        dex_rows.append({"file":x.filename,"bytes":len(b),"sha256":sha(b),
                         "file_size_header":size,"header_size":header,
                         "endian_tag":f"{endian:08x}","string_ids_size":count,
                         "strings_decoded":decoded})
    with (out/"dex-strings.csv").open("w",newline="") as f:
        w=csv.writer(f); w.writerow(["dex_file","string"]); w.writerows(all_strings)
    native=[]
    for x in infos:
        if x.filename.startswith("lib/") and x.filename.endswith(".so"):
            b=z.read(x)
            native.append({"path":x.filename,"bytes":len(b),"sha256":sha(b),
                           "elf_magic":b[:4].hex(),"elf_class":b[4] if len(b)>5 else None,
                           "endianness":b[5] if len(b)>5 else None})
    with (out/"native-libraries.csv").open("w",newline="") as f:
        w=csv.DictWriter(f,fieldnames=["path","bytes","sha256","elf_magic","elf_class","endianness"])
        w.writeheader(); w.writerows(native)
    patterns={
      "ads_analytics":r"(?i)(umeng|mobads|google\.android\.gms\.ads|adservice|oaid|advertis|analytics|attribution|appsflyer|adjust|firebase.analytics)",
      "permissions_privacy":r"(?i)(READ_SMS|RECEIVE_SMS|READ_CONTACTS|READ_CALL_LOG|ANSWER_PHONE_CALLS|READ_PHONE_STATE|READ_PHONE_NUMBERS|ACTIVITY_RECOGNITION|SYSTEM_ALERT_WINDOW|REQUEST_IGNORE_BATTERY_OPTIMIZATIONS)",
      "ble_ota":r"(?i)(BluetoothOTAManager|JlOtaRescue|com\.qix\.library\.ota|isSupportOTA|isMandatoryOTA|firmwareFilePath|otaFilePath|BluetoothGatt|BluetoothDevice)",
      "media_upload":r"(?i)(VideoConverterActivity|VideoDialActivity|VideoEditActivity|gif|upload.*(image|video)|image.*upload|video.*upload)",
      "requested_features":r"(?i)(calculator|countdown|business.?card|sms|text.?message|camera.?trigger)"
    }
    findings={k:[] for k in patterns}
    for dex,value in all_strings:
        for key,pattern in patterns.items():
            if re.search(pattern,value): findings[key].append({"dex":dex,"string":value})
    (out/"string-findings.json").write_text(json.dumps(findings,indent=2,ensure_ascii=False)+"\n")
    by_abi={}
    for item in native:
        abi=item["path"].split("/")[1]; by_abi[abi]=by_abi.get(abi,0)+1
    info={"apk":apk.name,"apk_bytes":apk.stat().st_size,
          "apk_sha256":hashlib.sha256(apk.read_bytes()).hexdigest(),
          "zip_entries":len(entries),"manifest_bytes":len(manifest),
          "manifest_string_count":len(mstrings),"dex_files":dex_rows,
          "dex_total_strings":len(all_strings),"native_library_count":len(native),
          "native_libraries_by_abi":by_abi,"entries":entries,
          "analysis_scope":"ZIP structure, DEX string identifiers, Android binary XML string pool, and ELF file headers; not source decompilation."}
    (out/"apk-inventory.json").write_text(json.dumps(info,indent=2)+"\n")
    print(json.dumps({k:info[k] for k in ("apk","apk_bytes","apk_sha256","zip_entries","dex_total_strings","native_library_count","native_libraries_by_abi")},indent=2))
