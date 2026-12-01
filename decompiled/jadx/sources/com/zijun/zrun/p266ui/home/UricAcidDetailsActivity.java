package com.zijun.zrun.p266ui.home;

import android.icu.util.Calendar;
import android.icu.util.TimeZone;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1643a4;
import bo.InterfaceC2014e;
import cm.C2274l1;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.drake.spannable.span.ColorSpan;
import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.UricAcidDetailsActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import ml.InterfaceC16153p6;
import nl.C16500b0;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p409j8.C14784f;
import p412jb.C14808c;
import p412jb.C14810e;
import p412jb.C14813h;
import p412jb.C14814i;
import p436kb.C15280h;
import p436kb.C15281i;
import p448l2.AbstractC15623a;
import p583qj.C17709h;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p764ym.C20755s1;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21280d;
import p789zl.C21318t0;
import sa.C18444a;

/* JADX INFO: loaded from: classes5.dex */
public final class UricAcidDetailsActivity extends AbstractActivityC12349a<AbstractC1643a4> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71821h = new C1066y0(C15512k0.m79893b(C20755s1.class), new C12707e(this), new C12706d(this), new C12708f(null, this));

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.UricAcidDetailsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.UricAcidDetailsActivity$init$2", m71961f = "UricAcidDetailsActivity.kt", m71962l = {53}, m71963m = "invokeSuspend")
    public static final class C12703a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71822h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.UricAcidDetailsActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ UricAcidDetailsActivity f71824a;

            public a(UricAcidDetailsActivity uricAcidDetailsActivity) {
                this.f71824a = uricAcidDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16500b0> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71824a.m68790S(list);
                return C20221e0.f100007a;
            }
        }

        public C12703a(InterfaceC2014e<? super C12703a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return UricAcidDetailsActivity.this.new C12703a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12703a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71822h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16500b0>> interfaceC2041k0M97500W = UricAcidDetailsActivity.this.m68792R().m97500W();
                a aVar = new a(UricAcidDetailsActivity.this);
                this.f71822h = 1;
                if (interfaceC2041k0M97500W.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.UricAcidDetailsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.UricAcidDetailsActivity$init$3", m71961f = "UricAcidDetailsActivity.kt", m71962l = {59}, m71963m = "invokeSuspend")
    public static final class C12704b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71825h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.UricAcidDetailsActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ UricAcidDetailsActivity f71827a;

            public a(UricAcidDetailsActivity uricAcidDetailsActivity) {
                this.f71827a = uricAcidDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2274l1 c2274l1, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (c2274l1 != null) {
                    Integer numM9506a = c2274l1.m9506a();
                    int iIntValue = numM9506a != null ? numM9506a.intValue() : 0;
                    Integer numM9507b = c2274l1.m9507b();
                    this.f71827a.m68793U(iIntValue, numM9507b != null ? numM9507b.intValue() : 0);
                } else {
                    this.f71827a.m68793U(0, 0);
                }
                return C20221e0.f100007a;
            }
        }

        public C12704b(InterfaceC2014e<? super C12704b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return UricAcidDetailsActivity.this.new C12704b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12704b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71825h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2274l1> interfaceC2041k0M97498U = UricAcidDetailsActivity.this.m68792R().m97498U();
                a aVar = new a(UricAcidDetailsActivity.this);
                this.f71825h = 1;
                if (interfaceC2041k0M97498U.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.UricAcidDetailsActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.UricAcidDetailsActivity$init$4", m71961f = "UricAcidDetailsActivity.kt", m71962l = {PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class C12705c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71828h;

        /* JADX INFO: renamed from: i */
        public int f71829i;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.UricAcidDetailsActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ UricAcidDetailsActivity f71831a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.home.UricAcidDetailsActivity$c$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.UricAcidDetailsActivity$init$4$1$1", m71961f = "UricAcidDetailsActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21649a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71832h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C16500b0 f71833i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ UricAcidDetailsActivity f71834j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21649a(C16500b0 c16500b0, UricAcidDetailsActivity uricAcidDetailsActivity, InterfaceC2014e<? super C21649a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71833i = c16500b0;
                    this.f71834j = uricAcidDetailsActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21649a(this.f71833i, this.f71834j, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21649a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f71832h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    C16500b0 c16500b0 = this.f71833i;
                    if (c16500b0 != null) {
                        this.f71834j.getMBind().f7418E.setText(C21318t0.f103244a.m99338d(c16500b0.m82926c()));
                    }
                    return C20221e0.f100007a;
                }
            }

            public a(UricAcidDetailsActivity uricAcidDetailsActivity) {
                this.f71831a = uricAcidDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16500b0 c16500b0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objM97842g = C20842g.m97842g(C20834e1.m97805c(), new C21649a(c16500b0, this.f71831a, null), interfaceC2014e);
                return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
            }
        }

        public C12705c(InterfaceC2014e<? super C12705c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return UricAcidDetailsActivity.this.new C12705c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12705c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71829i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC16153p6 interfaceC16153p6Mo66927E = C17726d0.f90531a.m86442b().mo66927E();
                strM99174n.getClass();
                InterfaceC2026d<C16500b0> interfaceC2026dMo82017c = interfaceC16153p6Mo66927E.mo82017c(strM99174n);
                a aVar = new a(UricAcidDetailsActivity.this);
                this.f71828h = C13441l.m71974a(strM99174n);
                this.f71829i = 1;
                if (interfaceC2026dMo82017c.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.UricAcidDetailsActivity$d */
    public static final class C12706d extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71835f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12706d(ActivityC12919j activityC12919j) {
            super(0);
            this.f71835f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71835f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.UricAcidDetailsActivity$e */
    public static final class C12707e extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71836f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12707e(ActivityC12919j activityC12919j) {
            super(0);
            this.f71836f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71836f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.UricAcidDetailsActivity$f */
    public static final class C12708f extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71837f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71838g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12708f(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71837f = interfaceC16556a;
            this.f71838g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71837f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71838g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68784K(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/DetailsDataActivity").m93735w("type", 5), null, null, 3, null);
    }

    /* JADX INFO: renamed from: P */
    private final int m68788P(long j10, String str) {
        if (j10 < 0) {
            return -1;
        }
        try {
            Date date = new Date(j10 * 1000);
            Calendar calendar = Calendar.getInstance();
            if (str != null) {
                calendar.setTimeZone(TimeZone.getTimeZone(str));
            }
            calendar.setTime(date);
            return (calendar.get(11) * 3600) + (calendar.get(12) * 60) + calendar.get(13);
        } catch (Exception e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ int m68789Q(UricAcidDetailsActivity uricAcidDetailsActivity, long j10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return uricAcidDetailsActivity.m68788P(j10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final void m68790S(List<C16500b0> list) {
        C14808c c14808c = new C14808c();
        c14808c.m76790g(false);
        getMBind().f7414A.setDescription(c14808c);
        getMBind().f7414A.setDragEnabled(true);
        List<C16500b0> list2 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
        for (C16500b0 c16500b0 : list2) {
            arrayList.add(new Entry(m68789Q(this, c16500b0.m82926c(), null, 2, null), c16500b0.m82927d()));
        }
        C15281i c15281i = new C15281i(arrayList, "");
        c15281i.m79047H0(false);
        c15281i.m79105U0(false);
        c15281i.m79126O0(10.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        c15281i.m79127P0(false);
        c15281i.m79045G0(C14784f.m76622a(R.color.light_orange));
        c15281i.m79119T0(1.5f);
        C15280h c15280h = new C15280h(c15281i);
        getMBind().f7414A.setBackgroundColor(C14784f.m76622a(R.color.card_bg_color));
        m68791T();
        getMBind().f7414A.m45031e(1000);
        getMBind().f7414A.setData(c15280h);
        getMBind().f7414A.invalidate();
        C14810e legend = getMBind().f7414A.getLegend();
        legend.m76801G(C14810e.c.CIRCLE);
        legend.m76790g(false);
    }

    /* JADX INFO: renamed from: T */
    private final void m68791T() {
        C14813h xAxis = getMBind().f7414A.getXAxis();
        xAxis.m76830Q(C14813h.a.BOTTOM);
        xAxis.m76759G(false);
        xAxis.m76757E(LlmConfig.TEMPERATURE_MIN);
        xAxis.m76756D(86400.0f);
        xAxis.m76762J(5, true);
        xAxis.m76765M(new C21280d());
        xAxis.m76791h(C14784f.m76622a(R.color.gray_3));
        C14814i axisLeft = getMBind().f7414A.getAxisLeft();
        axisLeft.m76759G(true);
        axisLeft.m76758F(false);
        axisLeft.m76757E(LlmConfig.TEMPERATURE_MIN);
        axisLeft.m76756D(1200.0f);
        axisLeft.m76762J(6, false);
        axisLeft.m76791h(C14784f.m76622a(R.color.gray_3));
        getMBind().f7414A.getAxisRight().m76790g(false);
    }

    /* JADX INFO: renamed from: R */
    public final C20755s1 m68792R() {
        return (C20755s1) this.f71821h.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final void m68793U(int i10, int i11) {
        String str;
        String str2 = "00";
        if (i10 == 0) {
            str = "00";
        } else {
            C15518n0 c15518n0 = C15518n0.f83341a;
            str = String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1));
        }
        getMBind().f7421H.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(str, new ColorSpan("#FFB777"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "umol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
        if (i11 != 0) {
            C15518n0 c15518n1 = C15518n0.f83341a;
            str2 = String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
        }
        getMBind().f7422I.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(str2, new ColorSpan("#FFB777"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "umol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_uric_acid_details;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.uric_acid_title);
        string.getClass();
        Toolbar toolbar = getMBind().f7424K.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f7419F.setOnDateChangeListener(m68792R().m97499V());
        getMBind().f7417D.setOnClickListener(new View.OnClickListener() { // from class: ym.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UricAcidDetailsActivity.m68784K(view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12703a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12704b(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12705c(null), 3, null);
    }
}
