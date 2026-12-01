package p679vb;

import java.nio.ByteBuffer;
import p456ld.C15678a;

/* JADX INFO: renamed from: vb.x */
/* JADX INFO: loaded from: classes3.dex */
public final class C19319x extends AbstractC19318w {

    /* JADX INFO: renamed from: i */
    public int[] f97646i;

    /* JADX INFO: renamed from: j */
    public int[] f97647j;

    @Override // p679vb.InterfaceC19296g
    /* JADX INFO: renamed from: c */
    public void mo93181c(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) C15678a.m80393e(this.f97647j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM93365k = m93365k(((iLimit - iPosition) / this.f97639b.f97501d) * this.f97640c.f97501d);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                byteBufferM93365k.putShort(byteBuffer.getShort((i10 * 2) + iPosition));
            }
            iPosition += this.f97639b.f97501d;
        }
        byteBuffer.position(iLimit);
        byteBufferM93365k.flip();
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: g */
    public InterfaceC19296g.a mo93182g(InterfaceC19296g.a aVar) throws InterfaceC19296g.b {
        int[] iArr = this.f97646i;
        if (iArr == null) {
            return InterfaceC19296g.a.f97497e;
        }
        if (aVar.f97500c != 2) {
            throw new InterfaceC19296g.b(aVar);
        }
        boolean z10 = aVar.f97499b != iArr.length;
        int i10 = 0;
        while (i10 < iArr.length) {
            int i11 = iArr[i10];
            if (i11 >= aVar.f97499b) {
                throw new InterfaceC19296g.b(aVar);
            }
            z10 |= i11 != i10;
            i10++;
        }
        return z10 ? new InterfaceC19296g.a(aVar.f97498a, iArr.length, 2) : InterfaceC19296g.a.f97497e;
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: h */
    public void mo93240h() {
        this.f97647j = this.f97646i;
    }

    @Override // p679vb.AbstractC19318w
    /* JADX INFO: renamed from: j */
    public void mo93242j() {
        this.f97647j = null;
        this.f97646i = null;
    }

    /* JADX INFO: renamed from: l */
    public void m93366l(int[] iArr) {
        this.f97646i = iArr;
    }
}
