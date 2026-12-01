package p764ym;

import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1812m6;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import nl.C16526y;
import no.InterfaceC16571p;
import p034bl.AbstractC1636e;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21318t0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: ym.f1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20716f1 extends AbstractC1636e<AbstractC1812m6> {

    /* JADX INFO: renamed from: i */
    public C20719g1 f101783i;

    /* JADX INFO: renamed from: ym.f1$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StepMonthFragment$observe$1", m71961f = "StepMonthFragment.kt", m71962l = {21}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f101784h;

        /* JADX INFO: renamed from: i */
        public int f101785i;

        /* JADX INFO: renamed from: ym.f1$a$a, reason: collision with other inner class name */
        public static final class C21793a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20716f1 f101787a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f101788b;

            public C21793a(C20716f1 c20716f1, int i10) {
                this.f101787a = c20716f1;
                this.f101788b = i10;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<Integer> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Iterator<Integer> it = list.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    if (it.next().intValue() > 0) {
                        ((AbstractC1812m6) this.f101787a.m8331l()).f8411E.m69688i(list, this.f101788b, i10 + 1);
                        return C20221e0.f100007a;
                    }
                    i10++;
                }
                i10 = -1;
                ((AbstractC1812m6) this.f101787a.m8331l()).f8411E.m69688i(list, this.f101788b, i10 + 1);
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C20716f1.this.new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101785i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                int iM99171i = C21275b0.f103086a.m99171i("target_step", 10000);
                C20719g1 c20719g1 = C20716f1.this.f101783i;
                if (c20719g1 == null) {
                    C15526s.m79949m("viewModel");
                    c20719g1 = null;
                }
                InterfaceC2041k0<List<Integer>> interfaceC2041k0M97421S = c20719g1.m97421S();
                C21793a c21793a = new C21793a(C20716f1.this, iM99171i);
                this.f101784h = iM99171i;
                this.f101785i = 1;
                if (interfaceC2041k0M97421S.mo1397a(c21793a, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ym.f1$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StepMonthFragment$observe$2", m71961f = "StepMonthFragment.kt", m71962l = {28}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f101789h;

        /* JADX INFO: renamed from: ym.f1$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20716f1 f101791a;

            public a(C20716f1 c20716f1) {
                this.f101791a = c20716f1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                ((AbstractC1812m6) this.f101791a.m8331l()).f8408B.setText(C21328y0.f103277a.m99409e(c16526y.m83110b() / 1000.0f));
                ((AbstractC1812m6) this.f101791a.m8331l()).f8409C.setText(String.valueOf(c16526y.m83109a() / 1000));
                ((AbstractC1812m6) this.f101791a.m8331l()).f8412F.setText(C21318t0.f103244a.m99336b(c16526y.m83114f()));
                return C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C20716f1.this.new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101789h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C20719g1 c20719g1 = C20716f1.this.f101783i;
                if (c20719g1 == null) {
                    C15526s.m79949m("viewModel");
                    c20719g1 = null;
                }
                InterfaceC2041k0<C16526y> interfaceC2041k0M97423U = c20719g1.m97423U();
                a aVar = new a(C20716f1.this);
                this.f101789h = 1;
                if (interfaceC2041k0M97423U.mo1397a(aVar, this) == objM10689f) {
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
        return R.layout.fragment_step_month;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        ((AbstractC1812m6) m8331l()).f8407A.setMode(2);
        DatePickerView datePickerView = ((AbstractC1812m6) m8331l()).f8407A;
        C20719g1 c20719g1 = this.f101783i;
        if (c20719g1 == null) {
            C15526s.m79949m("viewModel");
            c20719g1 = null;
        }
        datePickerView.setOnDateChangeListener(c20719g1.m97422T());
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        this.f101783i = (C20719g1) new C1068z0(this).m5381c(C15512k0.m79893b(C20719g1.class));
        C20852i.m97865d(C1049q.m5330a(this), null, null, new a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new b(null), 3, null);
    }
}
