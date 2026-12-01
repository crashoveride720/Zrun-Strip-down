package com.baidu.p057b.p058a;

import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.b.a.k */
/* JADX INFO: loaded from: classes.dex */
class C3529k {

    /* JADX INFO: renamed from: a */
    private final byte[] f16283a;

    /* JADX INFO: renamed from: b */
    private final int[] f16284b;

    /* JADX INFO: renamed from: c */
    private final byte[] f16285c;

    /* JADX INFO: renamed from: d */
    private final int f16286d;

    /* JADX INFO: renamed from: e */
    private int f16287e;

    /* JADX INFO: renamed from: f */
    private int f16288f;

    public C3529k(int i10) {
        this.f16283a = new byte[1];
        this.f16284b = new int[4];
        this.f16285c = new byte[16];
        this.f16286d = i10;
        m15295b();
    }

    /* JADX INFO: renamed from: b */
    private void m15296b(byte[] bArr, int i10) {
        int[] iArr = this.f16284b;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int iRotateLeft = Integer.rotateLeft(i11 + (m15293a(bArr, i10) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft2 = Integer.rotateLeft(i12 + (m15293a(bArr, i10 + 4) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft3 = Integer.rotateLeft(i13 + (m15293a(bArr, i10 + 8) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft4 = Integer.rotateLeft(i14 + (m15293a(bArr, i10 + 12) * (-2048144777)), 13) * (-1640531535);
        int[] iArr2 = this.f16284b;
        iArr2[0] = iRotateLeft;
        iArr2[1] = iRotateLeft2;
        iArr2[2] = iRotateLeft3;
        iArr2[3] = iRotateLeft4;
        this.f16288f = 0;
    }

    /* JADX INFO: renamed from: a */
    public long m15297a() {
        int i10 = this.f16287e;
        int[] iArr = this.f16284b;
        int i11 = 0;
        int iRotateLeft = (i10 > 16 ? Integer.rotateLeft(iArr[0], 1) + Integer.rotateLeft(this.f16284b[1], 7) + Integer.rotateLeft(this.f16284b[2], 12) + Integer.rotateLeft(this.f16284b[3], 18) : iArr[2] + 374761393) + this.f16287e;
        int i12 = this.f16288f - 4;
        while (i11 <= i12) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + (m15293a(this.f16285c, i11) * (-1028477379)), 17) * 668265263;
            i11 += 4;
        }
        while (i11 < this.f16288f) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + ((this.f16285c[i11] & 255) * 374761393), 11) * (-1640531535);
            i11++;
        }
        int i13 = (iRotateLeft ^ (iRotateLeft >>> 15)) * (-2048144777);
        int i14 = (i13 ^ (i13 >>> 13)) * (-1028477379);
        return ((long) (i14 ^ (i14 >>> 16))) & 4294967295L;
    }

    public C3529k() {
        this(0);
    }

    /* JADX INFO: renamed from: b */
    private void m15295b() {
        int[] iArr = this.f16284b;
        int i10 = this.f16286d;
        iArr[0] = 606290984 + i10;
        iArr[1] = (-2048144777) + i10;
        iArr[2] = i10;
        iArr[3] = i10 - (-1640531535);
    }

    /* JADX INFO: renamed from: b */
    private static long m15294b(byte[] bArr, int i10, int i11) {
        if (i11 > 8) {
            C16412h0.m82600a("can't read more than eight bytes into a long value");
            return 0L;
        }
        long j10 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            j10 |= (((long) bArr[i10 + i12]) & 255) << (i12 * 8);
        }
        return j10;
    }

    /* JADX INFO: renamed from: a */
    private static int m15293a(byte[] bArr, int i10) {
        return (int) (m15294b(bArr, i10, 4) & 4294967295L);
    }

    /* JADX INFO: renamed from: a */
    public void m15298a(byte[] bArr, int i10, int i11) {
        if (i11 <= 0) {
            return;
        }
        this.f16287e += i11;
        int i12 = i10 + i11;
        int i13 = this.f16288f;
        if (i13 + i11 < 16) {
            System.arraycopy(bArr, i10, this.f16285c, i13, i11);
            this.f16288f += i11;
            return;
        }
        if (i13 > 0) {
            int i14 = 16 - i13;
            System.arraycopy(bArr, i10, this.f16285c, i13, i14);
            m15296b(this.f16285c, 0);
            i10 += i14;
        }
        int i15 = i12 - 16;
        while (i10 <= i15) {
            m15296b(bArr, i10);
            i10 += 16;
        }
        if (i10 < i12) {
            int i16 = i12 - i10;
            this.f16288f = i16;
            System.arraycopy(bArr, i10, this.f16285c, 0, i16);
        }
    }
}
