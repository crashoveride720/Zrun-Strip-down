package p764ym;

import android.widget.TextView;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1701e6;
import bo.InterfaceC2014e;
import cm.C2259g1;
import co.C2524c;
import com.drake.spannable.span.ColorSpan;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;
import com.zijun.zrun.p266ui.view.SleepPieChartView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p034bl.AbstractC1636e;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p409j8.C14784f;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import sa.C18444a;

/* JADX INFO: renamed from: ym.l0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20733l0 extends AbstractC1636e<AbstractC1701e6> {

    /* JADX INFO: renamed from: i */
    public C20736m0 f101867i;

    /* JADX INFO: renamed from: ym.l0$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.SleepMonthFragment$observe$1", m71961f = "SleepMonthFragment.kt", m71962l = {22}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f101868h;

        /* JADX INFO: renamed from: ym.l0$a$a, reason: collision with other inner class name */
        public static final class C21796a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20733l0 f101870a;

            public C21796a(C20733l0 c20733l0) {
                this.f101870a = c20733l0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C2259g1> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (!list.isEmpty()) {
                    Iterator<C2259g1> it = list.iterator();
                    int i10 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i10 = -1;
                            break;
                        }
                        if (it.next().m9443d() > 0) {
                            break;
                        }
                        i10++;
                    }
                    ((AbstractC1701e6) this.f101870a.m8331l()).f7808N.m69654i(C20771a0.m97517F0(list), 10000, i10 + 1);
                    this.f101870a.m97456u(list);
                }
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C20733l0.this.new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101868h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C20736m0 c20736m0 = C20733l0.this.f101867i;
                if (c20736m0 == null) {
                    C15526s.m79949m("viewModel");
                    c20736m0 = null;
                }
                InterfaceC2041k0<List<C2259g1>> interfaceC2041k0M97463V = c20736m0.m97463V();
                C21796a c21796a = new C21796a(C20733l0.this);
                this.f101868h = 1;
                if (interfaceC2041k0M97463V.mo1397a(c21796a, this) == objM10689f) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public final void m97456u(List<C2259g1> list) {
        int i10;
        List<C2259g1> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            i10 = 0;
        } else {
            Iterator<T> it = list2.iterator();
            i10 = 0;
            while (it.hasNext()) {
                if (((C2259g1) it.next()).m9443d() > 0 && (i10 = i10 + 1) < 0) {
                    C20803r.m97733t();
                }
            }
        }
        if (i10 == 0) {
            i10 = 1;
        }
        Iterator<T> it2 = list2.iterator();
        int iM9440a = 0;
        while (it2.hasNext()) {
            iM9440a += ((C2259g1) it2.next()).m9440a();
        }
        int i11 = iM9440a / i10;
        Iterator<T> it3 = list2.iterator();
        int iM9442c = 0;
        while (it3.hasNext()) {
            iM9442c += ((C2259g1) it3.next()).m9442c();
        }
        int i12 = iM9442c / i10;
        Iterator<T> it4 = list2.iterator();
        int iM9441b = 0;
        while (it4.hasNext()) {
            iM9441b += ((C2259g1) it4.next()).m9441b();
        }
        int i13 = iM9441b / i10;
        ((AbstractC1701e6) m8331l()).f7795A.setText((i11 / 60) + getString(R.string.common_hour) + (i11 % 60) + getString(R.string.common_minute));
        ((AbstractC1701e6) m8331l()).f7805K.setText((i12 / 60) + getString(R.string.common_hour) + (i12 % 60) + getString(R.string.common_minute));
        ((AbstractC1701e6) m8331l()).f7801G.setText((i13 / 60) + getString(R.string.common_hour) + (i13 % 60) + getString(R.string.common_minute));
        int i14 = i11 + i12 + i13;
        if (i14 < 360) {
            TextView textView = ((AbstractC1701e6) m8331l()).f7811Q;
            String string = getString(R.string.sleep_detail_low);
            string.getClass();
            textView.setText(C18444a.m89480j(string, new ColorSpan("#FF2600"), 0, 2, null));
        } else if (i14 > 600) {
            TextView textView2 = ((AbstractC1701e6) m8331l()).f7811Q;
            String string2 = getString(R.string.sleep_detail_above_high);
            string2.getClass();
            textView2.setText(C18444a.m89480j(string2, new ColorSpan("#FF2600"), 0, 2, null));
        } else {
            TextView textView3 = ((AbstractC1701e6) m8331l()).f7811Q;
            String string3 = getString(R.string.sleep_detail_normal);
            string3.getClass();
            textView3.setText(C18444a.m89480j(string3, "#4CAF50", 0, 2, null));
        }
        ((AbstractC1701e6) m8331l()).f7810P.setText((i14 / 60) + getString(R.string.common_hour) + (i14 % 60) + getString(R.string.common_minute));
        float f10 = (float) i14;
        float f11 = ((float) i11) / f10;
        float f12 = (float) 100;
        int i15 = (int) (f11 * f12);
        int i16 = (int) ((((float) i12) / f10) * f12);
        int i17 = (int) ((i13 / f10) * f12);
        m97457v(i15, i16, i17);
        ((AbstractC1701e6) m8331l()).f7796B.setText(i15 + "%");
        if (i15 < 10) {
            TextView textView4 = ((AbstractC1701e6) m8331l()).f7797C;
            String string4 = getString(R.string.sleep_detail_normal);
            string4.getClass();
            textView4.setText(C18444a.m89480j(string4, new ColorSpan("#4CAF50"), 0, 2, null));
        } else {
            TextView textView5 = ((AbstractC1701e6) m8331l()).f7797C;
            String string5 = getString(R.string.sleep_detail_above_high);
            string5.getClass();
            textView5.setText(C18444a.m89480j(string5, new ColorSpan("#FF2600"), 0, 2, null));
        }
        ((AbstractC1701e6) m8331l()).f7806L.setText(i16 + "%");
        if (i16 < 55) {
            TextView textView6 = ((AbstractC1701e6) m8331l()).f7807M;
            String string6 = getString(R.string.sleep_detail_normal);
            string6.getClass();
            textView6.setText(C18444a.m89480j(string6, new ColorSpan("#4CAF50"), 0, 2, null));
        } else {
            TextView textView7 = ((AbstractC1701e6) m8331l()).f7807M;
            String string7 = getString(R.string.sleep_detail_above_high);
            string7.getClass();
            textView7.setText(C18444a.m89480j(string7, new ColorSpan("#FF2600"), 0, 2, null));
        }
        ((AbstractC1701e6) m8331l()).f7802H.setText(i17 + "%");
        if (i17 < 20) {
            TextView textView8 = ((AbstractC1701e6) m8331l()).f7803I;
            String string8 = getString(R.string.sleep_detail_low);
            string8.getClass();
            textView8.setText(C18444a.m89480j(string8, new ColorSpan("#FF2600"), 0, 2, null));
            return;
        }
        if (i17 > 60) {
            TextView textView9 = ((AbstractC1701e6) m8331l()).f7803I;
            String string9 = getString(R.string.sleep_detail_above_high);
            string9.getClass();
            textView9.setText(C18444a.m89480j(string9, new ColorSpan("#FF2600"), 0, 2, null));
            return;
        }
        TextView textView10 = ((AbstractC1701e6) m8331l()).f7803I;
        String string10 = getString(R.string.sleep_detail_normal);
        string10.getClass();
        textView10.setText(C18444a.m89480j(string10, new ColorSpan("#4CAF50"), 0, 2, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    private final void m97457v(float f10, float f11, float f12) {
        ((AbstractC1701e6) m8331l()).f7809O.setData(C20803r.m97728o(new SleepPieChartView.C12873a(f12, C14784f.m76622a(R.color.sleep_purple)), new SleepPieChartView.C12873a(f11, C14784f.m76622a(R.color.sleep_blue)), new SleepPieChartView.C12873a(f10, C14784f.m76622a(R.color.sleep_orange))));
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_sleep_month;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        ((AbstractC1701e6) m8331l()).f7800F.setMode(2);
        DatePickerView datePickerView = ((AbstractC1701e6) m8331l()).f7800F;
        C20736m0 c20736m0 = this.f101867i;
        if (c20736m0 == null) {
            C15526s.m79949m("viewModel");
            c20736m0 = null;
        }
        datePickerView.setOnDateChangeListener(c20736m0.m97462U());
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        this.f101867i = (C20736m0) new C1068z0(this).m5379a(C20736m0.class);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new a(null), 3, null);
    }
}
