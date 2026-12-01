package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class j53 {

    /* JADX INFO: renamed from: a */
    public long[] f50638a = new long[10];

    /* JADX INFO: renamed from: b */
    public Object[] f50639b = new Object[10];

    /* JADX INFO: renamed from: c */
    public int f50640c;

    /* JADX INFO: renamed from: d */
    public int f50641d;

    public j53(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m51107a(long j10, Object obj) {
        try {
            int i10 = this.f50641d;
            if (i10 > 0) {
                if (j10 <= this.f50638a[((this.f50640c + i10) - 1) % this.f50639b.length]) {
                    m51108b();
                }
            }
            int length = this.f50639b.length;
            if (this.f50641d >= length) {
                int i11 = length + length;
                long[] jArr = new long[i11];
                Object[] objArr = new Object[i11];
                int i12 = this.f50640c;
                int i13 = length - i12;
                System.arraycopy(this.f50638a, i12, jArr, 0, i13);
                System.arraycopy(this.f50639b, this.f50640c, objArr, 0, i13);
                int i14 = this.f50640c;
                if (i14 > 0) {
                    System.arraycopy(this.f50638a, 0, jArr, i13, i14);
                    System.arraycopy(this.f50639b, 0, objArr, i13, this.f50640c);
                }
                this.f50638a = jArr;
                this.f50639b = objArr;
                this.f50640c = 0;
            }
            int i15 = this.f50640c;
            int i16 = this.f50641d;
            Object[] objArr2 = this.f50639b;
            int length2 = (i15 + i16) % objArr2.length;
            this.f50638a[length2] = j10;
            objArr2[length2] = obj;
            this.f50641d = i16 + 1;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m51108b() {
        this.f50640c = 0;
        this.f50641d = 0;
        Arrays.fill(this.f50639b, (Object) null);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized int m51109c() {
        return this.f50641d;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Object m51110d() {
        if (this.f50641d == 0) {
            return null;
        }
        return m51112f();
    }

    /* JADX INFO: renamed from: e */
    public final synchronized Object m51111e(long j10) {
        Object objM51112f;
        objM51112f = null;
        while (this.f50641d > 0 && j10 - this.f50638a[this.f50640c] >= 0) {
            objM51112f = m51112f();
        }
        return objM51112f;
    }

    /* JADX INFO: renamed from: f */
    public final Object m51112f() {
        g64.m49637h(this.f50641d > 0);
        Object[] objArr = this.f50639b;
        int i10 = this.f50640c;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f50640c = (i10 + 1) % objArr.length;
        this.f50641d--;
        return obj;
    }
}
