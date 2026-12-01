package p267cp;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import java.util.concurrent.atomic.AtomicInteger;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p020ap.InterfaceC1311g;
import p020ap.InterfaceC1328x;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20781f0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: cp.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C12892l {

    /* JADX INFO: renamed from: cp.l$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", m71961f = "Combine.kt", m71962l = {51, PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER, PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f73112h;

        /* JADX INFO: renamed from: i */
        public Object f73113i;

        /* JADX INFO: renamed from: j */
        public int f73114j;

        /* JADX INFO: renamed from: k */
        public int f73115k;

        /* JADX INFO: renamed from: l */
        public int f73116l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f73117m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ InterfaceC2026d<T>[] f73118n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ InterfaceC16556a<T[]> f73119o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ InterfaceC16572q<InterfaceC2028e<? super R>, T[], InterfaceC2014e<? super C20221e0>, Object> f73120p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ InterfaceC2028e<R> f73121q;

        /* JADX INFO: renamed from: cp.l$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", m71961f = "Combine.kt", m71962l = {28}, m71963m = "invokeSuspend")
        public static final class C21697a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f73122h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC2026d<T>[] f73123i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f73124j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ AtomicInteger f73125k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC1311g<C20781f0<Object>> f73126l;

            /* JADX INFO: renamed from: cp.l$a$a$a, reason: collision with other inner class name */
            public static final class C21698a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC1311g<C20781f0<Object>> f73127a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f73128b;

                /* JADX INFO: renamed from: cp.l$a$a$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", m71961f = "Combine.kt", m71962l = {29, 30}, m71963m = "emit")
                public static final class C21699a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f73129h;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ C21698a<T> f73130i;

                    /* JADX INFO: renamed from: j */
                    public int f73131j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C21699a(C21698a<? super T> c21698a, InterfaceC2014e<? super C21699a> interfaceC2014e) {
                        super(interfaceC2014e);
                        this.f73130i = c21698a;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f73129h = obj;
                        this.f73131j |= Integer.MIN_VALUE;
                        return this.f73130i.emit(null, this);
                    }
                }

                public C21698a(InterfaceC1311g<C20781f0<Object>> interfaceC1311g, int i10) {
                    this.f73127a = interfaceC1311g;
                    this.f73128b = i10;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
                
                    if (p766yo.C20871l3.m97980a(r0) == r1) goto L21;
                 */
                @Override // p035bp.InterfaceC2028e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                    C21699a c21699a;
                    if (interfaceC2014e instanceof C21699a) {
                        c21699a = (C21699a) interfaceC2014e;
                        int i10 = c21699a.f73131j;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21699a.f73131j = i10 - Integer.MIN_VALUE;
                        } else {
                            c21699a = new C21699a(this, interfaceC2014e);
                        }
                    } else {
                        c21699a = new C21699a(this, interfaceC2014e);
                    }
                    Object obj = c21699a.f73129h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21699a.f73131j;
                    if (i11 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC1311g<C20781f0<Object>> interfaceC1311g = this.f73127a;
                        C20781f0<Object> c20781f0 = new C20781f0<>(this.f73128b, t10);
                        c21699a.f73131j = 1;
                        if (interfaceC1311g.mo7048t(c20781f0, c21699a) != objM10689f) {
                        }
                        return objM10689f;
                    }
                    if (i11 == 1) {
                        C20234p.m95621b(obj);
                    } else {
                        if (i11 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                    c21699a.f73131j = 2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C21697a(InterfaceC2026d<? extends T>[] interfaceC2026dArr, int i10, AtomicInteger atomicInteger, InterfaceC1311g<C20781f0<Object>> interfaceC1311g, InterfaceC2014e<? super C21697a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f73123i = interfaceC2026dArr;
                this.f73124j = i10;
                this.f73125k = atomicInteger;
                this.f73126l = interfaceC1311g;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new C21697a(this.f73123i, this.f73124j, this.f73125k, this.f73126l, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((C21697a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f73122h;
                try {
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2026d[] interfaceC2026dArr = this.f73123i;
                        int i11 = this.f73124j;
                        InterfaceC2026d interfaceC2026d = interfaceC2026dArr[i11];
                        C21698a c21698a = new C21698a(this.f73126l, i11);
                        this.f73122h = 1;
                        if (interfaceC2026d.mo1397a(c21698a, this) == objM10689f) {
                            return objM10689f;
                        }
                    } else {
                        if (i10 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    if (this.f73125k.decrementAndGet() == 0) {
                        InterfaceC1328x.a.m7147a(this.f73126l, null, 1, null);
                    }
                    return C20221e0.f100007a;
                } catch (Throwable th2) {
                    if (this.f73125k.decrementAndGet() == 0) {
                        InterfaceC1328x.a.m7147a(this.f73126l, null, 1, null);
                    }
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2026d<? extends T>[] interfaceC2026dArr, InterfaceC16556a<T[]> interfaceC16556a, InterfaceC16572q<? super InterfaceC2028e<? super R>, ? super T[], ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16572q, InterfaceC2028e<? super R> interfaceC2028e, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73118n = interfaceC2026dArr;
            this.f73119o = interfaceC16556a;
            this.f73120p = interfaceC16572q;
            this.f73121q = interfaceC2028e;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = new a(this.f73118n, this.f73119o, this.f73120p, this.f73121q, interfaceC2014e);
            aVar.f73117m = obj;
            return aVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:35:0x00e5 A[EDGE_INSN: B:35:0x00e5->B:44:0x0128 BREAK  A[LOOP:0: B:28:0x00c0->B:47:?]] */
        /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:38:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:41:0x0108  */
        /* JADX WARN: Code duplicated, block: B:46:0x00e5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:0: B:28:0x00c0->B:47:?, LOOP_END, SYNTHETIC] */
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
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0105 -> B:44:0x0128). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0125 -> B:44:0x0128). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:41:0x0108
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 303
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p267cp.C12892l.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <R, T> Object m69731a(InterfaceC2028e<? super R> interfaceC2028e, InterfaceC2026d<? extends T>[] interfaceC2026dArr, InterfaceC16556a<T[]> interfaceC16556a, InterfaceC16572q<? super InterfaceC2028e<? super R>, ? super T[], ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16572q, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM69733a = C12895o.m69733a(new a(interfaceC2026dArr, interfaceC16556a, interfaceC16572q, interfaceC2028e, null), interfaceC2014e);
        return objM69733a == C2524c.m10689f() ? objM69733a : C20221e0.f100007a;
    }
}
