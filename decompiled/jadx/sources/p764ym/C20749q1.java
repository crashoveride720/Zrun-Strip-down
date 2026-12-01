package p764ym;

import bo.InterfaceC2014e;
import cm.C2265i1;
import co.C2524c;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.Date;
import java.util.List;
import ml.InterfaceC16076g6;
import nl.C16498a0;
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

/* JADX INFO: renamed from: ym.q1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20749q1 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16076g6 f101920s = C17726d0.f90531a.m86442b().mo66926D();

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<List<C16498a0>> f101921t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<List<C16498a0>> f101922u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2058w<C2265i1> f101923v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2041k0<C2265i1> f101924w;

    /* JADX INFO: renamed from: x */
    public final DatePickerView.InterfaceC12869b f101925x;

    /* JADX INFO: renamed from: ym.q1$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20749q1.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20749q1.this.m97491X(date2);
            C20749q1.this.m97492Y(date2);
        }
    }

    /* JADX INFO: renamed from: ym.q1$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.TempDetailsViewModel$queryDayData$1", m71961f = "TempDetailsViewModel.kt", m71962l = {44}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101927h;

        /* JADX INFO: renamed from: i */
        public long f101928i;

        /* JADX INFO: renamed from: j */
        public long f101929j;

        /* JADX INFO: renamed from: k */
        public int f101930k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Date f101931l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C20749q1 f101932m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Date date, C20749q1 c20749q1, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101931l = date;
            this.f101932m = c20749q1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f101931l, this.f101932m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            b bVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101930k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m(this.f101931l);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                InterfaceC16076g6 interfaceC16076g6 = this.f101932m.f101920s;
                strM99174n.getClass();
                this.f101927h = C13441l.m71974a(strM99174n);
                this.f101928i = jLongValue;
                this.f101929j = jLongValue2;
                this.f101930k = 1;
                bVar = this;
                obj = interfaceC16076g6.mo81846a(strM99174n, jLongValue, jLongValue2, bVar);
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
            bVar.f101932m.f101921t.setValue((List) obj);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: ym.q1$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.TempDetailsViewModel$queryMaxMinData$1", m71961f = "TempDetailsViewModel.kt", m71962l = {51}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f101933h;

        /* JADX INFO: renamed from: i */
        public long f101934i;

        /* JADX INFO: renamed from: j */
        public long f101935j;

        /* JADX INFO: renamed from: k */
        public int f101936k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Date f101937l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C20749q1 f101938m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Date date, C20749q1 c20749q1, InterfaceC2014e<? super c> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101937l = date;
            this.f101938m = c20749q1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new c(this.f101937l, this.f101938m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            c cVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101936k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m(this.f101937l);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                InterfaceC16076g6 interfaceC16076g6 = this.f101938m.f101920s;
                strM99174n.getClass();
                this.f101933h = C13441l.m71974a(strM99174n);
                this.f101934i = jLongValue;
                this.f101935j = jLongValue2;
                this.f101936k = 1;
                cVar = this;
                obj = interfaceC16076g6.mo81850e(strM99174n, jLongValue, jLongValue2, cVar);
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
            cVar.f101938m.f101923v.setValue((C2265i1) obj);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20749q1() {
        InterfaceC2058w<List<C16498a0>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f101921t = interfaceC2058wM8759a;
        this.f101922u = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<C2265i1> interfaceC2058wM8759a2 = C2045m0.m8759a(null);
        this.f101923v = interfaceC2058wM8759a2;
        this.f101924w = C2030f.m8696b(interfaceC2058wM8759a2);
        m97491X(new Date());
        m97492Y(new Date());
        this.f101925x = new a();
    }

    /* JADX INFO: renamed from: U */
    public final DatePickerView.InterfaceC12869b m97488U() {
        return this.f101925x;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2041k0<List<C16498a0>> m97489V() {
        return this.f101922u;
    }

    /* JADX INFO: renamed from: W */
    public final InterfaceC2041k0<C2265i1> m97490W() {
        return this.f101924w;
    }

    /* JADX INFO: renamed from: X */
    public final void m97491X(Date date) {
        date.getClass();
        m8339P(new b(date, this, null));
    }

    /* JADX INFO: renamed from: Y */
    public final void m97492Y(Date date) {
        date.getClass();
        m8339P(new c(date, this, null));
    }
}
