package com.artillery.ctc;

import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.ctc.uitls.PathUtils;
import com.artillery.wechat.base.Urls;
import com.google.gson.Gson;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jo.C15108l;
import kotlin.jvm.internal.AbstractC15528u;
import kotlinx.coroutines.sync.Mutex;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import p301e8.C13294a;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p378hp.C14410g;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20796n;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.ctc.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2717r {

    /* JADX INFO: renamed from: c */
    public static InterfaceC20820b2 f12927c;

    /* JADX INFO: renamed from: g */
    public static boolean f12931g;

    /* JADX INFO: renamed from: a */
    public static final C2717r f12925a = new C2717r();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20877n0 f12926b = C20881o0.m98017a(C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)));

    /* JADX INFO: renamed from: d */
    public static final Mutex f12928d = C14410g.m75290b(false, 1, null);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC20227i f12929e = C20228j.m95603a(a.f12932f);

    /* JADX INFO: renamed from: f */
    public static final Map f12930f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.artillery.ctc.r$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public static final a f12932f = new a();

        public a() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            return new File(PathUtils.getExternalAppCachePath(), "report_cache.json");
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.r$b */
    public static final class b extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public Object f12933h;

        /* JADX INFO: renamed from: i */
        public Object f12934i;

        /* JADX INFO: renamed from: j */
        public Object f12935j;

        /* JADX INFO: renamed from: k */
        public Object f12936k;

        /* JADX INFO: renamed from: l */
        public Object f12937l;

        /* JADX INFO: renamed from: m */
        public Object f12938m;

        /* JADX INFO: renamed from: n */
        public int f12939n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ String f12940o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ Integer f12941p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ Integer f12942q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ Integer f12943r;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ Integer f12944s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Integer num, Integer num2, Integer num3, Integer num4, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12940o = str;
            this.f12941p = num;
            this.f12942q = num2;
            this.f12943r = num3;
            this.f12944s = num4;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new b(this.f12940o, this.f12941p, this.f12942q, this.f12943r, this.f12944s, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            String str;
            Integer num;
            Integer num2;
            Integer num3;
            Integer num4;
            String str2;
            Mutex mutex2;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12939n;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    mutex = C2717r.f12928d;
                    str = this.f12940o;
                    num = this.f12941p;
                    num2 = this.f12942q;
                    Integer num5 = this.f12943r;
                    num3 = this.f12944s;
                    this.f12933h = mutex;
                    this.f12934i = str;
                    this.f12935j = num;
                    this.f12936k = num2;
                    this.f12937l = num5;
                    this.f12938m = num3;
                    this.f12939n = 1;
                    if (mutex.mo73556c(null, this) != objM10689f) {
                        num4 = num5;
                    }
                    return objM10689f;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str2 = (String) this.f12934i;
                    mutex2 = (Mutex) this.f12933h;
                    try {
                        C20234p.m95621b(obj);
                        C2717r.f12930f.remove(str2);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                        mutex2.mo73557d(null);
                        return C20221e0.f100007a;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex = mutex2;
                        mutex.mo73557d(null);
                        throw th;
                    }
                }
                Integer num6 = (Integer) this.f12938m;
                num4 = (Integer) this.f12937l;
                num2 = (Integer) this.f12936k;
                num = (Integer) this.f12935j;
                String str3 = (String) this.f12934i;
                Mutex mutex3 = (Mutex) this.f12933h;
                C20234p.m95621b(obj);
                mutex = mutex3;
                num3 = num6;
                str = str3;
                C13294a c13294a = (C13294a) C2717r.f12930f.get(str);
                if (c13294a != null) {
                    c13294a.m71560a(System.currentTimeMillis());
                    if (num != null) {
                        c13294a.m71565f(num.intValue());
                    }
                    if (num2 != null) {
                        c13294a.m71564e(num2.intValue());
                    }
                    if (num4 != null) {
                        c13294a.m71561b(num4.intValue());
                    }
                    if (num3 != null) {
                        c13294a.m71562c(num3.intValue());
                    }
                    C2717r c2717r = C2717r.f12925a;
                    this.f12933h = mutex;
                    this.f12934i = str;
                    this.f12935j = null;
                    this.f12936k = null;
                    this.f12937l = null;
                    this.f12938m = null;
                    this.f12939n = 2;
                    if (c2717r.m11699e(c13294a, this) != objM10689f) {
                        str2 = str;
                        mutex2 = mutex;
                        C2717r.f12930f.remove(str2);
                    }
                    return objM10689f;
                }
                mutex2 = mutex;
                C20221e0 c20221e1 = C20221e0.f100007a;
                mutex2.mo73557d(null);
                return C20221e0.f100007a;
            } catch (Throwable th3) {
                th = th3;
                mutex.mo73557d(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.r$c */
    public static final class c extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public Object f12945h;

        /* JADX INFO: renamed from: i */
        public Object f12946i;

        /* JADX INFO: renamed from: j */
        public Object f12947j;

        /* JADX INFO: renamed from: k */
        public int f12948k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C13294a f12949l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f12950m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C13294a c13294a, String str, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12949l = c13294a;
            this.f12950m = str;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new c(this.f12949l, this.f12950m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C13294a c13294a;
            Mutex mutex;
            String str;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f12948k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                Mutex mutex2 = C2717r.f12928d;
                c13294a = this.f12949l;
                String str2 = this.f12950m;
                this.f12945h = mutex2;
                this.f12946i = c13294a;
                this.f12947j = str2;
                this.f12948k = 1;
                if (mutex2.mo73556c(null, this) == objM10689f) {
                    return objM10689f;
                }
                mutex = mutex2;
                str = str2;
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = (String) this.f12947j;
                c13294a = (C13294a) this.f12946i;
                mutex = (Mutex) this.f12945h;
                C20234p.m95621b(obj);
            }
            try {
                c13294a.m71563d(System.currentTimeMillis());
                C2717r.f12930f.put(str, c13294a);
                C20221e0 c20221e0 = C20221e0.f100007a;
                return C20221e0.f100007a;
            } finally {
                mutex.mo73557d(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.r$d */
    public static final class d extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: h */
        public int f12951h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f12952i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f12953j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j10, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f12953j = j10;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            d dVar = new d(this.f12953j, interfaceC2014e);
            dVar.f12952i = obj;
            return dVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002d A[PHI: r1
          0x002d: PHI (r1v4 yo.n0) = (r1v2 yo.n0), (r1v3 yo.n0), (r1v8 yo.n0) binds: [B:10:0x0025, B:17:0x004a, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:13:0x0033  */
        /* JADX WARN: Code duplicated, block: B:16:0x0040 A[PHI: r1
          0x0040: PHI (r1v3 yo.n0) = (r1v4 yo.n0), (r1v6 yo.n0) binds: [B:14:0x003d, B:9:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004a -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r6.f12951h
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L25
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L16
                java.lang.Object r1 = r6.f12952i
                yo.n0 r1 = (p766yo.InterfaceC20877n0) r1
                p739xn.C20234p.m95621b(r7)
                goto L2d
            L16:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r7)
                r7 = 0
                return r7
            L1d:
                java.lang.Object r1 = r6.f12952i
                yo.n0 r1 = (p766yo.InterfaceC20877n0) r1
                p739xn.C20234p.m95621b(r7)
                goto L40
            L25:
                p739xn.C20234p.m95621b(r7)
                java.lang.Object r7 = r6.f12952i
                r1 = r7
                yo.n0 r1 = (p766yo.InterfaceC20877n0) r1
            L2d:
                boolean r7 = p766yo.C20881o0.m98023g(r1)
                if (r7 == 0) goto L4d
                long r4 = r6.f12953j
                r6.f12952i = r1
                r6.f12951h = r3
                java.lang.Object r7 = p766yo.C20917x0.m98062a(r4, r6)
                if (r7 != r0) goto L40
                goto L4c
            L40:
                com.artillery.ctc.r r7 = com.artillery.ctc.C2717r.f12925a
                r6.f12952i = r1
                r6.f12951h = r2
                java.lang.Object r7 = com.artillery.ctc.C2717r.m11692b(r7, r6)
                if (r7 != r0) goto L2d
            L4c:
                return r0
            L4d:
                xn.e0 r7 = p739xn.C20221e0.f100007a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artillery.ctc.C2717r.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.r$e */
    public static final class e extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12954h;

        /* JADX INFO: renamed from: i */
        public Object f12955i;

        /* JADX INFO: renamed from: j */
        public boolean f12956j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f12957k;

        /* JADX INFO: renamed from: m */
        public int f12959m;

        public e(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12957k = obj;
            this.f12959m |= Integer.MIN_VALUE;
            return C2717r.this.m11698a(this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.r$f */
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f12960h;

        /* JADX INFO: renamed from: i */
        public Object f12961i;

        /* JADX INFO: renamed from: j */
        public int f12962j;

        /* JADX INFO: renamed from: k */
        public int f12963k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f12964l;

        /* JADX INFO: renamed from: n */
        public int f12966n;

        public f(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f12964l = obj;
            this.f12966n |= Integer.MIN_VALUE;
            return C2717r.this.m11700f(null, this);
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m11696i(C2717r c2717r, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 300000;
        }
        c2717r.m11701h(j10);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd A[PHI: r12
      0x00dd: PHI (r12v16 java.lang.Object) = (r12v11 java.lang.Object), (r12v1 java.lang.Object) binds: [B:52:0x00da, B:18:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m11698a(InterfaceC2014e interfaceC2014e) throws Throwable {
        e eVar;
        Mutex mutex;
        C2717r c2717r;
        Mutex mutex2;
        C2717r c2717r2;
        List listM11708q;
        Mutex mutex3;
        Mutex mutex4;
        boolean zBooleanValue;
        Mutex mutex5;
        boolean z10;
        Mutex mutex6;
        if (interfaceC2014e instanceof e) {
            eVar = (e) interfaceC2014e;
            int i10 = eVar.f12959m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f12959m = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC2014e);
            }
        } else {
            eVar = new e(interfaceC2014e);
        }
        Object objM11700f = eVar.f12957k;
        Object objM10689f = C2524c.m10689f();
        int i11 = eVar.f12959m;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objM11700f);
                mutex = f12928d;
                eVar.f12954h = this;
                eVar.f12955i = mutex;
                eVar.f12959m = 1;
                if (mutex.mo73556c(null, eVar) != objM10689f) {
                    c2717r = this;
                }
                return objM10689f;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        mutex4 = (Mutex) eVar.f12954h;
                        C20234p.m95621b(objM11700f);
                        try {
                            f12931g = false;
                            C20221e0 c20221e0 = C20221e0.f100007a;
                            return C20221e0.f100007a;
                        } finally {
                            mutex4.mo73557d(null);
                        }
                    }
                    if (i11 == 4) {
                        C20234p.m95621b(objM11700f);
                        zBooleanValue = ((Boolean) objM11700f).booleanValue();
                        mutex5 = f12928d;
                        eVar.f12954h = mutex5;
                        eVar.f12956j = zBooleanValue;
                        eVar.f12959m = 5;
                        if (mutex5.mo73556c(null, eVar) != objM10689f) {
                            z10 = zBooleanValue;
                            mutex6 = mutex5;
                        }
                        return objM10689f;
                    }
                    if (i11 != 5) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z10 = eVar.f12956j;
                    mutex6 = (Mutex) eVar.f12954h;
                    C20234p.m95621b(objM11700f);
                    if (z10) {
                        try {
                            f12925a.m11706o().delete();
                        } finally {
                            mutex6.mo73557d(null);
                        }
                    }
                    f12931g = false;
                    C20221e0 c20221e1 = C20221e0.f100007a;
                    return C20221e0.f100007a;
                }
                mutex2 = (Mutex) eVar.f12955i;
                c2717r2 = (C2717r) eVar.f12954h;
                C20234p.m95621b(objM11700f);
                try {
                    listM11708q = f12925a.m11708q();
                    mutex2.mo73557d(null);
                    if (listM11708q.isEmpty()) {
                        mutex3 = f12928d;
                        eVar.f12954h = mutex3;
                        eVar.f12955i = null;
                        eVar.f12959m = 3;
                        if (mutex3.mo73556c(null, eVar) != objM10689f) {
                            mutex4 = mutex3;
                            f12931g = false;
                            C20221e0 c20221e2 = C20221e0.f100007a;
                            return C20221e0.f100007a;
                        }
                    } else {
                        eVar.f12954h = null;
                        eVar.f12955i = null;
                        eVar.f12959m = 4;
                        objM11700f = c2717r2.m11700f(listM11708q, eVar);
                        if (objM11700f != objM10689f) {
                            zBooleanValue = ((Boolean) objM11700f).booleanValue();
                            mutex5 = f12928d;
                            eVar.f12954h = mutex5;
                            eVar.f12956j = zBooleanValue;
                            eVar.f12959m = 5;
                            if (mutex5.mo73556c(null, eVar) != objM10689f) {
                                z10 = zBooleanValue;
                                mutex6 = mutex5;
                                if (z10) {
                                    f12925a.m11706o().delete();
                                }
                                f12931g = false;
                                C20221e0 c20221e3 = C20221e0.f100007a;
                                return C20221e0.f100007a;
                            }
                        }
                    }
                    return objM10689f;
                } catch (Throwable th2) {
                    mutex2.mo73557d(null);
                    throw th2;
                }
            }
            mutex = (Mutex) eVar.f12955i;
            c2717r = (C2717r) eVar.f12954h;
            C20234p.m95621b(objM11700f);
            if (f12931g) {
                C20221e0 c20221e4 = C20221e0.f100007a;
                mutex.mo73557d(null);
                return c20221e4;
            }
            f12931g = true;
            C20221e0 c20221e5 = C20221e0.f100007a;
            mutex.mo73557d(null);
            mutex2 = f12928d;
            eVar.f12954h = c2717r;
            eVar.f12955i = mutex2;
            eVar.f12959m = 2;
            if (mutex2.mo73556c(null, eVar) != objM10689f) {
                c2717r2 = c2717r;
                listM11708q = f12925a.m11708q();
                mutex2.mo73557d(null);
                if (listM11708q.isEmpty()) {
                    mutex3 = f12928d;
                    eVar.f12954h = mutex3;
                    eVar.f12955i = null;
                    eVar.f12959m = 3;
                    if (mutex3.mo73556c(null, eVar) != objM10689f) {
                        mutex4 = mutex3;
                        f12931g = false;
                        C20221e0 c20221e6 = C20221e0.f100007a;
                        return C20221e0.f100007a;
                    }
                } else {
                    eVar.f12954h = null;
                    eVar.f12955i = null;
                    eVar.f12959m = 4;
                    objM11700f = c2717r2.m11700f(listM11708q, eVar);
                    if (objM11700f != objM10689f) {
                        zBooleanValue = ((Boolean) objM11700f).booleanValue();
                        mutex5 = f12928d;
                        eVar.f12954h = mutex5;
                        eVar.f12956j = zBooleanValue;
                        eVar.f12959m = 5;
                        if (mutex5.mo73556c(null, eVar) != objM10689f) {
                            z10 = zBooleanValue;
                            mutex6 = mutex5;
                            if (z10) {
                                f12925a.m11706o().delete();
                            }
                            f12931g = false;
                            C20221e0 c20221e7 = C20221e0.f100007a;
                            return C20221e0.f100007a;
                        }
                    }
                }
            }
            return objM10689f;
        } catch (Throwable th3) {
            mutex.mo73557d(null);
            throw th3;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m11699e(C13294a c13294a, InterfaceC2014e interfaceC2014e) throws IllegalAccessException, IOException, InvocationTargetException {
        List listM11708q = m11708q();
        listM11708q.add(c13294a);
        File fileM11706o = m11706o();
        String json = new Gson().toJson(listM11708q);
        json.getClass();
        C15108l.m78125q(fileM11706o, json, null, 2, null);
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006d -> B:23:0x0070). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: f */
    public final java.lang.Object m11700f(java.util.List r11, bo.InterfaceC2014e r12) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.artillery.ctc.C2717r.f
            if (r0 == 0) goto L13
            r0 = r12
            com.artillery.ctc.r$f r0 = (com.artillery.ctc.C2717r.f) r0
            int r1 = r0.f12966n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12966n = r1
            goto L18
        L13:
            com.artillery.ctc.r$f r0 = new com.artillery.ctc.r$f
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f12964l
            java.lang.Object r1 = co.C2524c.m10689f()
            int r2 = r0.f12966n
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L37
            int r11 = r0.f12963k
            int r2 = r0.f12962j
            java.lang.Object r5 = r0.f12961i
            kotlin.jvm.internal.i0 r5 = (kotlin.jvm.internal.C15508i0) r5
            java.lang.Object r6 = r0.f12960h
            java.util.List r6 = (java.util.List) r6
            p739xn.C20234p.m95621b(r12)
            r12 = r6
            goto L70
        L37:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p614rp.C18248r0.m88772a(r11)
            r11 = 0
            return r11
        L3e:
            p739xn.C20234p.m95621b(r12)
            kotlin.jvm.internal.i0 r12 = new kotlin.jvm.internal.i0
            r12.<init>()
            r5 = 1000(0x3e8, double:4.94E-321)
            r12.f83334a = r5
            r2 = 5
            r5 = r12
            r12 = r11
            r11 = r3
        L4e:
            if (r11 >= r2) goto L79
            com.artillery.ctc.r r6 = com.artillery.ctc.C2717r.f12925a
            boolean r6 = r6.m11704l(r12)
            if (r6 == 0) goto L5d
            java.lang.Boolean r11 = p314eo.C13431b.m71954a(r4)
            return r11
        L5d:
            long r6 = r5.f83334a
            r0.f12960h = r12
            r0.f12961i = r5
            r0.f12962j = r2
            r0.f12963k = r11
            r0.f12966n = r4
            java.lang.Object r6 = p766yo.C20917x0.m98062a(r6, r0)
            if (r6 != r1) goto L70
            return r1
        L70:
            long r6 = r5.f83334a
            r8 = 2
            long r8 = (long) r8
            long r6 = r6 * r8
            r5.f83334a = r6
            int r11 = r11 + r4
            goto L4e
        L79:
            java.lang.Boolean r11 = p314eo.C13431b.m71954a(r3)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artillery.ctc.C2717r.m11700f(java.util.List, bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: h */
    public final void m11701h(long j10) {
        m11705n(j10);
    }

    /* JADX INFO: renamed from: j */
    public final void m11702j(String str, C13294a c13294a) {
        str.getClass();
        c13294a.getClass();
        C20852i.m97865d(f12926b, null, null, new c(c13294a, str, null), 3, null);
    }

    /* JADX INFO: renamed from: k */
    public final void m11703k(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        str.getClass();
        C20852i.m97865d(f12926b, null, null, new b(str, num, num2, num3, num4, null), 3, null);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m11704l(List list) {
        try {
            String json = new Gson().toJson(list);
            Request.Builder builderUrl = new Request.Builder().url(m11707p() + "/data/upload/hm2");
            RequestBody.Companion companion = RequestBody.Companion;
            json.getClass();
            Response responseExecute = new OkHttpClient().newCall(builderUrl.post(companion.create(json, MediaType.Companion.get("application/json"))).build()).execute();
            AbstractC2712m.m11521g("数据上报：" + json, "StaticData");
            return responseExecute.isSuccessful();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m11705n(long j10) {
        InterfaceC20820b2 interfaceC20820b2 = f12927c;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        f12927c = C20852i.m97865d(f12926b, null, null, new d(j10, null), 3, null);
    }

    /* JADX INFO: renamed from: o */
    public final File m11706o() {
        return (File) f12929e.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final String m11707p() {
        if (C2708i.f12386d.m11281a().m11278h()) {
            AbstractC2712m.m11521g("debug url", "ChatApi");
            return "http://test-api.lizheng.design";
        }
        AbstractC2712m.m11521g("product url", "ChatApi");
        return Urls.MLC_RELEASE_HTTPS_URL;
    }

    /* JADX INFO: renamed from: q */
    public final List m11708q() {
        List listM97697m0;
        if (!m11706o().exists()) {
            return new ArrayList();
        }
        try {
            C13294a[] c13294aArr = (C13294a[]) new Gson().fromJson(C15108l.m78122n(m11706o(), null, 1, null), C13294a[].class);
            return (c13294aArr == null || (listM97697m0 = C20796n.m97697m0(c13294aArr)) == null) ? new ArrayList() : listM97697m0;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }
}
