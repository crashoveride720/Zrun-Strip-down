package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ei */
/* JADX INFO: loaded from: classes4.dex */
public final class C8931ei {
    /* JADX INFO: renamed from: a */
    public static int m48733a(byte[] bArr, int i10, int i11) {
        while (i10 < i11 && bArr[i10] != 71) {
            i10++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static long m48734b(rq2 rq2Var, int i10, int i11) {
        rq2Var.m55238G(i10);
        if (rq2Var.m55234C() < 5) {
            return -9223372036854775807L;
        }
        int iM55258b = rq2Var.m55258b();
        if ((8388608 & iM55258b) != 0 || ((iM55258b >> 8) & 8191) != i11 || (iM55258b & 32) == 0 || rq2Var.m55249R() < 7 || rq2Var.m55234C() < 7 || (rq2Var.m55249R() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        rq2Var.m55243L(bArr, 0, 6);
        long j10 = bArr[0];
        long j11 = bArr[1];
        long j12 = bArr[2];
        long j13 = bArr[3] & 255;
        return ((j10 & 255) << 25) | ((j11 & 255) << 17) | ((j12 & 255) << 9) | (j13 + j13) | ((((long) bArr[4]) & 255) >> 7);
    }
}
