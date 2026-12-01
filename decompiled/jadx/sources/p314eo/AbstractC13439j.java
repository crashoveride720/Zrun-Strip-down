package p314eo;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import p490n6.C16412h0;

/* JADX INFO: renamed from: eo.j */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13439j extends AbstractC13430a {
    public AbstractC13439j(InterfaceC2014e<Object> interfaceC2014e) {
        super(interfaceC2014e);
        if (interfaceC2014e == null || interfaceC2014e.getContext() == C2019j.f9277a) {
            return;
        }
        C16412h0.m82600a("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // bo.InterfaceC2014e
    public InterfaceC2018i getContext() {
        return C2019j.f9277a;
    }
}
