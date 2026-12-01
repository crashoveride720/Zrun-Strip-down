package p324f6;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p276d6.InterfaceC13016a;
import p431k6.InterfaceC15243a;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: f6.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13579d<T> {

    /* JADX INFO: renamed from: f */
    public static final String f76057f = AbstractC20542j.m96938f("ConstraintTracker");

    /* JADX INFO: renamed from: a */
    public final InterfaceC15243a f76058a;

    /* JADX INFO: renamed from: b */
    public final Context f76059b;

    /* JADX INFO: renamed from: c */
    public final Object f76060c = new Object();

    /* JADX INFO: renamed from: d */
    public final Set<InterfaceC13016a<T>> f76061d = new LinkedHashSet();

    /* JADX INFO: renamed from: e */
    public T f76062e;

    /* JADX INFO: renamed from: f6.d$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f76063a;

        public a(List list) {
            this.f76063a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f76063a.iterator();
            while (it.hasNext()) {
                ((InterfaceC13016a) it.next()).mo70155a(AbstractC13579d.this.f76062e);
            }
        }
    }

    public AbstractC13579d(Context context, InterfaceC15243a interfaceC15243a) {
        this.f76059b = context.getApplicationContext();
        this.f76058a = interfaceC15243a;
    }

    /* JADX INFO: renamed from: a */
    public void m72680a(InterfaceC13016a<T> interfaceC13016a) {
        synchronized (this.f76060c) {
            try {
                if (this.f76061d.add(interfaceC13016a)) {
                    if (this.f76061d.size() == 1) {
                        this.f76062e = mo72672b();
                        AbstractC20542j.m96936c().mo96939a(f76057f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f76062e), new Throwable[0]);
                        mo72678e();
                    }
                    interfaceC13016a.mo70155a(this.f76062e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract T mo72672b();

    /* JADX INFO: renamed from: c */
    public void m72681c(InterfaceC13016a<T> interfaceC13016a) {
        synchronized (this.f76060c) {
            try {
                if (this.f76061d.remove(interfaceC13016a) && this.f76061d.isEmpty()) {
                    mo72679f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m72682d(T t10) {
        synchronized (this.f76060c) {
            try {
                T t11 = this.f76062e;
                if (t11 != t10 && (t11 == null || !t11.equals(t10))) {
                    this.f76062e = t10;
                    this.f76058a.mo78889a().execute(new a(new ArrayList(this.f76061d)));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo72678e();

    /* JADX INFO: renamed from: f */
    public abstract void mo72679f();
}
