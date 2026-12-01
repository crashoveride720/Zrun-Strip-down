package p764ym;

import android.widget.TextView;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1838o6;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;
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
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21318t0;

/* JADX INFO: renamed from: ym.i1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20725i1 extends AbstractC1636e<AbstractC1838o6> {

    /* JADX INFO: renamed from: i */
    public C20728j1 f101834i;

    /* JADX INFO: renamed from: ym.i1$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StepWeekFragment$observe$1", m71961f = "StepWeekFragment.kt", m71962l = {24}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f101835h;

        /* JADX INFO: renamed from: i */
        public int f101836i;

        /* JADX INFO: renamed from: ym.i1$a$a, reason: collision with other inner class name */
        public static final class C21795a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20725i1 f101838a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f101839b;

            public C21795a(C20725i1 c20725i1, int i10) {
                this.f101838a = c20725i1;
                this.f101839b = i10;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<Integer> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Iterator<Integer> it = list.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    if (it.next().intValue() > 0) {
                        ((AbstractC1838o6) this.f101838a.m8331l()).f8517E.m69698i(list, "", this.f101839b, i10 + 1);
                        return C20221e0.f100007a;
                    }
                    i10++;
                }
                i10 = -1;
                ((AbstractC1838o6) this.f101838a.m8331l()).f8517E.m69698i(list, "", this.f101839b, i10 + 1);
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C20725i1.this.new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101836i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                int iM99171i = C21275b0.f103086a.m99171i("target_step", 10000);
                C20728j1 c20728j1 = C20725i1.this.f101834i;
                if (c20728j1 == null) {
                    C15526s.m79949m("viewModel");
                    c20728j1 = null;
                }
                InterfaceC2041k0<List<Integer>> interfaceC2041k0M97451W = c20728j1.m97451W();
                C21795a c21795a = new C21795a(C20725i1.this, iM99171i);
                this.f101835h = iM99171i;
                this.f101836i = 1;
                if (interfaceC2041k0M97451W.mo1397a(c21795a, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ym.i1$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StepWeekFragment$observe$2", m71961f = "StepWeekFragment.kt", m71962l = {31}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f101840h;

        /* JADX INFO: renamed from: ym.i1$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20725i1 f101842a;

            public a(C20725i1 c20725i1) {
                this.f101842a = c20725i1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f101842a.m8332m()).mo80953a("Flow返回的总数据：" + c16526y, new Object[0]);
                if (c16526y != null) {
                    TextView textView = ((AbstractC1838o6) this.f101842a.m8331l()).f8514B;
                    C15518n0 c15518n0 = C15518n0.f83341a;
                    textView.setText(String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{C13431b.m71957d(c16526y.m83110b() / 1000.0f)}, 1)));
                    ((AbstractC1838o6) this.f101842a.m8331l()).f8518F.setText(C21318t0.f103244a.m99336b(c16526y.m83114f()));
                    ((AbstractC1838o6) this.f101842a.m8331l()).f8515C.setText(String.valueOf(c16526y.m83109a() / 1000));
                }
                return C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C20725i1.this.new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101840h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C20728j1 c20728j1 = C20725i1.this.f101834i;
                if (c20728j1 == null) {
                    C15526s.m79949m("viewModel");
                    c20728j1 = null;
                }
                InterfaceC2041k0<C16526y> interfaceC2041k0M97450V = c20728j1.m97450V();
                a aVar = new a(C20725i1.this);
                this.f101840h = 1;
                if (interfaceC2041k0M97450V.mo1397a(aVar, this) == objM10689f) {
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
        return R.layout.fragment_step_week;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        ((AbstractC1838o6) m8331l()).f8513A.setMode(1);
        DatePickerView datePickerView = ((AbstractC1838o6) m8331l()).f8513A;
        C20728j1 c20728j1 = this.f101834i;
        if (c20728j1 == null) {
            C15526s.m79949m("viewModel");
            c20728j1 = null;
        }
        datePickerView.setOnDateChangeListener(c20728j1.m97449U());
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        this.f101834i = (C20728j1) new C1068z0(this).m5381c(C15512k0.m79893b(C20728j1.class));
        C20852i.m97865d(C1049q.m5330a(this), null, null, new a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new b(null), 3, null);
    }
}
