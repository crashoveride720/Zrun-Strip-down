package p774z5;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.C1284a;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.C1298a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import p347g6.InterfaceC13869a;
import p387i6.C14505n;
import p402j1.C14715a;
import p431k6.InterfaceC15243a;
import p518og.InterfaceFutureC16850n;
import p748y5.AbstractC20542j;
import p748y5.C20537e;

/* JADX INFO: renamed from: z5.d */
/* JADX INFO: loaded from: classes.dex */
public class C21076d implements InterfaceC21074b, InterfaceC13869a {

    /* JADX INFO: renamed from: l */
    public static final String f102413l = AbstractC20542j.m96938f("Processor");

    /* JADX INFO: renamed from: b */
    public Context f102415b;

    /* JADX INFO: renamed from: c */
    public C1284a f102416c;

    /* JADX INFO: renamed from: d */
    public InterfaceC15243a f102417d;

    /* JADX INFO: renamed from: e */
    public WorkDatabase f102418e;

    /* JADX INFO: renamed from: h */
    public List<InterfaceC21077e> f102421h;

    /* JADX INFO: renamed from: g */
    public Map<String, RunnableC21082j> f102420g = new HashMap();

    /* JADX INFO: renamed from: f */
    public Map<String, RunnableC21082j> f102419f = new HashMap();

    /* JADX INFO: renamed from: i */
    public Set<String> f102422i = new HashSet();

    /* JADX INFO: renamed from: j */
    public final List<InterfaceC21074b> f102423j = new ArrayList();

    /* JADX INFO: renamed from: a */
    public PowerManager.WakeLock f102414a = null;

    /* JADX INFO: renamed from: k */
    public final Object f102424k = new Object();

    /* JADX INFO: renamed from: z5.d$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public InterfaceC21074b f102425a;

        /* JADX INFO: renamed from: b */
        public String f102426b;

        /* JADX INFO: renamed from: c */
        public InterfaceFutureC16850n<Boolean> f102427c;

