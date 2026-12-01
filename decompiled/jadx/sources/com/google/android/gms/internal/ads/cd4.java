package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class cd4 {

    /* JADX INFO: renamed from: a */
    public long[] f45258a;

    /* JADX INFO: renamed from: b */
    public int f45259b = 0;

    public cd4(int i10) {
        this.f45258a = new long[i10];
    }

    /* JADX INFO: renamed from: a */
    public final cd4 m47736a(long j10) {
        int i10 = this.f45259b;
        int i11 = i10 + 1;
        long[] jArr = this.f45258a;
        int length = jArr.length;
        if (i11 > length) {
            int i12 = length + (length >> 1) + 1;
            if (i12 < i11) {
                int iHighestOneBit = Integer.highestOneBit(i10);
                i12 = iHighestOneBit + iHighestOneBit;
            }
            if (i12 < 0) {
                i12 = Integer.MAX_VALUE;
            }
            this.f45258a = Arrays.copyOf(jArr, i12);
        }
        long[] jArr2 = this.f45258a;
        int i13 = this.f45259b;
        jArr2[i13] = j10;
        this.f45259b = i13 + 1;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final dd4 m47737b() {
        int i10 = this.f45259b;
        return i10 == 0 ? dd4.f45903c : new dd4(this.f45258a, 0, i10, null);
    }
}
