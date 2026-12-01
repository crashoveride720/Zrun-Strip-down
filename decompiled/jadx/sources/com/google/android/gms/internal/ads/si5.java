package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes4.dex */
public final class si5 {

    /* JADX INFO: renamed from: a */
    public byte[] f56465a;

    /* JADX INFO: renamed from: b */
    public byte[] f56466b;

    /* JADX INFO: renamed from: c */
    public int f56467c;

    /* JADX INFO: renamed from: d */
    public int[] f56468d;

    /* JADX INFO: renamed from: e */
    public int[] f56469e;

    /* JADX INFO: renamed from: f */
    public int f56470f;

    /* JADX INFO: renamed from: g */
    public int f56471g;

    /* JADX INFO: renamed from: h */
    public int f56472h;

    /* JADX INFO: renamed from: i */
    public final MediaCodec.CryptoInfo f56473i;

    /* JADX INFO: renamed from: j */
    public final ri5 f56474j;

    public si5() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f56473i = cryptoInfo;
        this.f56474j = new ri5(cryptoInfo, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m55723a(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.f56470f = i10;
        this.f56468d = iArr;
        this.f56469e = iArr2;
        this.f56466b = bArr;
        this.f56465a = bArr2;
        this.f56467c = i11;
        this.f56471g = i12;
        this.f56472h = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.f56473i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        this.f56474j.m55130a(i12, i13);
    }

    /* JADX INFO: renamed from: b */
    public final MediaCodec.CryptoInfo m55724b() {
        return this.f56473i;
    }

    /* JADX INFO: renamed from: c */
    public final void m55725c(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f56468d == null) {
            int[] iArr = new int[1];
            this.f56468d = iArr;
            this.f56473i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f56468d;
        iArr2[0] = iArr2[0] + i10;
    }
}
