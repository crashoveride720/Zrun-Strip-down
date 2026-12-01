package p352gj;

import android.content.Context;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: gj.w */
/* JADX INFO: loaded from: classes2.dex */
public class C14028w {

    /* JADX INFO: renamed from: o */
    public static volatile C14028w f77575o;

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC14026u f77576a;

    /* JADX INFO: renamed from: b */
    public volatile InterfaceC14021p f77577b;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC14024s f77578c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f77579d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f77580e;

    /* JADX INFO: renamed from: f */
    public final CopyOnWriteArrayList<InterfaceC14005a0> f77581f = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: g */
    public final CopyOnWriteArrayList<InterfaceC14011f> f77582g = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: h */
    public final CopyOnWriteArrayList<InterfaceC14019n> f77583h = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: i */
    public final ConcurrentHashMap<String, EnumC14012g> f77584i = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: j */
    public final ConcurrentHashMap<String, EnumC14027v> f77585j = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: k */
    public final ConcurrentHashMap<String, Boolean> f77586k = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: l */
    public final ConcurrentHashMap<String, EnumC14027v> f77587l = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: m */
    public final Object f77588m = new Object();

    /* JADX INFO: renamed from: n */
    public final b f77589n = new b();

    /* JADX INFO: renamed from: gj.w$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f77590a;

        static {
            int[] iArr = new int[EnumC14031z.values().length];
            f77590a = iArr;
            try {
                iArr[EnumC14031z.FORCE_LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f77590a[EnumC14031z.FORCE_SF01.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f77590a[EnumC14031z.AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: gj.w$b */
    public final class b implements InterfaceC14017l, InterfaceC14020o {
        public b() {
        }

        @Override // p352gj.InterfaceC14017l
        /* JADX INFO: renamed from: a */
        public void mo73955a(C14016k c14016k) {
            C14028w.this.m73997h(c14016k);
        }

        @Override // p352gj.InterfaceC14017l
        /* JADX INFO: renamed from: b */
        public void mo73956b(String str, EnumC14012g enumC14012g) {
            C14028w.this.m73998i(str, enumC14012g);
        }

