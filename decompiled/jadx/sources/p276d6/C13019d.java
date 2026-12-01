package p276d6;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import p299e6.AbstractC13284c;
import p299e6.C13282a;
import p299e6.C13283b;
import p299e6.C13285d;
import p299e6.C13286e;
import p299e6.C13287f;
import p299e6.C13288g;
import p299e6.C13289h;
import p362h6.C14170p;
import p431k6.InterfaceC15243a;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: d6.d */
/* JADX INFO: loaded from: classes.dex */
public class C13019d implements AbstractC13284c.a {

    /* JADX INFO: renamed from: d */
    public static final String f73486d = AbstractC20542j.m96938f("WorkConstraintsTracker");

    /* JADX INFO: renamed from: a */
    public final InterfaceC13018c f73487a;

    /* JADX INFO: renamed from: b */
    public final AbstractC13284c<?>[] f73488b;

    /* JADX INFO: renamed from: c */
    public final Object f73489c;

    public C13019d(Context context, InterfaceC15243a interfaceC15243a, InterfaceC13018c interfaceC13018c) {
        Context applicationContext = context.getApplicationContext();
        this.f73487a = interfaceC13018c;
        this.f73488b = new AbstractC13284c[]{new C13282a(applicationContext, interfaceC15243a), new C13283b(applicationContext, interfaceC15243a), new C13289h(applicationContext, interfaceC15243a), new C13285d(applicationContext, interfaceC15243a), new C13288g(applicationContext, interfaceC15243a), new C13287f(applicationContext, interfaceC15243a), new C13286e(applicationContext, interfaceC15243a)};
        this.f73489c = new Object();
    }

    @Override // p299e6.AbstractC13284c.a
    /* JADX INFO: renamed from: a */
    public void mo70160a(List<String> list) {
        synchronized (this.f73489c) {
            try {
                ArrayList arrayList = new ArrayList();
                for (String str : list) {
                    if (m70162c(str)) {
                        AbstractC20542j.m96936c().mo96939a(f73486d, String.format("Constraints met for %s", str), new Throwable[0]);
                        arrayList.add(str);
                    }
                }
                InterfaceC13018c interfaceC13018c = this.f73487a;
                if (interfaceC13018c != null) {
                    interfaceC13018c.mo709e(arrayList);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p299e6.AbstractC13284c.a
    /* JADX INFO: renamed from: b */
    public void mo70161b(List<String> list) {
        synchronized (this.f73489c) {
            try {
                InterfaceC13018c interfaceC13018c = this.f73487a;
                if (interfaceC13018c != null) {
                    interfaceC13018c.mo706b(list);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m70162c(String str) {
        synchronized (this.f73489c) {
            try {
                for (AbstractC13284c<?> abstractC13284c : this.f73488b) {
                    if (abstractC13284c.m71546d(str)) {
                        AbstractC20542j.m96936c().mo96939a(f73486d, String.format("Work %s constrained by %s", str, abstractC13284c.getClass().getSimpleName()), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m70163d(Iterable<C14170p> iterable) {
        synchronized (this.f73489c) {
            try {
                for (AbstractC13284c<?> abstractC13284c : this.f73488b) {
                    abstractC13284c.m71549g(null);
                }
                for (AbstractC13284c<?> abstractC13284c2 : this.f73488b) {
                    abstractC13284c2.m71547e(iterable);
                }
                for (AbstractC13284c<?> abstractC13284c3 : this.f73488b) {
                    abstractC13284c3.m71549g(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m70164e() {
        synchronized (this.f73489c) {
            try {
                for (AbstractC13284c<?> abstractC13284c : this.f73488b) {
                    abstractC13284c.m71548f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
