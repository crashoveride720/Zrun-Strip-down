package p696w6;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1536q;
import p029b7.C1540u;
import p029b7.InterfaceC1538s;
import p045c7.C2144i;
import p045c7.C2145j;
import p045c7.EnumC2138c;
import p045c7.EnumC2141f;
import p045c7.InterfaceC2136a;
import p348g7.C13882f0;
import p348g7.InterfaceC13897t;
import p490n6.AbstractC16415j;
import p490n6.C16397a;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
import p508o6.EnumC16662f;
import p635t6.C18694a;
import p635t6.InterfaceC18697d;
import p765yn.C20795m0;

/* JADX INFO: renamed from: w6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C19671e {

    /* JADX INFO: renamed from: c */
    public static final a f98292c = new a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC16424r f98293a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1538s f98294b;

    /* JADX INFO: renamed from: w6.e$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f98295a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f98296b;

        static {
            int[] iArr = new int[EnumC2141f.values().length];
            try {
                iArr[EnumC2141f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2141f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f98295a = iArr;
            int[] iArr2 = new int[EnumC2138c.values().length];
            try {
                iArr2[EnumC2138c.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC2138c.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f98296b = iArr2;
        }
    }

    public C19671e(InterfaceC16424r interfaceC16424r, InterfaceC1538s interfaceC1538s, InterfaceC13897t interfaceC13897t) {
        this.f98293a = interfaceC16424r;
        this.f98294b = interfaceC1538s;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC19670d.c m94114a(C1525f c1525f, InterfaceC19670d.b bVar, C2144i c2144i, EnumC2141f enumC2141f) {
        if (!c1525f.m8031s().m8009b()) {
            return null;
        }
        InterfaceC19670d interfaceC19670dMo82644e = this.f98293a.mo82644e();
        InterfaceC19670d.c cVarMo94104a = interfaceC19670dMo82644e != null ? interfaceC19670dMo82644e.mo94104a(bVar) : null;
        if (cVarMo94104a == null || !m94116c(c1525f, bVar, cVarMo94104a, c2144i, enumC2141f)) {
            return null;
        }
        return cVarMo94104a;
    }

    /* JADX INFO: renamed from: b */
    public final String m94115b(InterfaceC19670d.c cVar) {
        Object obj = cVar.m94112a().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m94116c(C1525f c1525f, InterfaceC19670d.b bVar, InterfaceC19670d.c cVar, C2144i c2144i, EnumC2141f enumC2141f) {
        if (this.f98294b.mo7989a(c1525f, cVar)) {
            return m94117d(c1525f, bVar, cVar, c2144i, enumC2141f);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m94117d(C1525f c1525f, InterfaceC19670d.b bVar, InterfaceC19670d.c cVar, C2144i c2144i, EnumC2141f enumC2141f) {
        int iAbs;
        String str = bVar.m94111a().get("coil#size");
        if (str != null) {
            return C15526s.m79938b(str, c2144i.toString());
        }
        if (!m94118e(cVar) && (C2145j.m9135b(c2144i) || c1525f.m8034v() == EnumC2138c.INEXACT)) {
            return true;
        }
        int width = cVar.m94113b().getWidth();
        int height = cVar.m94113b().getHeight();
        C2144i c2144iM8092e = cVar.m94113b() instanceof C16397a ? C1527h.m8092e(c1525f) : C2144i.f9784d;
        InterfaceC2136a interfaceC2136aM9133d = c2144i.m9133d();
        int iM9123f = interfaceC2136aM9133d instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9133d).m9123f() : Integer.MAX_VALUE;
        InterfaceC2136a interfaceC2136aM9133d2 = c2144iM8092e.m9133d();
        int iMin = Math.min(iM9123f, interfaceC2136aM9133d2 instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9133d2).m9123f() : Integer.MAX_VALUE);
        InterfaceC2136a interfaceC2136aM9132c = c2144i.m9132c();
        int iM9123f2 = interfaceC2136aM9132c instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9132c).m9123f() : Integer.MAX_VALUE;
        InterfaceC2136a interfaceC2136aM9132c2 = c2144iM8092e.m9132c();
        int iMin2 = Math.min(iM9123f2, interfaceC2136aM9132c2 instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9132c2).m9123f() : Integer.MAX_VALUE);
        double d10 = ((double) iMin) / ((double) width);
        double d11 = ((double) iMin2) / ((double) height);
        int i10 = b.f98295a[((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? EnumC2141f.FIT : enumC2141f).ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                C16666h.m83504a();
                return false;
            }
            if (d10 < d11) {
                iAbs = Math.abs(iMin - width);
            } else {
                iAbs = Math.abs(iMin2 - height);
                d10 = d11;
            }
        } else if (d10 > d11) {
            iAbs = Math.abs(iMin - width);
        } else {
            iAbs = Math.abs(iMin2 - height);
            d10 = d11;
        }
        if (iAbs <= 1) {
            return true;
        }
        int i11 = b.f98296b[c1525f.m8034v().ordinal()];
        if (i11 == 1) {
            return d10 == 1.0d;
        }
        if (i11 == 2) {
            return d10 <= 1.0d;
        }
        C16666h.m83504a();
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m94118e(InterfaceC19670d.c cVar) {
        Object obj = cVar.m94112a().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC19670d.b m94119f(C1525f c1525f, Object obj, C1536q c1536q, AbstractC16415j abstractC16415j) {
        if (c1525f.m8029q() != null) {
            return new InterfaceC19670d.b(c1525f.m8029q(), c1525f.m8030r());
        }
        abstractC16415j.m82617j(c1525f, obj);
        String strM73645n = C13882f0.m73645n(this.f98293a.mo82642c(), obj, c1536q, null, "MemoryCacheService");
        abstractC16415j.m82616i(c1525f, strM73645n);
        if (strM73645n == null) {
            return null;
        }
        if (C1527h.m8094g(c1525f).isEmpty()) {
            return new InterfaceC19670d.b(strM73645n, c1525f.m8030r());
        }
        Map mapM97658x = C20795m0.m97658x(c1525f.m8030r());
        mapM97658x.put("coil#size", c1536q.m8129k().toString());
        return new InterfaceC19670d.b(strM73645n, mapM97658x);
    }

    /* JADX INFO: renamed from: g */
    public final C1540u m94120g(InterfaceC18697d.a aVar, C1525f c1525f, InterfaceC19670d.b bVar, InterfaceC19670d.c cVar) {
        return new C1540u(cVar.m94113b(), c1525f, EnumC16662f.MEMORY_CACHE, bVar, m94115b(cVar), m94118e(cVar), C13882f0.m73644m(aVar));
    }

    /* JADX INFO: renamed from: h */
    public final boolean m94121h(InterfaceC19670d.b bVar, C1525f c1525f, C18694a.b bVar2) {
        InterfaceC19670d interfaceC19670dMo82644e;
        if (bVar == null || !c1525f.m8031s().m8010c() || !bVar2.m90772e().mo82557a() || (interfaceC19670dMo82644e = this.f98293a.mo82644e()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("coil#is_sampled", Boolean.valueOf(bVar2.m90773f()));
        String strM90771d = bVar2.m90771d();
        if (strM90771d != null) {
            linkedHashMap.put("coil#disk_cache_key", strM90771d);
        }
        interfaceC19670dMo82644e.mo94106d(bVar, new InterfaceC19670d.c(bVar2.m90772e(), linkedHashMap));
        return true;
    }

    /* JADX INFO: renamed from: w6.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
