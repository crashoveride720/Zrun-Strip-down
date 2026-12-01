package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15523q;
import no.InterfaceC16571p;
import p267cp.C12878a;
import p267cp.C12896p;
import p267cp.C12900t;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20835e2;

/* JADX INFO: renamed from: bp.r */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2053r {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: bp.r$a */
    public static final class a<T> implements InterfaceC2028e<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15510j0 f9418a;

        public a(C15510j0 c15510j0) {
            this.f9418a = c15510j0;
        }

        @Override // p035bp.InterfaceC2028e
        public Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            this.f9418a.f83335a = t10;
            throw new C12878a(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: bp.r$b */
    public static final class b<T> implements InterfaceC2028e<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16571p f9419a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C15510j0 f9420b;

        /* JADX INFO: renamed from: bp.r$b$a */
        @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", m71961f = "Reduce.kt", m71962l = {132}, m71963m = "emit")
        public static final class a extends AbstractC13433d {

            /* JADX INFO: renamed from: h */
            public Object f9421h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f9422i;

            /* JADX INFO: renamed from: j */
            public int f9423j;

            /* JADX INFO: renamed from: l */
            public Object f9425l;

            public a(InterfaceC2014e interfaceC2014e) {
                super(interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) {
                this.f9422i = obj;
                this.f9423j |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        public b(InterfaceC16571p interfaceC16571p, C15510j0 c15510j0) {
            this.f9419a = interfaceC16571p;
            this.f9420b = c15510j0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p035bp.InterfaceC2028e
        public Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
            a aVar;
            b<T> bVar;
            if (interfaceC2014e instanceof a) {
                aVar = (a) interfaceC2014e;
                int i10 = aVar.f9423j;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f9423j = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC2014e);
                }
            } else {
                aVar = new a(interfaceC2014e);
            }
            Object objInvoke = aVar.f9422i;
            Object objM10689f = C2524c.m10689f();
            int i11 = aVar.f9423j;
            if (i11 == 0) {
                C20234p.m95621b(objInvoke);
                InterfaceC16571p interfaceC16571p = this.f9419a;
                aVar.f9421h = this;
                aVar.f9425l = t10;
                aVar.f9423j = 1;
                C15523q.m79930c(6);
                objInvoke = interfaceC16571p.invoke(t10, aVar);
                C15523q.m79930c(7);
                if (objInvoke == objM10689f) {
                    return objM10689f;
                }
                bVar = this;
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                t10 = (T) aVar.f9425l;
                bVar = (b) aVar.f9421h;
                C20234p.m95621b(objInvoke);
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return C20221e0.f100007a;
            }
            bVar.f9420b.f83335a = t10;
            throw new C12878a(bVar);
        }
    }

    /* JADX INFO: renamed from: bp.r$c */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m71961f = "Reduce.kt", m71962l = {179}, m71963m = "first")
    public static final class c<T> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f9426h;

        /* JADX INFO: renamed from: i */
        public Object f9427i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f9428j;

        /* JADX INFO: renamed from: k */
        public int f9429k;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f9428j = obj;
            this.f9429k |= Integer.MIN_VALUE;
            return C2030f.m8713s(null, this);
        }
    }

    /* JADX INFO: renamed from: bp.r$d */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m71961f = "Reduce.kt", m71962l = {179}, m71963m = "first")
    public static final class d<T> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f9430h;

        /* JADX INFO: renamed from: i */
        public Object f9431i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f9432j;

        /* JADX INFO: renamed from: k */
        public int f9433k;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f9432j = obj;
            this.f9433k |= Integer.MIN_VALUE;
            return C2030f.m8714t(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: bp.r$e */
    public static final class e<T> implements InterfaceC2028e<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15510j0 f9434a;

        public e(C15510j0 c15510j0) {
            this.f9434a = c15510j0;
        }

        @Override // p035bp.InterfaceC2028e
        public Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            this.f9434a.f83335a = t10;
            throw new C12878a(this);
        }
    }

    /* JADX INFO: renamed from: bp.r$f */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m71961f = "Reduce.kt", m71962l = {179}, m71963m = "firstOrNull")
    public static final class f<T> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f9435h;

        /* JADX INFO: renamed from: i */
        public Object f9436i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f9437j;

        /* JADX INFO: renamed from: k */
        public int f9438k;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f9437j = obj;
            this.f9438k |= Integer.MIN_VALUE;
            return C2030f.m8715u(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final <T> Object m8784a(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC2014e<? super T> interfaceC2014e) throws Throwable {
        c cVar;
        C15510j0 c15510j0;
        C12878a e10;
        InterfaceC2028e<? super Object> interfaceC2028e;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i10 = cVar.f9429k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f9429k = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        Object obj = cVar.f9428j;
        Object objM10689f = C2524c.m10689f();
        int i11 = cVar.f9429k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C15510j0 c15510j1 = new C15510j0();
            c15510j1.f83335a = (T) C12900t.f73137a;
            InterfaceC2028e<? super Object> aVar = new a<>(c15510j1);
            try {
                cVar.f9426h = c15510j1;
                cVar.f9427i = aVar;
                cVar.f9429k = 1;
                if (interfaceC2026d.mo1397a(aVar, cVar) == objM10689f) {
                    return objM10689f;
                }
                c15510j0 = c15510j1;
            } catch (C12878a e11) {
                c15510j0 = c15510j1;
                e10 = e11;
                interfaceC2028e = aVar;
                C12896p.m69734a(e10, interfaceC2028e);
                C20835e2.m97812f(cVar.getContext());
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            interfaceC2028e = (a) cVar.f9427i;
            c15510j0 = (C15510j0) cVar.f9426h;
            try {
                C20234p.m95621b(obj);
            } catch (C12878a e12) {
                e10 = e12;
                C12896p.m69734a(e10, interfaceC2028e);
                C20835e2.m97812f(cVar.getContext());
            }
        }
        T t10 = c15510j0.f83335a;
        if (t10 != C12900t.f73137a) {
            return t10;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final <T> Object m8785b(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC16571p<? super T, ? super InterfaceC2014e<? super Boolean>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super T> interfaceC2014e) throws Throwable {
        d dVar;
        C15510j0 c15510j0;
        C12878a e10;
        InterfaceC2028e<? super Object> interfaceC2028e;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f9433k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f9433k = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object obj = dVar.f9432j;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f9433k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C15510j0 c15510j1 = new C15510j0();
            c15510j1.f83335a = (T) C12900t.f73137a;
            InterfaceC2028e<? super Object> bVar = new b<>(interfaceC16571p, c15510j1);
            try {
                dVar.f9430h = c15510j1;
                dVar.f9431i = bVar;
                dVar.f9433k = 1;
                if (interfaceC2026d.mo1397a(bVar, dVar) == objM10689f) {
                    return objM10689f;
                }
                c15510j0 = c15510j1;
            } catch (C12878a e11) {
                c15510j0 = c15510j1;
                e10 = e11;
                interfaceC2028e = bVar;
                C12896p.m69734a(e10, interfaceC2028e);
                C20835e2.m97812f(dVar.getContext());
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            interfaceC2028e = (b) dVar.f9431i;
            c15510j0 = (C15510j0) dVar.f9430h;
            try {
                C20234p.m95621b(obj);
            } catch (C12878a e12) {
                e10 = e12;
                C12896p.m69734a(e10, interfaceC2028e);
                C20835e2.m97812f(dVar.getContext());
            }
        }
        T t10 = c15510j0.f83335a;
        if (t10 != C12900t.f73137a) {
            return t10;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final <T> Object m8786c(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC2014e<? super T> interfaceC2014e) throws Throwable {
        f fVar;
        C15510j0 c15510j0;
        C12878a e10;
        InterfaceC2028e<? super Object> interfaceC2028e;
        if (interfaceC2014e instanceof f) {
            fVar = (f) interfaceC2014e;
            int i10 = fVar.f9438k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f9438k = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC2014e);
            }
        } else {
            fVar = new f(interfaceC2014e);
        }
        Object obj = fVar.f9437j;
        Object objM10689f = C2524c.m10689f();
        int i11 = fVar.f9438k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C15510j0 c15510j1 = new C15510j0();
            InterfaceC2028e<? super Object> eVar = new e<>(c15510j1);
            try {
                fVar.f9435h = c15510j1;
                fVar.f9436i = eVar;
                fVar.f9438k = 1;
                if (interfaceC2026d.mo1397a(eVar, fVar) == objM10689f) {
                    return objM10689f;
                }
                c15510j0 = c15510j1;
            } catch (C12878a e11) {
                c15510j0 = c15510j1;
                e10 = e11;
                interfaceC2028e = eVar;
                C12896p.m69734a(e10, interfaceC2028e);
                C20835e2.m97812f(fVar.getContext());
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            interfaceC2028e = (e) fVar.f9436i;
            c15510j0 = (C15510j0) fVar.f9435h;
            try {
                C20234p.m95621b(obj);
            } catch (C12878a e12) {
                e10 = e12;
                C12896p.m69734a(e10, interfaceC2028e);
                C20835e2.m97812f(fVar.getContext());
            }
        }
        return c15510j0.f83335a;
    }
}
