package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ce */
/* JADX INFO: loaded from: classes3.dex */
public class C11820ce {
    /* JADX INFO: renamed from: a */
    public static final void m64848a(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) ((i10 >> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
    }

    /* JADX INFO: renamed from: b */
    public static final int m64854b(int i10, int i11) {
        return i10 & (~(1 << i11));
    }

    /* JADX INFO: renamed from: b */
    public static final long m64855b(long j10, int i10) {
        return j10 & (~(1 << i10));
    }

    /* JADX INFO: renamed from: b */
    public static final byte m64853b(byte b10, int i10) {
        return (byte) m64854b((int) b10, i10);
    }

    /* JADX INFO: renamed from: b */
    public static final short m64856b(short s10, int i10) {
        return (short) m64854b((int) s10, i10);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m64851a(long j10, int i10) {
        return (j10 & (1 << i10)) != 0;
    }

    /* JADX INFO: renamed from: a */
    public static final void m64847a(int i10, byte[] bArr) {
        m64848a(i10, bArr, 0);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m64850a(int i10, int i11) {
        return (i10 & (1 << i11)) != 0;
    }

    /* JADX INFO: renamed from: a */
    public static final int m64843a(byte[] bArr) {
        return m64844a(bArr, 0);
    }

    /* JADX INFO: renamed from: a */
    public static final int m64844a(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m64849a(byte b10, int i10) {
        return m64850a((int) b10, i10);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m64852a(short s10, int i10) {
        return m64850a((int) s10, i10);
    }

    /* JADX INFO: renamed from: a */
    public static final byte m64841a(byte b10, int i10, boolean z10) {
        return (byte) m64842a((int) b10, i10, z10);
    }

    /* JADX INFO: renamed from: a */
    public static final short m64846a(short s10, int i10, boolean z10) {
        return (short) m64842a((int) s10, i10, z10);
    }

    /* JADX INFO: renamed from: a */
    public static final int m64842a(int i10, int i11, boolean z10) {
        return z10 ? i10 | (1 << i11) : m64854b(i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public static final long m64845a(long j10, int i10, boolean z10) {
        return z10 ? j10 | (1 << i10) : m64855b(j10, i10);
    }
}
