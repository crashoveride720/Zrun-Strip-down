package p764ym;

import android.widget.TextView;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1785k6;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;
import com.zijun.zrun.p266ui.view.StepDayChart;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import nl.C16526y;
import no.InterfaceC16571p;
import p034bl.AbstractC1636e;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21318t0;

/* JADX INFO: renamed from: ym.a1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20701a1 extends AbstractC1636e<AbstractC1785k6> {

    /* JADX INFO: renamed from: i */
    public C20710d1 f101614i;

    /* JADX INFO: renamed from: j */
    public final List<Integer> f101615j = C20803r.m97730q(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);

    /* JADX INFO: renamed from: ym.a1$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StepDayFragment$observe$1", m71961f = "StepDayFragment.kt", m71962l = {52}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f101616h;

        /* JADX INFO: renamed from: i */
        public int f101617i;

        /* JADX INFO: renamed from: ym.a1$a$a, reason: collision with other inner class name */
        public static final class C21792a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20701a1 f101619a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f101620b;

            public C21792a(C20701a1 c20701a1, int i10) {
                this.f101619a = c20701a1;
                this.f101620b = i10;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<Integer> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                int i10 = 0;
                C15836a.f84054a.m80962q(this.f101619a.m8332m()).mo80953a("Flow返回的数据：" + list, new Object[0]);
                Iterator<Integer> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().intValue() > 0) {
                        ((AbstractC1785k6) this.f101619a.m8331l()).f8278E.m69678k(list, this.f101620b, i10 + 1);
                        return C20221e0.f100007a;
                    }
                    i10++;
                }
                i10 = -1;
                ((AbstractC1785k6) this.f101619a.m8331l()).f8278E.m69678k(list, this.f101620b, i10 + 1);
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C20701a1.this.new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101617i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                int iM99171i = C21275b0.f103086a.m99171i("target_step", 10000);
                C20710d1 c20710d1 = C20701a1.this.f101614i;
                if (c20710d1 == null) {
                    C15526s.m79949m("viewModel");
                    c20710d1 = null;
                }
                InterfaceC2041k0<List<Integer>> interfaceC2041k0M97362W = c20710d1.m97362W();
                C21792a c21792a = new C21792a(C20701a1.this, iM99171i);
                this.f101616h = iM99171i;
                this.f101617i = 1;
                if (interfaceC2041k0M97362W.mo1397a(c21792a, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: ym.a1$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StepDayFragment$observe$2", m71961f = "StepDayFragment.kt", m71962l = {62}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f101621h;

        /* JADX INFO: renamed from: ym.a1$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20701a1 f101623a;

            public a(C20701a1 c20701a1) {
                this.f101623a = c20701a1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f101623a.m8332m()).mo80953a("Flow返回的总数据：" + c16526y, new Object[0]);
                if (c16526y != null) {
                    TextView textView = ((AbstractC1785k6) this.f101623a.m8331l()).f8275B;
                    C15518n0 c15518n0 = C15518n0.f83341a;
                    textView.setText(String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{C13431b.m71957d(c16526y.m83110b() / 1000.0f)}, 1)));
                    ((AbstractC1785k6) this.f101623a.m8331l()).f8279F.setText(C21318t0.f103244a.m99336b(c16526y.m83114f()));
                    ((AbstractC1785k6) this.f101623a.m8331l()).f8276C.setText(String.valueOf(c16526y.m83109a() / 1000));
                }
                return C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C20701a1.this.new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101621h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C20710d1 c20710d1 = C20701a1.this.f101614i;
                if (c20710d1 == null) {
                    C15526s.m79949m("viewModel");
                    c20710d1 = null;
                }
                InterfaceC2041k0<C16526y> interfaceC2041k0M97366a0 = c20710d1.m97366a0();
                a aVar = new a(C20701a1.this);
                this.f101621h = 1;
                if (interfaceC2041k0M97366a0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_step_day;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        ((AbstractC1785k6) m8331l()).f8274A.setMode(0);
        ((AbstractC1785k6) m8331l()).f8278E.m69678k(this.f101615j, 10000, 6);
        StepDayChart stepDayChart = ((AbstractC1785k6) m8331l()).f8278E;
        C20710d1 c20710d1 = this.f101614i;
        C20710d1 c20710d2 = null;
        if (c20710d1 == null) {
            C15526s.m79949m("viewModel");
            c20710d1 = null;
        }
        stepDayChart.m69677j(c20710d1.m97365Z());
        StepDayChart stepDayChart2 = ((AbstractC1785k6) m8331l()).f8278E;
        C20710d1 c20710d3 = this.f101614i;
        if (c20710d3 == null) {
            C15526s.m79949m("viewModel");
            c20710d3 = null;
        }
        stepDayChart2.m69676i(c20710d3.m97364Y());
        DatePickerView datePickerView = ((AbstractC1785k6) m8331l()).f8274A;
        C20710d1 c20710d4 = this.f101614i;
        if (c20710d4 == null) {
            C15526s.m79949m("viewModel");
        } else {
            c20710d2 = c20710d4;
        }
        datePickerView.setOnDateChangeListener(c20710d2.m97363X());
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        this.f101614i = (C20710d1) new C1068z0(this).m5381c(C15512k0.m79893b(C20710d1.class));
        C20852i.m97865d(C1049q.m5330a(this), null, null, new a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new b(null), 3, null);
    }
}
