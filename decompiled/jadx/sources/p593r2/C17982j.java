package p593r2;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import p631t2.C18598a;

/* JADX INFO: renamed from: r2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C17982j extends AbstractC17981i {

    /* JADX INFO: renamed from: i */
    public final SparseArray<C17983k> f92279i = new SparseArray<>();

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: c */
    public void mo330c(ByteBuffer byteBuffer) {
        C17983k c17983k = (C17983k) C18598a.m90020i(this.f92279i.get(this.f92272b.f92268b));
        int iRemaining = byteBuffer.remaining() / this.f92272b.f92270d;
        ByteBuffer byteBufferM87668l = m87668l(this.f92273c.f92270d * iRemaining);
        C17977e.m87653f(byteBuffer, this.f92272b, byteBufferM87668l, this.f92273c, c17983k, iRemaining, false, true);
        byteBufferM87668l.flip();
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: h */
    public InterfaceC17979g.a mo331h(InterfaceC17979g.a aVar) throws InterfaceC17979g.b {
        if (aVar.f92269c != 2) {
            throw new InterfaceC17979g.b(aVar);
        }
        C17983k c17983k = this.f92279i.get(aVar.f92268b);
        if (c17983k != null) {
            return c17983k.m87681l() ? InterfaceC17979g.a.f92266e : new InterfaceC17979g.a(aVar.f92267a, c17983k.m87680j(), 2);
        }
        throw new InterfaceC17979g.b("No mixing matrix for input channel count", aVar);
    }

    /* JADX INFO: renamed from: m */
    public void m87669m(C17983k c17983k) {
        this.f92279i.put(c17983k.m87678h(), c17983k);
    }
}