        public a(InterfaceC21074b interfaceC21074b, String str, InterfaceFutureC16850n<Boolean> interfaceFutureC16850n) {
            this.f102425a = interfaceC21074b;
            this.f102426b = str;
            this.f102427c = interfaceFutureC16850n;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = this.f102427c.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f102425a.mo708d(this.f102426b, zBooleanValue);
        }
    }

    public C21076d(Context context, C1284a c1284a, InterfaceC15243a interfaceC15243a, WorkDatabase workDatabase, List<InterfaceC21077e> list) {
        this.f102415b = context;
        this.f102416c = c1284a;
        this.f102417d = interfaceC15243a;
        this.f102418e = workDatabase;
        this.f102421h = list;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m98428e(String str, RunnableC21082j runnableC21082j) {
        if (runnableC21082j == null) {
            AbstractC20542j.m96936c().mo96939a(f102413l, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        runnableC21082j.m98483d();
        AbstractC20542j.m96936c().mo96939a(f102413l, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    @Override // p347g6.InterfaceC13869a
    /* JADX INFO: renamed from: a */
    public void mo73604a(String str, C20537e c20537e) {
        synchronized (this.f102424k) {
            try {
                AbstractC20542j.m96936c().mo96941d(f102413l, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                RunnableC21082j runnableC21082jRemove = this.f102420g.remove(str);
                if (runnableC21082jRemove != null) {
                    if (this.f102414a == null) {
                        PowerManager.WakeLock wakeLockM75849b = C14505n.m75849b(this.f102415b, "ProcessorForegroundLck");
                        this.f102414a = wakeLockM75849b;
                        wakeLockM75849b.acquire();
                    }
                    this.f102419f.put(str, runnableC21082jRemove);
                    C14715a.m76430k(this.f102415b, C1298a.m6912c(this.f102415b, str, c20537e));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p347g6.InterfaceC13869a
    /* JADX INFO: renamed from: b */
    public void mo73605b(String str) {
        synchronized (this.f102424k) {
            this.f102419f.remove(str);
            m98437m();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m98429c(InterfaceC21074b interfaceC21074b) {
        synchronized (this.f102424k) {
            this.f102423j.add(interfaceC21074b);
        }
    }

    @Override // p774z5.InterfaceC21074b
    /* JADX INFO: renamed from: d */
    public void mo708d(String str, boolean z10) {
        synchronized (this.f102424k) {
            try {
                this.f102420g.remove(str);
                AbstractC20542j.m96936c().mo96939a(f102413l, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z10)), new Throwable[0]);
                Iterator<InterfaceC21074b> it = this.f102423j.iterator();
                while (it.hasNext()) {
                    it.next().mo708d(str, z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m98430f(String str) {
        boolean zContains;
        synchronized (this.f102424k) {
            zContains = this.f102422i.contains(str);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: g */
    public boolean m98431g(String str) {
        boolean z10;
        synchronized (this.f102424k) {
            try {
                z10 = this.f102420g.containsKey(str) || this.f102419f.containsKey(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: h */
    public boolean m98432h(String str) {
        boolean zContainsKey;
        synchronized (this.f102424k) {
            zContainsKey = this.f102419f.containsKey(str);
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: i */
    public void m98433i(InterfaceC21074b interfaceC21074b) {
        synchronized (this.f102424k) {
            this.f102423j.remove(interfaceC21074b);
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m98434j(String str) {
        return m98435k(str, null);
    }

    /* JADX INFO: renamed from: k */
    public boolean m98435k(String str, WorkerParameters.C1283a c1283a) throws Throwable {
        Throwable th2;
        synchronized (this.f102424k) {
            try {
                try {
                    if (!m98431g(str)) {
                        RunnableC21082j runnableC21082jM98495a = new RunnableC21082j.c(this.f102415b, this.f102416c, this.f102417d, this, this.f102418e, str).m98497c(this.f102421h).m98496b(c1283a).m98495a();
                        InterfaceFutureC16850n<Boolean> interfaceFutureC16850nM98481b = runnableC21082jM98495a.m98481b();
                        interfaceFutureC16850nM98481b.mo245e(new a(this, str, interfaceFutureC16850nM98481b), this.f102417d.mo78889a());
                        this.f102420g.put(str, runnableC21082jM98495a);
                        this.f102417d.mo78891c().execute(runnableC21082jM98495a);
                        AbstractC20542j.m96936c().mo96939a(f102413l, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
                        return true;
                    }
                    try {
                        AbstractC20542j.m96936c().mo96939a(f102413l, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                        return false;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m98436l(String str) {
        boolean zM98428e;
        synchronized (this.f102424k) {
            try {
                AbstractC20542j.m96936c().mo96939a(f102413l, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.f102422i.add(str);
                RunnableC21082j runnableC21082jRemove = this.f102419f.remove(str);
                boolean z10 = runnableC21082jRemove != null;
                if (runnableC21082jRemove == null) {
                    runnableC21082jRemove = this.f102420g.remove(str);
                }
                zM98428e = m98428e(str, runnableC21082jRemove);
                if (z10) {
                    m98437m();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zM98428e;
    }

    /* JADX INFO: renamed from: m */
    public final void m98437m() {
        synchronized (this.f102424k) {
            try {
                if (this.f102419f.isEmpty()) {
                    try {
                        this.f102415b.startService(C1298a.m6913f(this.f102415b));
                    } catch (Throwable th2) {
                        AbstractC20542j.m96936c().mo96940b(f102413l, "Unable to stop foreground service", th2);
                    }
                    PowerManager.WakeLock wakeLock = this.f102414a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f102414a = null;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public boolean m98438n(String str) {
        boolean zM98428e;
        synchronized (this.f102424k) {
            AbstractC20542j.m96936c().mo96939a(f102413l, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            zM98428e = m98428e(str, this.f102419f.remove(str));
        }
        return zM98428e;
    }

    /* JADX INFO: renamed from: o */
    public boolean m98439o(String str) {
        boolean zM98428e;
        synchronized (this.f102424k) {
            AbstractC20542j.m96936c().mo96939a(f102413l, String.format("Processor stopping background work %s", str), new Throwable[0]);
            zM98428e = m98428e(str, this.f102420g.remove(str));
        }
        return zM98428e;
    }
}
