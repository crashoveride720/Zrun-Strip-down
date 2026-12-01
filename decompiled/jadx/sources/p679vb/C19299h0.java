package p679vb;

import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: vb.h0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19299h0 extends AbstractC19318w {

    /* JADX INFO: renamed from: i */
    public final long f97504i;

    /* JADX INFO: renamed from: j */
    public final long f97505j;

    /* JADX INFO: renamed from: k */
    public final short f97506k;

    /* JADX INFO: renamed from: l */
    public int f97507l;

    /* JADX INFO: renamed from: m */
    public boolean f97508m;

    /* JADX INFO: renamed from: n */
    public byte[] f97509n;

    /* JADX INFO: renamed from: o */
    public byte[] f97510o;

    /* JADX INFO: renamed from: p */
    public int f97511p;

    /* JADX INFO: renamed from: q */
    public int f97512q;

    /* JADX INFO: renamed from: r */
    public int f97513r;

    /* JADX INFO: renamed from: s */
    public boolean f97514s;

    /* JADX INFO: renamed from: t */
    public long f97515t;

    public C19299h0(long j10, long j11, short s10) {
        C15678a.m80389a(j11 <= j10);
        this.f97504i = j10;
        this.f97505j = j11;
        this.f97506k = s10;
        byte[] bArr = C15703m0.f83827f;
        this.f97509n = bArr;
        this.f97510o = bArr;
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: c */
    public void mo93181c(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m93364f()) {
            int i10 = this.f97511p;
            if (i10 == 0) {
                m93250s(byteBuffer);
            } else if (i10 == 1) {
                m93249r(byteBuffer);
            } else {
                if (i10 != 2) {
                    C11759a0.m64510a();
                    return;
                }
                m93251t(byteBuffer);
            }
        }
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: g */
    public InterfaceC19296g.a mo93182g(InterfaceC19296g.a aVar) throws InterfaceC19296g.b {
        if (aVar.f97500c == 2) {
            return this.f97508m ? aVar : InterfaceC19296g.a.f97497e;
        }
        throw new InterfaceC19296g.b(aVar);
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: h */
    public void mo93240h() {
        if (this.f97508m) {
            this.f97507l = this.f97639b.f97501d;
            int iM93243l = m93243l(this.f97504i) * this.f97507l;
            if (this.f97509n.length != iM93243l) {
                this.f97509n = new byte[iM93243l];
            }
            int iM93243l2 = m93243l(this.f97505j) * this.f97507l;
            this.f97513r = iM93243l2;
            if (this.f97510o.length != iM93243l2) {
                this.f97510o = new byte[iM93243l2];
            }
        }
        this.f97511p = 0;
        this.f97515t = 0L;
        this.f97512q = 0;
        this.f97514s = false;
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: i */
    public void mo93241i() {
        int i10 = this.f97512q;
        if (i10 > 0) {
            m93248q(this.f97509n, i10);
        }
        if (this.f97514s) {
            return;
        }
        this.f97515t += (long) (this.f97513r / this.f97507l);
    }

    @Override // p679vb.AbstractC19318w, p679vb.InterfaceC19296g
    public boolean isActive() {
        return this.f97508m;
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: j */
    public void mo93242j() {
        this.f97508m = false;
        this.f97513r = 0;
        byte[] bArr = C15703m0.f83827f;
        this.f97509n = bArr;
        this.f97510o = bArr;
    }

    /* JADX INFO: renamed from: l */
    public final int m93243l(long j10) {
        return (int) ((j10 * ((long) this.f97639b.f97498a)) / 1000000);
    }

    /* JADX INFO: renamed from: m */
    public final int m93244m(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        do {
            iLimit -= 2;
            if (iLimit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(iLimit)) <= this.f97506k);
        int i10 = this.f97507l;
        return ((iLimit / i10) * i10) + i10;
    }

    /* JADX INFO: renamed from: n */
    public final int m93245n(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f97506k) {
                int i10 = this.f97507l;
                return i10 * (iPosition / i10);
            }
        }
        return byteBuffer.limit();
    }

    /* JADX INFO: renamed from: o */
    public long m93246o() {
        return this.f97515t;
    }

    /* JADX INFO: renamed from: p */
    public final void m93247p(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        m93365k(iRemaining).put(byteBuffer).flip();
        if (iRemaining > 0) {
            this.f97514s = true;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m93248q(byte[] bArr, int i10) {
        m93365k(i10).put(bArr, 0, i10).flip();
        if (i10 > 0) {
            this.f97514s = true;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m93249r(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iM93245n = m93245n(byteBuffer);
        int iPosition = iM93245n - byteBuffer.position();
        byte[] bArr = this.f97509n;
        int length = bArr.length;
        int i10 = this.f97512q;
        int i11 = length - i10;
        if (iM93245n < iLimit && iPosition < i11) {
            m93248q(bArr, i10);
            this.f97512q = 0;
            this.f97511p = 0;
            return;
        }
        int iMin = Math.min(iPosition, i11);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f97509n, this.f97512q, iMin);
        int i12 = this.f97512q + iMin;
        this.f97512q = i12;
        byte[] bArr2 = this.f97509n;
        if (i12 == bArr2.length) {
            if (this.f97514s) {
                m93248q(bArr2, this.f97513r);
                this.f97515t += (long) ((this.f97512q - (this.f97513r * 2)) / this.f97507l);
            } else {
                this.f97515t += (long) ((i12 - this.f97513r) / this.f97507l);
            }
            m93253v(byteBuffer, this.f97509n, this.f97512q);
            this.f97512q = 0;
            this.f97511p = 2;
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: s */
    public final void m93250s(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f97509n.length));
        int iM93244m = m93244m(byteBuffer);
        if (iM93244m == byteBuffer.position()) {
            this.f97511p = 1;
        } else {
            byteBuffer.limit(iM93244m);
            m93247p(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: t */
    public final void m93251t(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iM93245n = m93245n(byteBuffer);
        byteBuffer.limit(iM93245n);
        this.f97515t += (long) (byteBuffer.remaining() / this.f97507l);
        m93253v(byteBuffer, this.f97510o, this.f97513r);
        if (iM93245n < iLimit) {
            m93248q(this.f97510o, this.f97513r);
            this.f97511p = 0;
            byteBuffer.limit(iLimit);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m93252u(boolean z10) {
        this.f97508m = z10;
    }

    /* JADX INFO: renamed from: v */
    public final void m93253v(ByteBuffer byteBuffer, byte[] bArr, int i10) {
        int iMin = Math.min(byteBuffer.remaining(), this.f97513r);
        int i11 = this.f97513r - iMin;
        System.arraycopy(bArr, i10 - i11, this.f97510o, 0, i11);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f97510o, i11, iMin);
    }

    public C19299h0() {
        this(150000L, 20000L, (short) 1024);
    }
}
