package p764ym;

import bo.InterfaceC2014e;
import cm.C2274l1;
import co.C2524c;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.Date;
import java.util.List;
import ml.InterfaceC16153p6;
import nl.C16500b0;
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

/* JADX INFO: renamed from: ym.s1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20755s1 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16153p6 f101941s = C17726d0.f90531a.m86442b().mo66927E();

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<List<C16500b0>> f101942t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<List<C16500b0>> f101943u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2058w<C2274l1> f101944v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2041k0<C2274l1> f101945w;

    /* JADX INFO: renamed from: x */
    public final DatePickerView.InterfaceC12869b f101946x;

    /* JADX INFO: renamed from: ym.s1$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20755s1.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20755s1.this.m97501X(date2);
            C20755s1.this.m97502Y(date2);
        }
    }

    /* JADX INFO: renamed from: ym.s1$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.UricAcidDetailsViewModel$queryDayData$1", m71961f = "UricAcidDetailsViewModel.kt", m71962l = {43}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101948h;

        /* JADX INFO: renamed from: i */
        public long f101949i;

        /* JADX INFO: renamed from: j */
        public long f101950j;

        /* JADX INFO: renamed from: k */
        public int f101951k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Date f101952l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C20755s1 f101953m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Date date, C20755s1 c20755s1, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101952l = date;
            this.f101953m = c20755s1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f101952l, this.f101953m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            b bVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101951k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m(this.f101952l);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                InterfaceC16153p6 interfaceC16153p6 = this.f101953m.f101941s;
                strM99174n.getClass();
                this.f101948h = C13441l.m71974a(strM99174n);
                this.f101949i = jLongValue;
                this.f101950j = jLongValue2;
                this.f101951k = 1;
                bVar = this;
                obj = interfaceC16153p6.mo82015a(strM99174n, jLongValue, jLongValue2, bVar);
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
            bVar.f101953m.f101942t.setValue((List) obj);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: ym.s1$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.UricAcidDetailsViewModel$queryMaxMinData$1", m71961f = "UricAcidDetailsViewModel.kt", m71962l = {51}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101954h;

        /* JADX INFO: renamed from: i */
        public long f101955i;

        /* JADX INFO: renamed from: j */
        public long f101956j;

        /* JADX INFO: renamed from: k */
        public int f101957k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Date f101958l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C20755s1 f101959m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Date date, C20755s1 c20755s1, InterfaceC2014e<? super c> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101958l = date;
            this.f101959m = c20755s1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new c(this.f101958l, this.f101959m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            c cVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101957k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m(this.f101958l);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                InterfaceC16153p6 interfaceC16153p6 = this.f101959m.f101941s;
                strM99174n.getClass();
                this.f101954h = C13441l.m71974a(strM99174n);
                this.f101955i = jLongValue;
                this.f101956j = jLongValue2;
                this.f101957k = 1;
                cVar = this;
                obj = interfaceC16153p6.mo82019e(strM99174n, jLongValue, jLongValue2, cVar);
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
            cVar.f101959m.f101944v.setValue((C2274l1) obj);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20755s1() {
        InterfaceC2058w<List<C16500b0>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f101942t = interfaceC2058wM8759a;
        this.f101943u = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<C2274l1> interfaceC2058wM8759a2 = C2045m0.m8759a(null);
        this.f101944v = interfaceC2058wM8759a2;
        this.f101945w = C2030f.m8696b(interfaceC2058wM8759a2);
        m97501X(new Date());
        m97502Y(new Date());
        this.f101946x = new a();
    }

    /* JADX INFO: renamed from: U */
    public final InterfaceC2041k0<C2274l1> m97498U() {
        return this.f101945w;
    }

    /* JADX INFO: renamed from: V */
    public final DatePickerView.InterfaceC12869b m97499V() {
        return this.f101946x;
    }

    /* JADX INFO: renamed from: W */
    public final InterfaceC2041k0<List<C16500b0>> m97500W() {
        return this.f101943u;
    }

    /* JADX INFO: renamed from: X */
    public final void m97501X(Date date) {
        date.getClass();
        m8339P(new b(date, this, null));
    }

    /* JADX INFO: renamed from: Y */
    public final void m97502Y(Date date) {
        date.getClass();
        m8339P(new c(date, this, null));
    }
}
