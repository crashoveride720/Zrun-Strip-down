package p346g5;

import bo.InterfaceC2014e;
import bo.InterfaceC2015f;
import bo.InterfaceC2018i;
import co.C2524c;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.C20842g;
import p766yo.C20847h;
import p766yo.C20906u1;
import p766yo.C20916x;
import p766yo.EnumC20885p0;
import p766yo.InterfaceC20877n0;
import p766yo.InterfaceC20908v;

/* JADX INFO: renamed from: g5.r */
/* JADX INFO: loaded from: classes.dex */
public final class C13868r {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: g5.r$a */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1", m71961f = "RunBlockingUninterruptible.android.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class a<T> extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super T>, Object> {

        /* JADX INFO: renamed from: h */
        public int f77172h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f77173i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super T>, Object> f77174j;

        /* JADX INFO: renamed from: g5.r$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1", m71961f = "RunBlockingUninterruptible.android.kt", m71962l = {52}, m71963m = "invokeSuspend")
        public static final class C21710a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f77175h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f77176i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC20908v<T> f77177j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super T>, Object> f77178k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C21710a(InterfaceC20908v<T> interfaceC20908v, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super C21710a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f77177j = interfaceC20908v;
                this.f77178k = interfaceC16571p;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                C21710a c21710a = new C21710a(this.f77177j, this.f77178k, interfaceC2014e);
                c21710a.f77176i = obj;
                return c21710a;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((C21710a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC20908v<T> interfaceC20908v;
                Object objM95611b;
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f77175h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f77176i;
                    InterfaceC20908v<T> interfaceC20908v2 = this.f77177j;
                    InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super T>, Object> interfaceC16571p = this.f77178k;
                    try {
                        C20233o.a aVar = C20233o.f100018b;
                        this.f77176i = interfaceC20908v2;
                        this.f77175h = 1;
                        obj = interfaceC16571p.invoke(interfaceC20877n0, this);
                        if (obj == objM10689f) {
                            return objM10689f;
                        }
                        interfaceC20908v = interfaceC20908v2;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC20908v = interfaceC20908v2;
                        C20233o.a aVar2 = C20233o.f100018b;
                        objM95611b = C20233o.m95611b(C20234p.m95620a(th));
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    interfaceC20908v = (InterfaceC20908v) this.f77176i;
                    try {
                        C20234p.m95621b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        C20233o.a aVar3 = C20233o.f100018b;
                        objM95611b = C20233o.m95611b(C20234p.m95620a(th));
                    }
                }
                objM95611b = C20233o.m95611b(obj);
                C20916x.m98061c(interfaceC20908v, objM95611b);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: g5.r$a$b */
        @InterfaceC13435f(m71960c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2", m71961f = "RunBlockingUninterruptible.android.kt", m71962l = {58}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super T>, Object> {

            /* JADX INFO: renamed from: h */
            public int f77179h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC20908v<T> f77180i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC20908v<T> interfaceC20908v, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f77180i = interfaceC20908v;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f77180i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super T> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f77179h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20908v<T> interfaceC20908v = this.f77180i;
                this.f77179h = 1;
                Object objMo76751o0 = interfaceC20908v.mo76751o0(this);
                return objMo76751o0 == objM10689f ? objM10689f : objMo76751o0;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f77174j = interfaceC16571p;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = new a(this.f77174j, interfaceC2014e);
            aVar.f77173i = obj;
            return aVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super T> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f77172h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC2018i.b bVarMo6504j = ((InterfaceC20877n0) this.f77173i).mo5312Z().mo6504j(InterfaceC2015f.f9275h1);
            bVarMo6504j.getClass();
            InterfaceC2015f interfaceC2015f = (InterfaceC2015f) bVarMo6504j;
            InterfaceC20908v interfaceC20908vM98060b = C20916x.m98060b(null, 1, null);
            C20842g.m97838c(C20906u1.f102128a, interfaceC2015f, EnumC20885p0.UNDISPATCHED, new C21710a(interfaceC20908vM98060b, this.f77174j, null));
            while (!interfaceC20908vM98060b.mo97773g()) {
                try {
                    return C20842g.m97840e(interfaceC2015f, new b(interfaceC20908vM98060b, null));
                } catch (InterruptedException unused) {
                }
            }
            return interfaceC20908vM98060b.mo76750n();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> T m73603a(InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p) {
        interfaceC16571p.getClass();
        Thread.interrupted();
        return (T) C20847h.m97847b(null, new a(interfaceC16571p, null), 1, null);
    }
}
