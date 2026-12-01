package p528op;

import kp.InterfaceC15559f;
import np.AbstractC16581b;
import np.AbstractC16597j;
import p490n6.C16412h0;

/* JADX INFO: renamed from: op.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C17045y extends AbstractC17008c {

    /* JADX INFO: renamed from: h */
    public final AbstractC16597j f87671h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17045y(AbstractC16581b abstractC16581b, AbstractC16597j abstractC16597j, String str) {
        super(abstractC16581b, abstractC16597j, str, null);
        abstractC16581b.getClass();
        abstractC16597j.getClass();
        this.f87671h = abstractC16597j;
        m82184b0("primitive");
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: g */
    public int mo80945g(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        return 0;
    }

    @Override // p528op.AbstractC17008c
    /* JADX INFO: renamed from: k0 */
    public AbstractC16597j mo84522k0(String str) {
        str.getClass();
        if (str == "primitive") {
            return mo84536y0();
        }
        C16412h0.m82600a("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // p528op.AbstractC17008c
    /* JADX INFO: renamed from: y0 */
    public AbstractC16597j mo84536y0() {
        return this.f87671h;
    }
}
