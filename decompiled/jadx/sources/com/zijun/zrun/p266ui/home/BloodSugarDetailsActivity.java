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
import bm.AbstractC1667c0;
import bo.InterfaceC2014e;
import cm.C2281o;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.drake.spannable.span.ColorSpan;
import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.BloodSugarDetailsActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import ml.InterfaceC16211x0;
import nl.C16508g;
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
import p764ym.C20717g;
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
public final class BloodSugarDetailsActivity extends AbstractActivityC12349a<AbstractC1667c0> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71658h = new C1066y0(C15512k0.m79893b(C20717g.class), new C12654e(this), new C12653d(this), new C12655f(null, this));

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodSugarDetailsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodSugarDetailsActivity$init$2", m71961f = "BloodSugarDetailsActivity.kt", m71962l = {56}, m71963m = "invokeSuspend")
    public static final class C12650a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71659h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodSugarDetailsActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BloodSugarDetailsActivity f71661a;

            public a(BloodSugarDetailsActivity bloodSugarDetailsActivity) {
                this.f71661a = bloodSugarDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16508g> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71661a.m68659S(list);
                return C20221e0.f100007a;
            }
        }

        public C12650a(InterfaceC2014e<? super C12650a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BloodSugarDetailsActivity.this.new C12650a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12650a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71659h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16508g>> interfaceC2041k0M97412U = BloodSugarDetailsActivity.this.m68661R().m97412U();
                a aVar = new a(BloodSugarDetailsActivity.this);
                this.f71659h = 1;
                if (interfaceC2041k0M97412U.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodSugarDetailsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodSugarDetailsActivity$init$3", m71961f = "BloodSugarDetailsActivity.kt", m71962l = {62}, m71963m = "invokeSuspend")
    public static final class C12651b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71662h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodSugarDetailsActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BloodSugarDetailsActivity f71664a;

            public a(BloodSugarDetailsActivity bloodSugarDetailsActivity) {
                this.f71664a = bloodSugarDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2281o c2281o, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                float fFloatValue = LlmConfig.TEMPERATURE_MIN;
                if (c2281o != null) {
                    Float fM9529a = c2281o.m9529a();
                    float fFloatValue2 = fM9529a != null ? fM9529a.floatValue() : 0.0f;
                    Float fM9530b = c2281o.m9530b();
                    if (fM9530b != null) {
                        fFloatValue = fM9530b.floatValue();
                    }
                    this.f71664a.m68662U(fFloatValue2, fFloatValue);
                } else {
                    this.f71664a.m68662U(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
                }
                return C20221e0.f100007a;
            }
        }

        public C12651b(InterfaceC2014e<? super C12651b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BloodSugarDetailsActivity.this.new C12651b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12651b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71662h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2281o> interfaceC2041k0M97413V = BloodSugarDetailsActivity.this.m68661R().m97413V();
                a aVar = new a(BloodSugarDetailsActivity.this);
                this.f71662h = 1;
                if (interfaceC2041k0M97413V.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodSugarDetailsActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodSugarDetailsActivity$init$4", m71961f = "BloodSugarDetailsActivity.kt", m71962l = {PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class C12652c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71665h;

        /* JADX INFO: renamed from: i */
        public int f71666i;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodSugarDetailsActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BloodSugarDetailsActivity f71668a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodSugarDetailsActivity$c$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodSugarDetailsActivity$init$4$1$1", m71961f = "BloodSugarDetailsActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21644a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71669h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C16508g f71670i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ BloodSugarDetailsActivity f71671j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21644a(C16508g c16508g, BloodSugarDetailsActivity bloodSugarDetailsActivity, InterfaceC2014e<? super C21644a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71670i = c16508g;
                    this.f71671j = bloodSugarDetailsActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21644a(this.f71670i, this.f71671j, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21644a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f71669h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    C16508g c16508g = this.f71670i;
                    if (c16508g != null) {
                        this.f71671j.getMBind().f7544E.setText(C21318t0.f103244a.m99338d(c16508g.m82979d()));
                    }
                    return C20221e0.f100007a;
                }
            }

            public a(BloodSugarDetailsActivity bloodSugarDetailsActivity) {
                this.f71668a = bloodSugarDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16508g c16508g, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objM97842g = C20842g.m97842g(C20834e1.m97805c(), new C21644a(c16508g, this.f71668a, null), interfaceC2014e);
                return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
            }
        }

        public C12652c(InterfaceC2014e<? super C12652c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BloodSugarDetailsActivity.this.new C12652c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12652c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71666i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC16211x0 interfaceC16211x0Mo66935i = C17726d0.f90531a.m86442b().mo66935i();
                strM99174n.getClass();
                InterfaceC2026d<C16508g> interfaceC2026dMo81806c = interfaceC16211x0Mo66935i.mo81806c(strM99174n);
                a aVar = new a(BloodSugarDetailsActivity.this);
                this.f71665h = C13441l.m71974a(strM99174n);
                this.f71666i = 1;
                if (interfaceC2026dMo81806c.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodSugarDetailsActivity$d */
    public static final class C12653d extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71672f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12653d(ActivityC12919j activityC12919j) {
            super(0);
            this.f71672f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71672f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodSugarDetailsActivity$e */
    public static final class C12654e extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71673f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12654e(ActivityC12919j activityC12919j) {
            super(0);
            this.f71673f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71673f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodSugarDetailsActivity$f */
    public static final class C12655f extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71674f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71675g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12655f(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71674f = interfaceC16556a;
            this.f71675g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71674f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71675g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68653K(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/DetailsDataActivity").m93735w("type", 4), null, null, 3, null);
    }

    /* JADX INFO: renamed from: P */
    private final int m68657P(long j10, String str) {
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
    public static /* synthetic */ int m68658Q(BloodSugarDetailsActivity bloodSugarDetailsActivity, long j10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return bloodSugarDetailsActivity.m68657P(j10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final void m68659S(List<C16508g> list) {
        C14808c c14808c = new C14808c();
        c14808c.m76790g(false);
        getMBind().f7540A.setDescription(c14808c);
        getMBind().f7540A.setDragEnabled(true);
        List<C16508g> list2 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
        for (C16508g c16508g : list2) {
            arrayList.add(new Entry(m68658Q(this, c16508g.m82979d(), null, 2, null), c16508g.m82976a()));
        }
        C15281i c15281i = new C15281i(arrayList, "");
        c15281i.m79047H0(false);
        c15281i.m79105U0(false);
        c15281i.m79126O0(10.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        c15281i.m79127P0(false);
        c15281i.m79045G0(C14784f.m76622a(R.color.light_orange));
        c15281i.m79119T0(1.5f);
        C15280h c15280h = new C15280h(c15281i);
        getMBind().f7540A.setBackgroundColor(C14784f.m76622a(R.color.card_bg_color));
        m68660T();
        getMBind().f7540A.m45031e(1000);
        getMBind().f7540A.setData(c15280h);
        getMBind().f7540A.invalidate();
        C14810e legend = getMBind().f7540A.getLegend();
        legend.m76801G(C14810e.c.CIRCLE);
        legend.m76790g(false);
    }

    /* JADX INFO: renamed from: T */
    private final void m68660T() {
        C14813h xAxis = getMBind().f7540A.getXAxis();
        xAxis.m76830Q(C14813h.a.BOTTOM);
        xAxis.m76759G(false);
        xAxis.m76757E(LlmConfig.TEMPERATURE_MIN);
        xAxis.m76756D(86400.0f);
        xAxis.m76762J(5, true);
        xAxis.m76765M(new C21280d());
        xAxis.m76791h(C14784f.m76622a(R.color.gray_3));
        C14814i axisLeft = getMBind().f7540A.getAxisLeft();
        axisLeft.m76759G(true);
        axisLeft.m76758F(false);
        axisLeft.m76757E(LlmConfig.TEMPERATURE_MIN);
        axisLeft.m76756D(20.0f);
        axisLeft.m76762J(6, false);
        axisLeft.m76791h(C14784f.m76622a(R.color.gray_3));
        getMBind().f7540A.getAxisRight().m76790g(false);
    }

    /* JADX INFO: renamed from: R */
    public final C20717g m68661R() {
        return (C20717g) this.f71658h.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final void m68662U(float f10, float f11) {
        String str;
        String str2 = "0.0";
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            str = "0.0";
        } else {
            C15518n0 c15518n0 = C15518n0.f83341a;
            str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
        }
        getMBind().f7547H.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(str, new ColorSpan("#FFDA45"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
        if (f11 != LlmConfig.TEMPERATURE_MIN) {
            C15518n0 c15518n1 = C15518n0.f83341a;
            str2 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f11)}, 1));
        }
        getMBind().f7548I.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(str2, new ColorSpan("#FFDA45"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_blood_sugar_details;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.blood_sugar_title);
        string.getClass();
        Toolbar toolbar = getMBind().f7550K.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f7545F.setOnDateChangeListener(m68661R().m97414W());
        getMBind().f7543D.setOnClickListener(new View.OnClickListener() { // from class: ym.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodSugarDetailsActivity.m68653K(view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12650a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12651b(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12652c(null), 3, null);
    }
}
