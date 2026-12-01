package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.f0 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C1028f0 implements InterfaceC1043n {

    /* JADX INFO: renamed from: a */
    public final Object f4490a;

    /* JADX INFO: renamed from: b */
    public final C1016b.a f4491b;

    public C1028f0(Object obj) {
        this.f4490a = obj;
        this.f4491b = C1016b.f4466c.m5254c(obj.getClass());
    }

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        this.f4491b.m5258a(lifecycleOwner, aVar, this.f4490a);
    }
}
