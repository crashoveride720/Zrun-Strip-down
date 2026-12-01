package p004a3;

import java.nio.ByteBuffer;
import p593r2.AbstractC17981i;
import p593r2.InterfaceC17979g;
import p631t2.C18643w0;

/* JADX INFO: renamed from: a3.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0081e1 extends AbstractC17981i {

    /* JADX INFO: renamed from: i */
    public int f274i;

    /* JADX INFO: renamed from: j */
    public int f275j;

    /* JADX INFO: renamed from: k */
    public boolean f276k;

    /* JADX INFO: renamed from: l */
    public int f277l;

    /* JADX INFO: renamed from: m */
    public byte[] f278m = C18643w0.f94552f;

    /* JADX INFO: renamed from: n */
    public int f279n;

    /* JADX INFO: renamed from: o */
    public long f280o;

    @Override // p593r2.AbstractC17981i, p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: a */
    public boolean mo383a() {
        return super.mo383a() && this.f279n == 0;
    }

    @Override // p593r2.AbstractC17981i, p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo384b() {
        int i10;
        if (super.mo383a() && (i10 = this.f279n) > 0) {
            m87668l(i10).put(this.f278m, 0, this.f279n).flip();
            this.f279n = 0;
        }
        return super.mo384b();
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: c */
    public void mo330c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f277l);
        this.f280o += (long) (iMin / this.f92272b.f92270d);
        this.f277l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f277l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f279n + i11) - this.f278m.length;
        ByteBuffer byteBufferM87668l = m87668l(length);
        int iM90436n = C18643w0.m90436n(length, 0, this.f279n);
        byteBufferM87668l.put(this.f278m, 0, iM90436n);
        int iM90436n2 = C18643w0.m90436n(length - iM90436n, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iM90436n2);
        byteBufferM87668l.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iM90436n2;
        int i13 = this.f279n - iM90436n;
        this.f279n = i13;
        byte[] bArr = this.f278m;
        System.arraycopy(bArr, iM90436n, bArr, 0, i13);
        byteBuffer.get(this.f278m, this.f279n, i12);
        this.f279n += i12;
        byteBufferM87668l.flip();
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: e */
    public long mo385e(long j10) {
        return j10 - C18643w0.m90391U0(this.f275j + this.f274i, this.f92272b.f92267a);
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: h */
    public InterfaceC17979g.a mo331h(InterfaceC17979g.a aVar) throws InterfaceC17979g.b {
        if (!C18643w0.m90457x0(aVar.f92269c)) {
            throw new InterfaceC17979g.b(aVar);
        }
        this.f276k = true;
        return (this.f274i == 0 && this.f275j == 0) ? InterfaceC17979g.a.f92266e : aVar;
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: i */
    public void mo332i() {
        if (this.f276k) {
            this.f276k = false;
            int i10 = this.f275j;
            int i11 = this.f92272b.f92270d;
            this.f278m = new byte[i10 * i11];
            this.f277l = this.f274i * i11;
        }
        this.f279n = 0;
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: j */
    public void mo341j() {
        if (this.f276k) {
            int i10 = this.f279n;
            if (i10 > 0) {
                this.f280o += (long) (i10 / this.f92272b.f92270d);
            }
            this.f279n = 0;
        }
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: k */
    public void mo333k() {
        this.f278m = C18643w0.f94552f;
    }

    /* JADX INFO: renamed from: m */
    public long m386m() {
        return this.f280o;
    }

    /* JADX INFO: renamed from: n */
    public void m387n() {
        this.f280o = 0L;
    }

    /* JADX INFO: renamed from: o */
    public void m388o(int i10, int i11) {
        this.f274i = i10;
        this.f275j = i11;
    }
}
