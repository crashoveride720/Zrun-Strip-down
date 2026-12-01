package com.google.android.gms.internal.ads;

import java.io.IOException;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ta */
/* JADX INFO: loaded from: classes4.dex */
public final class C9483ta {

    /* JADX INFO: renamed from: d */
    public static final long[] f56905d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a */
    public final byte[] f56906a = new byte[8];

    /* JADX INFO: renamed from: b */
    public int f56907b;

    /* JADX INFO: renamed from: c */
    public int f56908c;

    /* JADX INFO: renamed from: d */
    public static int m56055d(int i10) {
        int i11 = 0;
        while (i11 < 8) {
            int i12 = i11 + 1;
            if ((f56905d[i11] & ((long) i10)) != 0) {
                return i12;
            }
            i11 = i12;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static long m56056e(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f56905d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    /* JADX INFO: renamed from: a */
    public final void m56057a() {
        this.f56907b = 0;
        this.f56908c = 0;
    }

    /* JADX INFO: renamed from: b */
    public final long m56058b(InterfaceC8845c6 interfaceC8845c6, boolean z10, boolean z11, int i10) throws IOException {
        if (this.f56907b == 0) {
            byte[] bArr = this.f56906a;
            if (!interfaceC8845c6.mo47652Z0(bArr, 0, 1, z10)) {
                return -1L;
            }
            int iM56055d = m56055d(bArr[0] & 255);
            this.f56908c = iM56055d;
            if (iM56055d == -1) {
                C18248r0.m88772a("No valid varint length mask found");
                return 0L;
            }
            this.f56907b = 1;
        }
        int i11 = this.f56908c;
        if (i11 > i10) {
            this.f56907b = 0;
            return -2L;
        }
        if (i11 != 1) {
            interfaceC8845c6.mo47650X0(this.f56906a, 1, i11 - 1);
        }
        this.f56907b = 0;
        return m56056e(this.f56906a, this.f56908c, z11);
    }

    /* JADX INFO: renamed from: c */
    public final int m56059c() {
        return this.f56908c;
    }
}
