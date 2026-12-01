package p346g5;

import android.database.SQLException;
import androidx.room.InterfaceC1225u0;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import kotlin.jvm.internal.C15510j0;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p323f5.C13575d;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15634c;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p713wo.C19779a;
import p713wo.C19781c;
import p713wo.EnumC19782d;
import p739xn.C20220e;
import p739xn.C20221e0;
import p739xn.C20224g;
import p739xn.C20234p;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: g5.h */
/* JADX INFO: loaded from: classes.dex */
public final class C13858h implements InterfaceC13853c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15634c f77040a;

    /* JADX INFO: renamed from: b */
    public final C13865o f77041b;

    /* JADX INFO: renamed from: c */
    public final C13865o f77042c;

    /* JADX INFO: renamed from: d */
    public final C13852b f77043d;

    /* JADX INFO: renamed from: e */
    public final ThreadLocal<C13866p> f77044e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f77045f;

    /* JADX INFO: renamed from: g */
    public long f77046g;

    /* JADX INFO: renamed from: h */
    public int f77047h;

    /* JADX INFO: renamed from: g5.h$a */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.ConnectionPoolImpl", m71961f = "ConnectionPoolImpl.kt", m71962l = {131, 135, 154, 159}, m71963m = "useConnection")
    public static final class a<R> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public boolean f77048h;

        /* JADX INFO: renamed from: i */
        public Object f77049i;

        /* JADX INFO: renamed from: j */
        public Object f77050j;

        /* JADX INFO: renamed from: k */
        public Object f77051k;

        /* JADX INFO: renamed from: l */
        public Object f77052l;

        /* JADX INFO: renamed from: m */
        public Object f77053m;

        /* JADX INFO: renamed from: n */
        public Object f77054n;

        /* JADX INFO: renamed from: o */
        public /* synthetic */ Object f77055o;

        /* JADX INFO: renamed from: q */
        public int f77057q;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f77055o = obj;
            this.f77057q |= Integer.MIN_VALUE;
            return C13858h.this.mo73545i1(false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: g5.h$b */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$2", m71961f = "ConnectionPoolImpl.kt", m71962l = {132}, m71963m = "invokeSuspend")
    public static final class b<R> extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super R>, Object> {

        /* JADX INFO: renamed from: h */
        public int f77058h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super R>, Object> f77059i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C13866p f77060j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC16571p<? super InterfaceC1225u0, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, C13866p c13866p, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f77059i = interfaceC16571p;
            this.f77060j = c13866p;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f77059i, this.f77060j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super R> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f77058h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super R>, Object> interfaceC16571p = this.f77059i;
            C13866p c13866p = this.f77060j;
            this.f77058h = 1;
            Object objInvoke = interfaceC16571p.invoke(c13866p, this);
            return objInvoke == objM10689f ? objM10689f : objInvoke;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: g5.h$c */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$4", m71961f = "ConnectionPoolImpl.kt", m71962l = {159}, m71963m = "invokeSuspend")
    public static final class c<R> extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super R>, Object> {

        /* JADX INFO: renamed from: h */
        public int f77061h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super R>, Object> f77062i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C15510j0<C13866p> f77063j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC16571p<? super InterfaceC1225u0, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, C15510j0<C13866p> c15510j0, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f77062i = interfaceC16571p;
            this.f77063j = c15510j0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new c(this.f77062i, this.f77063j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super R> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to g5.h$c<R> for r3v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r3.f77061h
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Lf
                p739xn.C20234p.m95621b(r4)
                return r4
            Lf:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r4)
                r4 = 0
                return r4
            L16:
                p739xn.C20234p.m95621b(r4)
                no.p<androidx.room.u0, bo.e<? super R>, java.lang.Object> r4 = r3.f77062i
                kotlin.jvm.internal.j0<g5.p> r1 = r3.f77063j
                T r1 = r1.f83335a
                r3.f77061h = r2
                java.lang.Object r4 = r4.invoke(r1, r3)
                if (r4 != r0) goto L28
                return r0
            L28:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p346g5.C13858h.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C13858h(final InterfaceC15634c interfaceC15634c, final String str, int i10, int i11, int i12) {
        interfaceC15634c.getClass();
        str.getClass();
        this.f77043d = new C13852b();
        this.f77044e = new ThreadLocal<>();
        C19779a.a aVar = C19779a.f98543b;
        this.f77046g = C19781c.m94383s(30, EnumC19782d.SECONDS);
        this.f77047h = 2;
        if (i10 <= 0) {
            C16412h0.m82600a("Maximum number of readers must be greater than 0");
            throw null;
        }
        if (i11 <= 0) {
            C16412h0.m82600a("Maximum number of writers must be greater than 0");
            throw null;
        }
        this.f77040a = interfaceC15634c;
        this.f77041b = new C13865o(i10, new InterfaceC16556a() { // from class: g5.d
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C13858h.m73548d(interfaceC15634c, str);
            }
        }, i12);
        this.f77042c = new C13865o(i11, new InterfaceC16556a() { // from class: g5.e
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C13858h.m73549e(interfaceC15634c, str);
            }
        }, i12);
    }

    /* JADX INFO: renamed from: c */
    public static C20221e0 m73547c(C13858h c13858h, boolean z10) {
        c13858h.m73552k(z10);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC15633b m73548d(InterfaceC15634c interfaceC15634c, String str) throws Exception {
        InterfaceC15633b interfaceC15633bMo6436a = interfaceC15634c.mo6436a(str);
        C15632a.m80246a(interfaceC15633bMo6436a, "PRAGMA query_only = 1");
        return interfaceC15633bMo6436a;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC15633b m73549e(InterfaceC15634c interfaceC15634c, String str) {
        return interfaceC15634c.mo6436a(str);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC15633b m73550g(InterfaceC15634c interfaceC15634c, String str) {
        return interfaceC15634c.mo6436a(str);
    }

    @Override // p346g5.InterfaceC13853c, java.lang.AutoCloseable
    public void close() {
        if (this.f77045f) {
            return;
        }
        this.f77045f = true;
        this.f77041b.m73586c();
        this.f77042c.m73586c();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0139 A[Catch: all -> 0x0173, TRY_LEAVE, TryCatch #0 {all -> 0x0173, blocks: (B:64:0x011e, B:69:0x012e, B:71:0x0139, B:81:0x0177, B:82:0x017e), top: B:96:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177 A[Catch: all -> 0x0173, TRY_ENTER, TryCatch #0 {all -> 0x0173, blocks: (B:64:0x011e, B:69:0x012e, B:71:0x0139, B:81:0x0177, B:82:0x017e), top: B:96:0x011e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, g5.p] */
    @Override // p346g5.InterfaceC13853c
    /* JADX INFO: renamed from: i1 */
    public <R> Object mo73545i1(boolean z10, InterfaceC16571p<? super InterfaceC1225u0, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super R> interfaceC2014e) throws Exception {
        a aVar;
        C15510j0 c15510j0;
        Throwable th2;
        C13865o c13865o;
        InterfaceC2018i context;
        InterfaceC16571p<? super InterfaceC1225u0, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p2;
        C13852b c13852b;
        C13865o c13865o2;
        C15510j0 c15510j1;
        T t10;
        C15510j0 c15510j2;
        C13866p c13866p;
        final boolean z11 = z10;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f77057q;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f77057q = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object objM97842g = aVar.f77055o;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f77057q;
        boolean z12 = true;
        if (i11 != 0) {
            if (i11 == 1) {
                C20234p.m95621b(objM97842g);
                return objM97842g;
            }
            if (i11 == 2) {
                C20234p.m95621b(objM97842g);
                return objM97842g;
            }
            if (i11 == 3) {
                z11 = aVar.f77048h;
                c13852b = (C13852b) aVar.f77054n;
                C15510j0 c15510j3 = (C15510j0) aVar.f77053m;
                InterfaceC2018i interfaceC2018i = (InterfaceC2018i) aVar.f77052l;
                C15510j0 c15510j4 = (C15510j0) aVar.f77051k;
                c13865o2 = (C13865o) aVar.f77050j;
                interfaceC16571p2 = (InterfaceC16571p) aVar.f77049i;
                try {
                    C20234p.m95621b(objM97842g);
                    c15510j1 = c15510j3;
                    c15510j0 = c15510j4;
                    context = interfaceC2018i;
                    try {
                        C13860j c13860jM73559j = ((C13860j) objM97842g).m73559j(context);
                        if (this.f77041b != this.f77042c || !z11) {
                            z12 = false;
                        }
                        c15510j1.f83335a = new C13866p(c13852b, c13860jM73559j, z12);
                        t10 = c15510j0.f83335a;
                        if (t10 != 0) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        InterfaceC2018i interfaceC2018iM73551j = m73551j((C13866p) t10);
                        c cVar = new c(interfaceC16571p2, c15510j0, null);
                        aVar.f77049i = c13865o2;
                        aVar.f77050j = c15510j0;
                        aVar.f77051k = null;
                        aVar.f77052l = null;
                        aVar.f77053m = null;
                        aVar.f77054n = null;
                        aVar.f77057q = 4;
                        objM97842g = C20842g.m97842g(interfaceC2018iM73551j, cVar, aVar);
                        if (objM97842g != objM10689f) {
                            c15510j2 = c15510j0;
                            c13865o = c13865o2;
                        }
                        return objM10689f;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c13865o = c13865o2;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    c15510j0 = c15510j4;
                    c13865o = c13865o2;
                    throw th2;
                }
            }
            if (i11 != 4) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c15510j2 = (C15510j0) aVar.f77050j;
            c13865o = (C13865o) aVar.f77049i;
            try {
                C20234p.m95621b(objM97842g);
            } catch (Throwable th5) {
                c15510j0 = c15510j2;
                th2 = th5;
            }
            c13866p = (C13866p) c15510j2.f83335a;
            if (c13866p != null) {
                c13866p.m73600n();
                c13866p.m73598l().m73560k();
                c13865o.m73588e(c13866p.m73598l());
            }
            return objM97842g;
        }
        C20234p.m95621b(objM97842g);
        if (this.f77045f) {
            C15632a.m80247b(21, "Connection pool is closed");
            C19620j0.m93943a();
            return null;
        }
        C13866p c13866pM73544a = this.f77044e.get();
        if (c13866pM73544a == null) {
            C13851a c13851a = (C13851a) aVar.getContext().mo6504j(this.f77043d);
            c13866pM73544a = c13851a != null ? c13851a.m73544a() : null;
        }
        if (c13866pM73544a == null) {
            C13865o c13865o3 = z11 ? this.f77041b : this.f77042c;
            c15510j0 = new C15510j0();
            try {
                context = aVar.getContext();
                C13852b c13852b2 = this.f77043d;
                long j10 = this.f77046g;
                InterfaceC16556a<C20221e0> interfaceC16556a = new InterfaceC16556a() { // from class: g5.f
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C13858h.m73547c(this.f77036a, z11);
                    }
                };
                aVar.f77049i = interfaceC16571p;
                aVar.f77050j = c13865o3;
                aVar.f77051k = c15510j0;
                aVar.f77052l = context;
                aVar.f77053m = c15510j0;
                aVar.f77054n = c13852b2;
                aVar.f77048h = z11;
                aVar.f77057q = 3;
                Object objM73585b = c13865o3.m73585b(j10, interfaceC16556a, aVar);
                if (objM73585b != objM10689f) {
                    interfaceC16571p2 = interfaceC16571p;
                    c13852b = c13852b2;
                    c13865o2 = c13865o3;
                    objM97842g = objM73585b;
                    c15510j1 = c15510j0;
                    C13860j c13860jM73559j2 = ((C13860j) objM97842g).m73559j(context);
                    if (this.f77041b != this.f77042c) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    c15510j1.f83335a = new C13866p(c13852b, c13860jM73559j2, z12);
                    t10 = c15510j0.f83335a;
                    if (t10 != 0) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    InterfaceC2018i interfaceC2018iM73551j2 = m73551j((C13866p) t10);
                    c cVar2 = new c(interfaceC16571p2, c15510j0, null);
                    aVar.f77049i = c13865o2;
                    aVar.f77050j = c15510j0;
                    aVar.f77051k = null;
                    aVar.f77052l = null;
                    aVar.f77053m = null;
                    aVar.f77054n = null;
                    aVar.f77057q = 4;
                    objM97842g = C20842g.m97842g(interfaceC2018iM73551j2, cVar2, aVar);
                    if (objM97842g != objM10689f) {
                        c15510j2 = c15510j0;
                        c13865o = c13865o2;
                        c13866p = (C13866p) c15510j2.f83335a;
                        if (c13866p != null) {
                            c13866p.m73600n();
                            c13866p.m73598l().m73560k();
                            c13865o.m73588e(c13866p.m73598l());
                        }
                        return objM97842g;
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                c13865o = c13865o3;
            }
        } else {
            if (!z11 && c13866pM73544a.m73599m()) {
                C15632a.m80247b(1, "Cannot upgrade connection from reader to writer");
                C19620j0.m93943a();
                return null;
            }
            if (aVar.getContext().mo6504j(this.f77043d) == null) {
                InterfaceC2018i interfaceC2018iM73551j3 = m73551j(c13866pM73544a);
                b bVar = new b(interfaceC16571p, c13866pM73544a, null);
                aVar.f77057q = 1;
                Object objM97842g2 = C20842g.m97842g(interfaceC2018iM73551j3, bVar, aVar);
                if (objM97842g2 != objM10689f) {
                    return objM97842g2;
                }
            } else {
                aVar.f77057q = 2;
                Object objInvoke = interfaceC16571p.invoke(c13866pM73544a, aVar);
                if (objInvoke != objM10689f) {
                    return objInvoke;
                }
            }
        }
        return objM10689f;
        try {
            throw th2;
        } catch (Throwable th7) {
            try {
                C13866p c13866p2 = (C13866p) c15510j0.f83335a;
                if (c13866p2 == null) {
                    throw th7;
                }
                c13866p2.m73600n();
                c13866p2.m73598l().m73560k();
                c13865o.m73588e(c13866p2.m73598l());
                throw th7;
            } catch (Throwable th8) {
                C20220e.m95598a(th2, th8);
                throw th7;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC2018i m73551j(C13866p c13866p) {
        return new C13851a(this.f77043d, c13866p).mo6503f1(C13575d.m72670a(this.f77044e, c13866p));
    }

    /* JADX INFO: renamed from: k */
    public final void m73552k(boolean z10) {
        String str = z10 ? "reader" : "writer";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Timed out attempting to acquire a " + str + " connection.");
        sb2.append("\n\nWriter pool:\n");
        this.f77042c.m73587d(sb2);
        sb2.append("Reader pool:");
        sb2.append('\n');
        this.f77041b.m73587d(sb2);
        try {
            C15632a.m80247b(5, sb2.toString());
            throw new C20224g();
        } catch (SQLException e10) {
            int i10 = this.f77047h;
            if (i10 == 1) {
                throw e10;
            }
            if (i10 != 2) {
                return;
            }
            e10.printStackTrace();
        }
    }

    public C13858h(final InterfaceC15634c interfaceC15634c, final String str, int i10) {
        interfaceC15634c.getClass();
        str.getClass();
        this.f77043d = new C13852b();
        this.f77044e = new ThreadLocal<>();
        C19779a.a aVar = C19779a.f98543b;
        this.f77046g = C19781c.m94383s(30, EnumC19782d.SECONDS);
        this.f77047h = 2;
        this.f77040a = interfaceC15634c;
        C13865o c13865o = new C13865o(1, new InterfaceC16556a() { // from class: g5.g
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C13858h.m73550g(interfaceC15634c, str);
            }
        }, i10);
        this.f77041b = c13865o;
        this.f77042c = c13865o;
    }
}
