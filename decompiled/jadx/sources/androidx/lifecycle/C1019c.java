package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1019c implements InterfaceC1043n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1029g[] f4473a;

    public C1019c(InterfaceC1029g[] interfaceC1029gArr) {
        interfaceC1029gArr.getClass();
        this.f4473a = interfaceC1029gArr;
    }

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        lifecycleOwner.getClass();
        aVar.getClass();
        C1067z c1067z = new C1067z();
        for (InterfaceC1029g interfaceC1029g : this.f4473a) {
            interfaceC1029g.m5276a(lifecycleOwner, aVar, false, c1067z);
        }
        for (InterfaceC1029g interfaceC1029g2 : this.f4473a) {
            interfaceC1029g2.m5276a(lifecycleOwner, aVar, true, c1067z);
        }
    }
}
