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
import bm.AbstractC1913u3;
import bo.InterfaceC2014e;
import cm.C2265i1;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.mapapi.http.HttpClient;
import com.drake.spannable.span.ColorSpan;
import com.github.mikephil.charting.data.Entry;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.TempDetailsActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import ml.InterfaceC16076g6;
import nl.C16498a0;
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
import p764ym.C20749q1;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21280d;
import p789zl.C21318t0;
import sa.C18444a;

/* JADX INFO: loaded from: classes5.dex */
public final class TempDetailsActivity extends AbstractActivityC12349a<AbstractC1913u3> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71800h = new C1066y0(C15512k0.m79893b(C20749q1.class), new C12701f(this), new C12700e(this), new C12702g(null, this));

    /* JADX INFO: renamed from: i */
    public boolean f71801i;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.TempDetailsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.TempDetailsActivity$init$2", m71961f = "TempDetailsActivity.kt", m71962l = {60}, m71963m = "invokeSuspend")
    public static final class C12696a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71802h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.TempDetailsActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ TempDetailsActivity f71804a;

            public a(TempDetailsActivity tempDetailsActivity) {
                this.f71804a = tempDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16498a0> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71804a.m68776U(list);
                return C20221e0.f100007a;
            }
        }

        public C12696a(InterfaceC2014e<? super C12696a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return TempDetailsActivity.this.new C12696a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12696a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71802h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16498a0>> interfaceC2041k0M97489V = TempDetailsActivity.this.m68780T().m97489V();
                a aVar = new a(TempDetailsActivity.this);
                this.f71802h = 1;
                if (interfaceC2041k0M97489V.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.TempDetailsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.TempDetailsActivity$init$3", m71961f = "TempDetailsActivity.kt", m71962l = {66}, m71963m = "invokeSuspend")
    public static final class C12697b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71805h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.TempDetailsActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ TempDetailsActivity f71807a;

            public a(TempDetailsActivity tempDetailsActivity) {
                this.f71807a = tempDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2265i1 c2265i1, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                float fIntValue = LlmConfig.TEMPERATURE_MIN;
                if (c2265i1 != null) {
                    Integer numM9454a = c2265i1.m9454a();
                    float fIntValue2 = numM9454a != null ? numM9454a.intValue() / 100.0f : 0.0f;
                    Integer numM9455b = c2265i1.m9455b();
                    if (numM9455b != null) {
                        fIntValue = numM9455b.intValue() / 100.0f;
                    }
                    this.f71807a.m68778W(fIntValue2, fIntValue);
                } else {
                    this.f71807a.m68778W(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                }
                return C20221e0.f100007a;
            }
        }

        public C12697b(InterfaceC2014e<? super C12697b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return TempDetailsActivity.this.new C12697b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12697b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71805h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2265i1> interfaceC2041k0M97490W = TempDetailsActivity.this.m68780T().m97490W();
                a aVar = new a(TempDetailsActivity.this);
                this.f71805h = 1;
                if (interfaceC2041k0M97490W.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.TempDetailsActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.TempDetailsActivity$init$4", m71961f = "TempDetailsActivity.kt", m71962l = {PoiResult.Contents.FOUR_STATE_SWITCH_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class C12698c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71808h;

        /* JADX INFO: renamed from: i */
        public int f71809i;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.TempDetailsActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ TempDetailsActivity f71811a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.home.TempDetailsActivity$c$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.TempDetailsActivity$init$4$1$1", m71961f = "TempDetailsActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21648a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71812h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C16498a0 f71813i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ TempDetailsActivity f71814j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21648a(C16498a0 c16498a0, TempDetailsActivity tempDetailsActivity, InterfaceC2014e<? super C21648a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71813i = c16498a0;
                    this.f71814j = tempDetailsActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21648a(this.f71813i, this.f71814j, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21648a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f71812h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    C16498a0 c16498a0 = this.f71813i;
                    if (c16498a0 != null) {
                        this.f71814j.getMBind().f8848D.setText(C21318t0.f103244a.m99338d(c16498a0.m82908e()));
                    }
                    return C20221e0.f100007a;
                }
            }

            public a(TempDetailsActivity tempDetailsActivity) {
                this.f71811a = tempDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16498a0 c16498a0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objM97842g = C20842g.m97842g(C20834e1.m97805c(), new C21648a(c16498a0, this.f71811a, null), interfaceC2014e);
                return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
            }
        }

        public C12698c(InterfaceC2014e<? super C12698c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return TempDetailsActivity.this.new C12698c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12698c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71809i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC16076g6 interfaceC16076g6Mo66926D = C17726d0.f90531a.m86442b().mo66926D();
                strM99174n.getClass();
                InterfaceC2026d<C16498a0> interfaceC2026dMo81848c = interfaceC16076g6Mo66926D.mo81848c(strM99174n);
                a aVar = new a(TempDetailsActivity.this);
                this.f71808h = C13441l.m71974a(strM99174n);
                this.f71809i = 1;
                if (interfaceC2026dMo81848c.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.TempDetailsActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.TempDetailsActivity$showWaitDialog$1", m71961f = "TempDetailsActivity.kt", m71962l = {107}, m71963m = "invokeSuspend")
    public static final class C12699d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71815h;

        public C12699d(InterfaceC2014e<? super C12699d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return TempDetailsActivity.this.new C12699d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12699d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71815h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f71815h = 1;
                if (C20917x0.m98062a(10000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            WaitDialog.dismiss();
            TempDetailsActivity.this.f71801i = false;
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.TempDetailsActivity$e */
    public static final class C12700e extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71817f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12700e(ActivityC12919j activityC12919j) {
            super(0);
            this.f71817f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71817f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.TempDetailsActivity$f */
    public static final class C12701f extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71818f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12701f(ActivityC12919j activityC12919j) {
            super(0);
            this.f71818f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71818f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.TempDetailsActivity$g */
    public static final class C12702g extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71819f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71820g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12702g(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71819f = interfaceC16556a;
            this.f71820g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71819f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71820g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68768K(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/DetailsDataActivity").m93735w("type", 3), null, null, 3, null);
    }

    /* JADX INFO: renamed from: M */
    public static void m68769M(TempDetailsActivity tempDetailsActivity, View view) {
        C17762r.a aVar = C17762r.f90892k1;
        if (!aVar.m86958a().m86784F2()) {
            PopTip.show(tempDetailsActivity.getString(R.string.device_not_connected)).iconSuccess();
        } else {
            if (tempDetailsActivity.f71801i) {
                return;
            }
            PopTip.show(tempDetailsActivity.getString(R.string.common_start_measure)).iconSuccess();
            aVar.m86958a().m86837V2(true);
            tempDetailsActivity.m68779X();
        }
    }

    /* JADX INFO: renamed from: R */
    private final int m68774R(long j10, String str) {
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

    /* JADX INFO: renamed from: S */
    public static /* synthetic */ int m68775S(TempDetailsActivity tempDetailsActivity, long j10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return tempDetailsActivity.m68774R(j10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final void m68776U(List<C16498a0> list) {
        C14808c c14808c = new C14808c();
        c14808c.m76790g(false);
        getMBind().f8845A.setDescription(c14808c);
        getMBind().f8845A.setDragEnabled(true);
        List<C16498a0> list2 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
        for (C16498a0 c16498a0 : list2) {
            arrayList.add(new Entry(m68775S(this, c16498a0.m82908e(), null, 2, null), c16498a0.m82904a() / 100.0f));
        }
        C15281i c15281i = new C15281i(arrayList, "");
        c15281i.m79047H0(false);
        c15281i.m79105U0(false);
        c15281i.m79126O0(10.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        c15281i.m79127P0(false);
        c15281i.m79045G0(C14784f.m76622a(R.color.light_green));
        c15281i.m79119T0(1.5f);
        C15280h c15280h = new C15280h(c15281i);
        getMBind().f8845A.setBackgroundColor(C14784f.m76622a(R.color.card_bg_color));
        m68777V();
        getMBind().f8845A.m45031e(1000);
        getMBind().f8845A.setData(c15280h);
        getMBind().f8845A.invalidate();
        C14810e legend = getMBind().f8845A.getLegend();
        legend.m76801G(C14810e.c.CIRCLE);
        legend.m76790g(false);
    }

    /* JADX INFO: renamed from: V */
    private final void m68777V() {
        C14813h xAxis = getMBind().f8845A.getXAxis();
        xAxis.m76830Q(C14813h.a.BOTTOM);
        xAxis.m76759G(false);
        xAxis.m76757E(LlmConfig.TEMPERATURE_MIN);
        xAxis.m76756D(86400.0f);
        xAxis.m76762J(5, true);
        xAxis.m76765M(new C21280d());
        xAxis.m76791h(C14784f.m76622a(R.color.gray_3));
        C14814i axisLeft = getMBind().f8845A.getAxisLeft();
        axisLeft.m76759G(true);
        axisLeft.m76758F(false);
        axisLeft.m76757E(30.0f);
        axisLeft.m76756D(45.0f);
        axisLeft.m76762J(6, false);
        axisLeft.m76791h(C14784f.m76622a(R.color.gray_3));
        getMBind().f8845A.getAxisRight().m76790g(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final void m68778W(float f10, float f11) {
        String str;
        String str2 = HttpClient.ENDFLAG;
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            str = HttpClient.ENDFLAG;
        } else {
            C15518n0 c15518n0 = C15518n0.f83341a;
            str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
        }
        getMBind().f8851G.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(str, new ColorSpan("#6FE2B0"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "℃", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
        if (f11 != LlmConfig.TEMPERATURE_MIN) {
            C15518n0 c15518n1 = C15518n0.f83341a;
            str2 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f11)}, 1));
        }
        getMBind().f8853I.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(str2, new ColorSpan("#6FE2B0"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "℃", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
    }

    /* JADX INFO: renamed from: X */
    private final void m68779X() {
        if (this.f71801i) {
            return;
        }
        WaitDialog.show(getString(R.string.common_waiting));
        this.f71801i = true;
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12699d(null), 3, null);
    }

    /* JADX INFO: renamed from: T */
    public final C20749q1 m68780T() {
        return (C20749q1) this.f71800h.getValue();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_temp_details;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.temp_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8854J.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8849E.setOnDateChangeListener(m68780T().m97488U());
        getMBind().f8847C.setOnClickListener(new View.OnClickListener() { // from class: ym.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TempDetailsActivity.m68768K(view);
            }
        });
        m68778W(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12696a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12697b(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12698c(null), 3, null);
        getMBind().f8852H.setOnClickListener(new View.OnClickListener() { // from class: ym.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TempDetailsActivity.m68769M(this.f101918a, view);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f71801i) {
            C17762r.f90892k1.m86958a().m86837V2(false);
        }
    }
}
