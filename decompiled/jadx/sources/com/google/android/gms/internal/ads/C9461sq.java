package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.sq */
/* JADX INFO: loaded from: classes4.dex */
public final class C9461sq {

    /* JADX INFO: renamed from: a */
    public final byte[] f56545a = new byte[256];

    /* JADX INFO: renamed from: b */
    public int f56546b;

    /* JADX INFO: renamed from: c */
    public int f56547c;

    public C9461sq(byte[] bArr) {
        for (int i10 = 0; i10 < 256; i10++) {
            this.f56545a[i10] = (byte) i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 256; i12++) {
            byte[] bArr2 = this.f56545a;
            byte b10 = bArr2[i12];
            i11 = (i11 + b10 + bArr[i12 % bArr.length]) & 255;
            bArr2[i12] = bArr2[i11];
            bArr2[i11] = b10;
        }
        this.f56546b = 0;
        this.f56547c = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m55798a(byte[] bArr) {
        int i10 = this.f56546b;
        int i11 = this.f56547c;
        for (int i12 = 0; i12 < 256; i12++) {
            byte[] bArr2 = this.f56545a;
            i10 = (i10 + 1) & 255;
            byte b10 = bArr2[i10];
            i11 = (i11 + b10) & 255;
            bArr2[i10] = bArr2[i11];
            bArr2[i11] = b10;
            bArr[i12] = (byte) (bArr2[(bArr2[i10] + b10) & 255] ^ bArr[i12]);
        }
        this.f56546b = i10;
        this.f56547c = i11;
    }
}
