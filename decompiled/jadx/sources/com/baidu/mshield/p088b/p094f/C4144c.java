package com.baidu.mshield.p088b.p094f;

import java.util.zip.CRC32;

/* JADX INFO: renamed from: com.baidu.mshield.b.f.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4144c {
    /* JADX INFO: renamed from: a */
    public static long m18009a(String str) {
        CRC32 crc32 = new CRC32();
        crc32.update(str.getBytes());
        return crc32.getValue();
    }
}
