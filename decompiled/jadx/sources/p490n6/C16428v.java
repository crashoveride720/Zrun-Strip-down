package p490n6;

import android.content.Context;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p029b7.C1524e;
import p029b7.C1525f;
import p029b7.C1530k;
import p029b7.C1533n;
import p029b7.C1534o;
import p029b7.C1539t;
import p029b7.C1540u;
import p029b7.InterfaceC1523d;
import p029b7.InterfaceC1531l;
import p029b7.InterfaceC1537r;
import p029b7.InterfaceC1538s;
import p045c7.C2144i;
import p045c7.InterfaceC2146k;
import p277d7.InterfaceC13022c;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p325f7.C13585c;
import p325f7.InterfaceC13586d;
import p325f7.InterfaceC13587e;
import p348g7.C13876c0;
import p348g7.C13882f0;
import p348g7.InterfaceC13874b0;
import p348g7.InterfaceC13897t;
import p553p6.InterfaceC17392a;
import p614rp.C18248r0;
import p635t6.C18694a;
import p635t6.C18698e;
import p696w6.InterfaceC19670d;
import p739xn.C20221e0;
import p739xn.C20230l;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: n6.v */
/* JADX INFO: loaded from: classes.dex */
public final class C16428v implements InterfaceC16424r {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f85793g = AtomicIntegerFieldUpdater.newUpdater(C16428v.class, "f");

    /* JADX INFO: renamed from: a */
    public final a f85794a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20877n0 f85795b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13874b0 f85796c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1538s f85797d;

    /* JADX INFO: renamed from: e */
    public final C16411h f85798e;

    /* JADX INFO: renamed from: f */
    public volatile /* synthetic */ int f85799f;

    /* JADX INFO: renamed from: n6.v$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f85800a;

        /* JADX INFO: renamed from: b */
        public final C1525f.b f85801b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC20227i<InterfaceC19670d> f85802c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC20227i<InterfaceC17392a> f85803d;

        /* JADX INFO: renamed from: e */
        public final AbstractC16415j.c f85804e;

