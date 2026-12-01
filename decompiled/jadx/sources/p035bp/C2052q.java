package p035bp;

import bo.InterfaceC2014e;
import com.jieli.jl_rcsp.constant.Command;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p267cp.C12889i;
import p267cp.C12890j;
import p290dp.C13187f0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p739xn.C20221e0;
import p765yn.C20796n;

/* JADX INFO: renamed from: bp.q */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2052q {

    /* JADX INFO: renamed from: a */
    public static final int f9413a = C13187f0.m70848b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: bp.q$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", m71961f = "Merge.kt", m71962l = {Command.CMD_GET_LOW_LATENCY_SETTINGS, Command.CMD_GET_LOW_LATENCY_SETTINGS}, m71963m = "invokeSuspend")
    public static final class a<R, T> extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super R>, T, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9414h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f9415i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f9416j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC16571p<T, InterfaceC2014e<? super R>, Object> f9417k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC16571p<? super T, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super a> interfaceC2014e) {
            super(3, interfaceC2014e);
            this.f9417k = interfaceC16571p;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to bp.q$a<R, T> for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r5.f9414h
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                p739xn.C20234p.m95621b(r6)
                goto L44
            L12:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r6)
                r6 = 0
                return r6
            L19:
                java.lang.Object r1 = r5.f9415i
                bp.e r1 = (p035bp.InterfaceC2028e) r1
                p739xn.C20234p.m95621b(r6)
                goto L38
            L21:
                p739xn.C20234p.m95621b(r6)
                java.lang.Object r6 = r5.f9415i
                r1 = r6
                bp.e r1 = (p035bp.InterfaceC2028e) r1
                java.lang.Object r6 = r5.f9416j
                no.p<T, bo.e<? super R>, java.lang.Object> r4 = r5.f9417k
                r5.f9415i = r1
                r5.f9414h = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L38
                goto L43
            L38:
                r3 = 0
                r5.f9415i = r3
                r5.f9414h = r2
                java.lang.Object r6 = r1.emit(r6, r5)
                if (r6 != r0) goto L44
            L43:
                return r0
            L44:
                xn.e0 r6 = p739xn.C20221e0.f100007a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p035bp.C2052q.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super R> interfaceC2028e, T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            a aVar = new a(this.f9417k, interfaceC2014e);
            aVar.f9415i = interfaceC2028e;
            aVar.f9416j = t10;
            return aVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T, R> InterfaceC2026d<R> m8779a(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC16571p<? super T, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p) {
        return C2030f.m8694H(interfaceC2026d, new a(interfaceC16571p, null));
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC2026d<T> m8780b(Iterable<? extends InterfaceC2026d<? extends T>> iterable) {
        return new C12890j(iterable, null, 0, null, 14, null);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> InterfaceC2026d<T> m8781c(InterfaceC2026d<? extends T>... interfaceC2026dArr) {
        return C2030f.m8688B(C20796n.m97702x(interfaceC2026dArr));
    }

    /* JADX INFO: renamed from: d */
    public static final <T, R> InterfaceC2026d<R> m8782d(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC16572q<? super InterfaceC2028e<? super R>, ? super T, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16572q) {
        return new C12889i(interfaceC16572q, interfaceC2026d, null, 0, null, 28, null);
    }
}
