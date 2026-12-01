package com.efs.sdk.memleaksdk.monitor.internal;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.x */
/* JADX INFO: loaded from: classes3.dex */
final class C8455x {

    /* JADX INFO: renamed from: a */
    public static final Charset f41159a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static void m44710a(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j10), Long.valueOf(j11), Long.valueOf(j12)));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44711a(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            if (bArr[i13 + i10] != bArr2[i13 + i11]) {
                return false;
            }
        }
        return true;
    }
}
