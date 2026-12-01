package p035bp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15523q;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16572q;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20220e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.InterfaceC20820b2;

/* JADX INFO: renamed from: bp.o */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2048o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: bp.o$a */
    public static final class a<T> implements InterfaceC2026d<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d f9370a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16572q f9371b;

        /* JADX INFO: renamed from: bp.o$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", m71961f = "Errors.kt", m71962l = {109, 110}, m71963m = "collect")
        public static final class C21444a extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public /* synthetic */ Object f9372h;

            /* JADX INFO: renamed from: i */
            public int f9373i;

            /* JADX INFO: renamed from: k */
            public Object f9375k;

            /* JADX INFO: renamed from: l */
            public Object f9376l;

            public C21444a(InterfaceC2014e interfaceC2014e) {
                super(interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f9372h = obj;
                this.f9373i |= Integer.MIN_VALUE;
                return a.this.mo1397a(null, this);
            }
        }

        public a(InterfaceC2026d interfaceC2026d, InterfaceC16572q interfaceC16572q) {
            this.f9370a = interfaceC2026d;
            this.f9371b = interfaceC16572q;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
        
            if (r6 == r1) goto L24;
         */
        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object mo1397a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
            C21444a c21444a;
            a<T> aVar;
            if (interfaceC2014e instanceof C21444a) {
                c21444a = (C21444a) interfaceC2014e;
                int i10 = c21444a.f9373i;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c21444a.f9373i = i10 - Integer.MIN_VALUE;
                } else {
                    c21444a = new C21444a(interfaceC2014e);
                }
            } else {
                c21444a = new C21444a(interfaceC2014e);
            }
            Object objM8700f = c21444a.f9372h;
            Object objM10689f = C2524c.m10689f();
            int i11 = c21444a.f9373i;
            if (i11 != 0) {
                if (i11 == 1) {
                    interfaceC2028e = (InterfaceC2028e) c21444a.f9376l;
                    aVar = (a) c21444a.f9375k;
                    C20234p.m95621b(objM8700f);
                } else {
                    if (i11 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(objM8700f);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(objM8700f);
            InterfaceC2026d interfaceC2026d = this.f9370a;
            c21444a.f9375k = this;
            c21444a.f9376l = interfaceC2028e;
            c21444a.f9373i = 1;
            objM8700f = C2030f.m8700f(interfaceC2026d, interfaceC2028e, c21444a);
            if (objM8700f != objM10689f) {
                aVar = this;
            }
            return objM10689f;
            Throwable th2 = (Throwable) objM8700f;
            if (th2 != null) {
                InterfaceC16572q interfaceC16572q = aVar.f9371b;
                c21444a.f9375k = null;
                c21444a.f9376l = null;
                c21444a.f9373i = 2;
                C15523q.m79930c(6);
                Object objInvoke = interfaceC16572q.invoke(interfaceC2028e, th2, c21444a);
                C15523q.m79930c(7);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: bp.o$b */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", m71961f = "Errors.kt", m71962l = {152}, m71963m = "catchImpl")
    public static final class b<T> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f9377h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f9378i;

        /* JADX INFO: renamed from: j */
        public int f9379j;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f9378i = obj;
            this.f9379j |= Integer.MIN_VALUE;
            return C2030f.m8700f(null, null, this);
        }
    }

    /* JADX INFO: renamed from: bp.o$c */
    public static final class c<T> implements InterfaceC2028e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2028e<T> f9380a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C15510j0<Throwable> f9381b;

        /* JADX INFO: renamed from: bp.o$c$a */
        @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", m71961f = "Errors.kt", m71962l = {154}, m71963m = "emit")
        public static final class a extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public Object f9382h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f9383i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ c<T> f9384j;

            /* JADX INFO: renamed from: k */
            public int f9385k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(c<? super T> cVar, InterfaceC2014e<? super a> interfaceC2014e) {
                super(interfaceC2014e);
                this.f9384j = cVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f9383i = obj;
                this.f9385k |= Integer.MIN_VALUE;
                return this.f9384j.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC2028e<? super T> interfaceC2028e, C15510j0<Throwable> c15510j0) {
            this.f9380a = interfaceC2028e;
            this.f9381b = c15510j0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p035bp.InterfaceC2028e
        public final Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
            a aVar;
            c<T> cVar;
            if (interfaceC2014e instanceof a) {
                aVar = (a) interfaceC2014e;
                int i10 = aVar.f9385k;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f9385k = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, interfaceC2014e);
                }
            } else {
                aVar = new a(this, interfaceC2014e);
            }
            Object obj = aVar.f9383i;
            Object objM10689f = C2524c.m10689f();
            int i11 = aVar.f9385k;
            if (i11 != 0) {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cVar = (c) aVar.f9382h;
                try {
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    */
                /*
                    this = this;
                    boolean r0 = r6 instanceof p035bp.C2048o.c.a
                    if (r0 == 0) goto L13
                    r0 = r6
                    bp.o$c$a r0 = (p035bp.C2048o.c.a) r0
                    int r1 = r0.f9385k
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f9385k = r1
                    goto L18
                L13:
                    bp.o$c$a r0 = new bp.o$c$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f9383i
                    java.lang.Object r1 = co.C2524c.m10689f()
                    int r2 = r0.f9385k
                    r3 = 1
                    if (r2 == 0) goto L36
                    if (r2 != r3) goto L2f
                    java.lang.Object r5 = r0.f9382h
                    bp.o$c r5 = (p035bp.C2048o.c) r5
                    p739xn.C20234p.m95621b(r6)     // Catch: java.lang.Throwable -> L2d
                    goto L46
                L2d:
                    r6 = move-exception
                    goto L4b
                L2f:
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    p614rp.C18248r0.m88772a(r5)
                    r5 = 0
                    return r5
                L36:
                    p739xn.C20234p.m95621b(r6)
                    bp.e<T> r6 = r4.f9380a     // Catch: java.lang.Throwable -> L49
                    r0.f9382h = r4     // Catch: java.lang.Throwable -> L49
                    r0.f9385k = r3     // Catch: java.lang.Throwable -> L49
                    java.lang.Object r5 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L49
                    if (r5 != r1) goto L46
                    return r1
                L46:
                    xn.e0 r5 = p739xn.C20221e0.f100007a
                    return r5
                L49:
                    r6 = move-exception
                    r5 = r4
                L4b:
                    kotlin.jvm.internal.j0<java.lang.Throwable> r5 = r5.f9381b
                    r5.f83335a = r6
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: p035bp.C2048o.c.emit(java.lang.Object, bo.e):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: a */
        public static final <T> InterfaceC2026d<T> m8770a(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC16572q<? super InterfaceC2028e<? super T>, ? super Throwable, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16572q) {
            return new a(interfaceC2026d, interfaceC16572q);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX INFO: renamed from: b */
        public static final <T> Object m8771b(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super Throwable> interfaceC2014e) throws Throwable {
            b bVar;
            C15510j0 c15510j0;
            if (interfaceC2014e instanceof b) {
                bVar = (b) interfaceC2014e;
                int i10 = bVar.f9379j;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f9379j = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(interfaceC2014e);
                }
            } else {
                bVar = new b(interfaceC2014e);
            }
            Object obj = bVar.f9378i;
            Object objM10689f = C2524c.m10689f();
            int i11 = bVar.f9379j;
            if (i11 == 0) {
                C20234p.m95621b(obj);
                C15510j0 c15510j1 = new C15510j0();
                try {
                    InterfaceC2028e<? super Object> cVar = new c<>(interfaceC2028e, c15510j1);
                    bVar.f9377h = c15510j1;
                    bVar.f9379j = 1;
                    if (interfaceC2026d.mo1397a(cVar, bVar) == objM10689f) {
                        return objM10689f;
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    c15510j0 = c15510j1;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c15510j0 = (C15510j0) bVar.f9377h;
                try {
                    C20234p.m95621b(obj);
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            Throwable th4 = (Throwable) c15510j0.f83335a;
            if (m8773d(th, th4) || m8772c(th, bVar.getContext())) {
                throw th;
            }
            if (th4 == null) {
                return th;
            }
            if (th instanceof CancellationException) {
                C20220e.m95598a(th4, th);
                throw th4;
            }
            C20220e.m95598a(th, th4);
            throw th;
        }

        /* JADX INFO: renamed from: c */
        public static final boolean m8772c(Throwable th2, InterfaceC2018i interfaceC2018i) {
            InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) interfaceC2018i.mo6504j(InterfaceC20820b2.f102024q1);
            if (interfaceC20820b2 == null || !interfaceC20820b2.isCancelled()) {
                return false;
            }
            return m8773d(th2, interfaceC20820b2.mo76747F());
        }

        /* JADX INFO: renamed from: d */
        public static final boolean m8773d(Throwable th2, Throwable th3) {
            return th3 != null && C15526s.m79938b(th3, th2);
        }
    }
