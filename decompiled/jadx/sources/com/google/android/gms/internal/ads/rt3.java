package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class rt3 {

    /* JADX INFO: renamed from: a */
    public final byte[] f55806a = new byte[256];

    /* JADX INFO: renamed from: b */
    public int f55807b;

    /* JADX INFO: renamed from: c */
    public int f55808c;

    public rt3(byte[] bArr) {
        for (int i10 = 0; i10 < 256; i10++) {
            this.f55806a[i10] = (byte) i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 256; i12++) {
            byte[] bArr2 = this.f55806a;
            byte b10 = bArr2[i12];
            i11 = (i11 + b10 + bArr[i12 % bArr.length]) & 255;
            bArr2[i12] = bArr2[i11];
            bArr2[i11] = b10;
        }
        this.f55807b = 0;
        this.f55808c = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m55297a(byte[] bArr) {
        int i10 = this.f55807b;
        int i11 = this.f55808c;
        for (int i12 = 0; i12 < 256; i12++) {
            byte[] bArr2 = this.f55806a;
            i10 = (i10 + 1) & 255;
            byte b10 = bArr2[i10];
            i11 = (i11 + b10) & 255;
            bArr2[i10] = bArr2[i11];
            bArr2[i11] = b10;
            bArr[i12] = (byte) (bArr2[(bArr2[i10] + b10) & 255] ^ bArr[i12]);
        }
        this.f55807b = i10;
        this.f55808c = i11;
    }
}
