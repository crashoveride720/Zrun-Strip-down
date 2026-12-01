package p267cp;

import bo.InterfaceC2014e;
import bo.InterfaceC2015f;
import bo.InterfaceC2018i;
import co.C2524c;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p020ap.EnumC1304a;
import p020ap.InterfaceC1325u;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20848h0;

/* JADX INFO: renamed from: cp.g */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12887g<S, T> extends AbstractC12885e<T> {

    /* JADX INFO: renamed from: d */
    public final InterfaceC2026d<S> f73085d;

    /* JADX INFO: renamed from: cp.g$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", m71961f = "ChannelFlow.kt", m71962l = {148}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC2028e<? super T>, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73086h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f73087i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AbstractC12887g<S, T> f73088j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC12887g<S, T> abstractC12887g, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73088j = abstractC12887g;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = new a(this.f73088j, interfaceC2014e);
            aVar.f73087i = obj;
            return aVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f73086h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e<? super T> interfaceC2028e = (InterfaceC2028e) this.f73087i;
                AbstractC12887g<S, T> abstractC12887g = this.f73088j;
                this.f73086h = 1;
                if (abstractC12887g.mo69728r(interfaceC2028e, this) == objM10689f) {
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
        public final Object invoke(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC2028e, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC12887g(InterfaceC2026d<? extends S> interfaceC2026d, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        super(interfaceC2018i, i10, enumC1304a);
        this.f73085d = interfaceC2026d;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ <S, T> Object m69725o(AbstractC12887g<S, T> abstractC12887g, InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        if (abstractC12887g.f73076b == -3) {
            InterfaceC2018i context = interfaceC2014e.getContext();
            InterfaceC2018i interfaceC2018iM97854g = C20848h0.m97854g(context, abstractC12887g.f73075a);
            if (C15526s.m79938b(interfaceC2018iM97854g, context)) {
                Object objMo69728r = abstractC12887g.mo69728r(interfaceC2028e, interfaceC2014e);
                return objMo69728r == C2524c.m10689f() ? objMo69728r : C20221e0.f100007a;
            }
            InterfaceC2015f.b bVar = InterfaceC2015f.f9275h1;
            if (C15526s.m79938b(interfaceC2018iM97854g.mo6504j(bVar), context.mo6504j(bVar))) {
                Object objM69727q = abstractC12887g.m69727q(interfaceC2028e, interfaceC2018iM97854g, interfaceC2014e);
                return objM69727q == C2524c.m10689f() ? objM69727q : C20221e0.f100007a;
            }
        }
        Object objMo1397a = super.mo1397a(interfaceC2028e, interfaceC2014e);
        return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ <S, T> Object m69726p(AbstractC12887g<S, T> abstractC12887g, InterfaceC1325u<? super T> interfaceC1325u, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo69728r = abstractC12887g.mo69728r(new C12906z(interfaceC1325u), interfaceC2014e);
        return objMo69728r == C2524c.m10689f() ? objMo69728r : C20221e0.f100007a;
    }

    @Override // p267cp.AbstractC12885e, p035bp.InterfaceC2026d
    /* JADX INFO: renamed from: a */
    public Object mo1397a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m69725o(this, interfaceC2028e, interfaceC2014e);
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: i */
    public Object mo8627i(InterfaceC1325u<? super T> interfaceC1325u, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m69726p(this, interfaceC1325u, interfaceC2014e);
    }

    /* JADX INFO: renamed from: q */
    public final Object m69727q(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2018i interfaceC2018i, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return C12886f.m69723c(interfaceC2018i, C12886f.m69724d(interfaceC2028e, interfaceC2014e.getContext()), null, new a(this, null), interfaceC2014e, 4, null);
    }

    /* JADX INFO: renamed from: r */
    public abstract Object mo69728r(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    @Override // p267cp.AbstractC12885e
    public String toString() {
        return this.f73085d + " -> " + super.toString();
    }
}
