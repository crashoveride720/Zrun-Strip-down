package p024b2;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: b2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1461e<T> {

    /* JADX INFO: renamed from: a */
    public static final a f6720a = new a(null);

    /* JADX INFO: renamed from: b2.e$a */
    public static final class a {

        /* JADX INFO: renamed from: b2.e$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", m71961f = "DataMigrationInitializer.kt", m71962l = {33}, m71963m = "invokeSuspend")
        public static final class C21432a extends AbstractC13442m implements InterfaceC16571p<InterfaceC1465i<T>, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f6721h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f6722i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<InterfaceC1460d<T>> f6723j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C21432a(List<? extends InterfaceC1460d<T>> list, InterfaceC2014e<? super C21432a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f6723j = list;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                C21432a c21432a = new C21432a(this.f6723j, interfaceC2014e);
                c21432a.f6722i = obj;
                return c21432a;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f6721h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC1465i interfaceC1465i = (InterfaceC1465i) this.f6722i;
                    a aVar = C1461e.f6720a;
                    List<InterfaceC1460d<T>> list = this.f6723j;
                    this.f6721h = 1;
                    if (aVar.m7754c(list, interfaceC1465i, this) == objM10689f) {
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

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC1465i<T> interfaceC1465i, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((C21432a) create(interfaceC1465i, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: b2.e$a$b */
        @InterfaceC13435f(m71960c = "androidx.datastore.core.DataMigrationInitializer$Companion", m71961f = "DataMigrationInitializer.kt", m71962l = {42, 57}, m71963m = "runMigrations")
        public static final class b<T> extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public Object f6724h;

            /* JADX INFO: renamed from: i */
            public Object f6725i;

            /* JADX INFO: renamed from: j */
            public /* synthetic */ Object f6726j;

            /* JADX INFO: renamed from: l */
            public int f6728l;

            public b(InterfaceC2014e<? super b> interfaceC2014e) {
                super(interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f6726j = obj;
                this.f6728l |= Integer.MIN_VALUE;
                return a.this.m7754c(null, null, this);
            }
        }

        /* JADX INFO: renamed from: b2.e$a$c */
        @InterfaceC13435f(m71960c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", m71961f = "DataMigrationInitializer.kt", m71962l = {44, 46}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16571p<T, InterfaceC2014e<? super T>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f6729h;

            /* JADX INFO: renamed from: i */
            public Object f6730i;

            /* JADX INFO: renamed from: j */
            public Object f6731j;

            /* JADX INFO: renamed from: k */
            public int f6732k;

            /* JADX INFO: renamed from: l */
            public /* synthetic */ Object f6733l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ List<InterfaceC1460d<T>> f6734m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ List<InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object>> f6735n;

            /* JADX INFO: renamed from: b2.e$a$c$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", m71961f = "DataMigrationInitializer.kt", m71962l = {45}, m71963m = "invokeSuspend")
            public static final class C21433a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f6736h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ InterfaceC1460d<T> f6737i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21433a(InterfaceC1460d<T> interfaceC1460d, InterfaceC2014e<? super C21433a> interfaceC2014e) {
                    super(1, interfaceC2014e);
                    this.f6737i = interfaceC1460d;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
                    return new C21433a(this.f6737i, interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f6736h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC1460d<T> interfaceC1460d = this.f6737i;
                        this.f6736h = 1;
                        if (interfaceC1460d.m7751c(this) == objM10689f) {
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

                @Override // no.InterfaceC16567l
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21433a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(List<? extends InterfaceC1460d<T>> list, List<InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object>> list2, InterfaceC2014e<? super c> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f6734m = list;
                this.f6735n = list2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                c cVar = new c(this.f6734m, this.f6735n, interfaceC2014e);
                cVar.f6733l = obj;
                return cVar;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x004b  */
            /* JADX WARN: Code duplicated, block: B:16:0x0062  */
            /* JADX WARN: Code duplicated, block: B:19:0x006f  */
            /* JADX WARN: Code duplicated, block: B:22:0x0089  */
            /* JADX WARN: Code duplicated, block: B:23:0x008b  */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // p314eo.AbstractC13430a
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = co.C2524c.m10689f()
                    int r1 = r9.f6732k
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L36
                    if (r1 == r3) goto L21
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r9.f6729h
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r9.f6733l
                    java.util.List r4 = (java.util.List) r4
                    p739xn.C20234p.m95621b(r10)
                    goto L45
                L1a:
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    p614rp.C18248r0.m88772a(r10)
                    r10 = 0
                    return r10
                L21:
                    java.lang.Object r1 = r9.f6731j
                    java.lang.Object r4 = r9.f6730i
                    b2.d r4 = (p024b2.InterfaceC1460d) r4
                    java.lang.Object r5 = r9.f6729h
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r9.f6733l
                    java.util.List r6 = (java.util.List) r6
                    p739xn.C20234p.m95621b(r10)
                    r8 = r6
                    r6 = r4
                    r4 = r8
                    goto L67
                L36:
                    p739xn.C20234p.m95621b(r10)
                    java.lang.Object r10 = r9.f6733l
                    java.util.List<b2.d<T>> r1 = r9.f6734m
                    java.lang.Iterable r1 = (java.lang.Iterable) r1
                    java.util.List<no.l<bo.e<? super xn.e0>, java.lang.Object>> r4 = r9.f6735n
                    java.util.Iterator r1 = r1.iterator()
                L45:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L8d
                    java.lang.Object r5 = r1.next()
                    b2.d r5 = (p024b2.InterfaceC1460d) r5
                    r9.f6733l = r4
                    r9.f6729h = r1
                    r9.f6730i = r5
                    r9.f6731j = r10
                    r9.f6732k = r3
                    java.lang.Object r6 = r5.m7750b(r10, r9)
                    if (r6 != r0) goto L62
                    goto L88
                L62:
                    r8 = r1
                    r1 = r10
                    r10 = r6
                    r6 = r5
                    r5 = r8
                L67:
                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                    boolean r10 = r10.booleanValue()
                    if (r10 == 0) goto L8b
                    b2.e$a$c$a r10 = new b2.e$a$c$a
                    r7 = 0
                    r10.<init>(r6, r7)
                    r4.add(r10)
                    r9.f6733l = r4
                    r9.f6729h = r5
                    r9.f6730i = r7
                    r9.f6731j = r7
                    r9.f6732k = r2
                    java.lang.Object r10 = r6.m7749a(r1, r9)
                    if (r10 != r0) goto L89
                L88:
                    return r0
                L89:
                    r1 = r5
                    goto L45
                L8b:
                    r10 = r1
                    goto L89
                L8d:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: p024b2.C1461e.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t10, InterfaceC2014e<? super T> interfaceC2014e) {
                return ((c) create(t10, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final <T> InterfaceC16571p<InterfaceC1465i<T>, InterfaceC2014e<? super C20221e0>, Object> m7753b(List<? extends InterfaceC1460d<T>> list) {
            list.getClass();
            return new C21432a(list, null);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0070  */
        /* JADX WARN: Code duplicated, block: B:37:0x009b  */
        /* JADX WARN: Code duplicated, block: B:39:0x009e  */
        /* JADX WARN: Code duplicated, block: B:43:0x0082 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x006a->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r9v3, types: [T, java.lang.Throwable] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0087 -> B:25:0x006a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008a -> B:25:0x006a). Please report as a decompilation issue!!! */
        /* JADX INFO: renamed from: c */
        public final <T> Object m7754c(List<? extends InterfaceC1460d<T>> list, InterfaceC1465i<T> interfaceC1465i, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
            b bVar;
            List list2;
            C15510j0 c15510j0;
            Iterator<T> it;
            Throwable th2;
            InterfaceC16567l interfaceC16567l;
            if (interfaceC2014e instanceof b) {
                bVar = (b) interfaceC2014e;
                int i10 = bVar.f6728l;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f6728l = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(interfaceC2014e);
                }
            } else {
                bVar = new b(interfaceC2014e);
            }
            Object obj = bVar.f6726j;
            Object objM10689f = C2524c.m10689f();
            int i11 = bVar.f6728l;
            if (i11 == 0) {
                C20234p.m95621b(obj);
                ArrayList arrayList = new ArrayList();
                InterfaceC16571p<? super T, ? super InterfaceC2014e<? super T>, ? extends Object> cVar = new c(list, arrayList, null);
                bVar.f6724h = arrayList;
                bVar.f6728l = 1;
                if (interfaceC1465i.mo7762a(cVar, bVar) != objM10689f) {
                    list2 = arrayList;
                }
                return objM10689f;
            }
            if (i11 == 1) {
                list2 = (List) bVar.f6724h;
                C20234p.m95621b(obj);
            } else {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = (Iterator) bVar.f6725i;
                c15510j0 = (C15510j0) bVar.f6724h;
                try {
                    C20234p.m95621b(obj);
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
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                    boolean r0 = r9 instanceof p024b2.C1461e.a.b
                    if (r0 == 0) goto L13
                    r0 = r9
                    b2.e$a$b r0 = (p024b2.C1461e.a.b) r0
                    int r1 = r0.f6728l
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f6728l = r1
                    goto L18
                L13:
                    b2.e$a$b r0 = new b2.e$a$b
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.f6726j
                    java.lang.Object r1 = co.C2524c.m10689f()
                    int r2 = r0.f6728l
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L45
                    if (r2 == r4) goto L3d
                    if (r2 != r3) goto L36
                    java.lang.Object r7 = r0.f6725i
                    java.util.Iterator r7 = (java.util.Iterator) r7
                    java.lang.Object r8 = r0.f6724h
                    kotlin.jvm.internal.j0 r8 = (kotlin.jvm.internal.C15510j0) r8
                    p739xn.C20234p.m95621b(r9)     // Catch: java.lang.Throwable -> L34
                    goto L6a
                L34:
                    r9 = move-exception
                    goto L83
                L36:
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    p614rp.C18248r0.m88772a(r7)
                    r7 = 0
                    return r7
                L3d:
                    java.lang.Object r7 = r0.f6724h
                    java.util.List r7 = (java.util.List) r7
                    p739xn.C20234p.m95621b(r9)
                    goto L5f
                L45:
                    p739xn.C20234p.m95621b(r9)
                    java.util.ArrayList r9 = new java.util.ArrayList
                    r9.<init>()
                    b2.e$a$c r2 = new b2.e$a$c
                    r5 = 0
                    r2.<init>(r7, r9, r5)
                    r0.f6724h = r9
                    r0.f6728l = r4
                    java.lang.Object r7 = r8.mo7762a(r2, r0)
                    if (r7 != r1) goto L5e
                    goto L82
                L5e:
                    r7 = r9
                L5f:
                    kotlin.jvm.internal.j0 r8 = new kotlin.jvm.internal.j0
                    r8.<init>()
                    java.lang.Iterable r7 = (java.lang.Iterable) r7
                    java.util.Iterator r7 = r7.iterator()
                L6a:
                    boolean r9 = r7.hasNext()
                    if (r9 == 0) goto L95
                    java.lang.Object r9 = r7.next()
                    no.l r9 = (no.InterfaceC16567l) r9
                    r0.f6724h = r8     // Catch: java.lang.Throwable -> L34
                    r0.f6725i = r7     // Catch: java.lang.Throwable -> L34
                    r0.f6728l = r3     // Catch: java.lang.Throwable -> L34
                    java.lang.Object r9 = r9.invoke(r0)     // Catch: java.lang.Throwable -> L34
                    if (r9 != r1) goto L6a
                L82:
                    return r1
                L83:
                    T r2 = r8.f83335a
                    if (r2 != 0) goto L8a
                    r8.f83335a = r9
                    goto L6a
                L8a:
                    r2.getClass()
                    T r2 = r8.f83335a
                    java.lang.Throwable r2 = (java.lang.Throwable) r2
                    p739xn.C20220e.m95598a(r2, r9)
                    goto L6a
                L95:
                    T r7 = r8.f83335a
                    java.lang.Throwable r7 = (java.lang.Throwable) r7
                    if (r7 != 0) goto L9e
                    xn.e0 r7 = p739xn.C20221e0.f100007a
                    return r7
                L9e:
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: p024b2.C1461e.a.m7754c(java.util.List, b2.i, bo.e):java.lang.Object");
            }

            public a() {
            }
        }
    }
