package p337fn;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import ml.InterfaceC16225y6;
import nl.C16502c0;
import no.InterfaceC16567l;
import p034bl.C1637f;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: fn.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C13780o extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16225y6 f76690s = C17726d0.f90531a.m86442b().mo66928F();

    /* JADX INFO: renamed from: fn.o$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.info.InfoSettingViewModel$update$1", m71961f = "InfoSettingViewModel.kt", m71962l = {15}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f76691h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16502c0 f76693j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C16502c0 c16502c0, InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f76693j = c16502c0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C13780o.this.new a(this.f76693j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f76691h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC16225y6 interfaceC16225y6 = C13780o.this.f76690s;
                C16502c0 c16502c0 = this.f76693j;
                this.f76691h = 1;
                if (interfaceC16225y6.mo81751a(c16502c0, this) == objM10689f) {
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
            return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: S */
    public final C16502c0 m73166S() {
        return new C16502c0(1, -1, 0, 0, 0, "");
    }

    /* JADX INFO: renamed from: T */
    public final Object m73167T(InterfaceC2014e<? super InterfaceC2026d<? extends List<C16502c0>>> interfaceC2014e) {
        return this.f76690s.mo81752b();
    }

    /* JADX INFO: renamed from: U */
    public final void m73168U(C16502c0 c16502c0) {
        c16502c0.getClass();
        m8339P(new a(c16502c0, null));
    }
}
