package p035bp;

import bo.InterfaceC2014e;
import p267cp.AbstractC12884d;
import p739xn.C20221e0;

/* JADX INFO: renamed from: bp.d0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2027d0 extends AbstractC12884d<C2023b0<?>> {

    /* JADX INFO: renamed from: a */
    public long f9315a = -1;

    /* JADX INFO: renamed from: b */
    public InterfaceC2014e<? super C20221e0> f9316b;

    @Override // p267cp.AbstractC12884d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo8682a(C2023b0<?> c2023b0) {
        if (this.f9315a >= 0) {
            return false;
        }
        this.f9315a = c2023b0.m8666Y();
        return true;
    }

    @Override // p267cp.AbstractC12884d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC2014e<C20221e0>[] mo8683b(C2023b0<?> c2023b0) {
        long j10 = this.f9315a;
        this.f9315a = -1L;
        this.f9316b = null;
        return c2023b0.m8665X(j10);
    }
}
