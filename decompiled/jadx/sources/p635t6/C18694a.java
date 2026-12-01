package p635t6;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGState;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p029b7.C1525f;
import p029b7.C1536q;
import p029b7.C1540u;
import p029b7.InterfaceC1531l;
import p029b7.InterfaceC1538s;
import p045c7.C2144i;
import p045c7.EnumC2141f;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p348g7.C13882f0;
import p348g7.C13884g0;
import p348g7.InterfaceC13874b0;
import p348g7.InterfaceC13897t;
import p490n6.AbstractC16415j;
import p490n6.C16411h;
import p490n6.InterfaceC16420n;
import p490n6.InterfaceC16424r;
import p508o6.EnumC16662f;
import p508o6.InterfaceC16686t;
import p571q6.C17612n;
import p571q6.C17615q;
import p571q6.InterfaceC17609k;
import p614rp.C18248r0;
import p696w6.C19671e;
import p696w6.InterfaceC19670d;
import p739xn.C20221e0;
import p739xn.C20230l;
import p739xn.C20234p;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: t6.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18694a implements InterfaceC18697d {

    /* JADX INFO: renamed from: e */
    public static final a f95007e = new a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC16424r f95008a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13874b0 f95009b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1538s f95010c;

    /* JADX INFO: renamed from: d */
    public final C19671e f95011d;

    /* JADX INFO: renamed from: t6.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC16420n f95012a;

        /* JADX INFO: renamed from: b */
        public final boolean f95013b;

        /* JADX INFO: renamed from: c */
        public final EnumC16662f f95014c;

        /* JADX INFO: renamed from: d */
        public final String f95015d;

        public b(InterfaceC16420n interfaceC16420n, boolean z10, EnumC16662f enumC16662f, String str) {
            this.f95012a = interfaceC16420n;
            this.f95013b = z10;
            this.f95014c = enumC16662f;
            this.f95015d = str;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ b m90768b(b bVar, InterfaceC16420n interfaceC16420n, boolean z10, EnumC16662f enumC16662f, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                interfaceC16420n = bVar.f95012a;
            }
            if ((i10 & 2) != 0) {
                z10 = bVar.f95013b;
            }
            if ((i10 & 4) != 0) {
                enumC16662f = bVar.f95014c;
            }
            if ((i10 & 8) != 0) {
                str = bVar.f95015d;
            }
            return bVar.m90769a(interfaceC16420n, z10, enumC16662f, str);
        }

        /* JADX INFO: renamed from: a */
        public final b m90769a(InterfaceC16420n interfaceC16420n, boolean z10, EnumC16662f enumC16662f, String str) {
            return new b(interfaceC16420n, z10, enumC16662f, str);
        }

        /* JADX INFO: renamed from: c */
        public final EnumC16662f m90770c() {
            return this.f95014c;
        }

        /* JADX INFO: renamed from: d */
        public final String m90771d() {
            return this.f95015d;
        }

        /* JADX INFO: renamed from: e */
        public final InterfaceC16420n m90772e() {
            return this.f95012a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f95012a, bVar.f95012a) && this.f95013b == bVar.f95013b && this.f95014c == bVar.f95014c && C15526s.m79938b(this.f95015d, bVar.f95015d);
        }

        /* JADX INFO: renamed from: f */
        public final boolean m90773f() {
            return this.f95013b;
        }

        public int hashCode() {
            int iHashCode = ((((this.f95012a.hashCode() * 31) + Boolean.hashCode(this.f95013b)) * 31) + this.f95014c.hashCode()) * 31;
            String str = this.f95015d;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ExecuteResult(image=" + this.f95012a + ", isSampled=" + this.f95013b + ", dataSource=" + this.f95014c + ", diskCacheKey=" + this.f95015d + ')';
        }
    }

    /* JADX INFO: renamed from: t6.a$c */
    @InterfaceC13435f(m71960c = "coil3.intercept.EngineInterceptor", m71961f = "EngineInterceptor.kt", m71962l = {203}, m71963m = "decode")
    public static final class c extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f95016h;

        /* JADX INFO: renamed from: i */
        public Object f95017i;

        /* JADX INFO: renamed from: j */
        public Object f95018j;

        /* JADX INFO: renamed from: k */
        public Object f95019k;

        /* JADX INFO: renamed from: l */
        public Object f95020l;

        /* JADX INFO: renamed from: m */
        public Object f95021m;

        /* JADX INFO: renamed from: n */
        public Object f95022n;

        /* JADX INFO: renamed from: o */
        public int f95023o;

        /* JADX INFO: renamed from: p */
        public /* synthetic */ Object f95024p;

        /* JADX INFO: renamed from: r */
        public int f95026r;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f95024p = obj;
            this.f95026r |= Integer.MIN_VALUE;
            return C18694a.this.m90765g(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: t6.a$d */
    @InterfaceC13435f(m71960c = "coil3.intercept.EngineInterceptor", m71961f = "EngineInterceptor.kt", m71962l = {WebSocketProtocol.PAYLOAD_SHORT, 130, 148}, m71963m = "execute")
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f95027h;

        /* JADX INFO: renamed from: i */
        public Object f95028i;

        /* JADX INFO: renamed from: j */
        public Object f95029j;

        /* JADX INFO: renamed from: k */
        public Object f95030k;

        /* JADX INFO: renamed from: l */
        public Object f95031l;

        /* JADX INFO: renamed from: m */
        public Object f95032m;

        /* JADX INFO: renamed from: n */
        public Object f95033n;

        /* JADX INFO: renamed from: o */
        public /* synthetic */ Object f95034o;

        /* JADX INFO: renamed from: q */
        public int f95036q;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f95034o = obj;
            this.f95036q |= Integer.MIN_VALUE;
            return C18694a.this.m90766h(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: t6.a$e */
    @InterfaceC13435f(m71960c = "coil3.intercept.EngineInterceptor$execute$executeResult$1", m71961f = "EngineInterceptor.kt", m71962l = {131}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super b>, Object> {

        /* JADX INFO: renamed from: h */
        public int f95037h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C15510j0<InterfaceC17609k> f95039j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C15510j0<C16411h> f95040k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C1525f f95041l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Object f95042m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C15510j0<C1536q> f95043n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ AbstractC16415j f95044o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C15510j0<InterfaceC17609k> c15510j0, C15510j0<C16411h> c15510j1, C1525f c1525f, Object obj, C15510j0<C1536q> c15510j2, AbstractC16415j abstractC16415j, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f95039j = c15510j0;
            this.f95040k = c15510j1;
            this.f95041l = c1525f;
            this.f95042m = obj;
            this.f95043n = c15510j2;
            this.f95044o = abstractC16415j;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C18694a.this.new e(this.f95039j, this.f95040k, this.f95041l, this.f95042m, this.f95043n, this.f95044o, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super b> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f95037h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C18694a c18694a = C18694a.this;
            C17615q c17615q = (C17615q) this.f95039j.f83335a;
            C16411h c16411h = this.f95040k.f83335a;
            C1525f c1525f = this.f95041l;
            Object obj2 = this.f95042m;
            C1536q c1536q = this.f95043n.f83335a;
            AbstractC16415j abstractC16415j = this.f95044o;
            this.f95037h = 1;
            Object objM90765g = c18694a.m90765g(c17615q, c16411h, c1525f, obj2, c1536q, abstractC16415j, this);
            return objM90765g == objM10689f ? objM10689f : objM90765g;
        }
    }

    /* JADX INFO: renamed from: t6.a$f */
    @InterfaceC13435f(m71960c = "coil3.intercept.EngineInterceptor", m71961f = "EngineInterceptor.kt", m71962l = {169}, m71963m = "fetch")
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f95045h;

        /* JADX INFO: renamed from: i */
        public Object f95046i;

        /* JADX INFO: renamed from: j */
        public Object f95047j;

        /* JADX INFO: renamed from: k */
        public Object f95048k;

        /* JADX INFO: renamed from: l */
        public Object f95049l;

        /* JADX INFO: renamed from: m */
        public Object f95050m;

        /* JADX INFO: renamed from: n */
        public int f95051n;

        /* JADX INFO: renamed from: o */
        public /* synthetic */ Object f95052o;

        /* JADX INFO: renamed from: q */
        public int f95054q;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f95052o = obj;
            this.f95054q |= Integer.MIN_VALUE;
            return C18694a.this.m90767i(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: t6.a$g */
    @InterfaceC13435f(m71960c = "coil3.intercept.EngineInterceptor", m71961f = "EngineInterceptor.kt", m71962l = {PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER}, m71963m = RGState.METHOD_NAME_INTERCEPT)
    public static final class g extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f95055h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f95056i;

        /* JADX INFO: renamed from: k */
        public int f95058k;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f95056i = obj;
            this.f95058k |= Integer.MIN_VALUE;
            return C18694a.this.mo90764a(null, this);
        }
    }

    /* JADX INFO: renamed from: t6.a$h */
    @InterfaceC13435f(m71960c = "coil3.intercept.EngineInterceptor$intercept$2", m71961f = "EngineInterceptor.kt", m71962l = {PoiResult.Contents.CARD_TYPE_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C1540u>, Object> {

        /* JADX INFO: renamed from: h */
        public int f95059h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C1525f f95061j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Object f95062k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C1536q f95063l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ AbstractC16415j f95064m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ InterfaceC19670d.b f95065n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ InterfaceC18697d.a f95066o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C1525f c1525f, Object obj, C1536q c1536q, AbstractC16415j abstractC16415j, InterfaceC19670d.b bVar, InterfaceC18697d.a aVar, InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f95061j = c1525f;
            this.f95062k = obj;
            this.f95063l = c1536q;
            this.f95064m = abstractC16415j;
            this.f95065n = bVar;
            this.f95066o = aVar;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C18694a.this.new h(this.f95061j, this.f95062k, this.f95063l, this.f95064m, this.f95065n, this.f95066o, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C1540u> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM90766h;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f95059h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C18694a c18694a = C18694a.this;
                C1525f c1525f = this.f95061j;
                Object obj2 = this.f95062k;
                C1536q c1536q = this.f95063l;
                AbstractC16415j abstractC16415j = this.f95064m;
                this.f95059h = 1;
                objM90766h = c18694a.m90766h(c1525f, obj2, c1536q, abstractC16415j, this);
                if (objM90766h == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                objM90766h = obj;
            }
            b bVar = (b) objM90766h;
            C18694a.this.f95009b.mo73607a();
            boolean zM94121h = C18694a.this.f95011d.m94121h(this.f95065n, this.f95061j, bVar);
            InterfaceC16420n interfaceC16420nM90772e = bVar.m90772e();
            C1525f c1525f2 = this.f95061j;
            EnumC16662f enumC16662fM90770c = bVar.m90770c();
            InterfaceC19670d.b bVar2 = this.f95065n;
            if (!zM94121h) {
                bVar2 = null;
            }
            return new C1540u(interfaceC16420nM90772e, c1525f2, enumC16662fM90770c, bVar2, bVar.m90771d(), bVar.m90773f(), C13882f0.m73644m(this.f95066o));
        }
    }

    public C18694a(InterfaceC16424r interfaceC16424r, InterfaceC13874b0 interfaceC13874b0, InterfaceC1538s interfaceC1538s, InterfaceC13897t interfaceC13897t) {
        this.f95008a = interfaceC16424r;
        this.f95009b = interfaceC13874b0;
        this.f95010c = interfaceC1538s;
        this.f95011d = new C19671e(interfaceC16424r, interfaceC1538s, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p635t6.InterfaceC18697d
    /* JADX INFO: renamed from: a */
    public Object mo90764a(InterfaceC18697d.a aVar, InterfaceC2014e<? super InterfaceC1531l> interfaceC2014e) throws Throwable {
        g gVar;
        Throwable th2;
        if (interfaceC2014e instanceof g) {
            gVar = (g) interfaceC2014e;
            int i10 = gVar.f95058k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f95058k = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC2014e);
            }
        } else {
            gVar = new g(interfaceC2014e);
        }
        Object obj = gVar.f95056i;
        Object objM10689f = C2524c.m10689f();
        int i11 = gVar.f95058k;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                return obj;
            }
            C20234p.m95621b(obj);
            try {
                C1525f request = aVar.getRequest();
                Object objM8016d = request.m8016d();
                C2144i size = aVar.getSize();
                AbstractC16415j abstractC16415jM73641j = C13882f0.m73641j(aVar);
                C1536q c1536qMo7993e = this.f95010c.mo7993e(request, size);
                EnumC2141f enumC2141fM8128j = c1536qMo7993e.m8128j();
                abstractC16415jM73641j.m82619l(request, objM8016d);
                Object objM82582h = this.f95008a.mo82642c().m82582h(objM8016d, c1536qMo7993e);
                abstractC16415jM73641j.m82618k(request, objM82582h);
                InterfaceC19670d.b bVarM94119f = this.f95011d.m94119f(request, objM82582h, c1536qMo7993e, abstractC16415jM73641j);
                InterfaceC19670d.c cVarM94114a = bVarM94119f != null ? this.f95011d.m94114a(request, bVarM94119f, size, enumC2141fM8128j) : null;
                if (cVarM94114a != null) {
                    return this.f95011d.m94120g(aVar, request, bVarM94119f, cVarM94114a);
                }
                InterfaceC2018i interfaceC2018iM8024l = request.m8024l();
                try {
                    h hVar = new h(request, objM82582h, c1536qMo7993e, abstractC16415jM73641j, bVarM94119f, aVar, null);
                    gVar.f95055h = aVar;
                    gVar.f95058k = 1;
                    Object objM97842g = C20842g.m97842g(interfaceC2018iM8024l, hVar, gVar);
                    return objM97842g == objM10689f ? objM10689f : objM97842g;
                } catch (Throwable th3) {
                    th2 = th3;
                    aVar = aVar;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
            if (th2 instanceof CancellationException) {
                throw th2;
            }
            return C13882f0.m73634c(aVar.getRequest(), th2);
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:20:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:24:0x009d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x008f -> B:22:0x0096). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public final java.lang.Object m90765g(p571q6.C17615q r7, p490n6.C16411h r8, p029b7.C1525f r9, java.lang.Object r10, p029b7.C1536q r11, p490n6.AbstractC16415j r12, bo.InterfaceC2014e<? super p635t6.C18694a.b> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p635t6.C18694a.m90765g(q6.q, n6.h, b7.f, java.lang.Object, b7.q, n6.j, bo.e):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:56:0x016e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0171  */
    /* JADX WARN: Code duplicated, block: B:59:0x0174  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0199, code lost:
    
        if (r0 == r9) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, b7.q] */
    /* JADX WARN: Type inference failed for: r2v18, types: [T, n6.h] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, n6.h] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m90766h(C1525f c1525f, Object obj, C1536q c1536q, AbstractC16415j abstractC16415j, InterfaceC2014e<? super b> interfaceC2014e) throws Throwable {
        d dVar;
        C17615q c17615q;
        InterfaceC16686t interfaceC16686tM86025c;
        C15510j0 c15510j0;
        C1525f c1525f2;
        Object obj2;
        AbstractC16415j abstractC16415j2;
        C15510j0 c15510j1;
        T t10;
        C15510j0 c15510j2;
        C15510j0 c15510j3;
        C15510j0 c15510j4;
        b bVar;
        C1525f c1525f3;
        C15510j0 c15510j5;
        AbstractC16415j abstractC16415j3;
        T t11;
        C17615q c17615q2;
        InterfaceC16686t interfaceC16686tM86025c2;
        Object obj3;
        Object obj4;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f95036q;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f95036q = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        d dVar2 = dVar;
        Object obj5 = dVar2.f95034o;
        Object objM10689f = C2524c.m10689f();
        C15510j0 c15510j6 = dVar2.f95036q;
        try {
            if (c15510j6 == 0) {
                C20234p.m95621b(obj5);
                C15510j0 c15510j7 = new C15510j0();
                c15510j7.f83335a = c1536q;
                c15510j0 = new C15510j0();
                c15510j0.f83335a = this.f95008a.mo82642c();
                C15510j0 c15510j8 = new C15510j0();
                try {
                    c15510j7.f83335a = this.f95010c.mo7992d((C1536q) c15510j7.f83335a);
                    if (c1525f.m8025m() != null || c1525f.m8018f() != null) {
                        c15510j0.f83335a = C13882f0.m73635d(C13882f0.m73636e(((C16411h) c15510j0.f83335a).m82583i(), c1525f.m8025m()), c1525f.m8018f()).m82597l();
                    }
                    C16411h c16411h = (C16411h) c15510j0.f83335a;
                    C1536q c1536q2 = (C1536q) c15510j7.f83335a;
                    dVar2.f95027h = c1525f;
                    dVar2.f95028i = obj;
                    dVar2.f95029j = abstractC16415j;
                    dVar2.f95030k = c15510j7;
                    dVar2.f95031l = c15510j0;
                    dVar2.f95032m = c15510j8;
                    dVar2.f95033n = c15510j8;
                    dVar2.f95036q = 1;
                    Object objM90767i = m90767i(c16411h, c1525f, obj, c1536q2, abstractC16415j, dVar2);
                    if (objM90767i != objM10689f) {
                        c1525f2 = c1525f;
                        obj2 = obj;
                        abstractC16415j2 = abstractC16415j;
                        c15510j1 = c15510j7;
                        t10 = objM90767i;
                        c15510j2 = c15510j8;
                        c15510j3 = c15510j2;
                    }
                    return objM10689f;
                } catch (Throwable th2) {
                    th = th2;
                    c15510j6 = c15510j8;
                    T t12 = c15510j6.f83335a;
                    if (t12 instanceof C17615q) {
                    }
                    if (c17615q != null && (interfaceC16686tM86025c = c17615q.m86025c()) != null) {
                        C13882f0.m73638g(interfaceC16686tM86025c);
                    }
                    throw th;
                }
            }
            if (c15510j6 == 1) {
                c15510j2 = (C15510j0) dVar2.f95033n;
                c15510j3 = (C15510j0) dVar2.f95032m;
                C15510j0 c15510j9 = (C15510j0) dVar2.f95031l;
                C15510j0 c15510j10 = (C15510j0) dVar2.f95030k;
                AbstractC16415j abstractC16415j4 = (AbstractC16415j) dVar2.f95029j;
                Object obj6 = dVar2.f95028i;
                C1525f c1525f4 = (C1525f) dVar2.f95027h;
                try {
                    C20234p.m95621b(obj5);
                    abstractC16415j2 = abstractC16415j4;
                    c15510j1 = c15510j10;
                    obj2 = obj6;
                    c15510j0 = c15510j9;
                    c1525f2 = c1525f4;
                    t10 = obj5;
                } catch (Throwable th3) {
                    th = th3;
                    c15510j6 = c15510j3;
                    T t13 = c15510j6.f83335a;
                    c17615q = t13 instanceof C17615q ? (C17615q) t13 : null;
                    if (c17615q != null) {
                        C13882f0.m73638g(interfaceC16686tM86025c);
                    }
                    throw th;
                }
            } else if (c15510j6 == 2) {
                c15510j4 = (C15510j0) dVar2.f95030k;
                c15510j5 = (C15510j0) dVar2.f95029j;
                abstractC16415j3 = (AbstractC16415j) dVar2.f95028i;
                c1525f3 = (C1525f) dVar2.f95027h;
                C20234p.m95621b(obj5);
                dVar2 = dVar2;
                obj3 = obj5;
                c15510j1 = c15510j5;
                abstractC16415j2 = abstractC16415j3;
                c1525f2 = c1525f3;
                bVar = (b) obj3;
                t11 = c15510j4.f83335a;
                if (t11 instanceof C17615q) {
                    c17615q2 = (C17615q) t11;
                } else {
                    c17615q2 = null;
                }
                if (c17615q2 != null && (interfaceC16686tM86025c2 = c17615q2.m86025c()) != null) {
                    C13882f0.m73638g(interfaceC16686tM86025c2);
                }
                C1536q c1536q3 = (C1536q) c15510j1.f83335a;
                dVar2.f95027h = null;
                dVar2.f95028i = null;
                dVar2.f95029j = null;
                dVar2.f95030k = null;
                dVar2.f95031l = null;
                dVar2.f95032m = null;
                dVar2.f95033n = null;
                dVar2.f95036q = 3;
                Object objM90774a = C18695b.m90774a(bVar, c1525f2, c1536q3, abstractC16415j2, null, dVar2);
                obj4 = objM90774a;
            } else {
                if (c15510j6 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj5);
                obj4 = obj5;
            }
            b bVar2 = (b) obj4;
            C13884g0.m73659k(bVar2.m90772e());
            return bVar2;
            c15510j2.f83335a = t10;
            T t14 = c15510j3.f83335a;
            InterfaceC17609k interfaceC17609k = (InterfaceC17609k) t14;
            if (interfaceC17609k instanceof C17615q) {
                InterfaceC2018i interfaceC2018iM8017e = c1525f2.m8017e();
                c15510j4 = c15510j3;
                e eVar = new e(c15510j4, c15510j0, c1525f2, obj2, c15510j1, abstractC16415j2, null);
                dVar2.f95027h = c1525f2;
                dVar2.f95028i = abstractC16415j2;
                dVar2.f95029j = c15510j1;
                dVar2.f95030k = c15510j4;
                dVar2.f95031l = null;
                dVar2.f95032m = null;
                dVar2.f95033n = null;
                dVar2.f95036q = 2;
                Object objM97842g = C20842g.m97842g(interfaceC2018iM8017e, eVar, dVar2);
                if (objM97842g != objM10689f) {
                    c1525f3 = c1525f2;
                    c15510j5 = c15510j1;
                    abstractC16415j3 = abstractC16415j2;
                    obj3 = objM97842g;
                    c15510j1 = c15510j5;
                    abstractC16415j2 = abstractC16415j3;
                    c1525f2 = c1525f3;
                    bVar = (b) obj3;
                    t11 = c15510j4.f83335a;
                    if (t11 instanceof C17615q) {
                        c17615q2 = (C17615q) t11;
                    } else {
                        c17615q2 = null;
                    }
                    if (c17615q2 != null) {
                        C13882f0.m73638g(interfaceC16686tM86025c2);
                    }
                    C1536q c1536q4 = (C1536q) c15510j1.f83335a;
                    dVar2.f95027h = null;
                    dVar2.f95028i = null;
                    dVar2.f95029j = null;
                    dVar2.f95030k = null;
                    dVar2.f95031l = null;
                    dVar2.f95032m = null;
                    dVar2.f95033n = null;
                    dVar2.f95036q = 3;
                    Object objM90774a2 = C18695b.m90774a(bVar, c1525f2, c1536q4, abstractC16415j2, null, dVar2);
                    obj4 = objM90774a2;
                }
            } else {
                c15510j4 = c15510j3;
                if (!(interfaceC17609k instanceof C17612n)) {
                    throw new C20230l();
                }
                bVar = new b(((C17612n) t14).m86016b(), ((C17612n) c15510j4.f83335a).m86017c(), ((C17612n) c15510j4.f83335a).m86015a(), null);
                t11 = c15510j4.f83335a;
                if (t11 instanceof C17615q) {
                    c17615q2 = (C17615q) t11;
                } else {
                    c17615q2 = null;
                }
                if (c17615q2 != null) {
                    C13882f0.m73638g(interfaceC16686tM86025c2);
                }
                C1536q c1536q5 = (C1536q) c15510j1.f83335a;
                dVar2.f95027h = null;
                dVar2.f95028i = null;
                dVar2.f95029j = null;
                dVar2.f95030k = null;
                dVar2.f95031l = null;
                dVar2.f95032m = null;
                dVar2.f95033n = null;
                dVar2.f95036q = 3;
                Object objM90774a3 = C18695b.m90774a(bVar, c1525f2, c1536q5, abstractC16415j2, null, dVar2);
                obj4 = objM90774a3;
            }
            return objM10689f;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0089  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0095  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0089 -> B:22:0x008d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: i */
    public final java.lang.Object m90767i(p490n6.C16411h r7, p029b7.C1525f r8, java.lang.Object r9, p029b7.C1536q r10, p490n6.AbstractC16415j r11, bo.InterfaceC2014e<? super p571q6.InterfaceC17609k> r12) {
        /*
            r6 = this;
            boolean r0 = r12 instanceof p635t6.C18694a.f
            if (r0 == 0) goto L13
            r0 = r12
            t6.a$f r0 = (p635t6.C18694a.f) r0
            int r1 = r0.f95054q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f95054q = r1
            goto L18
        L13:
            t6.a$f r0 = new t6.a$f
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f95052o
            java.lang.Object r1 = co.C2524c.m10689f()
            int r2 = r0.f95054q
            r3 = 1
            if (r2 == 0) goto L52
            if (r2 != r3) goto L4b
            int r7 = r0.f95051n
            java.lang.Object r8 = r0.f95050m
            q6.l r8 = (p571q6.InterfaceC17610l) r8
            java.lang.Object r9 = r0.f95049l
            n6.j r9 = (p490n6.AbstractC16415j) r9
            java.lang.Object r10 = r0.f95048k
            b7.q r10 = (p029b7.C1536q) r10
            java.lang.Object r11 = r0.f95047j
            java.lang.Object r2 = r0.f95046i
            b7.f r2 = (p029b7.C1525f) r2
            java.lang.Object r4 = r0.f95045h
            n6.h r4 = (p490n6.C16411h) r4
            p739xn.C20234p.m95621b(r12)
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r5
            r5 = r2
            r2 = r8
            r8 = r5
            r5 = r11
            r11 = r9
            r9 = r5
            goto L8d
        L4b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p614rp.C18248r0.m88772a(r7)
        L50:
            r7 = 0
            return r7
        L52:
            p739xn.C20234p.m95621b(r12)
            r12 = 0
        L56:
            n6.r r2 = r6.f95008a
            xn.n r12 = r7.m82585k(r9, r10, r2, r12)
            if (r12 == 0) goto Lad
            java.lang.Object r2 = r12.m95608c()
            q6.l r2 = (p571q6.InterfaceC17610l) r2
            java.lang.Object r12 = r12.m95609d()
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            int r12 = r12 + r3
            r11.m82615h(r8, r2, r10)
            r0.f95045h = r7
            r0.f95046i = r8
            r0.f95047j = r9
            r0.f95048k = r10
            r0.f95049l = r11
            r0.f95050m = r2
            r0.f95051n = r12
            r0.f95054q = r3
            java.lang.Object r4 = r2.mo74608a(r0)
            if (r4 != r1) goto L89
            return r1
        L89:
            r5 = r0
            r0 = r12
            r12 = r4
            r4 = r5
        L8d:
            q6.k r12 = (p571q6.InterfaceC17609k) r12
            r11.m82614g(r8, r2, r10, r12)     // Catch: java.lang.Throwable -> L98
            if (r12 == 0) goto L95
            return r12
        L95:
            r12 = r0
            r0 = r4
            goto L56
        L98:
            r7 = move-exception
            boolean r8 = r12 instanceof p571q6.C17615q
            if (r8 == 0) goto La0
            q6.q r12 = (p571q6.C17615q) r12
            goto La1
        La0:
            r12 = 0
        La1:
            if (r12 == 0) goto Lac
            o6.t r8 = r12.m86025c()
            if (r8 == 0) goto Lac
            p348g7.C13882f0.m73638g(r8)
        Lac:
            throw r7
        Lad:
            java.lang.String r7 = "Unable to create a fetcher that supports: "
            okhttp3.C16878b.m84288a(r7, r9)
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: p635t6.C18694a.m90767i(n6.h, b7.f, java.lang.Object, b7.q, n6.j, bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: t6.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
