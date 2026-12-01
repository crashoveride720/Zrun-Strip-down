package p035bp;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import com.jieli.jl_rcsp.constant.Command;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p020ap.EnumC1304a;
import p020ap.InterfaceC1311g;
import p267cp.AbstractC12885e;
import p290dp.C13185e0;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p508o6.C16666h;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20842g;
import p766yo.EnumC20885p0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import to.C18912h;

/* JADX INFO: renamed from: bp.s */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2054s {

    /* JADX INFO: renamed from: bp.s$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", m71961f = "Share.kt", m71962l = {210, Command.CMD_GET_EXTERNAL_FLASH_MSG, 215, 221}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9439h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC2033g0 f9440i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC2026d<T> f9441j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC2057v<T> f9442k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ T f9443l;

        /* JADX INFO: renamed from: bp.s$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", m71961f = "Share.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class C21445a extends AbstractC13442m implements InterfaceC16571p<Integer, InterfaceC2014e<? super Boolean>, Object> {

            /* JADX INFO: renamed from: h */
            public int f9444h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ int f9445i;

            public C21445a(InterfaceC2014e<? super C21445a> interfaceC2014e) {
                super(2, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                C21445a c21445a = new C21445a(interfaceC2014e);
                c21445a.f9445i = ((Number) obj).intValue();
                return c21445a;
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(Integer num, InterfaceC2014e<? super Boolean> interfaceC2014e) {
                return m8792j(num.intValue(), interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f9444h == 0) {
                    C20234p.m95621b(obj);
                    return C13431b.m71954a(this.f9445i > 0);
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }

            /* JADX INFO: renamed from: j */
            public final Object m8792j(int i10, InterfaceC2014e<? super Boolean> interfaceC2014e) {
                return ((C21445a) create(Integer.valueOf(i10), interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: bp.s$a$b */
        @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", m71961f = "Share.kt", m71962l = {223}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<EnumC2029e0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f9446h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f9447i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC2026d<T> f9448j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC2057v<T> f9449k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ T f9450l;

            /* JADX INFO: renamed from: bp.s$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C21446a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f9451a;

                static {
                    int[] iArr = new int[EnumC2029e0.values().length];
                    try {
                        iArr[EnumC2029e0.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC2029e0.STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC2029e0.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f9451a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC2057v<T> interfaceC2057v, T t10, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f9448j = interfaceC2026d;
                this.f9449k = interfaceC2057v;
                this.f9450l = t10;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                b bVar = new b(this.f9448j, this.f9449k, this.f9450l, interfaceC2014e);
                bVar.f9447i = obj;
                return bVar;
            }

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
            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f9446h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    int i11 = C21446a.f9451a[((EnumC2029e0) this.f9447i).ordinal()];
                    if (i11 == 1) {
                        InterfaceC2026d<T> interfaceC2026d = this.f9448j;
                        InterfaceC2021a0 interfaceC2021a0 = this.f9449k;
                        this.f9446h = 1;
                        if (interfaceC2026d.mo1397a(interfaceC2021a0, this) == objM10689f) {
                            return objM10689f;
                        }
                    } else if (i11 != 2) {
                        if (i11 != 3) {
                            C16666h.m83504a();
                            return null;
                        }
                        T t10 = this.f9450l;
                        C13185e0 c13185e0 = C2025c0.f9314a;
                        InterfaceC2057v<T> interfaceC2057v = this.f9449k;
                        if (t10 == c13185e0) {
                            interfaceC2057v.mo8669f();
                        } else {
                            C13431b.m71954a(interfaceC2057v.mo8667b(t10));
                        }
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

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(EnumC2029e0 enumC2029e0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(enumC2029e0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2033g0 interfaceC2033g0, InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC2057v<T> interfaceC2057v, T t10, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f9440i = interfaceC2033g0;
            this.f9441j = interfaceC2026d;
            this.f9442k = interfaceC2057v;
            this.f9443l = t10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new a(this.f9440i, this.f9441j, this.f9442k, this.f9443l, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
        
            if (r8.mo1397a(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
        
            if (r8.mo1397a(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0089, code lost:
        
            if (p035bp.C2030f.m8702h(r8, r1, r7) == r0) goto L28;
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
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f9439h;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        C20234p.m95621b(obj);
                        InterfaceC2026d<T> interfaceC2026d = this.f9441j;
                        InterfaceC2021a0 interfaceC2021a0 = this.f9442k;
                        this.f9439h = 3;
                    } else if (i10 != 3 && i10 != 4) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                C20234p.m95621b(obj);
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            InterfaceC2033g0 interfaceC2033g0 = this.f9440i;
            InterfaceC2033g0.a aVar = InterfaceC2033g0.f9327a;
            if (interfaceC2033g0 != aVar.m8726c()) {
                if (this.f9440i == aVar.m8727d()) {
                    InterfaceC2041k0<Integer> interfaceC2041k0M8804d = this.f9442k.m8804d();
                    C21445a c21445a = new C21445a(null);
                    this.f9439h = 2;
                    if (C2030f.m8714t(interfaceC2041k0M8804d, c21445a, this) != objM10689f) {
                        InterfaceC2026d<T> interfaceC2026d2 = this.f9441j;
                        InterfaceC2021a0 interfaceC2021a1 = this.f9442k;
                        this.f9439h = 3;
                    }
                } else {
                    InterfaceC2026d interfaceC2026dM8707m = C2030f.m8707m(this.f9440i.mo8723a(this.f9442k.m8804d()));
                    b bVar = new b(this.f9441j, this.f9442k, this.f9443l, null);
                    this.f9439h = 4;
                }
                return objM10689f;
            }
            InterfaceC2026d<T> interfaceC2026d3 = this.f9441j;
            InterfaceC2021a0 interfaceC2021a2 = this.f9442k;
            this.f9439h = 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC2021a0<T> m8787a(InterfaceC2057v<T> interfaceC2057v) {
        return new C2059x(interfaceC2057v, null);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC2041k0<T> m8788b(InterfaceC2058w<T> interfaceC2058w) {
        return new C2060y(interfaceC2058w, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX INFO: renamed from: c */
    public static final <T> C2031f0<T> m8789c(InterfaceC2026d<? extends T> interfaceC2026d, int i10) {
        AbstractC12885e abstractC12885e;
        InterfaceC2026d<T> interfaceC2026dMo8629k;
        int iM91892d = C18912h.m91892d(i10, InterfaceC1311g.f6198f1.m7099a()) - i10;
        if (!(interfaceC2026d instanceof AbstractC12885e) || (interfaceC2026dMo8629k = (abstractC12885e = (AbstractC12885e) interfaceC2026d).mo8629k()) == null) {
            return new C2031f0<>(interfaceC2026d, iM91892d, EnumC1304a.SUSPEND, C2019j.f9277a);
        }
        int i11 = abstractC12885e.f73076b;
        if (i11 != -3 && i11 != -2 && i11 != 0) {
            iM91892d = i11;
        } else if (abstractC12885e.f73077c == EnumC1304a.SUSPEND) {
            if (i11 == 0) {
                iM91892d = 0;
            }
        } else if (i10 == 0) {
            iM91892d = 1;
        } else {
            iM91892d = 0;
        }
        return new C2031f0<>(interfaceC2026dMo8629k, iM91892d, abstractC12885e.f73077c, abstractC12885e.f73075a);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC20820b2 m8790d(InterfaceC20877n0 interfaceC20877n0, InterfaceC2018i interfaceC2018i, InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC2057v<T> interfaceC2057v, InterfaceC2033g0 interfaceC2033g0, T t10) {
        return C20842g.m97838c(interfaceC20877n0, interfaceC2018i, C15526s.m79938b(interfaceC2033g0, InterfaceC2033g0.f9327a.m8726c()) ? EnumC20885p0.DEFAULT : EnumC20885p0.UNDISPATCHED, new a(interfaceC2033g0, interfaceC2026d, interfaceC2057v, t10, null));
    }

    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC2041k0<T> m8791e(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC20877n0 interfaceC20877n0, InterfaceC2033g0 interfaceC2033g0, T t10) {
        C2031f0 c2031f0M8789c = m8789c(interfaceC2026d, 1);
        InterfaceC2058w interfaceC2058wM8759a = C2045m0.m8759a(t10);
        return new C2060y(interfaceC2058wM8759a, m8790d(interfaceC20877n0, c2031f0M8789c.f9325d, c2031f0M8789c.f9322a, interfaceC2058wM8759a, interfaceC2033g0, t10));
    }
}
