package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class v92 {

    /* JADX INFO: renamed from: a */
    public int f58383a;

    /* JADX INFO: renamed from: b */
    public long[] f58384b;

    public v92(int i10) {
        this.f58384b = new long[i10];
    }

    /* JADX INFO: renamed from: a */
    public final void m56886a(long j10) {
        int i10 = this.f58383a;
        long[] jArr = this.f58384b;
        if (i10 == jArr.length) {
            this.f58384b = Arrays.copyOf(jArr, i10 + i10);
        }
        long[] jArr2 = this.f58384b;
        int i11 = this.f58383a;
        this.f58383a = i11 + 1;
        jArr2[i11] = 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m56887b(long[] jArr) {
        int i10 = this.f58383a;
        int length = jArr.length;
        int i11 = i10 + length;
        long[] jArr2 = this.f58384b;
        int length2 = jArr2.length;
        if (i11 > length2) {
            this.f58384b = Arrays.copyOf(jArr2, Math.max(length2 + length2, i11));
        }
        System.arraycopy(jArr, 0, this.f58384b, this.f58383a, length);
        this.f58383a = i11;
    }

    /* JADX INFO: renamed from: c */
    public final long m56888c(int i10) {
        if (i10 >= 0 && i10 < this.f58383a) {
            return this.f58384b[i10];
        }
        int i11 = this.f58383a;
        u92.m56442a(String.valueOf(i10).length() + 24 + String.valueOf(i11).length(), "Invalid index ", i10, ", size is ", i11);
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public final int m56889d() {
        return this.f58383a;
    }
}
