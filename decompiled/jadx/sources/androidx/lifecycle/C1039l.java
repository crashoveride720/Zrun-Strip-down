package androidx.lifecycle;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20840f2;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: androidx.lifecycle.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1039l extends AbstractC1037k implements InterfaceC1043n {

    /* JADX INFO: renamed from: a */
    public final AbstractC1035j f4545a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2018i f4546b;

    /* JADX INFO: renamed from: androidx.lifecycle.l$a */
    @InterfaceC13435f(m71960c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", m71961f = "Lifecycle.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f4547h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f4548i;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = C1039l.this.new a(interfaceC2014e);
            aVar.f4548i = obj;
            return aVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f4547h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f4548i;
            if (C1039l.this.m5313a().mo5294b().compareTo(AbstractC1035j.b.INITIALIZED) >= 0) {
                C1039l.this.m5313a().mo5293a(C1039l.this);
            } else {
                C20840f2.m97822d(interfaceC20877n0.mo5312Z(), null, 1, null);
            }
            return C20221e0.f100007a;
        }
    }

    public C1039l(AbstractC1035j abstractC1035j, InterfaceC2018i interfaceC2018i) {
        abstractC1035j.getClass();
        interfaceC2018i.getClass();
        this.f4545a = abstractC1035j;
        this.f4546b = interfaceC2018i;
        if (m5313a().mo5294b() == AbstractC1035j.b.DESTROYED) {
            C20840f2.m97822d(mo5312Z(), null, 1, null);
        }
    }

    @Override // p766yo.InterfaceC20877n0
    /* JADX INFO: renamed from: Z */
    public InterfaceC2018i mo5312Z() {
        return this.f4546b;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1035j m5313a() {
        return this.f4545a;
    }

    /* JADX INFO: renamed from: b */
    public final void m5314b() {
        C20852i.m97865d(this, C20834e1.m97805c().mo97983C1(), null, new a(null), 2, null);
    }

    @Override // androidx.lifecycle.InterfaceC1043n
    public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
        lifecycleOwner.getClass();
        aVar.getClass();
        if (m5313a().mo5294b().compareTo(AbstractC1035j.b.DESTROYED) <= 0) {
            m5313a().mo5296d(this);
            C20840f2.m97822d(mo5312Z(), null, 1, null);
        }
    }
}
