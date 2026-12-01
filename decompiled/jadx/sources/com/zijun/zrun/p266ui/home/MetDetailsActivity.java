package com.zijun.zrun.p266ui.home;

import android.icu.util.Calendar;
import android.icu.util.TimeZone;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1669c2;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.mapapi.http.HttpClient;
import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.MetDetailsActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import ml.InterfaceC16126m3;
import nl.C16519r;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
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
import p764ym.C20721h0;
import p765yn.C20804s;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21280d;
import p789zl.C21318t0;

/* JADX INFO: loaded from: classes5.dex */
public final class MetDetailsActivity extends AbstractActivityC12349a<AbstractC1669c2> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71741h = new C1066y0(C15512k0.m79893b(C20721h0.class), new C12679d(this), new C12678c(this), new C12680e(null, this));

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.MetDetailsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.MetDetailsActivity$init$2", m71961f = "MetDetailsActivity.kt", m71962l = {51}, m71963m = "invokeSuspend")
    public static final class C12676a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71742h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.MetDetailsActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MetDetailsActivity f71744a;

            public a(MetDetailsActivity metDetailsActivity) {
                this.f71744a = metDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16519r> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71744a.m68718R(list);
                return C20221e0.f100007a;
            }
        }

        public C12676a(InterfaceC2014e<? super C12676a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MetDetailsActivity.this.new C12676a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12676a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71742h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16519r>> interfaceC2041k0M97426T = MetDetailsActivity.this.m68720Q().m97426T();
                a aVar = new a(MetDetailsActivity.this);
                this.f71742h = 1;
                if (interfaceC2041k0M97426T.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.MetDetailsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.MetDetailsActivity$init$3", m71961f = "MetDetailsActivity.kt", m71962l = {58}, m71963m = "invokeSuspend")
    public static final class C12677b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71745h;

        /* JADX INFO: renamed from: i */
        public int f71746i;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.MetDetailsActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MetDetailsActivity f71748a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.home.MetDetailsActivity$b$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.MetDetailsActivity$init$3$1$1", m71961f = "MetDetailsActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21646a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71749h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f71750i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C16519r f71751j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ MetDetailsActivity f71752k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21646a(C16519r c16519r, MetDetailsActivity metDetailsActivity, InterfaceC2014e<? super C21646a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71751j = c16519r;
                    this.f71752k = metDetailsActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21646a c21646a = new C21646a(this.f71751j, this.f71752k, interfaceC2014e);
                    c21646a.f71750i = obj;
                    return c21646a;
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21646a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f71749h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    C16519r c16519r = this.f71751j;
                    MetDetailsActivity metDetailsActivity = this.f71752k;
                    if (c16519r != null) {
                        TextView textView = metDetailsActivity.getMBind().f7562D;
                        C21318t0 c21318t0 = C21318t0.f103244a;
                        textView.setText(c21318t0.m99338d(c16519r.m83057d()));
                        TextView textView2 = metDetailsActivity.getMBind().f7568J;
                        C15518n0 c15518n0 = C15518n0.f83341a;
                        textView2.setText(String.format("%.1f", Arrays.copyOf(new Object[]{C13431b.m71957d(c16519r.m83056c())}, 1)));
                        metDetailsActivity.getMBind().f7566H.setText(c21318t0.m99338d(c16519r.m83057d()));
                    } else {
                        metDetailsActivity.getMBind().f7568J.setText(HttpClient.ENDFLAG);
                        metDetailsActivity.getMBind().f7566H.setText("00:00");
                    }
                    return C20221e0.f100007a;
                }
            }

            public a(MetDetailsActivity metDetailsActivity) {
                this.f71748a = metDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16519r c16519r, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objM97842g = C20842g.m97842g(C20834e1.m97805c(), new C21646a(c16519r, this.f71748a, null), interfaceC2014e);
                return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
            }
        }

        public C12677b(InterfaceC2014e<? super C12677b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MetDetailsActivity.this.new C12677b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12677b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71746i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC16126m3 interfaceC16126m3Mo66947u = C17726d0.f90531a.m86442b().mo66947u();
                strM99174n.getClass();
                InterfaceC2026d<C16519r> interfaceC2026dMo81951c = interfaceC16126m3Mo66947u.mo81951c(strM99174n);
                a aVar = new a(MetDetailsActivity.this);
                this.f71745h = C13441l.m71974a(strM99174n);
                this.f71746i = 1;
                if (interfaceC2026dMo81951c.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.MetDetailsActivity$c */
    public static final class C12678c extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71753f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12678c(ActivityC12919j activityC12919j) {
            super(0);
            this.f71753f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71753f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.MetDetailsActivity$d */
    public static final class C12679d extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71754f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12679d(ActivityC12919j activityC12919j) {
            super(0);
            this.f71754f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71754f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.MetDetailsActivity$e */
    public static final class C12680e extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71755f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71756g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12680e(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71755f = interfaceC16556a;
            this.f71756g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71755f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71756g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68713K(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/DetailsDataActivity").m93735w("type", 7), null, null, 3, null);
    }

    /* JADX INFO: renamed from: O */
    private final int m68716O(long j10, String str) {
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

    /* JADX INFO: renamed from: P */
    public static /* synthetic */ int m68717P(MetDetailsActivity metDetailsActivity, long j10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return metDetailsActivity.m68716O(j10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final void m68718R(List<C16519r> list) {
        C14808c c14808c = new C14808c();
        c14808c.m76790g(false);
        getMBind().f7559A.setDescription(c14808c);
        getMBind().f7559A.setDragEnabled(true);
        List<C16519r> list2 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
        for (C16519r c16519r : list2) {
            arrayList.add(new Entry(m68717P(this, c16519r.m83057d(), null, 2, null), Math.min(c16519r.m83056c(), 8.0f)));
        }
        C15281i c15281i = new C15281i(arrayList, "");
        c15281i.m79047H0(false);
        c15281i.m79105U0(false);
        c15281i.m79126O0(10.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        c15281i.m79127P0(false);
        c15281i.m79045G0(C14784f.m76622a(R.color.color_spot_bf_high_cholesterol));
        c15281i.m79119T0(1.5f);
        C15280h c15280h = new C15280h(c15281i);
        getMBind().f7559A.setBackgroundColor(C14784f.m76622a(R.color.card_bg_color));
        m68719S();
        getMBind().f7559A.m45031e(1000);
        getMBind().f7559A.setData(c15280h);
        getMBind().f7559A.invalidate();
        C14810e legend = getMBind().f7559A.getLegend();
        legend.m76801G(C14810e.c.CIRCLE);
        legend.m76790g(false);
    }

    /* JADX INFO: renamed from: S */
    private final void m68719S() {
        C14813h xAxis = getMBind().f7559A.getXAxis();
        xAxis.m76830Q(C14813h.a.BOTTOM);
        xAxis.m76759G(false);
        xAxis.m76757E(LlmConfig.TEMPERATURE_MIN);
        xAxis.m76756D(86400.0f);
        xAxis.m76762J(5, true);
        xAxis.m76765M(new C21280d());
        xAxis.m76791h(C14784f.m76622a(R.color.gray_3));
        C14814i axisLeft = getMBind().f7559A.getAxisLeft();
        axisLeft.m76759G(true);
        axisLeft.m76758F(false);
        axisLeft.m76757E(LlmConfig.TEMPERATURE_MIN);
        axisLeft.m76756D(8.0f);
        axisLeft.m76762J(5, false);
        axisLeft.m76791h(C14784f.m76622a(R.color.gray_3));
        getMBind().f7559A.getAxisRight().m76790g(false);
    }

    /* JADX INFO: renamed from: Q */
    public final C20721h0 m68720Q() {
        return (C20721h0) this.f71741h.getValue();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_met_details;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.met_title);
        string.getClass();
        Toolbar toolbar = getMBind().f7569K.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f7563E.setOnDateChangeListener(m68720Q().m97427U());
        getMBind().f7561C.setOnClickListener(new View.OnClickListener() { // from class: ym.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MetDetailsActivity.m68713K(view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12676a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12677b(null), 3, null);
    }
}
