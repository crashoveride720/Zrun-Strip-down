package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.eh */
/* JADX INFO: loaded from: classes4.dex */
public final class C8930eh {

    /* JADX INFO: renamed from: a */
    public final int f46945a;

    /* JADX INFO: renamed from: b */
    public boolean f46946b;

    /* JADX INFO: renamed from: c */
    public boolean f46947c;

    /* JADX INFO: renamed from: d */
    public byte[] f46948d;

    /* JADX INFO: renamed from: e */
    public int f46949e;

    public C8930eh(int i10, int i11) {
        this.f46945a = i10;
        byte[] bArr = new byte[131];
        this.f46948d = bArr;
        bArr[2] = 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m48725a() {
        this.f46946b = false;
        this.f46947c = false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m48726b() {
        return this.f46947c;
    }

    /* JADX INFO: renamed from: c */
    public final void m48727c(int i10) {
        g64.m49637h(!this.f46946b);
        boolean z10 = i10 == this.f46945a;
        this.f46946b = z10;
        if (z10) {
            this.f46949e = 3;
            this.f46947c = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m48728d(byte[] bArr, int i10, int i11) {
        if (this.f46946b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f46948d;
            int length = bArr2.length;
            int i13 = this.f46949e + i12;
            if (length < i13) {
                this.f46948d = Arrays.copyOf(bArr2, i13 + i13);
            }
            System.arraycopy(bArr, i10, this.f46948d, this.f46949e, i12);
            this.f46949e += i12;
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m48729e(int i10) {
        if (!this.f46946b) {
            return false;
        }
        this.f46949e -= i10;
        this.f46946b = false;
        this.f46947c = true;
        return true;
    }
}
