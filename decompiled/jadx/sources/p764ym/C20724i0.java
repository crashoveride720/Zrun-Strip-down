package p764ym;

import android.widget.TextView;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1673c6;
import bo.InterfaceC2014e;
import co.C2524c;
import com.drake.spannable.span.ColorSpan;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;
import com.zijun.zrun.p266ui.view.SleepPieChartView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import nl.C16523v;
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
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import sa.C18444a;

/* JADX INFO: renamed from: ym.i0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20724i0 extends AbstractC1636e<AbstractC1673c6> {

    /* JADX INFO: renamed from: i */
    public C20727j0 f101830i;

    /* JADX INFO: renamed from: ym.i0$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.SleepDayFragment$observe$1", m71961f = "SleepDayFragment.kt", m71962l = {29}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f101831h;

        /* JADX INFO: renamed from: ym.i0$a$a, reason: collision with other inner class name */
        public static final class C21794a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20724i0 f101833a;

            public C21794a(C20724i0 c20724i0) {
                this.f101833a = c20724i0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16523v> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f101833a.m97433u(list);
                ((AbstractC1673c6) this.f101833a.m8331l()).f7618N.setValue(list);
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C20724i0.this.new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f101831h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C20727j0 c20727j0 = C20724i0.this.f101830i;
                if (c20727j0 == null) {
                    C15526s.m79949m("viewModel");
                    c20727j0 = null;
                }
                InterfaceC2041k0<List<C16523v>> interfaceC2041k0M97443U = c20727j0.m97443U();
                C21794a c21794a = new C21794a(C20724i0.this);
                this.f101831h = 1;
                if (interfaceC2041k0M97443U.mo1397a(c21794a, this) == objM10689f) {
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
        return R.layout.fragment_sleep_day;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        DatePickerView datePickerView = ((AbstractC1673c6) m8331l()).f7610F;
        C20727j0 c20727j0 = this.f101830i;
        if (c20727j0 == null) {
            C15526s.m79949m("viewModel");
            c20727j0 = null;
        }
        datePickerView.setOnDateChangeListener(c20727j0.m97444V());
        m97434v(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        this.f101830i = (C20727j0) new C1068z0(this).m5381c(C15512k0.m79893b(C20727j0.class));
        C20852i.m97865d(C1049q.m5330a(this), null, null, new a(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public final void m97433u(List<C16523v> list) {
        List<C16523v> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((C16523v) obj).m83081e() == 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int iM83077a = 0;
        while (it.hasNext()) {
            iM83077a += ((C16523v) it.next()).m83077a();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (((C16523v) obj2).m83081e() == 1) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        int iM83077a2 = 0;
        while (it2.hasNext()) {
            iM83077a2 += ((C16523v) it2.next()).m83077a();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            if (((C16523v) obj3).m83081e() == 2) {
                arrayList3.add(obj3);
            }
        }
        Iterator it3 = arrayList3.iterator();
        int iM83077a3 = 0;
        while (it3.hasNext()) {
            iM83077a3 += ((C16523v) it3.next()).m83077a();
        }
        ((AbstractC1673c6) m8331l()).f7605A.setText((iM83077a / 60) + getString(R.string.common_hour) + (iM83077a % 60) + getString(R.string.common_minute));
        ((AbstractC1673c6) m8331l()).f7615K.setText((iM83077a2 / 60) + getString(R.string.common_hour) + (iM83077a2 % 60) + getString(R.string.common_minute));
        ((AbstractC1673c6) m8331l()).f7611G.setText((iM83077a3 / 60) + getString(R.string.common_hour) + (iM83077a3 % 60) + getString(R.string.common_minute));
        int i10 = iM83077a + iM83077a2 + iM83077a3;
        int i11 = iM83077a2 + iM83077a3;
        if (i10 < 360) {
            TextView textView = ((AbstractC1673c6) m8331l()).f7621Q;
            String string = getString(R.string.sleep_detail_low);
            string.getClass();
            textView.setText(C18444a.m89480j(string, new ColorSpan("#FF2600"), 0, 2, null));
        } else if (i10 > 600) {
            TextView textView2 = ((AbstractC1673c6) m8331l()).f7621Q;
            String string2 = getString(R.string.sleep_detail_above_high);
            string2.getClass();
            textView2.setText(C18444a.m89480j(string2, new ColorSpan("#FF2600"), 0, 2, null));
        } else {
            TextView textView3 = ((AbstractC1673c6) m8331l()).f7621Q;
            String string3 = getString(R.string.sleep_detail_normal);
            string3.getClass();
            textView3.setText(C18444a.m89480j(string3, "#4CAF50", 0, 2, null));
        }
        ((AbstractC1673c6) m8331l()).f7620P.setText((i11 / 60) + getString(R.string.common_hour) + (i11 % 60) + getString(R.string.common_minute));
        float f10 = (float) i10;
        float f11 = (float) 100;
        int i12 = (int) ((((float) iM83077a) / f10) * f11);
        int i13 = (int) ((((float) iM83077a2) / f10) * f11);
        int i14 = (int) ((((float) iM83077a3) / f10) * f11);
        m97434v(i12, i13, i14);
        ((AbstractC1673c6) m8331l()).f7606B.setText(i12 + "%");
        if (i12 < 10) {
            TextView textView4 = ((AbstractC1673c6) m8331l()).f7607C;
            String string4 = getString(R.string.sleep_detail_normal);
            string4.getClass();
            textView4.setText(C18444a.m89480j(string4, new ColorSpan("#4CAF50"), 0, 2, null));
        } else {
            TextView textView5 = ((AbstractC1673c6) m8331l()).f7607C;
            String string5 = getString(R.string.sleep_detail_above_high);
            string5.getClass();
            textView5.setText(C18444a.m89480j(string5, new ColorSpan("#FF2600"), 0, 2, null));
        }
        ((AbstractC1673c6) m8331l()).f7616L.setText(i13 + "%");
        if (i13 < 55) {
            TextView textView6 = ((AbstractC1673c6) m8331l()).f7617M;
            String string6 = getString(R.string.sleep_detail_normal);
            string6.getClass();
            textView6.setText(C18444a.m89480j(string6, new ColorSpan("#4CAF50"), 0, 2, null));
        } else {
            TextView textView7 = ((AbstractC1673c6) m8331l()).f7617M;
            String string7 = getString(R.string.sleep_detail_above_high);
            string7.getClass();
            textView7.setText(C18444a.m89480j(string7, new ColorSpan("#FF2600"), 0, 2, null));
        }
        ((AbstractC1673c6) m8331l()).f7612H.setText(i14 + "%");
        if (i14 < 20) {
            TextView textView8 = ((AbstractC1673c6) m8331l()).f7613I;
            String string8 = getString(R.string.sleep_detail_low);
            string8.getClass();
            textView8.setText(C18444a.m89480j(string8, new ColorSpan("#FF2600"), 0, 2, null));
            return;
        }
        if (i14 > 60) {
            TextView textView9 = ((AbstractC1673c6) m8331l()).f7613I;
            String string9 = getString(R.string.sleep_detail_above_high);
            string9.getClass();
            textView9.setText(C18444a.m89480j(string9, new ColorSpan("#FF2600"), 0, 2, null));
            return;
        }
        TextView textView10 = ((AbstractC1673c6) m8331l()).f7613I;
        String string10 = getString(R.string.sleep_detail_normal);
        string10.getClass();
        textView10.setText(C18444a.m89480j(string10, new ColorSpan("#4CAF50"), 0, 2, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public final void m97434v(float f10, float f11, float f12) {
        ((AbstractC1673c6) m8331l()).f7619O.setData(C20803r.m97728o(new SleepPieChartView.C12873a(f12, C14784f.m76622a(R.color.sleep_purple)), new SleepPieChartView.C12873a(f11, C14784f.m76622a(R.color.sleep_blue)), new SleepPieChartView.C12873a(f10, C14784f.m76622a(R.color.sleep_orange))));
    }
}
