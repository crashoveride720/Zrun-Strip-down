package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class zu5 extends yz0 {

    /* JADX INFO: renamed from: i */
    public int f61301i;

    /* JADX INFO: renamed from: j */
    public int f61302j;

    /* JADX INFO: renamed from: k */
    public boolean f61303k;

    /* JADX INFO: renamed from: l */
    public int f61304l;

    /* JADX INFO: renamed from: m */
    public byte[] f61305m = m93.f52495b;

    /* JADX INFO: renamed from: n */
    public int f61306n;

    /* JADX INFO: renamed from: o */
    public long f61307o;

    @Override // com.google.android.gms.internal.ads.yz0, com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: G0 */
    public final ByteBuffer mo48069G0() {
        int i10;
        if (super.mo48075e() && (i10 = this.f61306n) > 0) {
            m58441f(i10).put(this.f61305m, 0, this.f61306n).flip();
            this.f61306n = 0;
        }
        return super.mo48069G0();
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: a */
    public final long mo48071a(long j10) {
        return Math.max(0L, j10 - m93.m52700U(this.f61302j + this.f61301i, this.f60611b.f57387a));
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: b */
    public final void mo48072b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f61304l);
        this.f61307o += (long) (iMin / this.f60611b.f57390d);
        this.f61304l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f61304l <= 0) {
            int i11 = i10 - iMin;
            int length = (this.f61306n + i11) - this.f61305m.length;
            ByteBuffer byteBufferM58441f = m58441f(length);
            int i12 = this.f61306n;
            String str = m93.f52494a;
            int iMax = Math.max(0, Math.min(length, i12));
            byteBufferM58441f.put(this.f61305m, 0, iMax);
            int iMax2 = Math.max(0, Math.min(length - iMax, i11));
            byteBuffer.limit(byteBuffer.position() + iMax2);
            byteBufferM58441f.put(byteBuffer);
            byteBuffer.limit(iLimit);
            int i13 = i11 - iMax2;
            int i14 = this.f61306n - iMax;
            this.f61306n = i14;
            byte[] bArr = this.f61305m;
            System.arraycopy(bArr, iMax, bArr, 0, i14);
            byteBuffer.get(this.f61305m, this.f61306n, i13);
            this.f61306n += i13;
            byteBufferM58441f.flip();
        }
    }

    @Override // com.google.android.gms.internal.ads.yz0, com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: e */
    public final boolean mo48075e() {
        return super.mo48075e() && this.f61306n == 0;
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: h */
    public final tu0 mo48562h(tu0 tu0Var) throws wx0 {
        if (!m93.m52710e(tu0Var.f57389c)) {
            throw new wx0("Unhandled input format:", tu0Var);
        }
        this.f61303k = true;
        return (this.f61301i == 0 && this.f61302j == 0) ? tu0.f57386e : tu0Var;
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: j */
    public final void mo55852j() {
        if (this.f61303k) {
            int i10 = this.f61306n;
            if (i10 > 0) {
                this.f61307o += (long) (i10 / this.f60611b.f57390d);
            }
            this.f61306n = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: k */
    public final void mo55853k(vw0 vw0Var) {
        if (this.f61303k) {
            this.f61303k = false;
            int i10 = this.f61302j;
            int i11 = this.f60611b.f57390d;
            this.f61305m = new byte[i10 * i11];
            this.f61304l = this.f61301i * i11;
        }
        this.f61306n = 0;
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: l */
    public final void mo55854l() {
        this.f61305m = m93.f52495b;
    }

    /* JADX INFO: renamed from: m */
    public final void m58806m(int i10, int i11) {
        this.f61301i = i10;
        this.f61302j = i11;
    }

    /* JADX INFO: renamed from: n */
    public final void m58807n() {
        this.f61307o = 0L;
    }

    /* JADX INFO: renamed from: o */
    public final long m58808o() {
        return this.f61307o;
    }
}
