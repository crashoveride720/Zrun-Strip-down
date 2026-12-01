package p764ym;

import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import ml.InterfaceC16160q5;
import nl.C16526y;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p467lq.C15836a;
import p585ql.C17726d0;
import p739xn.C20232n;
import p765yn.C20803r;
import p789zl.C21275b0;
import p789zl.C21318t0;

/* JADX INFO: renamed from: ym.g1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20719g1 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16160q5 f101811s = C17726d0.f90531a.m86442b().mo66924B();

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<List<Integer>> f101812t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<List<Integer>> f101813u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2058w<C16526y> f101814v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2041k0<C16526y> f101815w;

    /* JADX INFO: renamed from: x */
    public final DatePickerView.InterfaceC12869b f101816x;

    /* JADX INFO: renamed from: ym.g1$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20719g1.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20719g1.this.m97420V(date2);
        }
    }

    public C20719g1() {
        InterfaceC2058w<List<Integer>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97730q(0, 0, 0, 0, 0, 0, 0));
        this.f101812t = interfaceC2058wM8759a;
        this.f101813u = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<C16526y> interfaceC2058wM8759a2 = C2045m0.m8759a(new C16526y(0, 0, 0, 0, 0L, 0, "", 0, 45, null));
        this.f101814v = interfaceC2058wM8759a2;
        this.f101815w = C2030f.m8696b(interfaceC2058wM8759a2);
        m97420V(C21318t0.f103244a.m99342h(new Date()));
        this.f101816x = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public final void m97420V(Date date) {
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        strM99174n.getClass();
        C16526y c16526y = new C16526y(0, 0, 0, 0, 0L, 0, strM99174n, 0, 45, null);
        int iM99341g = C21318t0.f103244a.m99341g(date);
        ArrayList arrayList = new ArrayList();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        for (int i10 = 0; i10 < iM99341g; i10++) {
            C21318t0 c21318t0 = C21318t0.f103244a;
            Date time = calendar.getTime();
            time.getClass();
            C20232n<Long, Long> c20232nM99347m = c21318t0.m99347m(time);
            C16526y c16526yMo82028f = this.f101811s.mo82028f(strM99174n, c20232nM99347m.m95606a().longValue(), c20232nM99347m.m95607b().longValue());
            if (c16526yMo82028f != null) {
                arrayList.add(Integer.valueOf(c16526yMo82028f.m83115g()));
                c16526y.m83121m(c16526y.m83115g() + c16526yMo82028f.m83115g());
                c16526y.m83118j(c16526y.m83110b() + c16526yMo82028f.m83110b());
                c16526y.m83117i(c16526y.m83109a() + c16526yMo82028f.m83109a());
                c16526y.m83120l(c16526y.m83114f() + c16526yMo82028f.m83114f());
            } else {
                arrayList.add(0);
            }
            calendar.add(5, 1);
        }
        this.f101812t.setValue(arrayList);
        this.f101814v.setValue(c16526y);
    }

    /* JADX INFO: renamed from: S */
    public final InterfaceC2041k0<List<Integer>> m97421S() {
        return this.f101813u;
    }

    /* JADX INFO: renamed from: T */
    public final DatePickerView.InterfaceC12869b m97422T() {
        return this.f101816x;
    }

    /* JADX INFO: renamed from: U */
    public final InterfaceC2041k0<C16526y> m97423U() {
        return this.f101815w;
    }
}
