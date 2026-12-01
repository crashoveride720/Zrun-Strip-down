package p754yb;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p438kd.InterfaceC15314l;
import p456ld.C15703m0;
import p614rp.C18221f;
import p640tb.C18807l1;

/* JADX INFO: renamed from: yb.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C20586e implements InterfaceC20590i {

    /* JADX INFO: renamed from: b */
    public final InterfaceC15314l f101317b;

    /* JADX INFO: renamed from: c */
    public final long f101318c;

    /* JADX INFO: renamed from: d */
    public long f101319d;

    /* JADX INFO: renamed from: f */
    public int f101321f;

    /* JADX INFO: renamed from: g */
    public int f101322g;

    /* JADX INFO: renamed from: e */
    public byte[] f101320e = new byte[65536];

    /* JADX INFO: renamed from: a */
    public final byte[] f101316a = new byte[4096];

    static {
        C18807l1.m91339a("goog.exo.extractor");
    }

    public C20586e(InterfaceC15314l interfaceC15314l, long j10, long j11) {
        this.f101317b = interfaceC15314l;
        this.f101319d = j10;
        this.f101318c = j11;
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: a */
    public int mo97088a(int i10) throws IOException {
        int iM97101r = m97101r(i10);
        if (iM97101r == 0) {
            byte[] bArr = this.f101316a;
            iM97101r = m97100q(bArr, 0, Math.min(i10, bArr.length), 0, true);
        }
        m97097n(iM97101r);
        return iM97101r;
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: b */
    public boolean mo97089b(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        if (!mo97095j(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f101320e, this.f101321f - i11, bArr, i10, i11);
        return true;
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: d */
    public void mo97090d() {
        this.f101321f = 0;
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: e */
    public boolean mo97091e(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        int iM97099p = m97099p(bArr, i10, i11);
        while (iM97099p < i11 && iM97099p != -1) {
            iM97099p = m97100q(bArr, i10, i11, iM97099p, z10);
        }
        m97097n(iM97099p);
        return iM97099p != -1;
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: f */
    public long mo9212f() {
        return this.f101319d + ((long) this.f101321f);
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: g */
    public void mo97092g(int i10) throws IOException {
        mo97095j(i10, false);
    }

    @Override // p754yb.InterfaceC20590i
    public long getLength() {
        return this.f101318c;
    }

    @Override // p754yb.InterfaceC20590i
    public long getPosition() {
        return this.f101319d;
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: h */
    public int mo97093h(byte[] bArr, int i10, int i11) throws IOException {
        C20586e c20586e;
        int iMin;
        m97098o(i11);
        int i12 = this.f101322g;
        int i13 = this.f101321f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            c20586e = this;
            iMin = c20586e.m97100q(this.f101320e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c20586e.f101322g += iMin;
        } else {
            c20586e = this;
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(c20586e.f101320e, c20586e.f101321f, bArr, i10, iMin);
        c20586e.f101321f += iMin;
        return iMin;
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: i */
    public void mo97094i(int i10) throws IOException {
        m97102s(i10, false);
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: j */
    public boolean mo97095j(int i10, boolean z10) throws IOException {
        m97098o(i10);
        int iM97100q = this.f101322g - this.f101321f;
        while (iM97100q < i10) {
            int i11 = i10;
            boolean z11 = z10;
            iM97100q = m97100q(this.f101320e, this.f101321f, i11, iM97100q, z11);
            if (iM97100q == -1) {
                return false;
            }
            this.f101322g = this.f101321f + iM97100q;
            i10 = i11;
            z10 = z11;
        }
        this.f101321f += i10;
        return true;
    }

    @Override // p754yb.InterfaceC20590i
    /* JADX INFO: renamed from: k */
    public void mo97096k(byte[] bArr, int i10, int i11) throws IOException {
        mo97089b(bArr, i10, i11, false);
    }

    /* JADX INFO: renamed from: n */
    public final void m97097n(int i10) {
        if (i10 != -1) {
            this.f101319d += (long) i10;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m97098o(int i10) {
        int i11 = this.f101321f + i10;
        byte[] bArr = this.f101320e;
        if (i11 > bArr.length) {
            this.f101320e = Arrays.copyOf(this.f101320e, C15703m0.m80646p(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    /* JADX INFO: renamed from: p */
    public final int m97099p(byte[] bArr, int i10, int i11) {
        int i12 = this.f101322g;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f101320e, 0, bArr, i10, iMin);
        m97103t(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: q */
    public final int m97100q(byte[] bArr, int i10, int i11, int i12, boolean z10) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.f101317b.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        C18221f.m88573a();
        return 0;
    }

    /* JADX INFO: renamed from: r */
    public final int m97101r(int i10) {
        int iMin = Math.min(this.f101322g, i10);
        m97103t(iMin);
        return iMin;
    }

    @Override // p754yb.InterfaceC20590i, p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int iM97099p = m97099p(bArr, i10, i11);
        if (iM97099p == 0) {
            iM97099p = m97100q(bArr, i10, i11, 0, true);
        }
        m97097n(iM97099p);
        return iM97099p;
    }

    @Override // p754yb.InterfaceC20590i
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        mo97091e(bArr, i10, i11, false);
    }

    /* JADX INFO: renamed from: s */
    public boolean m97102s(int i10, boolean z10) throws IOException {
        int iM97101r = m97101r(i10);
        while (iM97101r < i10 && iM97101r != -1) {
            iM97101r = m97100q(this.f101316a, -iM97101r, Math.min(i10, this.f101316a.length + iM97101r), iM97101r, z10);
        }
        m97097n(iM97101r);
        return iM97101r != -1;
    }

    /* JADX INFO: renamed from: t */
    public final void m97103t(int i10) {
        int i11 = this.f101322g - i10;
        this.f101322g = i11;
        this.f101321f = 0;
        byte[] bArr = this.f101320e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f101320e = bArr2;
    }
}
