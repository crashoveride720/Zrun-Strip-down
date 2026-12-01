package com.zijun.zrun.p266ui.sport;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.location.Location;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.FileProvider;
import androidx.lifecycle.C1049q;
import bm.AbstractC1754i3;
import bo.InterfaceC2014e;
import co.C2524c;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.sport.SportRecordDetailsActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import jo.C15099c;
import kn.C15464o0;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import ml.InterfaceC16093i5;
import nl.C16525x;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p412jb.C14813h;
import p436kb.C15280h;
import p436kb.C15281i;
import p467lq.C15836a;
import p585ql.C17726d0;
import p610rk.C18163l;
import p610rk.InterfaceC18155d;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20793l0;
import p765yn.C20803r;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21294h1;
import p789zl.C21295i;
import pl.C17472a;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class SportRecordDetailsActivity extends AbstractActivityC12349a<AbstractC1754i3> {

    /* JADX INFO: renamed from: l */
    public static final C12832a f72335l = new C12832a(null);

    /* JADX INFO: renamed from: h */
    public final SimpleDateFormat f72336h = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

    /* JADX INFO: renamed from: i */
    public InterfaceC18155d f72337i;

    /* JADX INFO: renamed from: j */
    public boolean f72338j;

    /* JADX INFO: renamed from: k */
    public C16525x f72339k;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportRecordDetailsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportRecordDetailsActivity$loadRecord$1", m71961f = "SportRecordDetailsActivity.kt", m71962l = {177}, m71963m = "invokeSuspend")
    public static final class C12833b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72340h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f72342j;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportRecordDetailsActivity$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportRecordDetailsActivity$loadRecord$1$r$1", m71961f = "SportRecordDetailsActivity.kt", m71962l = {178}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C16525x>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72343h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f72344i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72344i = i10;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72344i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C16525x> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72343h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC16093i5 interfaceC16093i5Mo66923A = C17726d0.f90531a.m86442b().mo66923A();
                int i11 = this.f72344i;
                this.f72343h = 1;
                Object objMo81879b = interfaceC16093i5Mo66923A.mo81879b(i11, this);
                return objMo81879b == objM10689f ? objM10689f : objMo81879b;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12833b(int i10, InterfaceC2014e<? super C12833b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72342j = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportRecordDetailsActivity.this.new C12833b(this.f72342j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12833b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72340h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(this.f72342j, null);
                this.f72340h = 1;
                obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C16525x c16525x = (C16525x) obj;
            if (c16525x != null) {
                SportRecordDetailsActivity.this.f72339k = c16525x;
                SportRecordDetailsActivity.this.m69292X(c16525x);
                return C20221e0.f100007a;
            }
            C15836a.f84054a.m80962q(SportRecordDetailsActivity.this.getTAG()).mo80959n("运动记录不存在：id=" + this.f72342j, new Object[0]);
            SportRecordDetailsActivity.this.finish();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportRecordDetailsActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportRecordDetailsActivity$shareScreen$1$1", m71961f = "SportRecordDetailsActivity.kt", m71962l = {147}, m71963m = "invokeSuspend")
    public static final class C12834c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72345h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Bitmap f72347j;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportRecordDetailsActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportRecordDetailsActivity$shareScreen$1$1$uri$1", m71961f = "SportRecordDetailsActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Uri>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72348h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SportRecordDetailsActivity f72349i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Bitmap f72350j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SportRecordDetailsActivity sportRecordDetailsActivity, Bitmap bitmap, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72349i = sportRecordDetailsActivity;
                this.f72350j = bitmap;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72349i, this.f72350j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Uri> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f72348h == 0) {
                    C20234p.m95621b(obj);
                    return this.f72349i.m69295a0(this.f72350j);
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12834c(Bitmap bitmap, InterfaceC2014e<? super C12834c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72347j = bitmap;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportRecordDetailsActivity.this.new C12834c(this.f72347j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12834c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72345h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(SportRecordDetailsActivity.this, this.f72347j, null);
                this.f72345h = 1;
                obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            Uri uri = (Uri) obj;
            WaitDialog.dismiss();
            if (uri == null) {
                PopTip.show("截图失败");
                return C20221e0.f100007a;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.addFlags(1);
            SportRecordDetailsActivity.this.startActivity(Intent.createChooser(intent, "分享运动记录"));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m69280K(SportRecordDetailsActivity sportRecordDetailsActivity, View view) {
        sportRecordDetailsActivity.m69296b0(1);
    }

    /* JADX INFO: renamed from: M */
    public static void m69281M(SportRecordDetailsActivity sportRecordDetailsActivity, View view) {
        sportRecordDetailsActivity.m69300f0();
    }

    /* JADX INFO: renamed from: N */
    public static void m69282N(InterfaceC18155d interfaceC18155d, List list) {
        interfaceC18155d.mo82889i(list);
    }

    /* JADX INFO: renamed from: O */
    public static void m69283O(SportRecordDetailsActivity sportRecordDetailsActivity, View view) {
        sportRecordDetailsActivity.m69296b0(2);
    }

    /* JADX INFO: renamed from: P */
    public static void m69284P(SportRecordDetailsActivity sportRecordDetailsActivity, View view) {
        sportRecordDetailsActivity.m69296b0(0);
    }

    /* JADX INFO: renamed from: Q */
    public static C20221e0 m69285Q(SportRecordDetailsActivity sportRecordDetailsActivity, Bitmap bitmap) {
        if (bitmap != null) {
            C20852i.m97865d(C1049q.m5330a(sportRecordDetailsActivity), null, null, sportRecordDetailsActivity.new C12834c(bitmap, null), 3, null);
            return C20221e0.f100007a;
        }
        WaitDialog.dismiss();
        PopTip.show("截图失败");
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U */
    public final void m69289U(String str, String str2, float f10, boolean z10) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) (10 * linearLayout.getResources().getDisplayMetrics().density);
        linearLayout.setLayoutParams(layoutParams);
        int i10 = (int) (UMErrorCode.E_UM_BE_NOT_MAINPROCESS * getResources().getDisplayMetrics().density);
        TextView textView = new TextView(this);
        str2.length();
        textView.setText(str);
        textView.setTextSize(13.0f);
        textView.setTextColor(getColor(z10 ? R.color.font_color_black : R.color.gray_text));
        textView.setLayoutParams(new LinearLayout.LayoutParams(i10, -2));
        linearLayout.addView(textView);
        int i11 = (int) (22 * getResources().getDisplayMetrics().density);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, i11, 1.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1710619);
        float f11 = i11 / 2.0f;
        gradientDrawable.setCornerRadius(f11);
        linearLayout2.setBackground(gradientDrawable);
        float fM91899k = C18912h.m91899k(f10, 0.05f, 1.0f);
        View view = new View(this);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(z10 ? getColor(R.color.theme_color) : -3092272);
        gradientDrawable2.setCornerRadius(f11);
        view.setBackground(gradientDrawable2);
        view.setLayoutParams(new LinearLayout.LayoutParams(0, -1, fM91899k));
        linearLayout2.addView(view);
        View view2 = new View(this);
        view2.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f - fM91899k));
        linearLayout2.addView(view2);
        linearLayout.addView(linearLayout2);
        if (str2.length() > 0) {
            TextView textView2 = new TextView(this);
            textView2.setText(str2);
            textView2.setTextSize(13.0f);
            textView2.setTextColor(getColor(R.color.font_color_black));
            textView2.setPadding((int) (8 * textView2.getResources().getDisplayMetrics().density), 0, 0, 0);
            linearLayout.addView(textView2);
        }
        getMBind().f8096F.addView(linearLayout);
    }

    /* JADX INFO: renamed from: V */
    public final void m69290V(TextView textView, View view, boolean z10) {
        textView.setTextColor(getColor(z10 ? R.color.theme_color : R.color.gray_text));
        view.setVisibility(z10 ? 0 : 4);
    }

    /* JADX INFO: renamed from: W */
    public final void m69291W(int i10) {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12833b(i10, null), 3, null);
    }

    /* JADX INFO: renamed from: X */
    public final void m69292X(C16525x c16525x) {
        String string;
        ((TextView) getMBind().f8104N.f8961D.findViewById(R.id.toolbar_title)).setText(getString(EnumC12842b.f72442f.m69392a(c16525x.m83106f()).m69390f()));
        List<C18163l> listM79840a = C15464o0.f83275a.m79840a(c16525x.m83108h());
        String str = this.f72336h.format(new Date(c16525x.m83107g()));
        double dM83102b = ((double) c16525x.m83102b()) / 1000.0d;
        if (c16525x.m83102b() <= 0 || c16525x.m83103c() <= 0) {
            string = getString(R.string.sport_pace_placeholder);
            string.getClass();
        } else {
            long jM83103c = (long) (((double) c16525x.m83103c()) / dM83102b);
            if (1 > jM83103c || jM83103c >= 6000) {
                string = getString(R.string.sport_pace_placeholder);
                string.getClass();
            } else {
                C15518n0 c15518n0 = C15518n0.f83341a;
                long j10 = 60;
                string = String.format(Locale.US, "%d'%02d\"", Arrays.copyOf(new Object[]{Long.valueOf(jM83103c / j10), Long.valueOf(jM83103c % j10)}, 2));
            }
        }
        TextView textView = getMBind().f8112V;
        C15518n0 c15518n1 = C15518n0.f83341a;
        Locale locale = Locale.US;
        textView.setText(String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dM83102b)}, 1)));
        getMBind().f8121e0.setText(str);
        TextView textView2 = getMBind().f8113W;
        SportActivity.C12818a c12818a = SportActivity.f72265w;
        textView2.setText(c12818a.m69268a(c16525x.m83103c()));
        getMBind().f8117a0.setText(string);
        getMBind().f8106P.setText(String.valueOf(c16525x.m83101a()));
        m69301g0(c16525x, listM79840a);
        m69293Y(c16525x, listM79840a);
        getMBind().f8111U.setText(str);
        getMBind().f8108R.setText(String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dM83102b)}, 1)));
        getMBind().f8109S.setText(c12818a.m69268a(c16525x.m83103c()));
        getMBind().f8110T.setText(string);
        getMBind().f8107Q.setText(String.valueOf(c16525x.m83101a()));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x015e  */
    /* JADX INFO: renamed from: Y */
    public final void m69293Y(C16525x c16525x, List<C18163l> list) {
        Double dValueOf;
        double dDoubleValue;
        float[] fArr;
        int i10;
        int i11;
        double dM91890b;
        double d10 = 0.0d;
        Double dValueOf2 = Double.valueOf(0.0d);
        ((AbstractC1754i3) getMBind()).f8105O.setText(getString(R.string.sport_kmh_value, Double.valueOf(c16525x.m83103c() > 0 ? (((double) c16525x.m83102b()) / 1000.0d) / (((double) c16525x.m83103c()) / 3600.0d) : 0.0d)));
        if (list.size() < 2) {
            ((AbstractC1754i3) getMBind()).f8114X.setText(getString(R.string.sport_kmh_value, dValueOf2));
            ((AbstractC1754i3) getMBind()).f8115Y.setVisibility(0);
            return;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr2 = new float[1];
        int size = list.size();
        int i12 = 1;
        while (i12 < size) {
            C18163l c18163l = list.get(i12 - 1);
            C18163l c18163l2 = list.get(i12);
            if (c16525x.m83105e()) {
                dM91890b = C18912h.m91890b(c18163l2.m88476a() - c18163l.m88476a(), 0.0d);
                fArr = fArr2;
                i10 = size;
                i11 = i12;
            } else {
                fArr = fArr2;
                i10 = size;
                i11 = i12;
                Location.distanceBetween(c18163l.m88476a(), c18163l.m88477b(), c18163l2.m88476a(), c18163l2.m88477b(), fArr);
                dM91890b = fArr[0];
            }
            double dM88478c = (c18163l2.m88478c() - c18163l.m88478c()) / 1000.0d;
            if (dM88478c > 0.0d) {
                arrayList.add(C20238t.m95628a(Double.valueOf(dM91890b), Double.valueOf(dM88478c)));
            }
            i12 = i11 + 1;
            fArr2 = fArr;
            size = i10;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            C20232n c20232n = (C20232n) it.next();
            double dDoubleValue2 = (((Number) c20232n.m95606a()).doubleValue() / ((Number) c20232n.m95607b()).doubleValue()) * 3.6d;
            while (it.hasNext()) {
                C20232n c20232n2 = (C20232n) it.next();
                dDoubleValue2 = Math.max(dDoubleValue2, (((Number) c20232n2.m95606a()).doubleValue() / ((Number) c20232n2.m95607b()).doubleValue()) * 3.6d);
            }
            dValueOf = Double.valueOf(dDoubleValue2);
        } else {
            dValueOf = null;
        }
        if (dValueOf == null) {
            dDoubleValue = 0.0d;
        } else {
            Double d11 = dValueOf.doubleValue() <= 45.0d ? dValueOf : null;
            if (d11 != null) {
                dDoubleValue = d11.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
        }
        ((AbstractC1754i3) getMBind()).f8114X.setText(getString(R.string.sport_kmh_value, Double.valueOf(dDoubleValue)));
        Map<Integer, C20232n<Double, Double>> map = new HashMap<>();
        Iterator it2 = arrayList.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            Object next = it2.next();
            next.getClass();
            C20232n c20232n3 = (C20232n) next;
            double dDoubleValue3 = ((Number) c20232n3.m95606a()).doubleValue();
            double dDoubleValue4 = ((Number) c20232n3.m95607b()).doubleValue();
            d10 += dDoubleValue4;
            int i13 = ((int) (d10 / 60.0d)) + 1;
            Integer numValueOf = Integer.valueOf(i13);
            C20232n<Double, Double> c20232nM95628a = map.get(numValueOf);
            if (c20232nM95628a == null) {
                c20232nM95628a = C20238t.m95628a(dValueOf2, dValueOf2);
                map.put(numValueOf, c20232nM95628a);
            }
            C20232n<Double, Double> c20232n4 = c20232nM95628a;
            map.put(Integer.valueOf(i13), C20238t.m95628a(Double.valueOf(c20232n4.m95608c().doubleValue() + dDoubleValue3), Double.valueOf(c20232n4.m95609d().doubleValue() + dDoubleValue4)));
        }
        m69298d0(map);
        m69294Z(arrayList);
    }

    /* JADX INFO: renamed from: Z */
    public final void m69294Z(List<C20232n<Double, Double>> list) {
        ArrayList arrayList = new ArrayList();
        double d10 = 0.0d;
        double d11 = 0.0d;
        double d12 = 0.0d;
        for (C20232n<Double, Double> c20232n : list) {
            double dDoubleValue = c20232n.m95606a().doubleValue();
            double dDoubleValue2 = c20232n.m95607b().doubleValue();
            while (dDoubleValue > d10) {
                double d13 = d10;
                double dMin = Math.min(1000.0d - d11, dDoubleValue);
                double d14 = (dMin / dDoubleValue) * dDoubleValue2;
                d11 += dMin;
                d12 += d14;
                dDoubleValue -= dMin;
                dDoubleValue2 -= d14;
                if (d11 >= 999.999d) {
                    arrayList.add(C20238t.m95628a(Double.valueOf(d11), Double.valueOf(d12)));
                    d10 = d13;
                    d11 = d10;
                    d12 = d11;
                } else {
                    d10 = d13;
                }
            }
        }
        double d15 = d10;
        Double dValueOf = null;
        C20232n c20232nM95628a = d11 > 0.5d ? C20238t.m95628a(Double.valueOf(d11), Double.valueOf(d12)) : null;
        Iterator it = arrayList.iterator();
        double d16 = 3.6d;
        if (it.hasNext()) {
            C20232n c20232n2 = (C20232n) it.next();
            double dDoubleValue3 = ((Number) c20232n2.m95606a()).doubleValue();
            double dDoubleValue4 = ((Number) c20232n2.m95607b()).doubleValue();
            double dMax = dDoubleValue4 > d15 ? (dDoubleValue3 / dDoubleValue4) * 3.6d : d15;
            while (it.hasNext()) {
                C20232n c20232n3 = (C20232n) it.next();
                double dDoubleValue5 = ((Number) c20232n3.m95606a()).doubleValue();
                double dDoubleValue6 = ((Number) c20232n3.m95607b()).doubleValue();
                dMax = Math.max(dMax, dDoubleValue6 > d15 ? (dDoubleValue5 / dDoubleValue6) * 3.6d : d15);
            }
            dValueOf = Double.valueOf(dMax);
        }
        double dDoubleValue7 = dValueOf != null ? dValueOf.doubleValue() : d15;
        getMBind().f8096F.removeAllViews();
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            C20232n c20232n4 = (C20232n) obj;
            double dDoubleValue8 = ((Number) c20232n4.m95606a()).doubleValue();
            double dDoubleValue9 = ((Number) c20232n4.m95607b()).doubleValue();
            double d17 = dDoubleValue9 > d15 ? (dDoubleValue8 / dDoubleValue9) * d16 : d15;
            String string = getString(R.string.sport_km_prefix, Integer.valueOf(i11));
            string.getClass();
            C15518n0 c15518n0 = C15518n0.f83341a;
            m69289U(string, String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d17)}, 1)), dDoubleValue7 > d15 ? (float) (d17 / dDoubleValue7) : LlmConfig.TEMPERATURE_MIN, true);
            i10 = i11;
            d16 = 3.6d;
        }
        if (c20232nM95628a != null) {
            if (((Number) c20232nM95628a.m95609d()).doubleValue() > d15) {
                ((Number) c20232nM95628a.m95608c()).doubleValue();
                ((Number) c20232nM95628a.m95609d()).doubleValue();
            }
            String string2 = getString(R.string.sport_partial_km, Double.valueOf(((Number) c20232nM95628a.m95608c()).doubleValue() / 1000.0d));
            string2.getClass();
            m69289U(string2, "", 1.0f, false);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final Uri m69295a0(Bitmap bitmap) {
        try {
            File file = new File(getCacheDir(), "share");
            file.mkdirs();
            File file2 = new File(file, "sport_record_" + System.currentTimeMillis() + ".png");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                C15099c.m78093a(fileOutputStream, null);
                return FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", file2);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "保存分享截图失败", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m69296b0(int i10) {
        getMBind().f8100J.setVisibility(i10 == 0 ? 0 : 8);
        getMBind().f8098H.setVisibility(i10 == 1 ? 0 : 8);
        getMBind().f8099I.setVisibility(i10 == 2 ? 0 : 8);
        TextView textView = getMBind().f8120d0;
        textView.getClass();
        View view = getMBind().f8095E;
        view.getClass();
        m69290V(textView, view, i10 == 0);
        TextView textView2 = getMBind().f8118b0;
        textView2.getClass();
        View view2 = getMBind().f8093C;
        view2.getClass();
        m69290V(textView2, view2, i10 == 1);
        TextView textView3 = getMBind().f8119c0;
        textView3.getClass();
        View view3 = getMBind().f8094D;
        view3.getClass();
        m69290V(textView3, view3, i10 == 2);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m69297c0() {
        ImageView imageView = (ImageView) getMBind().f8104N.f8961D.findViewById(R.id.right_icon);
        imageView.setImageResource(R.drawable.ic_sport_share);
        imageView.setVisibility(0);
        imageView.setPaddingRelative(imageView.getPaddingStart(), imageView.getPaddingTop(), 0, imageView.getPaddingBottom());
        imageView.setOnClickListener(new View.OnClickListener() { // from class: kn.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRecordDetailsActivity.m69281M(this.f83246a, view);
            }
        });
    }

    /* JADX INFO: renamed from: d0 */
    public final void m69298d0(Map<Integer, C20232n<Double, Double>> map) {
        LineChart lineChart = getMBind().f8091A;
        lineChart.getClass();
        SortedMap sortedMapM97641g = C20793l0.m97641g(map);
        ArrayList arrayList = new ArrayList(sortedMapM97641g.size());
        for (Map.Entry entry : sortedMapM97641g.entrySet()) {
            Integer num = (Integer) entry.getKey();
            C20232n c20232n = (C20232n) entry.getValue();
            arrayList.add(new Entry(num.intValue(), (float) ((((Number) c20232n.m95608c()).doubleValue() / ((Number) c20232n.m95609d()).doubleValue()) * 3.6d)));
        }
        if (arrayList.isEmpty()) {
            getMBind().f8115Y.setVisibility(0);
            return;
        }
        C15281i c15281i = new C15281i(arrayList, getString(R.string.sport_speed_label));
        c15281i.m79044F0(c15281i.mo79054g0(R.color.theme_color));
        c15281i.m79119T0(2.0f);
        c15281i.m79105U0(false);
        c15281i.m79047H0(false);
        c15281i.m79106V0(C15281i.a.CUBIC_BEZIER);
        c15281i.m79116Q0(true);
        c15281i.m79118S0(c15281i.mo79054g0(R.color.theme_color));
        c15281i.m79117R0(40);
        lineChart.setData(new C15280h(c15281i));
        lineChart.getDescription().m76790g(false);
        lineChart.getLegend().m76790g(false);
        lineChart.setTouchEnabled(false);
        lineChart.getXAxis().m76830Q(C14813h.a.BOTTOM);
        lineChart.getXAxis().m76759G(false);
        lineChart.getXAxis().m76791h(-7829368);
        lineChart.getAxisLeft().m76790g(false);
        lineChart.getAxisRight().m76791h(-7829368);
        lineChart.getAxisRight().m76759G(true);
        lineChart.getAxisRight().m76760H(-986896);
        lineChart.invalidate();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m69299e0() {
        getMBind().f8103M.setOnClickListener(new View.OnClickListener() { // from class: kn.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRecordDetailsActivity.m69284P(this.f83248a, view);
            }
        });
        getMBind().f8101K.setOnClickListener(new View.OnClickListener() { // from class: kn.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRecordDetailsActivity.m69280K(this.f83254a, view);
            }
        });
        getMBind().f8102L.setOnClickListener(new View.OnClickListener() { // from class: kn.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRecordDetailsActivity.m69283O(this.f83256a, view);
            }
        });
    }

    /* JADX INFO: renamed from: f0 */
    public final void m69300f0() {
        WaitDialog.show("加载中...");
        C21294h1.f103123a.m99209d(getWindow(), new InterfaceC16567l() { // from class: kn.f0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return SportRecordDetailsActivity.m69285Q(this.f83261a, (Bitmap) obj);
            }
        });
    }

    /* JADX INFO: renamed from: g0 */
    public final void m69301g0(C16525x c16525x, final List<C18163l> list) {
        final InterfaceC18155d interfaceC18155dM85425b = C17472a.f89091a.m85425b();
        if (interfaceC18155dM85425b == null || c16525x.m83105e() || list.size() < 2) {
            getMBind().f8092B.setVisibility(8);
            getMBind().f8116Z.setVisibility(0);
            return;
        }
        this.f72337i = interfaceC18155dM85425b;
        this.f72338j = true;
        FrameLayout frameLayout = getMBind().f8092B;
        frameLayout.getClass();
        interfaceC18155dM85425b.mo82881a(frameLayout, -11740828);
        getMBind().f8092B.post(new Runnable() { // from class: kn.e0
            @Override // java.lang.Runnable
            public final void run() {
                SportRecordDetailsActivity.m69282N(interfaceC18155dM85425b, list);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_sport_record_details;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        if (!C21295i.f103124a.m99216b()) {
            finish();
            return;
        }
        String string = getString(R.string.sport_records_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8104N.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        m69297c0();
        m69299e0();
        int intExtra = getIntent().getIntExtra("extra_sport_record_id", -1);
        if (intExtra > 0) {
            m69291W(intExtra);
        } else {
            C15836a.f84054a.m80962q(getTAG()).mo80959n("缺少运动记录 id，直接关闭", new Object[0]);
            finish();
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        InterfaceC18155d interfaceC18155d;
        if (this.f72338j && (interfaceC18155d = this.f72337i) != null) {
            interfaceC18155d.onDestroy();
        }
        super.onDestroy();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        InterfaceC18155d interfaceC18155d;
        super.onPause();
        if (!this.f72338j || (interfaceC18155d = this.f72337i) == null) {
            return;
        }
        interfaceC18155d.onPause();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        InterfaceC18155d interfaceC18155d;
        super.onResume();
        if (!this.f72338j || (interfaceC18155d = this.f72337i) == null) {
            return;
        }
        interfaceC18155d.onResume();
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportRecordDetailsActivity$a */
    public static final class C12832a {
        public /* synthetic */ C12832a(C15509j c15509j) {
            this();
        }

        public C12832a() {
        }
    }
}
