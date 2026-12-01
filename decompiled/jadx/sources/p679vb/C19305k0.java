package p679vb;

import java.nio.ByteBuffer;
import p456ld.C15703m0;

/* JADX INFO: renamed from: vb.k0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19305k0 extends AbstractC19318w {

    /* JADX INFO: renamed from: i */
    public int f97561i;

    /* JADX INFO: renamed from: j */
    public int f97562j;

    /* JADX INFO: renamed from: k */
    public boolean f97563k;

    /* JADX INFO: renamed from: l */
    public int f97564l;

    /* JADX INFO: renamed from: m */
    public byte[] f97565m = C15703m0.f83827f;

    /* JADX INFO: renamed from: n */
    public int f97566n;

    /* JADX INFO: renamed from: o */
    public long f97567o;

    @Override // p679vb.AbstractC19318w, p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: a */
    public boolean mo93236a() {
        return super.mo93236a() && this.f97566n == 0;
    }

    @Override // p679vb.AbstractC19318w, p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo93237b() {
        int i10;
        if (super.mo93236a() && (i10 = this.f97566n) > 0) {
            m93365k(i10).put(this.f97565m, 0, this.f97566n).flip();
            this.f97566n = 0;
        }
        return super.mo93237b();
    }

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: c */
    public void mo93181c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f97564l);
        this.f97567o += (long) (iMin / this.f97639b.f97501d);
        this.f97564l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f97564l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f97566n + i11) - this.f97565m.length;
        ByteBuffer byteBufferM93365k = m93365k(length);
        int iM80646p = C15703m0.m80646p(length, 0, this.f97566n);
        byteBufferM93365k.put(this.f97565m, 0, iM80646p);
        int iM80646p2 = C15703m0.m80646p(length - iM80646p, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iM80646p2);
        byteBufferM93365k.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iM80646p2;
        int i13 = this.f97566n - iM80646p;
        this.f97566n = i13;
        byte[] bArr = this.f97565m;
        System.arraycopy(bArr, iM80646p, bArr, 0, i13);
        byteBuffer.get(this.f97565m, this.f97566n, i12);
        this.f97566n += i12;
        byteBufferM93365k.flip();
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: g */
    public InterfaceC19296g.a mo93182g(InterfaceC19296g.a aVar) throws InterfaceC19296g.b {
        if (aVar.f97500c != 2) {
            throw new InterfaceC19296g.b(aVar);
        }
        this.f97563k = true;
        return (this.f97561i == 0 && this.f97562j == 0) ? InterfaceC19296g.a.f97497e : aVar;
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: h */
    public void mo93240h() {
        if (this.f97563k) {
            this.f97563k = false;
            int i10 = this.f97562j;
            int i11 = this.f97639b.f97501d;
            this.f97565m = new byte[i10 * i11];
            this.f97564l = this.f97561i * i11;
        }
        this.f97566n = 0;
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: i */
    public void mo93241i() {
        if (this.f97563k) {
            int i10 = this.f97566n;
            if (i10 > 0) {
                this.f97567o += (long) (i10 / this.f97639b.f97501d);
            }
            this.f97566n = 0;
        }
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: j */
    public void mo93242j() {
        this.f97565m = C15703m0.f83827f;
    }

    /* JADX INFO: renamed from: l */
    public long m93280l() {
        return this.f97567o;
    }

    /* JADX INFO: renamed from: m */
    public void m93281m() {
        this.f97567o = 0L;
    }

    /* JADX INFO: renamed from: n */
    public void m93282n(int i10, int i11) {
        this.f97561i = i10;
        this.f97562j = i11;
    }
}
