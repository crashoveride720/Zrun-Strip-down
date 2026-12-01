package p034bl;

import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: bl.f */
/* JADX INFO: loaded from: classes5.dex */
public class C1637f extends AbstractC1062w0 {

    /* JADX INFO: renamed from: r */
    public final String f7351r = getClass().getSimpleName();

    /* JADX INFO: renamed from: bl.f$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.base.BaseViewModel$launch$1", m71961f = "BaseViewModel.kt", m71962l = {29}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f7352h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> f7353i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C1637f f7354j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC16567l<? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16567l, C1637f c1637f, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f7353i = interfaceC16567l;
            this.f7354j = c1637f;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new a(this.f7353i, this.f7354j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f7352h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> interfaceC16567l = this.f7353i;
                    this.f7352h = 1;
                    if (interfaceC16567l.invoke(this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
            } catch (Exception e10) {
                this.f7354j.m8340Q(e10);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: O */
    public final String m8338O() {
        return this.f7351r;
    }

    /* JADX INFO: renamed from: P */
    public final void m8339P(InterfaceC16567l<? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16567l) {
        interfaceC16567l.getClass();
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new a(interfaceC16567l, this, null), 3, null);
    }

    /* JADX INFO: renamed from: Q */
    public final void m8340Q(Exception exc) {
        C15836a.f84054a.m80962q("onError").mo80954b("onError: " + exc, new Object[0]);
    }
}
