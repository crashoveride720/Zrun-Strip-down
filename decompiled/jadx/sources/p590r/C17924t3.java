package p590r;

import p022b0.C1377i1;
import p022b0.C1412r0;
import p022b0.InterfaceC1357d3;
import p490n6.C16412h0;
import p564q.C17527a;
import p668v.C19154j;

/* JADX INFO: renamed from: r.t3 */
/* JADX INFO: loaded from: classes.dex */
public final class C17924t3 extends C17939w0 {

    /* JADX INFO: renamed from: c */
    public static final C17924t3 f92072c = new C17924t3(new C19154j());

    /* JADX INFO: renamed from: b */
    public final C19154j f92073b;

    public C17924t3(C19154j c19154j) {
        this.f92073b = c19154j;
    }

    @Override // p590r.C17939w0, p022b0.C1412r0.b
    /* JADX INFO: renamed from: a */
    public void mo7551a(InterfaceC1357d3<?> interfaceC1357d3, C1412r0.a aVar) {
        super.mo7551a(interfaceC1357d3, aVar);
        if (!(interfaceC1357d3 instanceof C1377i1)) {
            C16412h0.m82600a("config is not ImageCaptureConfig");
            return;
        }
        C1377i1 c1377i1 = (C1377i1) interfaceC1357d3;
        C17527a.a aVar2 = new C17527a.a();
        if (c1377i1.m7346g0()) {
            this.f92073b.m92640a(c1377i1.m7339Z(), aVar2);
        }
        aVar.m7534e(aVar2.m85554c());
    }
}
