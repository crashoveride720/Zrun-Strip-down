package p764ym;

import bo.InterfaceC2014e;
import cm.C2281o;
import co.C2524c;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.Date;
import java.util.List;
import ml.InterfaceC16211x0;
import nl.C16508g;
import no.InterfaceC16567l;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p765yn.C20803r;
import p789zl.C21275b0;
import p789zl.C21318t0;

/* JADX INFO: renamed from: ym.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C20717g extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16211x0 f101792s = C17726d0.f90531a.m86442b().mo66935i();

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<List<C16508g>> f101793t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<List<C16508g>> f101794u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2058w<C2281o> f101795v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2041k0<C2281o> f101796w;

    /* JADX INFO: renamed from: x */
    public final DatePickerView.InterfaceC12869b f101797x;

    /* JADX INFO: renamed from: ym.g$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20717g.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20717g.this.m97415X(date2);
            C20717g.this.m97416Y(date2);
        }
    }

    /* JADX INFO: renamed from: ym.g$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodSugarDetailViewModel$queryDayData$1", m71961f = "BloodSugarDetailViewModel.kt", m71962l = {43}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101799h;

        /* JADX INFO: renamed from: i */
        public long f101800i;

        /* JADX INFO: renamed from: j */
        public long f101801j;

        /* JADX INFO: renamed from: k */
        public int f101802k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Date f101803l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C20717g f101804m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Date date, C20717g c20717g, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101803l = date;
            this.f101804m = c20717g;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f101803l, this.f101804m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            b bVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101802k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m(this.f101803l);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                InterfaceC16211x0 interfaceC16211x0 = this.f101804m.f101792s;
                strM99174n.getClass();
                this.f101799h = C13441l.m71974a(strM99174n);
                this.f101800i = jLongValue;
                this.f101801j = jLongValue2;
                this.f101802k = 1;
                bVar = this;
                obj = interfaceC16211x0.mo81804a(strM99174n, jLongValue, jLongValue2, bVar);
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
            bVar.f101804m.f101793t.setValue((List) obj);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: ym.g$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodSugarDetailViewModel$queryMaxMinData$1", m71961f = "BloodSugarDetailViewModel.kt", m71962l = {51}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101805h;

        /* JADX INFO: renamed from: i */
        public long f101806i;

        /* JADX INFO: renamed from: j */
        public long f101807j;

        /* JADX INFO: renamed from: k */
        public int f101808k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Date f101809l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C20717g f101810m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Date date, C20717g c20717g, InterfaceC2014e<? super c> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101809l = date;
            this.f101810m = c20717g;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new c(this.f101809l, this.f101810m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            c cVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101808k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m(this.f101809l);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                InterfaceC16211x0 interfaceC16211x0 = this.f101810m.f101792s;
                strM99174n.getClass();
                this.f101805h = C13441l.m71974a(strM99174n);
                this.f101806i = jLongValue;
                this.f101807j = jLongValue2;
                this.f101808k = 1;
                cVar = this;
                obj = interfaceC16211x0.mo81808e(strM99174n, jLongValue, jLongValue2, cVar);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                cVar = this;
            }
            cVar.f101810m.f101795v.setValue((C2281o) obj);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20717g() {
        InterfaceC2058w<List<C16508g>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f101793t = interfaceC2058wM8759a;
        this.f101794u = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<C2281o> interfaceC2058wM8759a2 = C2045m0.m8759a(null);
        this.f101795v = interfaceC2058wM8759a2;
        this.f101796w = C2030f.m8696b(interfaceC2058wM8759a2);
        m97415X(new Date());
        m97416Y(new Date());
        this.f101797x = new a();
    }

    /* JADX INFO: renamed from: U */
    public final InterfaceC2041k0<List<C16508g>> m97412U() {
        return this.f101794u;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2041k0<C2281o> m97413V() {
        return this.f101796w;
    }

    /* JADX INFO: renamed from: W */
    public final DatePickerView.InterfaceC12869b m97414W() {
        return this.f101797x;
    }

    /* JADX INFO: renamed from: X */
    public final void m97415X(Date date) {
        date.getClass();
        m8339P(new b(date, this, null));
    }

    /* JADX INFO: renamed from: Y */
    public final void m97416Y(Date date) {
        date.getClass();
        m8339P(new c(date, this, null));
    }
}
