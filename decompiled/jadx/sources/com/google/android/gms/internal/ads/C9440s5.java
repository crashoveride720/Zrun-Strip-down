package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p614rp.C18221f;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.s5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9440s5 implements InterfaceC8845c6 {

    /* JADX INFO: renamed from: b */
    public final ti5 f56212b;

    /* JADX INFO: renamed from: c */
    public final long f56213c;

    /* JADX INFO: renamed from: d */
    public long f56214d;

    /* JADX INFO: renamed from: f */
    public int f56216f;

    /* JADX INFO: renamed from: g */
    public int f56217g;

    /* JADX INFO: renamed from: e */
    public byte[] f56215e = new byte[65536];

    /* JADX INFO: renamed from: a */
    public final byte[] f56211a = new byte[4096];

    static {
        C9371qa.m54641b("media3.extractor");
    }

    public C9440s5(ti5 ti5Var, long j10, long j11) {
        this.f56212b = ti5Var;
        this.f56214d = j10;
        this.f56213c = j11;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: K0 */
    public final void mo47642K0() {
        this.f56216f = 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: M0 */
    public final long mo47643M0() {
        return this.f56214d + ((long) this.f56216f);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: O0 */
    public final long mo47644O0() {
        return this.f56214d;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: P0 */
    public final long mo47645P0() {
        return this.f56213c;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: S0 */
    public final void mo47646S0(int i10) throws IOException {
        m55442d(i10, false);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: T0 */
    public final int mo47647T0(int i10) throws IOException {
        int iM55444f = m55444f(1);
        if (iM55444f == 0) {
            iM55444f = m55447i(this.f56211a, 0, Math.min(1, 4096), 0, true);
        }
        m55448k(iM55444f);
        return iM55444f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6, com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws IOException {
        int iM55445g = m55445g(bArr, i10, i11);
        if (iM55445g == 0) {
            iM55445g = m55447i(bArr, i10, i11, 0, true);
        }
        m55448k(iM55445g);
        return iM55445g;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: V0 */
    public final boolean mo47648V0(int i10, boolean z10) throws IOException {
        int iM55444f = m55444f(i10);
        while (iM55444f < i10 && iM55444f != -1) {
            iM55444f = m55447i(this.f56211a, -iM55444f, Math.min(i10, iM55444f + 4096), iM55444f, z10);
        }
        m55448k(iM55444f);
        return iM55444f != -1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: W0 */
    public final boolean mo47649W0(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        if (!m55442d(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f56215e, this.f56216f - i11, bArr, i10, i11);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: X0 */
    public final void mo47650X0(byte[] bArr, int i10, int i11) throws IOException {
        mo47652Z0(bArr, i10, i11, false);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: Y0 */
    public final void mo47651Y0(byte[] bArr, int i10, int i11) throws IOException {
        mo47649W0(bArr, i10, i11, false);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: Z0 */
    public final boolean mo47652Z0(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        int iM55445g = m55445g(bArr, i10, i11);
        while (iM55445g < i11 && iM55445g != -1) {
            iM55445g = m55447i(bArr, i10, i11, iM55445g, z10);
        }
        m55448k(iM55445g);
        return iM55445g != -1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: a1 */
    public final int mo47653a1(byte[] bArr, int i10, int i11) throws IOException {
        C9440s5 c9440s5;
        int iMin;
        m55443e(i11);
        int i12 = this.f56217g;
        int i13 = this.f56216f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            c9440s5 = this;
            iMin = c9440s5.m55447i(this.f56215e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c9440s5.f56217g += iMin;
        } else {
            c9440s5 = this;
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(c9440s5.f56215e, c9440s5.f56216f, bArr, i10, iMin);
        c9440s5.f56216f += iMin;
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8845c6
    /* JADX INFO: renamed from: c */
    public final void mo47654c(int i10) throws IOException {
        mo47648V0(i10, false);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m55442d(int i10, boolean z10) throws IOException {
        m55443e(i10);
        int iM55447i = this.f56217g - this.f56216f;
        while (iM55447i < i10) {
            int i11 = i10;
            boolean z11 = z10;
            iM55447i = m55447i(this.f56215e, this.f56216f, i11, iM55447i, z11);
            if (iM55447i == -1) {
                return false;
            }
            this.f56217g = this.f56216f + iM55447i;
            i10 = i11;
            z10 = z11;
        }
        this.f56216f += i10;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m55443e(int i10) {
        int i11 = this.f56216f + i10;
        int length = this.f56215e.length;
        if (i11 > length) {
            String str = m93.f52494a;
            this.f56215e = Arrays.copyOf(this.f56215e, Math.max(65536 + i11, Math.min(length + length, i11 + 524288)));
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m55444f(int i10) {
        int iMin = Math.min(this.f56217g, i10);
        m55446h(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: g */
    public final int m55445g(byte[] bArr, int i10, int i11) {
        int i12 = this.f56217g;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f56215e, 0, bArr, i10, iMin);
        m55446h(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: h */
    public final void m55446h(int i10) {
        int i11 = this.f56217g - i10;
        this.f56217g = i11;
        this.f56216f = 0;
        byte[] bArr = this.f56215e;
        byte[] bArr2 = i11 < bArr.length + (-524288) ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f56215e = bArr2;
    }

    /* JADX INFO: renamed from: i */
    public final int m55447i(byte[] bArr, int i10, int i11, int i12, boolean z10) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iMo46821U0 = this.f56212b.mo46821U0(bArr, i10 + i12, i11 - i12);
        if (iMo46821U0 != -1) {
            return i12 + iMo46821U0;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        C18221f.m88573a();
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public final void m55448k(int i10) {
        if (i10 != -1) {
            this.f56214d += (long) i10;
        }
    }
}
