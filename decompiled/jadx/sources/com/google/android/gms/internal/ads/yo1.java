package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class yo1 {

    /* JADX INFO: renamed from: b */
    public int f60384b;

    /* JADX INFO: renamed from: c */
    public int f60385c;

    /* JADX INFO: renamed from: d */
    public int f60386d = 7;

    /* JADX INFO: renamed from: a */
    public int[] f60383a = new int[8];

    /* JADX INFO: renamed from: a */
    public final void m58317a(int i10) {
        int[] iArr = this.f60383a;
        int i11 = this.f60385c;
        iArr[i11] = i10;
        int i12 = this.f60386d & (i11 + 1);
        this.f60385c = i12;
        int i13 = this.f60384b;
        if (i12 == i13) {
            int length = iArr.length;
            int i14 = length - i13;
            int i15 = length + length;
            int[] iArr2 = new int[i15];
            System.arraycopy(iArr, i13, iArr2, 0, i14);
            System.arraycopy(this.f60383a, 0, iArr2, i14, this.f60384b);
            this.f60383a = iArr2;
            this.f60384b = 0;
            this.f60385c = length;
            this.f60386d = i15 - 1;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m58318b() {
        int i10 = this.f60384b;
        if (i10 == this.f60385c) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i11 = this.f60383a[i10];
        this.f60384b = (i10 + 1) & this.f60386d;
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public final void m58319c() {
        this.f60385c = this.f60384b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m58320d() {
        return this.f60384b == this.f60385c;
    }
}
