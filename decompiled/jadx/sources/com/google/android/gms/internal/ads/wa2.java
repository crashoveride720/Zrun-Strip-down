package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11759a0;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public final class wa2 {

    /* JADX INFO: renamed from: a */
    public int f58986a;

    /* JADX INFO: renamed from: b */
    public int f58987b;

    /* JADX INFO: renamed from: c */
    public int f58988c;

    /* JADX INFO: renamed from: d */
    public long[] f58989d;

    /* JADX INFO: renamed from: e */
    public int f58990e;

    public wa2(int i10) {
        int i11 = 16;
        if (Integer.bitCount(16) != 1) {
            int iHighestOneBit = Integer.highestOneBit(15);
            i11 = iHighestOneBit + iHighestOneBit;
        }
        this.f58986a = 0;
        this.f58987b = -1;
        this.f58988c = 0;
        long[] jArr = new long[i11];
        this.f58989d = jArr;
        this.f58990e = jArr.length - 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m57312a(long j10) {
        int i10 = this.f58988c;
        long[] jArr = this.f58989d;
        int length = jArr.length;
        if (i10 == length) {
            int i11 = length + length;
            if (i11 < 0) {
                C11759a0.m64510a();
                return;
            }
            long[] jArr2 = new long[i11];
            int i12 = this.f58986a;
            int i13 = length - i12;
            System.arraycopy(jArr, i12, jArr2, 0, i13);
            System.arraycopy(this.f58989d, 0, jArr2, i13, i12);
            this.f58986a = 0;
            this.f58987b = this.f58988c - 1;
            this.f58989d = jArr2;
            this.f58990e = jArr2.length - 1;
            jArr = jArr2;
        }
        int i14 = (this.f58987b + 1) & this.f58990e;
        this.f58987b = i14;
        jArr[i14] = j10;
        this.f58988c++;
    }

    /* JADX INFO: renamed from: b */
    public final long m57313b() {
        int i10 = this.f58988c;
        if (i10 == 0) {
            C18109a0.m88300a();
            return 0L;
        }
        long[] jArr = this.f58989d;
        int i11 = this.f58986a;
        long j10 = jArr[i11];
        this.f58986a = this.f58990e & (i11 + 1);
        this.f58988c = i10 - 1;
        return j10;
    }

    /* JADX INFO: renamed from: c */
    public final long m57314c() {
        if (this.f58988c != 0) {
            return this.f58989d[this.f58986a];
        }
        C18109a0.m88300a();
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m57315d() {
        return this.f58988c == 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m57316e() {
        this.f58986a = 0;
        this.f58987b = -1;
        this.f58988c = 0;
    }
}
