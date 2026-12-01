package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1058u0 implements InterfaceC1043n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1029g f4591a;

    public C1058u0(InterfaceC1029g interfaceC1029g) {
        interfaceC1029g.getClass();
        this.f4591a = interfaceC1029g;
    }

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        lifecycleOwner.getClass();
        aVar.getClass();
        this.f4591a.m5276a(lifecycleOwner, aVar, false, null);
        this.f4591a.m5276a(lifecycleOwner, aVar, true, null);
    }
}
