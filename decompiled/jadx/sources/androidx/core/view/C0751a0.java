package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: androidx.core.view.a0 */
/* JADX INFO: loaded from: classes.dex */
public class C0751a0 {

    /* JADX INFO: renamed from: a */
    public final Runnable f3699a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<InterfaceC0761c0> f3700b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c */
    public final Map<InterfaceC0761c0, a> f3701c = new HashMap();

    /* JADX INFO: renamed from: androidx.core.view.a0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC1035j f3702a;

        /* JADX INFO: renamed from: b */
        public InterfaceC1043n f3703b;

        public a(AbstractC1035j abstractC1035j, InterfaceC1043n interfaceC1043n) {
            this.f3702a = abstractC1035j;
            this.f3703b = interfaceC1043n;
            abstractC1035j.mo5293a(interfaceC1043n);
        }

        /* JADX INFO: renamed from: a */
        public void m3826a() {
            this.f3702a.mo5296d(this.f3703b);
            this.f3703b = null;
        }
    }

    public C0751a0(Runnable runnable) {
        this.f3699a = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m3816a(C0751a0 c0751a0, AbstractC1035j.b bVar, InterfaceC0761c0 interfaceC0761c0, LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        c0751a0.getClass();
        if (aVar == AbstractC1035j.a.m5299d(bVar)) {
            c0751a0.m3818c(interfaceC0761c0);
            return;
        }
        if (aVar == AbstractC1035j.a.ON_DESTROY) {
            c0751a0.m3825j(interfaceC0761c0);
        } else if (aVar == AbstractC1035j.a.m5298b(bVar)) {
            c0751a0.f3700b.remove(interfaceC0761c0);
            c0751a0.f3699a.run();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m3817b(C0751a0 c0751a0, InterfaceC0761c0 interfaceC0761c0, LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        c0751a0.getClass();
        if (aVar == AbstractC1035j.a.ON_DESTROY) {
            c0751a0.m3825j(interfaceC0761c0);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m3818c(InterfaceC0761c0 interfaceC0761c0) {
        this.f3700b.add(interfaceC0761c0);
        this.f3699a.run();
    }

    /* JADX INFO: renamed from: d */
    public void m3819d(final InterfaceC0761c0 interfaceC0761c0, LifecycleOwner lifecycleOwner) {
        m3818c(interfaceC0761c0);
        AbstractC1035j lifecycle = lifecycleOwner.getLifecycle();
        a aVarRemove = this.f3701c.remove(interfaceC0761c0);
        if (aVarRemove != null) {
            aVarRemove.m3826a();
        }
        this.f3701c.put(interfaceC0761c0, new a(lifecycle, new InterfaceC1043n() { // from class: androidx.core.view.z
            @Override // androidx.lifecycle.InterfaceC1043n
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, AbstractC1035j.a aVar) {
                C0751a0.m3817b(this.f3856a, interfaceC0761c0, lifecycleOwner2, aVar);
            }
        }));
    }

    @SuppressLint({"LambdaLast"})
    /* JADX INFO: renamed from: e */
    public void m3820e(final InterfaceC0761c0 interfaceC0761c0, LifecycleOwner lifecycleOwner, final AbstractC1035j.b bVar) {
        AbstractC1035j lifecycle = lifecycleOwner.getLifecycle();
        a aVarRemove = this.f3701c.remove(interfaceC0761c0);
        if (aVarRemove != null) {
            aVarRemove.m3826a();
        }
        this.f3701c.put(interfaceC0761c0, new a(lifecycle, new InterfaceC1043n() { // from class: androidx.core.view.y
            @Override // androidx.lifecycle.InterfaceC1043n
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, AbstractC1035j.a aVar) {
                C0751a0.m3816a(this.f3852a, bVar, interfaceC0761c0, lifecycleOwner2, aVar);
            }
        }));
    }

    /* JADX INFO: renamed from: f */
    public void m3821f(Menu menu, MenuInflater menuInflater) {
        Iterator<InterfaceC0761c0> it = this.f3700b.iterator();
        while (it.hasNext()) {
            it.next().mo3951d(menu, menuInflater);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m3822g(Menu menu) {
        Iterator<InterfaceC0761c0> it = this.f3700b.iterator();
        while (it.hasNext()) {
            it.next().mo3948a(menu);
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m3823h(MenuItem menuItem) {
        Iterator<InterfaceC0761c0> it = this.f3700b.iterator();
        while (it.hasNext()) {
            if (it.next().mo3950c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public void m3824i(Menu menu) {
        Iterator<InterfaceC0761c0> it = this.f3700b.iterator();
        while (it.hasNext()) {
            it.next().mo3949b(menu);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m3825j(InterfaceC0761c0 interfaceC0761c0) {
        this.f3700b.remove(interfaceC0761c0);
        a aVarRemove = this.f3701c.remove(interfaceC0761c0);
        if (aVarRemove != null) {
            aVarRemove.m3826a();
        }
        this.f3699a.run();
    }
}
