package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;
import p430k5.C15239d;
import p430k5.InterfaceC15241f;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.lifecycle.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1033i {

    /* JADX INFO: renamed from: a */
    public static final C1033i f4525a = new C1033i();

    /* JADX INFO: renamed from: androidx.lifecycle.i$a */
    public static final class a implements C15239d.a {
        @Override // p430k5.C15239d.a
        /* JADX INFO: renamed from: a */
        public void mo5291a(InterfaceC15241f interfaceC15241f) {
            interfaceC15241f.getClass();
            if (!(interfaceC15241f instanceof InterfaceC1018b1)) {
                C18248r0.m88772a("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                return;
            }
            C1015a1 viewModelStore = ((InterfaceC1018b1) interfaceC15241f).getViewModelStore();
            C15239d savedStateRegistry = interfaceC15241f.getSavedStateRegistry();
            Iterator<String> it = viewModelStore.m5250c().iterator();
            while (it.hasNext()) {
                AbstractC1062w0 abstractC1062w0M5249b = viewModelStore.m5249b(it.next());
                abstractC1062w0M5249b.getClass();
                C1033i.m5288a(abstractC1062w0M5249b, savedStateRegistry, interfaceC15241f.getLifecycle());
            }
            if (viewModelStore.m5250c().isEmpty()) {
                return;
            }
            savedStateRegistry.m78881h(a.class);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.i$b */
    public static final class b implements InterfaceC1043n {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC1035j f4526a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C15239d f4527b;

        public b(AbstractC1035j abstractC1035j, C15239d c15239d) {
            this.f4526a = abstractC1035j;
            this.f4527b = c15239d;
        }

        @Override // androidx.lifecycle.InterfaceC1043n
        public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
            lifecycleOwner.getClass();
            aVar.getClass();
            if (aVar == AbstractC1035j.a.ON_START) {
                this.f4526a.mo5296d(this);
                this.f4527b.m78881h(a.class);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m5288a(AbstractC1062w0 abstractC1062w0, C15239d c15239d, AbstractC1035j abstractC1035j) {
        abstractC1062w0.getClass();
        c15239d.getClass();
        abstractC1035j.getClass();
        C1042m0 c1042m0 = (C1042m0) abstractC1062w0.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (c1042m0 == null || c1042m0.m5318j()) {
            return;
        }
        c1042m0.m5316d(c15239d, abstractC1035j);
        f4525a.m5290c(c15239d, abstractC1035j);
    }

    /* JADX INFO: renamed from: b */
    public static final C1042m0 m5289b(C15239d c15239d, AbstractC1035j abstractC1035j, String str, Bundle bundle) {
        c15239d.getClass();
        abstractC1035j.getClass();
        str.getClass();
        C1042m0 c1042m0 = new C1042m0(str, C1038k0.f4538f.m5310a(c15239d.m78875b(str), bundle));
        c1042m0.m5316d(c15239d, abstractC1035j);
        f4525a.m5290c(c15239d, abstractC1035j);
        return c1042m0;
    }

    /* JADX INFO: renamed from: c */
    public final void m5290c(C15239d c15239d, AbstractC1035j abstractC1035j) {
        AbstractC1035j.b bVarMo5294b = abstractC1035j.mo5294b();
        if (bVarMo5294b == AbstractC1035j.b.INITIALIZED || bVarMo5294b.m5305b(AbstractC1035j.b.STARTED)) {
            c15239d.m78881h(a.class);
        } else {
            abstractC1035j.mo5293a(new b(abstractC1035j, c15239d));
        }
    }
}
