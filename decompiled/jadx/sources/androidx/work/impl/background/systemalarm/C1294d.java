package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p387i6.C14505n;
import p387i6.C14509r;
import p387i6.ExecutorC14502k;
import p431k6.InterfaceC15243a;
import p614rp.C18248r0;
import p748y5.AbstractC20542j;
import p774z5.C21076d;
import p774z5.C21081i;
import p774z5.InterfaceC21074b;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.d */
/* JADX INFO: loaded from: classes.dex */
public class C1294d implements InterfaceC21074b {

    /* JADX INFO: renamed from: k */
    public static final String f6074k = AbstractC20542j.m96938f("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: a */
    public final Context f6075a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15243a f6076b;

    /* JADX INFO: renamed from: c */
    public final C14509r f6077c;

    /* JADX INFO: renamed from: d */
    public final C21076d f6078d;

    /* JADX INFO: renamed from: e */
    public final C21081i f6079e;

    /* JADX INFO: renamed from: f */
    public final C1291a f6080f;

    /* JADX INFO: renamed from: g */
    public final Handler f6081g;

    /* JADX INFO: renamed from: h */
    public final List<Intent> f6082h;

    /* JADX INFO: renamed from: i */
    public Intent f6083i;

    /* JADX INFO: renamed from: j */
    public c f6084j;

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.d$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1294d c1294d;
            d dVar;
            synchronized (C1294d.this.f6082h) {
                C1294d c1294d2 = C1294d.this;
                c1294d2.f6083i = c1294d2.f6082h.get(0);
            }
            Intent intent = C1294d.this.f6083i;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = C1294d.this.f6083i.getIntExtra("KEY_START_ID", 0);
                AbstractC20542j abstractC20542jM96936c = AbstractC20542j.m96936c();
                String str = C1294d.f6074k;
                abstractC20542jM96936c.mo96939a(str, String.format("Processing command %s, %s", C1294d.this.f6083i, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock wakeLockM75849b = C14505n.m75849b(C1294d.this.f6075a, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    AbstractC20542j.m96936c().mo96939a(str, String.format("Acquiring operation wake lock (%s) %s", action, wakeLockM75849b), new Throwable[0]);
                    wakeLockM75849b.acquire();
                    C1294d c1294d3 = C1294d.this;
                    c1294d3.f6080f.m6888o(c1294d3.f6083i, intExtra, c1294d3);
                    AbstractC20542j.m96936c().mo96939a(str, String.format("Releasing operation wake lock (%s) %s", action, wakeLockM75849b), new Throwable[0]);
                    wakeLockM75849b.release();
                    c1294d = C1294d.this;
                    dVar = new d(c1294d);
                } catch (Throwable th2) {
                    try {
                        AbstractC20542j abstractC20542jM96936c2 = AbstractC20542j.m96936c();
                        String str2 = C1294d.f6074k;
                        abstractC20542jM96936c2.mo96940b(str2, "Unexpected error in onHandleIntent", th2);
                        AbstractC20542j.m96936c().mo96939a(str2, String.format("Releasing operation wake lock (%s) %s", action, wakeLockM75849b), new Throwable[0]);
                        wakeLockM75849b.release();
                        c1294d = C1294d.this;
                        dVar = new d(c1294d);
                    } catch (Throwable th3) {
                        AbstractC20542j.m96936c().mo96939a(C1294d.f6074k, String.format("Releasing operation wake lock (%s) %s", action, wakeLockM75849b), new Throwable[0]);
                        wakeLockM75849b.release();
                        C1294d c1294d4 = C1294d.this;
                        c1294d4.m6903k(new d(c1294d4));
                        throw th3;
                    }
                }
                c1294d.m6903k(dVar);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.d$b */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C1294d f6086a;

        /* JADX INFO: renamed from: b */
        public final Intent f6087b;

        /* JADX INFO: renamed from: c */
        public final int f6088c;

        public b(C1294d c1294d, Intent intent, int i10) {
            this.f6086a = c1294d;
            this.f6087b = intent;
            this.f6088c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6086a.m6894a(this.f6087b, this.f6088c);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.d$c */
    public interface c {
        /* JADX INFO: renamed from: b */
        void mo6873b();
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.d$d */
    public static class d implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C1294d f6089a;

        public d(C1294d c1294d) {
            this.f6089a = c1294d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6089a.m6896c();
        }
    }

    public C1294d(Context context, C21076d c21076d, C21081i c21081i) {
        Context applicationContext = context.getApplicationContext();
        this.f6075a = applicationContext;
        this.f6080f = new C1291a(applicationContext);
        this.f6077c = new C14509r();
        c21081i = c21081i == null ? C21081i.m98462k(context) : c21081i;
        this.f6079e = c21081i;
        c21076d = c21076d == null ? c21081i.m98468m() : c21076d;
        this.f6078d = c21076d;
        this.f6076b = c21081i.m98471p();
        c21076d.m98429c(this);
        this.f6082h = new ArrayList();
        this.f6083i = null;
        this.f6081g = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public boolean m6894a(Intent intent, int i10) {
        AbstractC20542j abstractC20542jM96936c = AbstractC20542j.m96936c();
        String str = f6074k;
        abstractC20542jM96936c.mo96939a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i10)), new Throwable[0]);
        m6895b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            AbstractC20542j.m96936c().mo96943h(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && m6901i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.f6082h) {
            try {
                boolean zIsEmpty = this.f6082h.isEmpty();
                this.f6082h.add(intent);
                if (zIsEmpty) {
                    m6904l();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m6895b() {
        if (this.f6081g.getLooper().getThread() == Thread.currentThread()) {
            return;
        }
        C18248r0.m88772a("Needs to be invoked on the main thread.");
    }

    /* JADX INFO: renamed from: c */
    public void m6896c() {
        AbstractC20542j abstractC20542jM96936c = AbstractC20542j.m96936c();
        String str = f6074k;
        abstractC20542jM96936c.mo96939a(str, "Checking if commands are complete.", new Throwable[0]);
        m6895b();
        synchronized (this.f6082h) {
            try {
                if (this.f6083i != null) {
                    AbstractC20542j.m96936c().mo96939a(str, String.format("Removing command %s", this.f6083i), new Throwable[0]);
                    if (!this.f6082h.remove(0).equals(this.f6083i)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f6083i = null;
                }
                ExecutorC14502k executorC14502kMo78891c = this.f6076b.mo78891c();
                if (!this.f6080f.m6887n() && this.f6082h.isEmpty() && !executorC14502kMo78891c.m75846a()) {
                    AbstractC20542j.m96936c().mo96939a(str, "No more commands & intents.", new Throwable[0]);
                    c cVar = this.f6084j;
                    if (cVar != null) {
                        cVar.mo6873b();
                    }
                } else if (!this.f6082h.isEmpty()) {
                    m6904l();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p774z5.InterfaceC21074b
    /* JADX INFO: renamed from: d */
    public void mo708d(String str, boolean z10) {
        m6903k(new b(this, C1291a.m6877c(this.f6075a, str, z10), 0));
    }

    /* JADX INFO: renamed from: e */
    public C21076d m6897e() {
        return this.f6078d;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC15243a m6898f() {
        return this.f6076b;
    }

    /* JADX INFO: renamed from: g */
    public C21081i m6899g() {
        return this.f6079e;
    }

    /* JADX INFO: renamed from: h */
    public C14509r m6900h() {
        return this.f6077c;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m6901i(String str) {
        m6895b();
        synchronized (this.f6082h) {
            try {
                Iterator<Intent> it = this.f6082h.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m6902j() {
        AbstractC20542j.m96936c().mo96939a(f6074k, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f6078d.m98433i(this);
        this.f6077c.m75853a();
        this.f6084j = null;
    }

    /* JADX INFO: renamed from: k */
    public void m6903k(Runnable runnable) {
        this.f6081g.post(runnable);
    }

    /* JADX INFO: renamed from: l */
    public final void m6904l() {
        m6895b();
        PowerManager.WakeLock wakeLockM75849b = C14505n.m75849b(this.f6075a, "ProcessCommand");
        try {
            wakeLockM75849b.acquire();
            this.f6079e.m98471p().mo78890b(new a());
        } finally {
            wakeLockM75849b.release();
        }
    }

    /* JADX INFO: renamed from: m */
    public void m6905m(c cVar) {
        if (this.f6084j != null) {
            AbstractC20542j.m96936c().mo96940b(f6074k, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f6084j = cVar;
        }
    }

    public C1294d(Context context) {
        this(context, null, null);
    }
}
