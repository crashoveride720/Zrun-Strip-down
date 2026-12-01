package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.in */
/* JADX INFO: loaded from: classes4.dex */
public final class C9086in {

    /* JADX INFO: renamed from: a */
    public final ArrayList f49974a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public int f49975b = 0;

    public C9086in(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final int m50766a(long j10) throws C8974fn {
        long j11;
        int[] iArr = {2001100545, 2130723407, 140753313, -149863858, -2003236720, 202391198, 23353437, 1141616124, 84353895};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + (((((~i10) & i11) | i12) + ((i10 & i13) | i14)) - i15);
        int i19 = i17 % 84353895;
        long[] jArr = {269441500, 1994078854, 158128940, -158130045, -1992289935, 556430036, 8936987, 2147469841, 438792350};
        long j12 = jArr[0];
        long j13 = jArr[1];
        long j14 = jArr[2];
        long j15 = jArr[3];
        long j16 = jArr[4];
        long j17 = jArr[5];
        long j18 = jArr[6];
        long j19 = jArr[7];
        long j20 = j18 + (((((~j12) & j13) | j14) + ((j12 & j15) | j16)) - j17);
        long j21 = j19 % 438792350;
        if (j10 >= 0) {
            j11 = ((long) (this.f49975b + (i18 ^ i19))) - j10;
        } else {
            j11 = (j20 ^ j21) + (-j10);
        }
        if (j11 < 0 || j11 >= this.f49975b) {
            throw new C8974fn();
        }
        return (int) j11;
    }

    /* JADX INFO: renamed from: b */
    public final void m50767b(C9421rn c9421rn) throws C9012gn {
        int[] iArr = {524133589, 740889625, 408955079, 621796408, 24562149, 1207357565, 297783268, 1066077375, 937558955};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        int i19 = this.f49975b;
        if (i19 >= ((i17 % 937558955) ^ i18)) {
            throw new C9012gn();
        }
        ArrayList arrayList = this.f49974a;
        if (i19 == arrayList.size()) {
            arrayList.add(c9421rn);
        } else {
            arrayList.set(this.f49975b, c9421rn);
        }
        this.f49975b++;
    }

    /* JADX INFO: renamed from: c */
    public final C9421rn m50768c() throws C8974fn {
        int[] iArr = {91119157, 1459677288, 586253619, -183145911, -1567288443, 919325394, 146725508, 787086305, 459541652};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        int i19 = i17 % 459541652;
        int i20 = this.f49975b;
        if (i20 <= 0) {
            throw new C8974fn();
        }
        int i21 = i19 ^ i18;
        ArrayList arrayList = this.f49974a;
        C9421rn c9421rn = (C9421rn) arrayList.get(i20 + i21);
        arrayList.set(this.f49975b + i21, null);
        this.f49975b += i21;
        return c9421rn;
    }

    /* JADX INFO: renamed from: d */
    public final C9421rn m50769d(long j10) throws C8974fn {
        return (C9421rn) this.f49974a.get(m50766a(j10));
    }

    /* JADX INFO: renamed from: e */
    public final void m50770e(long j10, C9421rn c9421rn) throws C8974fn {
        this.f49974a.set(m50766a(j10), c9421rn);
    }
}