        @Override // p352gj.InterfaceC14020o
        /* JADX INFO: renamed from: c */
        public void mo73957c(byte b10, Object obj) {
            Iterator it = C14028w.this.f77583h.iterator();
            while (it.hasNext()) {
                ((InterfaceC14019n) it.next()).onReceiveData(b10, obj);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static C14028w m73992g() {
        if (f77575o == null) {
            synchronized (C14028w.class) {
                try {
                    if (f77575o == null) {
                        f77575o = new C14028w();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f77575o;
    }

    /* JADX INFO: renamed from: k */
    public static String m73993k(String str) {
        return str.trim().toLowerCase(Locale.US);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC14024s m73994d() {
        return this.f77578c;
    }

    /* JADX INFO: renamed from: e */
    public void m73995e(String str, EnumC14031z enumC14031z) {
        if (str == null || str.trim().isEmpty() || enumC14031z == null) {
            C14010e.m73947d("[QmDeviceManager]", "connect: empty mac or null hint, ignored");
            return;
        }
        String strM73993k = m73993k(str);
        InterfaceC14026u interfaceC14026uM74003o = m74003o(strM73993k, enumC14031z);
        if (interfaceC14026uM74003o == null) {
            C14010e.m73947d("[QmDeviceManager]", "connect: not initialized, ignored");
            return;
        }
        this.f77587l.put(strM73993k, interfaceC14026uM74003o.protocolType());
        C14010e.m73946c("[QmDeviceManager]", "connect: mac=" + strM73993k + ", hint=" + enumC14031z + " -> route=" + interfaceC14026uM74003o.protocolType());
        interfaceC14026uM74003o.connect(str.trim().toUpperCase(Locale.US));
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC14026u m73996f(EnumC14027v enumC14027v) {
        return enumC14027v == EnumC14027v.SF01 ? this.f77576a : this.f77577b;
    }

    /* JADX INFO: renamed from: h */
    public final void m73997h(C14016k c14016k) {
        String str;
        if (c14016k == null || (str = c14016k.f77535a) == null || str.isEmpty()) {
            C14010e.m73947d("[QmDeviceManager]", "scan result with empty mac, dropped");
            return;
        }
        String strM73993k = m73993k(c14016k.f77535a);
        EnumC14027v enumC14027v = c14016k.f77538d;
        EnumC14027v enumC14027vMo73985a = null;
        if (enumC14027v != null) {
            synchronized (this.f77588m) {
                try {
                    if (this.f77578c != null) {
                        enumC14027vMo73985a = this.f77578c.mo73985a(strM73993k);
                    }
                    if (this.f77578c != null && enumC14027vMo73985a == null) {
                        this.f77578c.mo73986b(strM73993k, enumC14027v);
                        enumC14027vMo73985a = enumC14027v;
                    }
                    this.f77585j.putIfAbsent(strM73993k, enumC14027v);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else if (this.f77578c != null) {
            enumC14027vMo73985a = this.f77578c.mo73985a(strM73993k);
        }
        if (this.f77586k.putIfAbsent(strM73993k, Boolean.TRUE) != null) {
            C14010e.m73944a("[QmDeviceManager]", "scan dedup drop: " + strM73993k);
            return;
        }
        String str2 = c14016k.f77536b;
        EnumC14027v enumC14027v2 = enumC14027vMo73985a;
        int i10 = c14016k.f77537c;
        if (enumC14027v2 == null) {
            enumC14027v2 = enumC14027v;
        }
        C14016k c14016k2 = new C14016k(strM73993k, str2, i10, enumC14027v2, c14016k.f77539e);
        Iterator<InterfaceC14005a0> it = this.f77581f.iterator();
        while (it.hasNext()) {
            it.next().m73922a(c14016k2);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m73998i(String str, EnumC14012g enumC14012g) {
        if (str == null || str.trim().isEmpty() || enumC14012g == null) {
            return;
        }
        String strM73993k = m73993k(str);
        this.f77584i.put(strM73993k, enumC14012g);
        Iterator<InterfaceC14011f> it = this.f77582g.iterator();
        while (it.hasNext()) {
            it.next().onConnectionStateChanged(strM73993k, enumC14012g);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m73999j(Context context, boolean z10) {
        if (context == null) {
            C14010e.m73947d("[QmDeviceManager]", "init: null context, ignored");
            return;
        }
        if (!m74004p()) {
            C14010e.m73946c("[QmDeviceManager]", "init: already initialized, ignored");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        this.f77579d = z10;
        this.f77578c = new C14025t(applicationContext);
        C14010e.m73946c("[QmDeviceManager]", "init: facade ready, sf01RouteEnabled=" + z10);
    }

    /* JADX INFO: renamed from: l */
    public void m74000l(InterfaceC14011f interfaceC14011f) {
        if (interfaceC14011f == null || this.f77582g.contains(interfaceC14011f)) {
            return;
        }
        this.f77582g.add(interfaceC14011f);
    }

    /* JADX INFO: renamed from: m */
    public void m74001m(InterfaceC14026u interfaceC14026u, InterfaceC14021p interfaceC14021p) {
        if (interfaceC14021p == null) {
            C14010e.m73947d("[QmDeviceManager]", "registerEngines: null legacy engine, ignored");
            return;
        }
        this.f77576a = interfaceC14026u;
        this.f77577b = interfaceC14021p;
        if (interfaceC14026u != null) {
            interfaceC14026u.attach(this.f77589n);
        }
        interfaceC14021p.attach(this.f77589n);
        interfaceC14021p.attachLegacyData(this.f77589n);
        StringBuilder sb2 = new StringBuilder("registerEngines: engines wired, sf01=");
        sb2.append(interfaceC14026u != null);
        C14010e.m73946c("[QmDeviceManager]", sb2.toString());
    }

    /* JADX INFO: renamed from: n */
    public void m74002n(InterfaceC14019n interfaceC14019n) {
        if (interfaceC14019n == null || this.f77583h.contains(interfaceC14019n)) {
            return;
        }
        this.f77583h.add(interfaceC14019n);
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC14026u m74003o(String str, EnumC14031z enumC14031z) {
        int i10 = a.f77590a[enumC14031z.ordinal()];
        if (i10 == 1) {
            return this.f77577b;
        }
        if (i10 == 2) {
            if (this.f77579d) {
                return this.f77576a;
            }
            C14010e.m73947d("[QmDeviceManager]", "route: FORCE_SF01 but SF01 disabled, fallback LEGACY");
            return this.f77577b;
        }
        EnumC14027v enumC14027vMo73985a = this.f77578c == null ? null : this.f77578c.mo73985a(str);
        if (enumC14027vMo73985a == null) {
            enumC14027vMo73985a = this.f77585j.get(str);
        }
        if (enumC14027vMo73985a != EnumC14027v.LEGACY && this.f77579d) {
            return this.f77576a;
        }
        return this.f77577b;
    }

    /* JADX INFO: renamed from: p */
    public final synchronized boolean m74004p() {
        if (this.f77580e) {
            return false;
        }
        this.f77580e = true;
        return true;
    }

    /* JADX INFO: renamed from: q */
    public void m74005q(InterfaceC14011f interfaceC14011f) {
        this.f77582g.remove(interfaceC14011f);
    }

    /* JADX INFO: renamed from: r */
    public void m74006r(InterfaceC14019n interfaceC14019n) {
        this.f77583h.remove(interfaceC14019n);
    }
}
