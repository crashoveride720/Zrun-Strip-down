package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16571p;
import p267cp.C12899s;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: bp.i */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2036i {

    /* JADX INFO: renamed from: bp.i$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1", m71961f = "Collect.kt", m71962l = {46}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f9337h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC2026d<T> f9338i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f9338i = interfaceC2026d;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new a(this.f9338i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f9337h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<T> interfaceC2026d = this.f9338i;
                this.f9337h = 1;
                if (C2030f.m8701g(interfaceC2026d, this) == objM10689f) {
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
    }

    /* JADX INFO: renamed from: a */
    public static final Object m8733a(InterfaceC2026d<?> interfaceC2026d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo1397a = interfaceC2026d.mo1397a(C12899s.f73136a, interfaceC2014e);
        return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Object m8734b(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC16571p<? super T, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM8701g = C2030f.m8701g(C2038j.m8740b(C2030f.m8687A(interfaceC2026d, interfaceC16571p), 0, null, 2, null), interfaceC2014e);
        return objM8701g == C2524c.m10689f() ? objM8701g : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Object m8735c(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C2030f.m8711q(interfaceC2028e);
        Object objMo1397a = interfaceC2026d.mo1397a(interfaceC2028e, interfaceC2014e);
        return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC20820b2 m8736d(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC20877n0 interfaceC20877n0) {
        return C20852i.m97865d(interfaceC20877n0, null, null, new a(interfaceC2026d, null), 3, null);
    }
}
