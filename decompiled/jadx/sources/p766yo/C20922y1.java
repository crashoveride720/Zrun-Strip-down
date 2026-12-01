package p766yo;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import java.util.concurrent.CancellationException;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: yo.y1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20922y1 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: yo.y1$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", m71961f = "Interruptible.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class a<T> extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super T>, Object> {

        /* JADX INFO: renamed from: h */
        public int f102133h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f102134i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16556a<T> f102135j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC16556a<? extends T> interfaceC16556a, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f102135j = interfaceC16556a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = new a(this.f102135j, interfaceC2014e);
            aVar.f102134i = obj;
            return aVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super T> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f102133h == 0) {
                C20234p.m95621b(obj);
                return C20922y1.m98070d(((InterfaceC20877n0) this.f102134i).mo5312Z(), this.f102135j);
            }
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Object m98068b(InterfaceC2018i interfaceC2018i, InterfaceC16556a<? extends T> interfaceC16556a, InterfaceC2014e<? super T> interfaceC2014e) {
        return C20842g.m97842g(interfaceC2018i, new a(interfaceC16556a, null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m98069c(InterfaceC2018i interfaceC2018i, InterfaceC16556a interfaceC16556a, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC2018i = C2019j.f9277a;
        }
        return m98068b(interfaceC2018i, interfaceC16556a, interfaceC2014e);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> T m98070d(InterfaceC2018i interfaceC2018i, InterfaceC16556a<? extends T> interfaceC16556a) throws Throwable {
        try {
            C20826c3 c20826c3 = new C20826c3();
            c20826c3.m97795B(C20835e2.m97814h(interfaceC2018i));
            try {
                return interfaceC16556a.invoke();
            } finally {
                c20826c3.m97796y();
            }
        } catch (InterruptedException e10) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e10);
        }
    }
}
