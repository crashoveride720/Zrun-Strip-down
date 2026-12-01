package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ce */
/* JADX INFO: loaded from: classes3.dex */
public final class C8407ce {
    /* JADX INFO: renamed from: a */
    public static final short m44438a(byte[] bArr, int i10) {
        bArr.getClass();
        int i11 = i10 + 1;
        return (short) ((bArr[i11] & 255) | ((bArr[i10] & 255) << 8));
    }

    /* JADX INFO: renamed from: b */
    public static final int m44439b(byte[] bArr, int i10) {
        bArr.getClass();
        int i11 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24);
        return (bArr[i10 + 3] & 255) | i11 | ((bArr[i10 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: c */
    public static final long m44440c(byte[] bArr, int i10) {
        bArr.getClass();
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16);
        return (((long) bArr[i10 + 7]) & 255) | j10 | ((((long) bArr[i10 + 6]) & 255) << 8);
    }
}
