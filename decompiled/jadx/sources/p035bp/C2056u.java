package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import kotlin.jvm.internal.C15523q;
import no.InterfaceC16556a;
import no.InterfaceC16572q;
import no.InterfaceC16573r;
import p267cp.C12892l;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: bp.u */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2056u {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: bp.u$a */
    public static final class a<R> implements InterfaceC2026d<R> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d[] f9466a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16573r f9467b;

        /* JADX INFO: renamed from: bp.u$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2", m71961f = "Zip.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN, BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED}, m71963m = "invokeSuspend")
        public static final class C21450a extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super R>, Object[], InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f9468h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f9469i;

            /* JADX INFO: renamed from: j */
            public /* synthetic */ Object f9470j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC16573r f9471k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21450a(InterfaceC2014e interfaceC2014e, InterfaceC16573r interfaceC16573r) {
                super(3, interfaceC2014e);
                this.f9471k = interfaceC16573r;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
            
                if (r1.emit(r8, r7) == r0) goto L15;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC2028e interfaceC2028e;
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f9468h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        interfaceC2028e = (InterfaceC2028e) this.f9469i;
                        C20234p.m95621b(obj);
                    } else {
                        if (i10 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                interfaceC2028e = (InterfaceC2028e) this.f9469i;
                Object[] objArr = (Object[]) this.f9470j;
                InterfaceC16573r interfaceC16573r = this.f9471k;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                this.f9469i = interfaceC2028e;
                this.f9468h = 1;
                C15523q.m79930c(6);
                obj = interfaceC16573r.mo10289a(obj2, obj3, obj4, this);
                C15523q.m79930c(7);
                if (obj != objM10689f) {
                }
                return objM10689f;
                this.f9469i = null;
                this.f9468h = 2;
            }

            @Override // no.InterfaceC16572q
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2028e<? super R> interfaceC2028e, Object[] objArr, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C21450a c21450a = new C21450a(interfaceC2014e, this.f9471k);
                c21450a.f9469i = interfaceC2028e;
                c21450a.f9470j = objArr;
                return c21450a.invokeSuspend(C20221e0.f100007a);
            }
        }

        public a(InterfaceC2026d[] interfaceC2026dArr, InterfaceC16573r interfaceC16573r) {
            this.f9466a = interfaceC2026dArr;
            this.f9467b = interfaceC16573r;
        }

        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e interfaceC2028e, InterfaceC2014e interfaceC2014e) {
            Object objM69731a = C12892l.m69731a(interfaceC2028e, this.f9466a, C2056u.m8800e(), new C21450a(null, this.f9467b), interfaceC2014e);
            return objM69731a == C2524c.m10689f() ? objM69731a : C20221e0.f100007a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: bp.u$b */
    public static final class b<R> implements InterfaceC2026d<R> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d f9472a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC2026d f9473b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16572q f9474c;

        public b(InterfaceC2026d interfaceC2026d, InterfaceC2026d interfaceC2026d2, InterfaceC16572q interfaceC16572q) {
            this.f9472a = interfaceC2026d;
            this.f9473b = interfaceC2026d2;
            this.f9474c = interfaceC16572q;
        }

        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e<? super R> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            Object objM69731a = C12892l.m69731a(interfaceC2028e, new InterfaceC2026d[]{this.f9472a, this.f9473b}, C2056u.m8800e(), new c(this.f9474c, null), interfaceC2014e);
            return objM69731a == C2524c.m10689f() ? objM69731a : C20221e0.f100007a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: bp.u$c */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", m71961f = "Zip.kt", m71962l = {29, 29}, m71963m = "invokeSuspend")
    public static final class c<R> extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super R>, Object[], InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9475h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f9476i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f9477j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC16572q<T1, T2, InterfaceC2014e<? super R>, Object> f9478k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC16572q<? super T1, ? super T2, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16572q, InterfaceC2014e<? super c> interfaceC2014e) {
            super(3, interfaceC2014e);
            this.f9478k = interfaceC16572q;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to bp.u$c<R> for r6v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r6.f9475h
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                p739xn.C20234p.m95621b(r7)
                goto L4b
            L12:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r7)
                r7 = 0
                return r7
            L19:
                java.lang.Object r1 = r6.f9476i
                bp.e r1 = (p035bp.InterfaceC2028e) r1
                p739xn.C20234p.m95621b(r7)
                goto L3f
            L21:
                p739xn.C20234p.m95621b(r7)
                java.lang.Object r7 = r6.f9476i
                r1 = r7
                bp.e r1 = (p035bp.InterfaceC2028e) r1
                java.lang.Object r7 = r6.f9477j
                java.lang.Object[] r7 = (java.lang.Object[]) r7
                no.q<T1, T2, bo.e<? super R>, java.lang.Object> r4 = r6.f9478k
                r5 = 0
                r5 = r7[r5]
                r7 = r7[r3]
                r6.f9476i = r1
                r6.f9475h = r3
                java.lang.Object r7 = r4.invoke(r5, r7, r6)
                if (r7 != r0) goto L3f
                goto L4a
            L3f:
                r3 = 0
                r6.f9476i = r3
                r6.f9475h = r2
                java.lang.Object r7 = r1.emit(r7, r6)
                if (r7 != r0) goto L4b
            L4a:
                return r0
            L4b:
                xn.e0 r7 = p739xn.C20221e0.f100007a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: p035bp.C2056u.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super R> interfaceC2028e, Object[] objArr, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            c cVar = new c(this.f9478k, interfaceC2014e);
            cVar.f9476i = interfaceC2028e;
            cVar.f9477j = objArr;
            return cVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: bp.u$d */
    public static final class d implements InterfaceC16556a {

        /* JADX INFO: renamed from: a */
        public static final d f9479a = new d();

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <T1, T2, T3, R> InterfaceC2026d<R> m8797b(InterfaceC2026d<? extends T1> interfaceC2026d, InterfaceC2026d<? extends T2> interfaceC2026d2, InterfaceC2026d<? extends T3> interfaceC2026d3, InterfaceC16573r<? super T1, ? super T2, ? super T3, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16573r) {
        return new a(new InterfaceC2026d[]{interfaceC2026d, interfaceC2026d2, interfaceC2026d3}, interfaceC16573r);
    }

    /* JADX INFO: renamed from: c */
    public static final <T1, T2, R> InterfaceC2026d<R> m8798c(InterfaceC2026d<? extends T1> interfaceC2026d, InterfaceC2026d<? extends T2> interfaceC2026d2, InterfaceC16572q<? super T1, ? super T2, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16572q) {
        return C2030f.m8717w(interfaceC2026d, interfaceC2026d2, interfaceC16572q);
    }

    /* JADX INFO: renamed from: d */
    public static final <T1, T2, R> InterfaceC2026d<R> m8799d(InterfaceC2026d<? extends T1> interfaceC2026d, InterfaceC2026d<? extends T2> interfaceC2026d2, InterfaceC16572q<? super T1, ? super T2, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16572q) {
        return new b(interfaceC2026d, interfaceC2026d2, interfaceC16572q);
    }

    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC16556a<T[]> m8800e() {
        return d.f9479a;
    }
}
