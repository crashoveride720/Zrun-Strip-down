package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import kotlin.jvm.internal.C15504g0;
import kotlin.jvm.internal.C15506h0;
import no.InterfaceC16571p;
import p267cp.C12878a;
import p267cp.C12896p;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p614rp.C18254u0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: bp.p */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2050p {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: bp.p$a */
    public static final class a<T> implements InterfaceC2026d<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d f9386a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16571p f9387b;

        public a(InterfaceC2026d interfaceC2026d, InterfaceC16571p interfaceC16571p) {
            this.f9386a = interfaceC2026d;
            this.f9387b = interfaceC16571p;
        }

        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            Object objMo1397a = this.f9386a.mo1397a(new b(new C15504g0(), interfaceC2028e, this.f9387b), interfaceC2014e);
            return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: bp.p$b */
    public static final class b<T> implements InterfaceC2028e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15504g0 f9388a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC2028e<T> f9389b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16571p<T, InterfaceC2014e<? super Boolean>, Object> f9390c;

        /* JADX INFO: renamed from: bp.p$b$a */
        @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", m71961f = "Limit.kt", m71962l = {34, 35, 37}, m71963m = "emit")
        public static final class a extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public Object f9391h;

            /* JADX INFO: renamed from: i */
            public Object f9392i;

            /* JADX INFO: renamed from: j */
            public /* synthetic */ Object f9393j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ b<T> f9394k;

            /* JADX INFO: renamed from: l */
            public int f9395l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? super T> bVar, InterfaceC2014e<? super a> interfaceC2014e) {
                super(interfaceC2014e);
                this.f9394k = bVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f9393j = obj;
                this.f9395l |= Integer.MIN_VALUE;
                return this.f9394k.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(C15504g0 c15504g0, InterfaceC2028e<? super T> interfaceC2028e, InterfaceC16571p<? super T, ? super InterfaceC2014e<? super Boolean>, ? extends Object> interfaceC16571p) {
            this.f9388a = c15504g0;
            this.f9389b = interfaceC2028e;
            this.f9390c = interfaceC16571p;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0073  */
        /* JADX WARN: Code duplicated, block: B:36:0x008a  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p035bp.InterfaceC2028e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
            a aVar;
            b<T> bVar;
            if (interfaceC2014e instanceof a) {
                aVar = (a) interfaceC2014e;
                int i10 = aVar.f9395l;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f9395l = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, interfaceC2014e);
                }
            } else {
                aVar = new a(this, interfaceC2014e);
            }
            Object objInvoke = aVar.f9393j;
            Object objM10689f = C2524c.m10689f();
            int i11 = aVar.f9395l;
            if (i11 != 0) {
                if (i11 == 1) {
                    C20234p.m95621b(objInvoke);
                    return C20221e0.f100007a;
                }
                if (i11 == 2) {
                    t10 = (T) aVar.f9392i;
                    bVar = (b) aVar.f9391h;
                    C20234p.m95621b(objInvoke);
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return C20221e0.f100007a;
                    }
                    bVar.f9388a.f83328a = true;
                    InterfaceC2028e<T> interfaceC2028e = bVar.f9389b;
                    aVar.f9391h = null;
                    aVar.f9392i = null;
                    aVar.f9395l = 3;
                } else {
                    if (i11 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(objInvoke);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(objInvoke);
            if (this.f9388a.f83328a) {
                InterfaceC2028e<T> interfaceC2028e2 = this.f9389b;
                aVar.f9395l = 1;
            } else {
                InterfaceC16571p<T, InterfaceC2014e<? super Boolean>, Object> interfaceC16571p = this.f9390c;
                aVar.f9391h = this;
                aVar.f9392i = t10;
                aVar.f9395l = 2;
                objInvoke = interfaceC16571p.invoke(t10, aVar);
                if (objInvoke != objM10689f) {
                    bVar = this;
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return C20221e0.f100007a;
                    }
                    bVar.f9388a.f83328a = true;
                    InterfaceC2028e<T> interfaceC2028e3 = bVar.f9389b;
                    aVar.f9391h = null;
                    aVar.f9392i = null;
                    aVar.f9395l = 3;
                }
            }
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: bp.p$c */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__LimitKt", m71961f = "Limit.kt", m71962l = {71}, m71963m = "emitAbort$FlowKt__LimitKt")
    public static final class c<T> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f9396h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f9397i;

        /* JADX INFO: renamed from: j */
        public int f9398j;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f9397i = obj;
            this.f9398j |= Integer.MIN_VALUE;
            return C2050p.m8777c(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: bp.p$d */
    public static final class d<T> implements InterfaceC2026d<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d f9399a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f9400b;

        /* JADX INFO: renamed from: bp.p$d$a */
        @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", m71961f = "Limit.kt", m71962l = {112}, m71963m = "collect")
        public static final class a extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public /* synthetic */ Object f9401h;

            /* JADX INFO: renamed from: i */
            public int f9402i;

            /* JADX INFO: renamed from: k */
            public Object f9404k;

            public a(InterfaceC2014e interfaceC2014e) {
                super(interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f9401h = obj;
                this.f9402i |= Integer.MIN_VALUE;
                return d.this.mo1397a(null, this);
            }
        }

        public d(InterfaceC2026d interfaceC2026d, int i10) {
            this.f9399a = interfaceC2026d;
            this.f9400b = i10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
            a aVar;
            C12878a e10;
            Object obj;
            if (interfaceC2014e instanceof a) {
                aVar = (a) interfaceC2014e;
                int i10 = aVar.f9402i;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f9402i = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC2014e);
                }
            } else {
                aVar = new a(interfaceC2014e);
            }
            Object obj2 = aVar.f9401h;
            Object objM10689f = C2524c.m10689f();
            int i11 = aVar.f9402i;
            if (i11 == 0) {
                C20234p.m95621b(obj2);
                Object obj3 = new Object();
                C15506h0 c15506h0 = new C15506h0();
                try {
                    InterfaceC2026d interfaceC2026d = this.f9399a;
                    e eVar = new e(c15506h0, this.f9400b, interfaceC2028e, obj3);
                    aVar.f9404k = obj3;
                    aVar.f9402i = 1;
                    if (interfaceC2026d.mo1397a(eVar, aVar) == objM10689f) {
                        return objM10689f;
                    }
                } catch (C12878a e11) {
                    e10 = e11;
                    obj = obj3;
                    C12896p.m69734a(e10, obj);
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = aVar.f9404k;
                try {
                    C20234p.m95621b(obj2);
                } catch (C12878a e12) {
                    e10 = e12;
                    C12896p.m69734a(e10, obj);
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: bp.p$e */
    public static final class e<T> implements InterfaceC2028e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15506h0 f9405a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f9406b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC2028e<T> f9407c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Object f9408d;

        /* JADX INFO: renamed from: bp.p$e$a */
        @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", m71961f = "Limit.kt", m71962l = {59, 61}, m71963m = "emit")
        public static final class a extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public /* synthetic */ Object f9409h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ e<T> f9410i;

            /* JADX INFO: renamed from: j */
            public int f9411j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(e<? super T> eVar, InterfaceC2014e<? super a> interfaceC2014e) {
                super(interfaceC2014e);
                this.f9410i = eVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f9409h = obj;
                this.f9411j |= Integer.MIN_VALUE;
                return this.f9410i.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e(C15506h0 c15506h0, int i10, InterfaceC2028e<? super T> interfaceC2028e, Object obj) {
            this.f9405a = c15506h0;
            this.f9406b = i10;
            this.f9407c = interfaceC2028e;
            this.f9408d = obj;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
        
            if (r5.emit(r7, r0) == r1) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
        
            if (p035bp.C2050p.m8777c(r5, r7, r8, r0) == r1) goto L25;
         */
        @Override // p035bp.InterfaceC2028e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
            a aVar;
            if (interfaceC2014e instanceof a) {
                aVar = (a) interfaceC2014e;
                int i10 = aVar.f9411j;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f9411j = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, interfaceC2014e);
                }
            } else {
                aVar = new a(this, interfaceC2014e);
            }
            Object obj = aVar.f9409h;
            Object objM10689f = C2524c.m10689f();
            int i11 = aVar.f9411j;
            if (i11 != 0) {
                if (i11 == 1) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                if (i11 == 2) {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C15506h0 c15506h0 = this.f9405a;
            int i12 = c15506h0.f83332a + 1;
            c15506h0.f83332a = i12;
            int i13 = this.f9406b;
            InterfaceC2028e<T> interfaceC2028e = this.f9407c;
            if (i12 < i13) {
                aVar.f9411j = 1;
            } else {
                Object obj2 = this.f9408d;
                aVar.f9411j = 2;
            }
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC2026d<T> m8776b(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC16571p<? super T, ? super InterfaceC2014e<? super Boolean>, ? extends Object> interfaceC16571p) {
        return new a(interfaceC2026d, interfaceC16571p);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final <T> Object m8777c(InterfaceC2028e<? super T> interfaceC2028e, T t10, Object obj, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        c cVar;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i10 = cVar.f9398j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f9398j = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        Object obj2 = cVar.f9397i;
        Object objM10689f = C2524c.m10689f();
        int i11 = cVar.f9398j;
        if (i11 == 0) {
            C20234p.m95621b(obj2);
            cVar.f9396h = obj;
            cVar.f9398j = 1;
            if (interfaceC2028e.emit(t10, cVar) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = cVar.f9396h;
            C20234p.m95621b(obj2);
        }
        throw new C12878a(obj);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC2026d<T> m8778d(InterfaceC2026d<? extends T> interfaceC2026d, int i10) {
        if (i10 > 0) {
            return new d(interfaceC2026d, i10);
        }
        C18254u0.m88793a("Requested element count ", i10, " should be positive");
        return null;
    }
}
