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
import bm.AbstractC1887s3;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.mapapi.http.HttpClient;
import com.github.mikephil.charting.data.Entry;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.StressDetailsActivity;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import ml.InterfaceC16224y5;
import nl.C16527z;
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
import p585ql.C17762r;
import p614rp.C18248r0;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p764ym.C20740n1;
import p765yn.C20804s;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21280d;
import p789zl.C21318t0;

/* JADX INFO: loaded from: classes5.dex */
public final class StressDetailsActivity extends AbstractActivityC12349a<AbstractC1887s3> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71776h = new C1066y0(C15512k0.m79893b(C20740n1.class), new C12694f(this), new C12693e(this), new C12695g(null, this));

    /* JADX INFO: renamed from: i */
    public boolean f71777i;

    /* JADX INFO: renamed from: j */
    public long f71778j;

    /* JADX INFO: renamed from: k */
    public InterfaceC20820b2 f71779k;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.StressDetailsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StressDetailsActivity$init$2", m71961f = "StressDetailsActivity.kt", m71962l = {65}, m71963m = "invokeSuspend")
    public static final class C12689a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71780h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.StressDetailsActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ StressDetailsActivity f71782a;

            public a(StressDetailsActivity stressDetailsActivity) {
                this.f71782a = stressDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16527z> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71782a.m68760Y(list);
                return C20221e0.f100007a;
            }
        }

        public C12689a(InterfaceC2014e<? super C12689a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return StressDetailsActivity.this.new C12689a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12689a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71780h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16527z>> interfaceC2041k0M97470U = StressDetailsActivity.this.m68763W().m97470U();
                a aVar = new a(StressDetailsActivity.this);
                this.f71780h = 1;
                if (interfaceC2041k0M97470U.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.StressDetailsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StressDetailsActivity$init$3", m71961f = "StressDetailsActivity.kt", m71962l = {PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class C12690b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71783h;

        /* JADX INFO: renamed from: i */
        public int f71784i;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.StressDetailsActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ StressDetailsActivity f71786a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.home.StressDetailsActivity$b$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StressDetailsActivity$init$3$1$1", m71961f = "StressDetailsActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21647a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71787h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f71788i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C16527z f71789j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ StressDetailsActivity f71790k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21647a(C16527z c16527z, StressDetailsActivity stressDetailsActivity, InterfaceC2014e<? super C21647a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71789j = c16527z;
                    this.f71790k = stressDetailsActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21647a c21647a = new C21647a(this.f71789j, this.f71790k, interfaceC2014e);
                    c21647a.f71788i = obj;
                    return c21647a;
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21647a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f71787h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    C16527z c16527z = this.f71789j;
                    StressDetailsActivity stressDetailsActivity = this.f71790k;
                    if (c16527z != null) {
                        if (stressDetailsActivity.f71777i && c16527z.m83125d() >= stressDetailsActivity.f71778j) {
                            stressDetailsActivity.m68757T();
                            PopTip.show(stressDetailsActivity.getString(R.string.common_measure_success)).iconSuccess();
                        }
                        TextView textView = stressDetailsActivity.getMBind().f8717D;
                        C21318t0 c21318t0 = C21318t0.f103244a;
                        textView.setText(c21318t0.m99338d(c16527z.m83125d()));
                        stressDetailsActivity.getMBind().f8724K.setText(String.valueOf(c16527z.m83124c()));
                        stressDetailsActivity.getMBind().f8722I.setText(c21318t0.m99338d(c16527z.m83125d()));
                    } else {
                        stressDetailsActivity.getMBind().f8724K.setText(HttpClient.ENDFLAG);
                        stressDetailsActivity.getMBind().f8722I.setText("00:00");
                    }
                    return C20221e0.f100007a;
                }
            }

            public a(StressDetailsActivity stressDetailsActivity) {
                this.f71786a = stressDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16527z c16527z, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objM97842g = C20842g.m97842g(C20834e1.m97805c(), new C21647a(c16527z, this.f71786a, null), interfaceC2014e);
                return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
            }
        }

        public C12690b(InterfaceC2014e<? super C12690b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return StressDetailsActivity.this.new C12690b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12690b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71784i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC16224y5 interfaceC16224y5Mo66925C = C17726d0.f90531a.m86442b().mo66925C();
                strM99174n.getClass();
                InterfaceC2026d<C16527z> interfaceC2026dMo81825c = interfaceC16224y5Mo66925C.mo81825c(strM99174n);
                a aVar = new a(StressDetailsActivity.this);
                this.f71783h = C13441l.m71974a(strM99174n);
                this.f71784i = 1;
                if (interfaceC2026dMo81825c.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.StressDetailsActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StressDetailsActivity$observeStressSupport$1", m71961f = "StressDetailsActivity.kt", m71962l = {212}, m71963m = "invokeSuspend")
    public static final class C12691c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71791h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.StressDetailsActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ StressDetailsActivity f71793a;

            public a(StressDetailsActivity stressDetailsActivity) {
                this.f71793a = stressDetailsActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68767a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                StressDetailsActivity stressDetailsActivity = this.f71793a;
                if (z10) {
                    stressDetailsActivity.getMBind().f8719F.setVisibility(0);
                } else {
                    stressDetailsActivity.getMBind().f8719F.setVisibility(8);
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68767a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12691c(InterfaceC2014e<? super C12691c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return StressDetailsActivity.this.new C12691c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12691c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71791h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M86904m2 = C17762r.f90892k1.m86958a().m86904m2();
                a aVar = new a(StressDetailsActivity.this);
                this.f71791h = 1;
                if (interfaceC2041k0M86904m2.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.StressDetailsActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.StressDetailsActivity$showWaitDialog$1", m71961f = "StressDetailsActivity.kt", m71962l = {229}, m71963m = "invokeSuspend")
    public static final class C12692d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71794h;

        public C12692d(InterfaceC2014e<? super C12692d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return StressDetailsActivity.this.new C12692d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12692d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71794h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f71794h = 1;
                if (C20917x0.m98062a(60000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (StressDetailsActivity.this.f71777i) {
                StressDetailsActivity.this.m68757T();
                PopTip.show(StressDetailsActivity.this.getString(R.string.common_measure_timeout)).iconWarning();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.StressDetailsActivity$e */
    public static final class C12693e extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71796f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12693e(ActivityC12919j activityC12919j) {
            super(0);
            this.f71796f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71796f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.StressDetailsActivity$f */
    public static final class C12694f extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71797f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12694f(ActivityC12919j activityC12919j) {
            super(0);
            this.f71797f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71797f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.StressDetailsActivity$g */
    public static final class C12695g extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71798f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71799g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12695g(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71798f = interfaceC16556a;
            this.f71799g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71798f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71799g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68749K(StressDetailsActivity stressDetailsActivity, View view) {
        stressDetailsActivity.getMBind().f8716C.setOnClickListener(new View.OnClickListener() { // from class: ym.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StressDetailsActivity.m68750M(view2);
            }
        });
    }

    /* JADX INFO: renamed from: M */
    public static void m68750M(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/DetailsDataActivity").m93735w("type", 8), null, null, 3, null);
    }

    /* JADX INFO: renamed from: N */
    public static void m68751N(StressDetailsActivity stressDetailsActivity, View view) {
        C17762r.a aVar = C17762r.f90892k1;
        if (!aVar.m86958a().m86784F2()) {
            PopTip.show(stressDetailsActivity.getString(R.string.device_not_connected)).iconSuccess();
        } else {
            if (stressDetailsActivity.f71777i) {
                return;
            }
            PopTip.show(stressDetailsActivity.getString(R.string.common_start_measure)).iconSuccess();
            aVar.m86958a().m86833U2(true);
            stressDetailsActivity.m68762a0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final void m68757T() {
        InterfaceC20820b2 interfaceC20820b2 = this.f71779k;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f71779k = null;
        WaitDialog.dismiss();
        this.f71777i = false;
    }

    /* JADX INFO: renamed from: U */
    private final int m68758U(long j10, String str) {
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

    /* JADX INFO: renamed from: V */
    public static /* synthetic */ int m68759V(StressDetailsActivity stressDetailsActivity, long j10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return stressDetailsActivity.m68758U(j10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final void m68760Y(List<C16527z> list) {
        C14808c c14808c = new C14808c();
        c14808c.m76790g(false);
        getMBind().f8714A.setDescription(c14808c);
        getMBind().f8714A.setDragEnabled(true);
        List<C16527z> list2 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
        for (C16527z c16527z : list2) {
            arrayList.add(new Entry(m68759V(this, c16527z.m83125d(), null, 2, null), c16527z.m83124c()));
        }
        C15281i c15281i = new C15281i(arrayList, "");
        c15281i.m79047H0(false);
        c15281i.m79105U0(false);
        c15281i.m79126O0(10.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        c15281i.m79127P0(false);
        c15281i.m79045G0(C14784f.m76622a(R.color.light_green));
        c15281i.m79119T0(1.5f);
        C15280h c15280h = new C15280h(c15281i);
        getMBind().f8714A.setBackgroundColor(C14784f.m76622a(R.color.card_bg_color));
        m68761Z();
        getMBind().f8714A.m45031e(1000);
        getMBind().f8714A.setData(c15280h);
        getMBind().f8714A.invalidate();
        C14810e legend = getMBind().f8714A.getLegend();
        legend.m76801G(C14810e.c.CIRCLE);
        legend.m76790g(false);
    }

    /* JADX INFO: renamed from: Z */
    private final void m68761Z() {
        C14813h xAxis = getMBind().f8714A.getXAxis();
        xAxis.m76830Q(C14813h.a.BOTTOM);
        xAxis.m76759G(false);
        xAxis.m76757E(LlmConfig.TEMPERATURE_MIN);
        xAxis.m76756D(86400.0f);
        xAxis.m76762J(5, true);
        xAxis.m76765M(new C21280d());
        xAxis.m76791h(C14784f.m76622a(R.color.gray_3));
        C14814i axisLeft = getMBind().f8714A.getAxisLeft();
        axisLeft.m76759G(true);
        axisLeft.m76758F(false);
        axisLeft.m76757E(LlmConfig.TEMPERATURE_MIN);
        axisLeft.m76756D(100.0f);
        axisLeft.m76762J(6, false);
        axisLeft.m76791h(C14784f.m76622a(R.color.gray_3));
        getMBind().f8714A.getAxisRight().m76790g(false);
    }

    /* JADX INFO: renamed from: a0 */
    private final void m68762a0() {
        if (this.f71777i) {
            return;
        }
        WaitDialog.show(getString(R.string.common_waiting));
        this.f71777i = true;
        this.f71778j = (System.currentTimeMillis() / ((long) 1000)) - ((long) 60);
        this.f71779k = C20852i.m97865d(C1049q.m5330a(this), null, null, new C12692d(null), 3, null);
    }

    /* JADX INFO: renamed from: W */
    public final C20740n1 m68763W() {
        return (C20740n1) this.f71776h.getValue();
    }

    /* JADX INFO: renamed from: X */
    public final void m68764X() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12691c(null), 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_stress_details;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.stress_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8725L.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8718E.setOnDateChangeListener(m68763W().m97469T());
        getMBind().f8716C.setOnClickListener(new View.OnClickListener() { // from class: ym.k1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StressDetailsActivity.m68749K(this.f101866a, view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12689a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12690b(null), 3, null);
        m68764X();
        getMBind().f8719F.setOnClickListener(new View.OnClickListener() { // from class: ym.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StressDetailsActivity.m68751N(this.f101871a, view);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f71777i) {
            C17762r.f90892k1.m86958a().m86833U2(false);
        }
    }
}
