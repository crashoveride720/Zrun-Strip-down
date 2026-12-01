package p764ym;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.Calendar;
import java.util.List;
import ml.InterfaceC16021a5;
import nl.C16524w;
import no.InterfaceC16567l;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p765yn.C20803r;
import p789zl.C21275b0;
import p789zl.C21318t0;

/* JADX INFO: renamed from: ym.z0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20769z0 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<List<C16524w>> f101970s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<List<C16524w>> f101971t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC16021a5 f101972u;

    /* JADX INFO: renamed from: ym.z0$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.SportDetailsViewModel$queryMonthSport$1", m71961f = "SportDetailsViewModel.kt", m71962l = {31}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101973h;

        /* JADX INFO: renamed from: i */
        public long f101974i;

        /* JADX INFO: renamed from: j */
        public long f101975j;

        /* JADX INFO: renamed from: k */
        public int f101976k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int f101977l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ int f101978m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C20769z0 f101979n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, int i11, C20769z0 c20769z0, InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101977l = i10;
            this.f101978m = i11;
            this.f101979n = c20769z0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new a(this.f101977l, this.f101978m, this.f101979n, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            a aVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101976k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                C20232n<Long, Long> c20232nM99345k = C21318t0.f103244a.m99345k(this.f101977l, this.f101978m);
                long jLongValue = c20232nM99345k.m95606a().longValue();
                long jLongValue2 = c20232nM99345k.m95607b().longValue();
                InterfaceC16021a5 interfaceC16021a5 = this.f101979n.f101972u;
                strM99174n.getClass();
                this.f101973h = C13441l.m71974a(strM99174n);
                this.f101974i = jLongValue;
                this.f101975j = jLongValue2;
                this.f101976k = 1;
                aVar = this;
                obj = interfaceC16021a5.mo81716d(strM99174n, jLongValue, jLongValue2, aVar);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                aVar = this;
            }
            aVar.f101979n.f101970s.setValue((List) obj);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: ym.z0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.SportDetailsViewModel$queryMonthSportByMode$1", m71961f = "SportDetailsViewModel.kt", m71962l = {42}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101980h;

        /* JADX INFO: renamed from: i */
        public long f101981i;

        /* JADX INFO: renamed from: j */
        public long f101982j;

        /* JADX INFO: renamed from: k */
        public int f101983k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int f101984l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ int f101985m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C20769z0 f101986n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ int f101987o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, int i11, C20769z0 c20769z0, int i12, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101984l = i10;
            this.f101985m = i11;
            this.f101986n = c20769z0;
            this.f101987o = i12;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f101984l, this.f101985m, this.f101986n, this.f101987o, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            b bVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101983k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                C20232n<Long, Long> c20232nM99345k = C21318t0.f103244a.m99345k(this.f101984l, this.f101985m);
                long jLongValue = c20232nM99345k.m95606a().longValue();
                long jLongValue2 = c20232nM99345k.m95607b().longValue();
                InterfaceC16021a5 interfaceC16021a5 = this.f101986n.f101972u;
                strM99174n.getClass();
                int i11 = this.f101987o;
                this.f101980h = C13441l.m71974a(strM99174n);
                this.f101981i = jLongValue;
                this.f101982j = jLongValue2;
                this.f101983k = 1;
                bVar = this;
                obj = interfaceC16021a5.mo81719h(strM99174n, i11, jLongValue, jLongValue2, bVar);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                bVar = this;
            }
            bVar.f101986n.f101970s.setValue((List) obj);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20769z0() {
        InterfaceC2058w<List<C16524w>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f101970s = interfaceC2058wM8759a;
        this.f101971t = C2030f.m8696b(interfaceC2058wM8759a);
        this.f101972u = C17726d0.f90531a.m86442b().mo66952z();
        Calendar calendar = Calendar.getInstance();
        m97508U(calendar.get(1), calendar.get(2) + 1);
    }

    /* JADX INFO: renamed from: T */
    public final InterfaceC2041k0<List<C16524w>> m97507T() {
        return this.f101971t;
    }

    /* JADX INFO: renamed from: U */
    public final void m97508U(int i10, int i11) {
        m8339P(new a(i10, i11, this, null));
    }

    /* JADX INFO: renamed from: V */
    public final void m97509V(int i10, int i11, int i12) {
        m8339P(new b(i10, i11, this, i12, null));
    }
}
