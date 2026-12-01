package p022b0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p596r5.C17995a;
import p630t1.C18595i;
import p742y.C20303h1;
import p742y.InterfaceC20317l;
import p768z.InterfaceC20931a;

/* JADX INFO: renamed from: b0.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1396n0 implements InterfaceC20931a.a {

    /* JADX INFO: renamed from: a */
    public final StringBuilder f6413a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    public final Object f6414b;

    /* JADX INFO: renamed from: c */
    public int f6415c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20931a f6416d;

    /* JADX INFO: renamed from: e */
    public final Map<InterfaceC20317l, a> f6417e;

    /* JADX INFO: renamed from: f */
    public int f6418f;

    /* JADX INFO: renamed from: b0.n0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC1368g0.a f6419a;

        /* JADX INFO: renamed from: b */
        public final Executor f6420b;

        /* JADX INFO: renamed from: c */
        public final b f6421c;

        /* JADX INFO: renamed from: d */
        public final c f6422d;

        public a(InterfaceC1368g0.a aVar, Executor executor, b bVar, c cVar) {
            this.f6419a = aVar;
            this.f6420b = executor;
            this.f6421c = bVar;
            this.f6422d = cVar;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC1368g0.a m7423a() {
            return this.f6419a;
        }

        /* JADX INFO: renamed from: b */
        public void m7424b() {
            try {
                Executor executor = this.f6420b;
                final b bVar = this.f6421c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: b0.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.mo7427a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                C20303h1.m95787d("CameraStateRegistry", "Unable to notify camera to configure.", e10);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m7425c() {
            try {
                Executor executor = this.f6420b;
                final c cVar = this.f6422d;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: b0.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.mo7428a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                C20303h1.m95787d("CameraStateRegistry", "Unable to notify camera to open.", e10);
            }
        }

        /* JADX INFO: renamed from: d */
        public InterfaceC1368g0.a m7426d(InterfaceC1368g0.a aVar) {
            InterfaceC1368g0.a aVar2 = this.f6419a;
            this.f6419a = aVar;
            return aVar2;
        }
    }

    /* JADX INFO: renamed from: b0.n0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo7427a();
    }

    /* JADX INFO: renamed from: b0.n0$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo7428a();
    }

    public C1396n0(InterfaceC20931a interfaceC20931a, int i10) {
        Object obj = new Object();
        this.f6414b = obj;
        this.f6417e = new HashMap();
        this.f6415c = i10;
        synchronized (obj) {
            this.f6416d = interfaceC20931a;
            this.f6418f = this.f6415c;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m7411d(InterfaceC1368g0.a aVar) {
        return aVar != null && aVar.m7305b();
    }

    /* JADX INFO: renamed from: h */
    public static void m7412h(InterfaceC20317l interfaceC20317l, InterfaceC1368g0.a aVar) {
        if (C17995a.m87754d()) {
            C17995a.m87756f("CX:State[" + interfaceC20317l + "]", aVar.ordinal());
        }
    }

    @Override // p768z.InterfaceC20931a.a
    /* JADX INFO: renamed from: a */
    public void mo7413a(int i10, int i11) {
        synchronized (this.f6414b) {
            boolean z10 = true;
            this.f6415c = i11 == 2 ? 2 : 1;
            boolean z11 = i10 != 2 && i11 == 2;
            if (i10 != 2 || i11 == 2) {
                z10 = false;
            }
            if (z11 || z10) {
                m7417f();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final a m7414b(String str) {
        for (InterfaceC20317l interfaceC20317l : this.f6417e.keySet()) {
            if (str.equals(((InterfaceC1364f0) interfaceC20317l.mo7292b()).mo7276b())) {
                return this.f6417e.get(interfaceC20317l);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m7415c() {
        synchronized (this.f6414b) {
            try {
                Iterator<Map.Entry<InterfaceC20317l, a>> it = this.f6417e.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().m7423a() == InterfaceC1368g0.a.CLOSING) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX INFO: renamed from: e */
    public void m7416e(InterfaceC20317l interfaceC20317l, InterfaceC1368g0.a aVar, boolean z10) {
        a aVarM7414b;
        synchronized (this.f6414b) {
            try {
                int i10 = this.f6418f;
                if ((aVar == InterfaceC1368g0.a.RELEASED ? m7421k(interfaceC20317l) : m7422l(interfaceC20317l, aVar)) == aVar) {
                    return;
                }
                HashMap map = null;
                if (this.f6416d.mo94014b() == 2 && aVar == InterfaceC1368g0.a.CONFIGURED) {
                    String strMo94013a = this.f6416d.mo94013a(((InterfaceC1364f0) interfaceC20317l.mo7292b()).mo7276b());
                    if (strMo94013a != null) {
                        aVarM7414b = m7414b(strMo94013a);
                    } else {
                        aVarM7414b = null;
                    }
                } else {
                    aVarM7414b = null;
                }
                if (i10 < 1 && this.f6418f > 0) {
                    map = new HashMap();
                    for (Map.Entry<InterfaceC20317l, a> entry : this.f6417e.entrySet()) {
                        if (entry.getValue().m7423a() == InterfaceC1368g0.a.PENDING_OPEN) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else if (aVar == InterfaceC1368g0.a.PENDING_OPEN && this.f6418f > 0) {
                    map = new HashMap();
                    map.put(interfaceC20317l, this.f6417e.get(interfaceC20317l));
                }
                if (map != null && !z10) {
                    map.remove(interfaceC20317l);
                }
                if (map != null) {
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).m7425c();
                    }
                }
                if (aVarM7414b != null) {
                    aVarM7414b.m7424b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7417f() {
        if (C20303h1.m95789f("CameraStateRegistry")) {
            this.f6413a.setLength(0);
            this.f6413a.append("Recalculating open cameras:\n");
            this.f6413a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f6413a.append("-------------------------------------------------------------------\n");
        }
        int i10 = 0;
        for (Map.Entry<InterfaceC20317l, a> entry : this.f6417e.entrySet()) {
            if (C20303h1.m95789f("CameraStateRegistry")) {
                this.f6413a.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), entry.getValue().m7423a() != null ? entry.getValue().m7423a().toString() : "UNKNOWN"));
            }
            if (m7411d(entry.getValue().m7423a())) {
                i10++;
            }
        }
        if (C20303h1.m95789f("CameraStateRegistry")) {
            this.f6413a.append("-------------------------------------------------------------------\n");
            this.f6413a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i10), Integer.valueOf(this.f6415c)));
            C20303h1.m95784a("CameraStateRegistry", this.f6413a.toString());
        }
        this.f6418f = Math.max(this.f6415c - i10, 0);
    }

    /* JADX INFO: renamed from: g */
    public void m7418g(InterfaceC20317l interfaceC20317l, Executor executor, b bVar, c cVar) {
        synchronized (this.f6414b) {
            C18595i.m90010j(!this.f6417e.containsKey(interfaceC20317l), "Camera is already registered: " + interfaceC20317l);
            this.f6417e.put(interfaceC20317l, new a(null, executor, bVar, cVar));
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m7419i(InterfaceC20317l interfaceC20317l) {
        boolean z10;
        synchronized (this.f6414b) {
            try {
                a aVar = (a) C18595i.m90008h(this.f6417e.get(interfaceC20317l), "Camera must first be registered with registerCamera()");
                z10 = false;
                if (C20303h1.m95789f("CameraStateRegistry")) {
                    this.f6413a.setLength(0);
                    this.f6413a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", interfaceC20317l, Integer.valueOf(this.f6418f), Boolean.valueOf(m7411d(aVar.m7423a())), aVar.m7423a()));
                }
                if (this.f6418f > 0 || m7411d(aVar.m7423a())) {
                    InterfaceC1368g0.a aVar2 = InterfaceC1368g0.a.OPENING;
                    aVar.m7426d(aVar2);
                    m7412h(interfaceC20317l, aVar2);
                    z10 = true;
                }
                if (C20303h1.m95789f("CameraStateRegistry")) {
                    this.f6413a.append(String.format(Locale.US, " --> %s", z10 ? "SUCCESS" : "FAIL"));
                    C20303h1.m95784a("CameraStateRegistry", this.f6413a.toString());
                }
                if (z10) {
                    m7417f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: j */
    public boolean m7420j(String str, String str2) {
        synchronized (this.f6414b) {
            try {
                boolean z10 = true;
                if (this.f6416d.mo94014b() != 2) {
                    return true;
                }
                a aVarM7414b = m7414b(str);
                InterfaceC1368g0.a aVarM7423a = aVarM7414b != null ? aVarM7414b.m7423a() : null;
                a aVarM7414b2 = str2 != null ? m7414b(str2) : null;
                InterfaceC1368g0.a aVarM7423a2 = aVarM7414b2 != null ? aVarM7414b2.m7423a() : null;
                InterfaceC1368g0.a aVar = InterfaceC1368g0.a.OPEN;
                boolean z11 = aVar.equals(aVarM7423a) || InterfaceC1368g0.a.CONFIGURED.equals(aVarM7423a);
                boolean z12 = aVar.equals(aVarM7423a2) || InterfaceC1368g0.a.CONFIGURED.equals(aVarM7423a2);
                if (!z11 || !z12) {
                    z10 = false;
                }
                return z10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC1368g0.a m7421k(InterfaceC20317l interfaceC20317l) {
        a aVarRemove = this.f6417e.remove(interfaceC20317l);
        if (aVarRemove == null) {
            return null;
        }
        m7417f();
        return aVarRemove.m7423a();
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC1368g0.a m7422l(InterfaceC20317l interfaceC20317l, InterfaceC1368g0.a aVar) {
        InterfaceC1368g0.a aVarM7426d = ((a) C18595i.m90008h(this.f6417e.get(interfaceC20317l), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).m7426d(aVar);
        InterfaceC1368g0.a aVar2 = InterfaceC1368g0.a.OPENING;
        if (aVar == aVar2) {
            C18595i.m90010j(m7411d(aVar) || aVarM7426d == aVar2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (aVarM7426d != aVar) {
            m7412h(interfaceC20317l, aVar);
            m7417f();
        }
        return aVarM7426d;
    }
}
