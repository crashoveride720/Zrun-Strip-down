package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Optional;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.en */
/* JADX INFO: loaded from: classes4.dex */
public final class C8936en {

    /* JADX INFO: renamed from: a */
    public final ArrayDeque f47035a = new ArrayDeque();

    public C8936en(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final void m48775a(long j10, long j11, long j12) throws C8862cn {
        int[] iArr = {1857962504, 67802545, 822753858, 1178641841, 1658857550, -1514359837, 393474692, 1520223205, 452867621};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        C8826bn c8826bn = new C8826bn(j10, j11, j12);
        ArrayDeque arrayDeque = this.f47035a;
        if (arrayDeque.size() >= ((i17 % 452867621) ^ i18)) {
            throw new C8862cn();
        }
        arrayDeque.push(c8826bn);
    }

    /* JADX INFO: renamed from: b */
    public final C8826bn m48776b() throws C8900dn {
        return (C8826bn) Optional.ofNullable((C8826bn) this.f47035a.peek()).orElseThrow(C8788an.f42861b);
    }
}
