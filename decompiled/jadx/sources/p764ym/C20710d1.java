package p764ym;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import ml.InterfaceC16160q5;
import nl.C16526y;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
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
import p765yn.C20771a0;
import p765yn.C20803r;
import p789zl.C21275b0;
import p789zl.C21318t0;

/* JADX INFO: renamed from: ym.d1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20710d1 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<List<Integer>> f101704s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<List<Integer>> f101705t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<C16526y> f101706u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<C16526y> f101707v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC16160q5 f101708w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC16571p<Integer, Integer, C20221e0> f101709x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC16567l<Boolean, C20221e0> f101710y;

    /* JADX INFO: renamed from: z */
    public final DatePickerView.InterfaceC12869b f101711z;

    /* JADX INFO: renamed from: ym.d1$a */
    public static final class a implements DatePickerView.InterfaceC12869b {
        public a() {
        }

        @Override // com.zijun.zrun.p266ui.view.DatePickerView.InterfaceC12869b
        /* JADX INFO: renamed from: a */
        public void mo69610a(Date date, int i10, Date date2, Date date3) {
            date.getClass();
            date2.getClass();
            date3.getClass();
            C15836a.f84054a.m80962q(C20710d1.this.m8338O()).mo80953a("时间选择：" + date, new Object[0]);
            C20710d1.this.m97368c0(date);
        }
    }

    /* JADX INFO: renamed from: ym.d1$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StepDayViewModel$queryData$1", m71961f = "StepDayViewModel.kt", m71962l = {PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public long f101713h;

        /* JADX INFO: renamed from: i */
        public long f101714i;

        /* JADX INFO: renamed from: j */
        public Object f101715j;

        /* JADX INFO: renamed from: k */
        public int f101716k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Date f101717l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C20710d1 f101718m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Date date, C20710d1 c20710d1, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f101717l = date;
            this.f101718m = c20710d1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f101717l, this.f101718m, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            b bVar;
            long j10;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101716k;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C20232n<Long, Long> c20232nM99347m = C21318t0.f103244a.m99347m(this.f101717l);
                long jLongValue = c20232nM99347m.m95606a().longValue();
                long jLongValue2 = c20232nM99347m.m95607b().longValue();
                C15836a.f84054a.m80962q(this.f101718m.m8338O()).mo80953a("时间选择：startOfDay " + jLongValue + "  endOfDay " + jLongValue2, new Object[0]);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC16160q5 interfaceC16160q5 = this.f101718m.f101708w;
                strM99174n.getClass();
                this.f101715j = C13441l.m71974a(strM99174n);
                this.f101713h = jLongValue;
                this.f101714i = jLongValue2;
                this.f101716k = 1;
                bVar = this;
                obj = interfaceC16160q5.mo82024a(strM99174n, jLongValue, jLongValue2, bVar);
                if (obj == objM10689f) {
                    return objM10689f;
                }
                j10 = jLongValue;
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j10 = this.f101713h;
                C20234p.m95621b(obj);
                bVar = this;
            }
            List list = (List) obj;
            C15836a.f84054a.m80962q(bVar.f101718m.m8338O()).mo80953a("查询到的数据：" + list, new Object[0]);
            bVar.f101718m.m97367b0(list, j10);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C20710d1() {
        InterfaceC2058w<List<Integer>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97730q(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0));
        this.f101704s = interfaceC2058wM8759a;
        this.f101705t = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<C16526y> interfaceC2058wM8759a2 = C2045m0.m8759a(null);
        this.f101706u = interfaceC2058wM8759a2;
        this.f101707v = C2030f.m8696b(interfaceC2058wM8759a2);
        this.f101708w = C17726d0.f90531a.m86442b().mo66924B();
        m97368c0(new Date());
        this.f101709x = new InterfaceC16571p() { // from class: ym.b1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C20710d1.m97358S(this.f101700a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        };
        this.f101710y = new InterfaceC16567l() { // from class: ym.c1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C20710d1.m97357R(this.f101701a, ((Boolean) obj).booleanValue());
            }
        };
        this.f101711z = new a();
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m97357R(C20710d1 c20710d1, boolean z10) {
        C15836a.f84054a.m80962q(c20710d1.m8338O()).mo80953a("停止滑动 isPre：" + z10, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m97358S(C20710d1 c20710d1, int i10, int i11) {
        C15836a.f84054a.m80962q(c20710d1.m8338O()).mo80953a("数据监听 index：" + i10 + "  value: " + i11, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: W */
    public final InterfaceC2041k0<List<Integer>> m97362W() {
        return this.f101705t;
    }

    /* JADX INFO: renamed from: X */
    public final DatePickerView.InterfaceC12869b m97363X() {
        return this.f101711z;
    }

    /* JADX INFO: renamed from: Y */
    public final InterfaceC16567l<Boolean, C20221e0> m97364Y() {
        return this.f101710y;
    }

    /* JADX INFO: renamed from: Z */
    public final InterfaceC16571p<Integer, Integer, C20221e0> m97365Z() {
        return this.f101709x;
    }

    /* JADX INFO: renamed from: a0 */
    public final InterfaceC2041k0<C16526y> m97366a0() {
        return this.f101707v;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m97367b0(List<C16526y> list, long j10) {
        ArrayList arrayList = new ArrayList(24);
        int i10 = 0;
        for (int i11 = 0; i11 < 24; i11++) {
            arrayList.add(0);
        }
        for (Object obj : list) {
            int i12 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            C16526y c16526y = (C16526y) obj;
            long jM83116h = c16526y.m83116h();
            if (jM83116h >= j10) {
                long j11 = 60;
                int i13 = (int) (((jM83116h - j10) / j11) / j11);
                if (i10 == 0) {
                    arrayList.set(i13, Integer.valueOf(c16526y.m83115g()));
                } else {
                    arrayList.set(i13, Integer.valueOf(c16526y.m83115g() - list.get(i10 - 1).m83115g()));
                }
            }
            c16526y.m83110b();
            c16526y.m83114f();
            c16526y.m83109a();
            i10 = i12;
        }
        if (!list.isEmpty()) {
            this.f101706u.setValue((C16526y) C20771a0.m97544j0(list));
        }
        this.f101704s.setValue(arrayList);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m97368c0(Date date) {
        m8339P(new b(date, this, null));
    }
}
