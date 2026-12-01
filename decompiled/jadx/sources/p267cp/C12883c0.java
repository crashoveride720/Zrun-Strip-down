package p267cp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p290dp.C13199l0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p739xn.C20221e0;

/* JADX INFO: renamed from: cp.c0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12883c0<T> implements InterfaceC2028e<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2018i f73069a;

    /* JADX INFO: renamed from: b */
    public final Object f73070b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16571p<T, InterfaceC2014e<? super C20221e0>, Object> f73071c;

    /* JADX INFO: renamed from: cp.c0$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", m71961f = "ChannelFlow.kt", m71962l = {208}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<T, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73072h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f73073i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC2028e<T> f73074j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73074j = interfaceC2028e;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = new a(this.f73074j, interfaceC2014e);
            aVar.f73073i = obj;
            return aVar;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type bo.e to cp.c0$a for r3v1 'this'  bo.e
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
                int r1 = r3.f73072h
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Lf
                p739xn.C20234p.m95621b(r4)
                goto L26
            Lf:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r4)
                r4 = 0
                return r4
            L16:
                p739xn.C20234p.m95621b(r4)
                java.lang.Object r4 = r3.f73073i
                bp.e<T> r1 = r3.f73074j
                r3.f73072h = r2
                java.lang.Object r4 = r1.emit(r4, r3)
                if (r4 != r0) goto L26
                return r0
            L26:
                xn.e0 r4 = p739xn.C20221e0.f100007a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p267cp.C12883c0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(t10, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C12883c0(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2018i interfaceC2018i) {
        this.f73069a = interfaceC2018i;
        this.f73070b = C13199l0.m70899e(interfaceC2018i);
        this.f73071c = new a(interfaceC2028e, null);
    }

    @Override // p035bp.InterfaceC2028e
    public Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM69722b = C12886f.m69722b(this.f73069a, t10, this.f73070b, this.f73071c, interfaceC2014e);
        return objM69722b == C2524c.m10689f() ? objM69722b : C20221e0.f100007a;
    }
}
