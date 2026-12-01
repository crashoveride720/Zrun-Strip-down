package androidx.lifecycle;

import okhttp3.C16878b;

/* JADX INFO: renamed from: androidx.lifecycle.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1040l0 implements InterfaceC1043n {

    /* JADX INFO: renamed from: a */
    public final C1046o0 f4550a;

    public C1040l0(C1046o0 c1046o0) {
        c1046o0.getClass();
        this.f4550a = c1046o0;
    }

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        lifecycleOwner.getClass();
        aVar.getClass();
        if (aVar != AbstractC1035j.a.ON_CREATE) {
            C16878b.m84288a("Next event must be ON_CREATE, it was ", aVar);
        } else {
            lifecycleOwner.getLifecycle().mo5296d(this);
            this.f4550a.m5327c();
        }
    }
}