        /* JADX INFO: renamed from: f */
        public final C16411h f85805f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Context context, C1525f.b bVar, InterfaceC20227i<? extends InterfaceC19670d> interfaceC20227i, InterfaceC20227i<? extends InterfaceC17392a> interfaceC20227i2, AbstractC16415j.c cVar, C16411h c16411h, InterfaceC13897t interfaceC13897t) {
            this.f85800a = context;
            this.f85801b = bVar;
            this.f85802c = interfaceC20227i;
            this.f85803d = interfaceC20227i2;
            this.f85804e = cVar;
            this.f85805f = c16411h;
        }

        /* JADX INFO: renamed from: a */
        public final Context m82664a() {
            return this.f85800a;
        }

        /* JADX INFO: renamed from: b */
        public final C16411h m82665b() {
            return this.f85805f;
        }

        /* JADX INFO: renamed from: c */
        public final C1525f.b m82666c() {
            return this.f85801b;
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC20227i<InterfaceC17392a> m82667d() {
            return this.f85803d;
        }

        /* JADX INFO: renamed from: e */
        public final AbstractC16415j.c m82668e() {
            return this.f85804e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f85800a, aVar.f85800a) && C15526s.m79938b(this.f85801b, aVar.f85801b) && C15526s.m79938b(this.f85802c, aVar.f85802c) && C15526s.m79938b(this.f85803d, aVar.f85803d) && C15526s.m79938b(this.f85804e, aVar.f85804e) && C15526s.m79938b(this.f85805f, aVar.f85805f) && C15526s.m79938b(null, null);
        }

        /* JADX INFO: renamed from: f */
        public final InterfaceC13897t m82669f() {
            return null;
        }

        /* JADX INFO: renamed from: g */
        public final InterfaceC20227i<InterfaceC19670d> m82670g() {
            return this.f85802c;
        }

        public int hashCode() {
            return ((((((((((this.f85800a.hashCode() * 31) + this.f85801b.hashCode()) * 31) + this.f85802c.hashCode()) * 31) + this.f85803d.hashCode()) * 31) + this.f85804e.hashCode()) * 31) + this.f85805f.hashCode()) * 31;
        }

        public String toString() {
            return "Options(application=" + this.f85800a + ", defaults=" + this.f85801b + ", memoryCacheLazy=" + this.f85802c + ", diskCacheLazy=" + this.f85803d + ", eventListenerFactory=" + this.f85804e + ", componentRegistry=" + this.f85805f + ", logger=null)";
        }
    }

    /* JADX INFO: renamed from: n6.v$b */
    @InterfaceC13435f(m71960c = "coil3.RealImageLoader$enqueue$job$1", m71961f = "RealImageLoader.kt", m71962l = {67}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super InterfaceC1531l>, Object> {

        /* JADX INFO: renamed from: h */
        public int f85806h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C1525f f85808j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1525f c1525f, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f85808j = c1525f;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16428v.this.new b(this.f85808j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super InterfaceC1531l> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f85806h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C16428v c16428v = C16428v.this;
            C1525f c1525f = this.f85808j;
            this.f85806h = 1;
            Object objM82659g = c16428v.m82659g(c1525f, 0, this);
            return objM82659g == objM10689f ? objM10689f : objM82659g;
        }
    }

    /* JADX INFO: renamed from: n6.v$c */
    @InterfaceC13435f(m71960c = "coil3.RealImageLoader", m71961f = "RealImageLoader.kt", m71962l = {117, 129, 133}, m71963m = "execute")
    public static final class c extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f85809h;

        /* JADX INFO: renamed from: i */
        public Object f85810i;

        /* JADX INFO: renamed from: j */
        public Object f85811j;

        /* JADX INFO: renamed from: k */
        public Object f85812k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f85813l;

        /* JADX INFO: renamed from: n */
        public int f85815n;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f85813l = obj;
            this.f85815n |= Integer.MIN_VALUE;
            return C16428v.this.m82659g(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: n6.v$d */
    @InterfaceC13435f(m71960c = "coil3.RealImageLoader$execute$result$1", m71961f = "RealImageLoader.kt", m71962l = {142}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super InterfaceC1531l>, Object> {

        /* JADX INFO: renamed from: h */
        public int f85816h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C1525f f85817i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16428v f85818j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2144i f85819k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AbstractC16415j f85820l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ InterfaceC16420n f85821m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C1525f c1525f, C16428v c16428v, C2144i c2144i, AbstractC16415j abstractC16415j, InterfaceC16420n interfaceC16420n, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f85817i = c1525f;
            this.f85818j = c16428v;
            this.f85819k = c2144i;
            this.f85820l = abstractC16415j;
            this.f85821m = interfaceC16420n;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new d(this.f85817i, this.f85818j, this.f85819k, this.f85820l, this.f85821m, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super InterfaceC1531l> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f85816h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C18698e c18698e = new C18698e(this.f85817i, this.f85818j.mo82642c().m82579e(), 0, this.f85817i, this.f85819k, this.f85820l, this.f85821m != null);
            this.f85816h = 1;
            Object objM90781f = c18698e.m90781f(this);
            return objM90781f == objM10689f ? objM10689f : objM90781f;
        }
    }

    public C16428v(a aVar) {
        this.f85794a = aVar;
        aVar.m82669f();
        this.f85795b = C16431y.m82673c(null);
        InterfaceC13874b0 interfaceC13874b0M73622a = C13876c0.m73622a(this);
        this.f85796c = interfaceC13874b0M73622a;
        aVar.m82669f();
        InterfaceC1538s interfaceC1538sM8132a = C1539t.m8132a(this, interfaceC13874b0M73622a, null);
        this.f85797d = interfaceC1538sM8132a;
        aVar.m82670g();
        aVar.m82667d();
        C16411h.a aVarM82675e = C16431y.m82675e(C16400b0.m82561a(C16398a0.m82560a(C16432z.m82677a(C16431y.m82676f(aVar.m82665b().m82583i(), aVar), aVar), aVar), aVar));
        aVar.m82669f();
        this.f85798e = aVarM82675e.m82592g(new C18694a(this, interfaceC13874b0M73622a, interfaceC1538sM8132a, null)).m82597l();
    }

    @Override // p490n6.InterfaceC16424r
    /* JADX INFO: renamed from: a */
    public InterfaceC17392a mo82640a() {
        return this.f85794a.m82667d().getValue();
    }

    @Override // p490n6.InterfaceC16424r
    /* JADX INFO: renamed from: b */
    public C1525f.b mo82641b() {
        return this.f85794a.m82666c();
    }

    @Override // p490n6.InterfaceC16424r
    /* JADX INFO: renamed from: c */
    public C16411h mo82642c() {
        return this.f85798e;
    }

    @Override // p490n6.InterfaceC16424r
    /* JADX INFO: renamed from: d */
    public InterfaceC1523d mo82643d(C1525f c1525f) {
        return C16432z.m82679c(c1525f, C20852i.m97863b(this.f85795b, C20834e1.m97805c().mo97983C1(), null, new b(c1525f, null), 2, null));
    }

    @Override // p490n6.InterfaceC16424r
    /* JADX INFO: renamed from: e */
    public InterfaceC19670d mo82644e() {
        return this.f85794a.m82670g().getValue();
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0153  */
    /* JADX WARN: Code duplicated, block: B:78:0x015d A[Catch: all -> 0x0044, TryCatch #2 {all -> 0x0044, blocks: (B:15:0x003f, B:76:0x0157, B:78:0x015d, B:79:0x0168, B:81:0x016c, B:84:0x017a, B:85:0x017f, B:22:0x005e), top: B:106:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0168 A[Catch: all -> 0x0044, TryCatch #2 {all -> 0x0044, blocks: (B:15:0x003f, B:76:0x0157, B:78:0x015d, B:79:0x0168, B:81:0x016c, B:84:0x017a, B:85:0x017f, B:22:0x005e), top: B:106:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x016c A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #2 {all -> 0x0044, blocks: (B:15:0x003f, B:76:0x0157, B:78:0x015d, B:79:0x0168, B:81:0x016c, B:84:0x017a, B:85:0x017f, B:22:0x005e), top: B:106:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x017a A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #2 {all -> 0x0044, blocks: (B:15:0x003f, B:76:0x0157, B:78:0x015d, B:79:0x0168, B:81:0x016c, B:84:0x017a, B:85:0x017f, B:22:0x005e), top: B:106:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code duplicated, block: B:94:0x0192 A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #1 {all -> 0x01a1, blocks: (B:92:0x018e, B:94:0x0192, B:99:0x01a3, B:100:0x01a6), top: B:105:0x018e }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01a3 A[Catch: all -> 0x01a1, TRY_ENTER, TryCatch #1 {all -> 0x01a1, blocks: (B:92:0x018e, B:94:0x0192, B:99:0x01a3, B:100:0x01a6), top: B:105:0x018e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [n6.v] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object, n6.j] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [n6.j] */
    /* JADX WARN: Type inference failed for: r3v21, types: [n6.j] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v4, types: [n6.j] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [b7.f] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, n6.j] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [b7.r] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX INFO: renamed from: g */
    public final Object m82659g(C1525f c1525f, int i10, InterfaceC2014e<? super InterfaceC1531l> interfaceC2014e) throws Throwable {
        c cVar;
        InterfaceC1537r interfaceC1537rMo7990b;
        C1525f c1525f2;
        ?? r10;
        InterfaceC1537r interfaceC1537r;
        InterfaceC16420n interfaceC16420nM94113b;
        InterfaceC1537r interfaceC1537r2;
        ?? r11;
        C1525f c1525f3;
        InterfaceC19670d interfaceC19670dMo82644e;
        InterfaceC19670d.c cVarMo94104a;
        C1525f c1525f4;
        Object objM97842g;
        ?? r12;
        InterfaceC1537r interfaceC1537r3;
        C1525f c1525f5;
        InterfaceC1531l interfaceC1531l;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i11 = cVar.f85815n;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar.f85815n = i11 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        c cVar2 = cVar;
        Object obj = cVar2.f85813l;
        Object objM10689f = C2524c.m10689f();
        ?? r13 = cVar2.f85815n;
        ?? r14 = 2;
        ?? r15 = 1;
        try {
            try {
                if (r13 == 0) {
                    C20234p.m95621b(obj);
                    interfaceC1537rMo7990b = this.f85797d.mo7990b(c1525f, C20835e2.m97814h(cVar2.getContext()), i10 == 0);
                    interfaceC1537rMo7990b.mo8131a();
                    C1525f c1525fMo7991c = this.f85797d.mo7991c(c1525f);
                    AbstractC16415j abstractC16415jMo82627a = this.f85794a.m82668e().mo82627a(c1525fMo7991c);
                    try {
                        if (C15526s.m79938b(c1525fMo7991c.m8016d(), C1533n.f7115a)) {
                            throw new C1534o();
                        }
                        interfaceC1537rMo7990b.start();
                        if (i10 == 0) {
                            cVar2.f85809h = interfaceC1537rMo7990b;
                            cVar2.f85810i = c1525fMo7991c;
                            cVar2.f85811j = abstractC16415jMo82627a;
                            cVar2.f85815n = 1;
                            if (interfaceC1537rMo7990b.mo8117e(cVar2) != objM10689f) {
                                c1525f2 = c1525fMo7991c;
                                r10 = abstractC16415jMo82627a;
                                interfaceC1537r = interfaceC1537rMo7990b;
                                interfaceC1537rMo7990b = interfaceC1537r;
                                r13 = r10;
                            }
                        } else {
                            c1525f2 = c1525fMo7991c;
                            r13 = abstractC16415jMo82627a;
                        }
                        return objM10689f;
                    } catch (Throwable th2) {
                        th = th2;
                        r15 = interfaceC1537rMo7990b;
                        r14 = c1525fMo7991c;
                        r13 = abstractC16415jMo82627a;
                        if (!(th instanceof CancellationException)) {
                            m82661i(r14, r13);
                            throw th;
                        }
                        C1524e c1524eM73634c = C13882f0.m73634c(r14, th);
                        m82662j(c1524eM73634c, r14.m8037y(), r13);
                        r15.mo8116d();
                        return c1524eM73634c;
                    }
                }
                if (r13 != 1) {
                    if (r13 == 2) {
                        interfaceC16420nM94113b = (InterfaceC16420n) cVar2.f85812k;
                        AbstractC16415j abstractC16415j = (AbstractC16415j) cVar2.f85811j;
                        C1525f c1525f6 = (C1525f) cVar2.f85810i;
                        InterfaceC1537r interfaceC1537r4 = (InterfaceC1537r) cVar2.f85809h;
                        C20234p.m95621b(obj);
                        r11 = abstractC16415j;
                        c1525f3 = c1525f6;
                        interfaceC1537r2 = interfaceC1537r4;
                        InterfaceC16420n interfaceC16420n = interfaceC16420nM94113b;
                        try {
                            C2144i c2144i = (C2144i) obj;
                            r11.m82620m(c1525f3, c2144i);
                            InterfaceC2018i interfaceC2018iM8027o = c1525f3.m8027o();
                            c1525f4 = c1525f3;
                            try {
                                d dVar = new d(c1525f4, this, c2144i, r11, interfaceC16420n, null);
                                cVar2.f85809h = interfaceC1537r2;
                                cVar2.f85810i = c1525f4;
                                cVar2.f85811j = r11;
                                cVar2.f85812k = null;
                                cVar2.f85815n = 3;
                                objM97842g = C20842g.m97842g(interfaceC2018iM8027o, dVar, cVar2);
                                if (objM97842g != objM10689f) {
                                    r12 = r11;
                                    interfaceC1537r3 = interfaceC1537r2;
                                    c1525f5 = c1525f4;
                                    obj = objM97842g;
                                }
                                return objM10689f;
                            } catch (Throwable th3) {
                                th = th3;
                                r13 = r11;
                                r15 = interfaceC1537r2;
                                r14 = c1525f4;
                                try {
                                    if (!(th instanceof CancellationException)) {
                                        m82661i(r14, r13);
                                        throw th;
                                    }
                                    C1524e c1524eM73634c2 = C13882f0.m73634c(r14, th);
                                    m82662j(c1524eM73634c2, r14.m8037y(), r13);
                                    r15.mo8116d();
                                    return c1524eM73634c2;
                                } catch (Throwable th4) {
                                    r15.mo8116d();
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            c1525f4 = c1525f3;
                        }
                    } else {
                        if (r13 != 3) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC16415j abstractC16415j2 = (AbstractC16415j) cVar2.f85811j;
                        c1525f5 = (C1525f) cVar2.f85810i;
                        interfaceC1537r3 = (InterfaceC1537r) cVar2.f85809h;
                        C20234p.m95621b(obj);
                        r12 = abstractC16415j2;
                    }
                    interfaceC1531l = (InterfaceC1531l) obj;
                    if (interfaceC1531l instanceof C1540u) {
                        m82663k((C1540u) interfaceC1531l, c1525f5.m8037y(), r12);
                    } else {
                        if (interfaceC1531l instanceof C1524e) {
                            throw new C20230l();
                        }
                        m82662j((C1524e) interfaceC1531l, c1525f5.m8037y(), r12);
                    }
                    interfaceC1537r3.mo8116d();
                    return interfaceC1531l;
                }
                r13 = (AbstractC16415j) cVar2.f85811j;
                c1525f2 = (C1525f) cVar2.f85810i;
                interfaceC1537r = (InterfaceC1537r) cVar2.f85809h;
                try {
                    C20234p.m95621b(obj);
                    r10 = r13;
                    interfaceC1537rMo7990b = interfaceC1537r;
                    r13 = r10;
                } catch (Throwable th6) {
                    th = th6;
                    r14 = c1525f2;
                    r15 = interfaceC1537r;
                    if (!(th instanceof CancellationException)) {
                        m82661i(r14, r13);
                        throw th;
                    }
                    C1524e c1524eM73634c3 = C13882f0.m73634c(r14, th);
                    m82662j(c1524eM73634c3, r14.m8037y(), r13);
                    r15.mo8116d();
                    return c1524eM73634c3;
                }
                InterfaceC19670d.b bVarM8033u = c1525f2.m8033u();
                interfaceC16420nM94113b = (bVarM8033u == null || (interfaceC19670dMo82644e = mo82644e()) == null || (cVarMo94104a = interfaceC19670dMo82644e.mo94104a(bVarM8033u)) == null) ? null : cVarMo94104a.m94113b();
                InterfaceC13022c interfaceC13022cM8037y = c1525f2.m8037y();
                if (interfaceC13022cM8037y != null) {
                    interfaceC13022cM8037y.mo70166b(interfaceC16420nM94113b == null ? c1525f2.m8012B() : interfaceC16420nM94113b);
                }
                r13.mo8085b(c1525f2);
                C1525f.d dVarM8028p = c1525f2.m8028p();
                if (dVarM8028p != null) {
                    dVarM8028p.mo8085b(c1525f2);
                }
                InterfaceC2146k interfaceC2146kM8036x = c1525f2.m8036x();
                r13.m82621n(c1525f2, interfaceC2146kM8036x);
                cVar2.f85809h = interfaceC1537rMo7990b;
                cVar2.f85810i = c1525f2;
                cVar2.f85811j = r13;
                cVar2.f85812k = interfaceC16420nM94113b;
                cVar2.f85815n = 2;
                Object objMo9126a = interfaceC2146kM8036x.mo9126a(cVar2);
                if (objMo9126a != objM10689f) {
                    interfaceC1537r2 = interfaceC1537rMo7990b;
                    obj = objMo9126a;
                    r11 = r13;
                    c1525f3 = c1525f2;
                    InterfaceC16420n interfaceC16420n2 = interfaceC16420nM94113b;
                    C2144i c2144i2 = (C2144i) obj;
                    r11.m82620m(c1525f3, c2144i2);
                    InterfaceC2018i interfaceC2018iM8027o2 = c1525f3.m8027o();
                    c1525f4 = c1525f3;
                    d dVar2 = new d(c1525f4, this, c2144i2, r11, interfaceC16420n2, null);
                    cVar2.f85809h = interfaceC1537r2;
                    cVar2.f85810i = c1525f4;
                    cVar2.f85811j = r11;
                    cVar2.f85812k = null;
                    cVar2.f85815n = 3;
                    objM97842g = C20842g.m97842g(interfaceC2018iM8027o2, dVar2, cVar2);
                    if (objM97842g != objM10689f) {
                        r12 = r11;
                        interfaceC1537r3 = interfaceC1537r2;
                        c1525f5 = c1525f4;
                        obj = objM97842g;
                        interfaceC1531l = (InterfaceC1531l) obj;
                        if (interfaceC1531l instanceof C1540u) {
                            m82663k((C1540u) interfaceC1531l, c1525f5.m8037y(), r12);
                        } else {
                            if (interfaceC1531l instanceof C1524e) {
                                throw new C20230l();
                            }
                            m82662j((C1524e) interfaceC1531l, c1525f5.m8037y(), r12);
                        }
                        interfaceC1537r3.mo8116d();
                        return interfaceC1531l;
                    }
                }
                return objM10689f;
            } catch (Throwable th7) {
                th = th7;
                r14 = c1525f2;
                r15 = interfaceC1537rMo7990b;
                if (!(th instanceof CancellationException)) {
                    m82661i(r14, r13);
                    throw th;
                }
                C1524e c1524eM73634c4 = C13882f0.m73634c(r14, th);
                m82662j(c1524eM73634c4, r14.m8037y(), r13);
                r15.mo8116d();
                return c1524eM73634c4;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    /* JADX INFO: renamed from: h */
    public final a m82660h() {
        return this.f85794a;
    }

    /* JADX INFO: renamed from: i */
    public final void m82661i(C1525f c1525f, AbstractC16415j abstractC16415j) {
        this.f85794a.m82669f();
        abstractC16415j.mo8084a(c1525f);
        C1525f.d dVarM8028p = c1525f.m8028p();
        if (dVarM8028p != null) {
            dVarM8028p.mo8084a(c1525f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    /* JADX INFO: renamed from: j */
    public final void m82662j(C1524e c1524e, InterfaceC13022c interfaceC13022c, AbstractC16415j abstractC16415j) {
        C1525f request = c1524e.getRequest();
        this.f85794a.m82669f();
        if (interfaceC13022c instanceof InterfaceC13587e) {
            InterfaceC13586d interfaceC13586dMo72697a = C1530k.m8111o(c1524e.getRequest()).mo72697a((InterfaceC13587e) interfaceC13022c, c1524e);
            if (interfaceC13586dMo72697a instanceof C13585c) {
                interfaceC13022c.mo70167d(c1524e.getImage());
            } else {
                abstractC16415j.m82625r(c1524e.getRequest(), interfaceC13586dMo72697a);
                interfaceC13586dMo72697a.mo72696a();
                abstractC16415j.m82624q(c1524e.getRequest(), interfaceC13586dMo72697a);
            }
        } else if (interfaceC13022c != null) {
            interfaceC13022c.mo70167d(c1524e.getImage());
        }
        abstractC16415j.mo8086c(request, c1524e);
        C1525f.d dVarM8028p = request.m8028p();
        if (dVarM8028p != null) {
            dVarM8028p.mo8086c(request, c1524e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    /* JADX INFO: renamed from: k */
    public final void m82663k(C1540u c1540u, InterfaceC13022c interfaceC13022c, AbstractC16415j abstractC16415j) {
        C1525f request = c1540u.getRequest();
        c1540u.m8133a();
        this.f85794a.m82669f();
        if (interfaceC13022c instanceof InterfaceC13587e) {
            InterfaceC13586d interfaceC13586dMo72697a = C1530k.m8111o(c1540u.getRequest()).mo72697a((InterfaceC13587e) interfaceC13022c, c1540u);
            if (interfaceC13586dMo72697a instanceof C13585c) {
                interfaceC13022c.mo70165a(c1540u.getImage());
            } else {
                abstractC16415j.m82625r(c1540u.getRequest(), interfaceC13586dMo72697a);
                interfaceC13586dMo72697a.mo72696a();
                abstractC16415j.m82624q(c1540u.getRequest(), interfaceC13586dMo72697a);
            }
        } else if (interfaceC13022c != null) {
            interfaceC13022c.mo70165a(c1540u.getImage());
        }
        abstractC16415j.mo8087d(request, c1540u);
        C1525f.d dVarM8028p = request.m8028p();
        if (dVarM8028p != null) {
            dVarM8028p.mo8087d(request, c1540u);
        }
    }
}
