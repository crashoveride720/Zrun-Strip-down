package p764ym;

import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import ml.InterfaceC16160q5;
import nl.C16526y;
import no.InterfaceC16567l;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20803r;
import p789zl.C21275b0;
import p789zl.C21318t0;

/* JADX INFO: renamed from: ym.j1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20728j1 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16160q5 f101855s = C17726d0.f90531a.m86442b().mo66924B();

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<List<Integer>> f101856t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<List<Integer>> f101857u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2058w<C16526y> f101858v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2041k0<C16526y> f101859w;

    /* JADX INFO: renamed from: x */
    public final DatePickerView.InterfaceC12869b f101860x;

    /* JADX INFO: renamed from: ym.j1$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20728j1.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20728j1.this.m97452X(date2);
        }
    }

    /* JADX INFO: renamed from: ym.j1$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StepWeekViewModel$queryWeekData$1", m71961f = "StepWeekViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f101862h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Date f101863i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C20728j1 f101864j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Date date, C20728j1 c20728j1, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101863i = date;
            this.f101864j = c20728j1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f101863i, this.f101864j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f101862h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            ArrayList arrayList = new ArrayList();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(this.f101863i);
            int iM83110b = 0;
            int iM83109a = 0;
            int iM83114f = 0;
            for (int i10 = 0; i10 < 7; i10++) {
                C21318t0 c21318t0 = C21318t0.f103244a;
                Date time = calendar.getTime();
                time.getClass();
                C20232n<Long, Long> c20232nM99347m = c21318t0.m99347m(time);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC16160q5 interfaceC16160q5 = this.f101864j.f101855s;
                strM99174n.getClass();
                C16526y c16526yMo82028f = interfaceC16160q5.mo82028f(strM99174n, jLongValue, jLongValue2);
                if (c16526yMo82028f != null) {
                    iM83110b += c16526yMo82028f.m83110b();
                    iM83114f += c16526yMo82028f.m83114f();
                    iM83109a += c16526yMo82028f.m83109a();
                    arrayList.add(C13431b.m71958e(c16526yMo82028f.m83115g()));
                } else {
                    arrayList.add(C13431b.m71958e(0));
                }
                calendar.add(5, 1);
            }
            this.f101864j.f101858v.setValue(new C16526y(0, C20771a0.m97556v0(arrayList), iM83110b, iM83109a, 0L, iM83114f, "", 1, 1, null));
            this.f101864j.f101856t.setValue(arrayList);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20728j1() {
        InterfaceC2058w<List<Integer>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97730q(0, 0, 0, 0, 0, 0, 0));
        this.f101856t = interfaceC2058wM8759a;
        this.f101857u = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<C16526y> interfaceC2058wM8759a2 = C2045m0.m8759a(null);
        this.f101858v = interfaceC2058wM8759a2;
        this.f101859w = C2030f.m8696b(interfaceC2058wM8759a2);
        m97452X(C21318t0.f103244a.m99344j(new Date()));
        this.f101860x = new a();
    }

    /* JADX INFO: renamed from: U */
    public final DatePickerView.InterfaceC12869b m97449U() {
        return this.f101860x;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2041k0<C16526y> m97450V() {
        return this.f101859w;
    }

    /* JADX INFO: renamed from: W */
    public final InterfaceC2041k0<List<Integer>> m97451W() {
        return this.f101857u;
    }

    /* JADX INFO: renamed from: X */
    public final void m97452X(Date date) {
        date.getClass();
        m8339P(new b(date, this, null));
    }
}
