package p267cp;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p020ap.EnumC1304a;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.EnumC20885p0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: cp.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C12889i<T, R> extends AbstractC12887g<T, R> {

    /* JADX INFO: renamed from: e */
    public final InterfaceC16572q<InterfaceC2028e<? super R>, T, InterfaceC2014e<? super C20221e0>, Object> f73089e;

    /* JADX INFO: renamed from: cp.i$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", m71961f = "Merge.kt", m71962l = {23}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73090h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f73091i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C12889i<T, R> f73092j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC2028e<R> f73093k;

        /* JADX INFO: renamed from: cp.i$a$a, reason: collision with other inner class name */
        public static final class C21695a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C15510j0<InterfaceC20820b2> f73094a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC20877n0 f73095b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C12889i<T, R> f73096c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC2028e<R> f73097d;

            /* JADX INFO: renamed from: cp.i$a$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", m71961f = "Merge.kt", m71962l = {30}, m71963m = "invokeSuspend")
            public static final class C21696a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f73098h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C12889i<T, R> f73099i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC2028e<R> f73100j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ T f73101k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C21696a(C12889i<T, R> c12889i, InterfaceC2028e<? super R> interfaceC2028e, T t10, InterfaceC2014e<? super C21696a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f73099i = c12889i;
                    this.f73100j = interfaceC2028e;
                    this.f73101k = t10;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21696a(this.f73099i, this.f73100j, this.f73101k, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21696a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f73098h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC16572q interfaceC16572q = this.f73099i.f73089e;
                        InterfaceC2028e<R> interfaceC2028e = this.f73100j;
                        T t10 = this.f73101k;
                        this.f73098h = 1;
                        if (interfaceC16572q.invoke(interfaceC2028e, t10, this) == objM10689f) {
                            return objM10689f;
                        }
                    } else {
                        if (i10 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX INFO: renamed from: cp.i$a$a$b */
            @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", m71961f = "Merge.kt", m71962l = {26}, m71963m = "emit")
            public static final class b extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public Object f73102h;

                /* JADX INFO: renamed from: i */
                public Object f73103i;

                /* JADX INFO: renamed from: j */
                public Object f73104j;

                /* JADX INFO: renamed from: k */
                public /* synthetic */ Object f73105k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ C21695a<T> f73106l;

                /* JADX INFO: renamed from: m */
                public int f73107m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(C21695a<? super T> c21695a, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f73106l = c21695a;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f73105k = obj;
                    this.f73107m |= Integer.MIN_VALUE;
                    return this.f73106l.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C21695a(C15510j0<InterfaceC20820b2> c15510j0, InterfaceC20877n0 interfaceC20877n0, C12889i<T, R> c12889i, InterfaceC2028e<? super R> interfaceC2028e) {
                this.f73094a = c15510j0;
                this.f73095b = interfaceC20877n0;
                this.f73096c = c12889i;
                this.f73097d = interfaceC2028e;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p035bp.InterfaceC2028e
            public final Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                b bVar;
                C21695a<T> c21695a;
                if (interfaceC2014e instanceof b) {
                    bVar = (b) interfaceC2014e;
                    int i10 = bVar.f73107m;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar.f73107m = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, interfaceC2014e);
                    }
                } else {
                    bVar = new b(this, interfaceC2014e);
                }
                Object obj = bVar.f73105k;
                Object objM10689f = C2524c.m10689f();
                int i11 = bVar.f73107m;
                if (i11 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC20820b2 interfaceC20820b2 = this.f73094a.f83335a;
                    if (interfaceC20820b2 != null) {
                        interfaceC20820b2.mo7028e(new C12891k());
                        bVar.f73102h = this;
                        bVar.f73103i = t10;
                        bVar.f73104j = interfaceC20820b2;
                        bVar.f73107m = 1;
                        if (interfaceC20820b2.mo76746D(bVar) == objM10689f) {
                            return objM10689f;
                        }
                    }
                    c21695a = this;
                } else {
                    if (i11 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    t10 = (T) bVar.f73103i;
                    c21695a = (C21695a) bVar.f73102h;
                    C20234p.m95621b(obj);
                }
                c21695a.f73094a.f83335a = (T) C20852i.m97865d(c21695a.f73095b, null, EnumC20885p0.UNDISPATCHED, new C21696a(c21695a.f73096c, c21695a.f73097d, t10, null), 1, null);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C12889i<T, R> c12889i, InterfaceC2028e<? super R> interfaceC2028e, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73092j = c12889i;
            this.f73093k = interfaceC2028e;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = new a(this.f73092j, this.f73093k, interfaceC2014e);
            aVar.f73091i = obj;
            return aVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type bo.e to cp.i$a for r7v1 'this'  bo.e
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r7.f73090h
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Lf
                p739xn.C20234p.m95621b(r8)
                goto L36
            Lf:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r8)
                r8 = 0
                return r8
            L16:
                p739xn.C20234p.m95621b(r8)
                java.lang.Object r8 = r7.f73091i
                yo.n0 r8 = (p766yo.InterfaceC20877n0) r8
                kotlin.jvm.internal.j0 r1 = new kotlin.jvm.internal.j0
                r1.<init>()
                cp.i<T, R> r3 = r7.f73092j
                bp.d<S> r4 = r3.f73085d
                cp.i$a$a r5 = new cp.i$a$a
                bp.e<R> r6 = r7.f73093k
                r5.<init>(r1, r8, r3, r6)
                r7.f73090h = r2
                java.lang.Object r8 = r4.mo1397a(r5, r7)
                if (r8 != r0) goto L36
                return r0
            L36:
                xn.e0 r8 = p739xn.C20221e0.f100007a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: p267cp.C12889i.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ C12889i(InterfaceC16572q interfaceC16572q, InterfaceC2026d interfaceC2026d, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a, int i11, C15509j c15509j) {
        this(interfaceC16572q, interfaceC2026d, (i11 & 4) != 0 ? C2019j.f9277a : interfaceC2018i, (i11 & 8) != 0 ? -2 : i10, (i11 & 16) != 0 ? EnumC1304a.SUSPEND : enumC1304a);
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: j */
    public AbstractC12885e<R> mo8628j(InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        return new C12889i(this.f73089e, this.f73085d, interfaceC2018i, i10, enumC1304a);
    }

    @Override // p267cp.AbstractC12887g
    /* JADX INFO: renamed from: r */
    public Object mo69728r(InterfaceC2028e<? super R> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM98021e = C20881o0.m98021e(new a(this, interfaceC2028e, null), interfaceC2014e);
        return objM98021e == C2524c.m10689f() ? objM98021e : C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12889i(InterfaceC16572q<? super InterfaceC2028e<? super R>, ? super T, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16572q, InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        super(interfaceC2026d, interfaceC2018i, i10, enumC1304a);
        this.f73089e = interfaceC16572q;
    }
}
