package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import kotlin.jvm.internal.C15523q;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: bp.t */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2055t {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: bp.t$a */
    public static final class a<T> implements InterfaceC2026d<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d f9452a;

        /* JADX INFO: renamed from: bp.t$a$a, reason: collision with other inner class name */
        public static final class C21447a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2028e f9453a;

            /* JADX INFO: renamed from: bp.t$a$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", m71961f = "Transform.kt", m71962l = {50}, m71963m = "emit")
            public static final class C21448a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public /* synthetic */ Object f9454h;

                /* JADX INFO: renamed from: i */
                public int f9455i;

                public C21448a(InterfaceC2014e interfaceC2014e) {
                    super(interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f9454h = obj;
                    this.f9455i |= Integer.MIN_VALUE;
                    return C21447a.this.emit(null, this);
                }
            }

            public C21447a(InterfaceC2028e interfaceC2028e) {
                this.f9453a = interfaceC2028e;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p035bp.InterfaceC2028e
            public final Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                C21448a c21448a;
                if (interfaceC2014e instanceof C21448a) {
                    c21448a = (C21448a) interfaceC2014e;
                    int i10 = c21448a.f9455i;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c21448a.f9455i = i10 - Integer.MIN_VALUE;
                    } else {
                        c21448a = new C21448a(interfaceC2014e);
                    }
                } else {
                    c21448a = new C21448a(interfaceC2014e);
                }
                Object obj = c21448a.f9454h;
                Object objM10689f = C2524c.m10689f();
                int i11 = c21448a.f9455i;
                if (i11 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2028e interfaceC2028e = this.f9453a;
                    if (t10 != null) {
                        c21448a.f9455i = 1;
                        if (interfaceC2028e.emit(t10, c21448a) == objM10689f) {
                            return objM10689f;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2026d interfaceC2026d) {
            this.f9452a = interfaceC2026d;
        }

        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e interfaceC2028e, InterfaceC2014e interfaceC2014e) {
            Object objMo1397a = this.f9452a.mo1397a(new C21447a(interfaceC2028e), interfaceC2014e);
            return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: bp.t$b */
    public static final class b<T> implements InterfaceC2026d<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d f9457a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16571p f9458b;

        /* JADX INFO: renamed from: bp.t$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2028e f9459a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC16571p f9460b;

            /* JADX INFO: renamed from: bp.t$b$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", m71961f = "Transform.kt", m71962l = {50, 51}, m71963m = "emit")
            public static final class C21449a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public /* synthetic */ Object f9461h;

                /* JADX INFO: renamed from: i */
                public int f9462i;

                /* JADX INFO: renamed from: k */
                public Object f9464k;

                /* JADX INFO: renamed from: l */
                public Object f9465l;

                public C21449a(InterfaceC2014e interfaceC2014e) {
                    super(interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f9461h = obj;
                    this.f9462i |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC2028e interfaceC2028e, InterfaceC16571p interfaceC16571p) {
                this.f9459a = interfaceC2028e;
                this.f9460b = interfaceC16571p;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
            
                if (r6.emit(r2, r0) == r1) goto L22;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p035bp.InterfaceC2028e
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                C21449a c21449a;
                Object obj;
                InterfaceC2028e interfaceC2028e;
                if (interfaceC2014e instanceof C21449a) {
                    c21449a = (C21449a) interfaceC2014e;
                    int i10 = c21449a.f9462i;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c21449a.f9462i = i10 - Integer.MIN_VALUE;
                    } else {
                        c21449a = new C21449a(interfaceC2014e);
                    }
                } else {
                    c21449a = new C21449a(interfaceC2014e);
                }
                Object obj2 = c21449a.f9461h;
                Object objM10689f = C2524c.m10689f();
                int i11 = c21449a.f9462i;
                if (i11 != 0) {
                    if (i11 == 1) {
                        InterfaceC2028e interfaceC2028e2 = (InterfaceC2028e) c21449a.f9465l;
                        obj = c21449a.f9464k;
                        C20234p.m95621b(obj2);
                        interfaceC2028e = interfaceC2028e2;
                    } else {
                        if (i11 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj2);
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj2);
                InterfaceC2028e interfaceC2028e3 = this.f9459a;
                InterfaceC16571p interfaceC16571p = this.f9460b;
                c21449a.f9464k = t10;
                c21449a.f9465l = interfaceC2028e3;
                c21449a.f9462i = 1;
                C15523q.m79930c(6);
                Object objInvoke = interfaceC16571p.invoke(t10, c21449a);
                C15523q.m79930c(7);
                if (objInvoke != objM10689f) {
                    obj = t10;
                    interfaceC2028e = interfaceC2028e3;
                }
                return objM10689f;
                c21449a.f9464k = null;
                c21449a.f9465l = null;
                c21449a.f9462i = 2;
            }
        }

        public b(InterfaceC2026d interfaceC2026d, InterfaceC16571p interfaceC16571p) {
            this.f9457a = interfaceC2026d;
            this.f9458b = interfaceC16571p;
        }

        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e interfaceC2028e, InterfaceC2014e interfaceC2014e) {
            Object objMo1397a = this.f9457a.mo1397a(new a(interfaceC2028e, this.f9458b), interfaceC2014e);
            return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC2026d<T> m8794a(InterfaceC2026d<? extends T> interfaceC2026d) {
        return new a(interfaceC2026d);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC2026d<T> m8795b(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC16571p<? super T, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p) {
        return new b(interfaceC2026d, interfaceC16571p);
    }
}
