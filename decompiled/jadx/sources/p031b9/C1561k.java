package p031b9;

import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1020c0;
import androidx.lifecycle.InterfaceC1047p;
import androidx.lifecycle.LifecycleOwner;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p365h9.C14197l;

/* JADX INFO: renamed from: b9.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C1561k implements InterfaceC1560j, InterfaceC1047p {

    /* JADX INFO: renamed from: a */
    public final Set<InterfaceC1562l> f7171a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final AbstractC1035j f7172b;

    public C1561k(AbstractC1035j abstractC1035j) {
        this.f7172b = abstractC1035j;
        abstractC1035j.mo5293a(this);
    }

    @Override // p031b9.InterfaceC1560j
    /* JADX INFO: renamed from: a */
    public void mo8170a(InterfaceC1562l interfaceC1562l) {
        this.f7171a.remove(interfaceC1562l);
    }

    @Override // p031b9.InterfaceC1560j
    /* JADX INFO: renamed from: b */
    public void mo8171b(InterfaceC1562l interfaceC1562l) {
        this.f7171a.add(interfaceC1562l);
        if (this.f7172b.mo5294b() == AbstractC1035j.b.DESTROYED) {
            interfaceC1562l.onDestroy();
        } else if (this.f7172b.mo5294b().m5305b(AbstractC1035j.b.STARTED)) {
            interfaceC1562l.onStart();
        } else {
            interfaceC1562l.onStop();
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_DESTROY)
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        Iterator it = C14197l.m74668k(this.f7171a).iterator();
        while (it.hasNext()) {
            ((InterfaceC1562l) it.next()).onDestroy();
        }
        lifecycleOwner.getLifecycle().mo5296d(this);
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_START)
    public void onStart(LifecycleOwner lifecycleOwner) {
        Iterator it = C14197l.m74668k(this.f7171a).iterator();
        while (it.hasNext()) {
            ((InterfaceC1562l) it.next()).onStart();
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_STOP)
    public void onStop(LifecycleOwner lifecycleOwner) {
        Iterator it = C14197l.m74668k(this.f7171a).iterator();
        while (it.hasNext()) {
            ((InterfaceC1562l) it.next()).onStop();
        }
    }
}
