package com.zijun.zrun.p266ui.home;

import android.icu.util.Calendar;
import android.icu.util.TimeZone;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1639a0;
import bo.InterfaceC2014e;
import cm.C2278n;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.drake.spannable.span.ColorSpan;
import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.BloodFatDetailsActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import ml.InterfaceC16106k0;
import nl.C16507f;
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
import p764ym.C20714f;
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
public final class BloodFatDetailsActivity extends AbstractActivityC12349a<AbstractC1639a0> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71628h = new C1066y0(C15512k0.m79893b(C20714f.class), new C12648i(this), new C12647h(this), new C12649j(null, this));

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodFatDetailsActivity$init$2", m71961f = "BloodFatDetailsActivity.kt", m71962l = {56}, m71963m = "invokeSuspend")
    public static final class C12640a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71629h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BloodFatDetailsActivity f71631a;

            public a(BloodFatDetailsActivity bloodFatDetailsActivity) {
                this.f71631a = bloodFatDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16507f> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71631a.m68642S(list);
                return C20221e0.f100007a;
            }
        }

        public C12640a(InterfaceC2014e<? super C12640a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BloodFatDetailsActivity.this.new C12640a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12640a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71629h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16507f>> interfaceC2041k0M97385g0 = BloodFatDetailsActivity.this.m68641R().m97385g0();
                a aVar = new a(BloodFatDetailsActivity.this);
                this.f71629h = 1;
                if (interfaceC2041k0M97385g0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodFatDetailsActivity$init$3", m71961f = "BloodFatDetailsActivity.kt", m71962l = {63}, m71963m = "invokeSuspend")
    public static final class C12641b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71632h;

        /* JADX INFO: renamed from: i */
        public int f71633i;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BloodFatDetailsActivity f71635a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$b$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodFatDetailsActivity$init$3$1$1", m71961f = "BloodFatDetailsActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21643a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71636h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C16507f f71637i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ BloodFatDetailsActivity f71638j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21643a(C16507f c16507f, BloodFatDetailsActivity bloodFatDetailsActivity, InterfaceC2014e<? super C21643a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71637i = c16507f;
                    this.f71638j = bloodFatDetailsActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21643a(this.f71637i, this.f71638j, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21643a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f71636h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    C16507f c16507f = this.f71637i;
                    if (c16507f != null) {
                        this.f71638j.getMBind().f7374K.setText(C21318t0.f103244a.m99338d(c16507f.m82972e()));
                    }
                    return C20221e0.f100007a;
                }
            }

            public a(BloodFatDetailsActivity bloodFatDetailsActivity) {
                this.f71635a = bloodFatDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16507f c16507f, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objM97842g = C20842g.m97842g(C20834e1.m97805c(), new C21643a(c16507f, this.f71635a, null), interfaceC2014e);
                return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
            }
        }

        public C12641b(InterfaceC2014e<? super C12641b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BloodFatDetailsActivity.this.new C12641b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12641b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71633i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC16106k0 interfaceC16106k0Mo66934h = C17726d0.f90531a.m86442b().mo66934h();
                strM99174n.getClass();
                InterfaceC2026d<C16507f> interfaceC2026dMo81893c = interfaceC16106k0Mo66934h.mo81893c(strM99174n);
                a aVar = new a(BloodFatDetailsActivity.this);
                this.f71632h = C13441l.m71974a(strM99174n);
                this.f71633i = 1;
                if (interfaceC2026dMo81893c.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodFatDetailsActivity$init$4", m71961f = "BloodFatDetailsActivity.kt", m71962l = {PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class C12642c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71639h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BloodFatDetailsActivity f71641a;

            public a(BloodFatDetailsActivity bloodFatDetailsActivity) {
                this.f71641a = bloodFatDetailsActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68648a(float f10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                TextView textView = this.f71641a.getMBind().f7364A;
                C15518n0 c15518n0 = C15518n0.f83341a;
                textView.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{C13431b.m71957d(f10)}, 1)), new ColorSpan(this.f71641a.getColor(R.color.font_color_black)), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68648a(((Number) obj).floatValue(), interfaceC2014e);
            }
        }

        public C12642c(InterfaceC2014e<? super C12642c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BloodFatDetailsActivity.this.new C12642c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12642c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71639h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Float> interfaceC2041k0M97381c0 = BloodFatDetailsActivity.this.m68641R().m97381c0();
                a aVar = new a(BloodFatDetailsActivity.this);
                this.f71639h = 1;
                if (interfaceC2041k0M97381c0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodFatDetailsActivity$init$5", m71961f = "BloodFatDetailsActivity.kt", m71962l = {PoiResult.Contents.BOUND_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class C12643d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71642h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BloodFatDetailsActivity f71644a;

            public a(BloodFatDetailsActivity bloodFatDetailsActivity) {
                this.f71644a = bloodFatDetailsActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68649a(float f10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                TextView textView = this.f71644a.getMBind().f7365B;
                C15518n0 c15518n0 = C15518n0.f83341a;
                textView.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{C13431b.m71957d(f10)}, 1)), new ColorSpan(this.f71644a.getColor(R.color.font_color_black)), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68649a(((Number) obj).floatValue(), interfaceC2014e);
            }
        }

        public C12643d(InterfaceC2014e<? super C12643d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BloodFatDetailsActivity.this.new C12643d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12643d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71642h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Float> interfaceC2041k0M97383e0 = BloodFatDetailsActivity.this.m68641R().m97383e0();
                a aVar = new a(BloodFatDetailsActivity.this);
                this.f71642h = 1;
                if (interfaceC2041k0M97383e0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodFatDetailsActivity$init$6", m71961f = "BloodFatDetailsActivity.kt", m71962l = {RGLaneInfoModel.DEFAULT_ERROR_ID}, m71963m = "invokeSuspend")
    public static final class C12644e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71645h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BloodFatDetailsActivity f71647a;

            public a(BloodFatDetailsActivity bloodFatDetailsActivity) {
                this.f71647a = bloodFatDetailsActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68650a(float f10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                TextView textView = this.f71647a.getMBind().f7366C;
                C15518n0 c15518n0 = C15518n0.f83341a;
                textView.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{C13431b.m71957d(f10)}, 1)), new ColorSpan(this.f71647a.getColor(R.color.font_color_black)), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68650a(((Number) obj).floatValue(), interfaceC2014e);
            }
        }

        public C12644e(InterfaceC2014e<? super C12644e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BloodFatDetailsActivity.this.new C12644e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12644e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71645h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Float> interfaceC2041k0M97377Y = BloodFatDetailsActivity.this.m68641R().m97377Y();
                a aVar = new a(BloodFatDetailsActivity.this);
                this.f71645h = 1;
                if (interfaceC2041k0M97377Y.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodFatDetailsActivity$init$7", m71961f = "BloodFatDetailsActivity.kt", m71962l = {112}, m71963m = "invokeSuspend")
    public static final class C12645f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71648h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BloodFatDetailsActivity f71650a;

            public a(BloodFatDetailsActivity bloodFatDetailsActivity) {
                this.f71650a = bloodFatDetailsActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68651a(float f10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                TextView textView = this.f71650a.getMBind().f7367D;
                C15518n0 c15518n0 = C15518n0.f83341a;
                textView.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{C13431b.m71957d(f10)}, 1)), new ColorSpan(this.f71650a.getColor(R.color.font_color_black)), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68651a(((Number) obj).floatValue(), interfaceC2014e);
            }
        }

        public C12645f(InterfaceC2014e<? super C12645f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BloodFatDetailsActivity.this.new C12645f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12645f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71648h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Float> interfaceC2041k0M97379a0 = BloodFatDetailsActivity.this.m68641R().m97379a0();
                a aVar = new a(BloodFatDetailsActivity.this);
                this.f71648h = 1;
                if (interfaceC2041k0M97379a0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BloodFatDetailsActivity$init$8", m71961f = "BloodFatDetailsActivity.kt", m71962l = {125}, m71963m = "invokeSuspend")
    public static final class C12646g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71651h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BloodFatDetailsActivity f71653a;

            public a(BloodFatDetailsActivity bloodFatDetailsActivity) {
                this.f71653a = bloodFatDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2278n c2278n, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (c2278n != null) {
                    this.f71653a.m68644U(c2278n);
                } else {
                    this.f71653a.m68644U(new C2278n(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN));
                }
                return C20221e0.f100007a;
            }
        }

        public C12646g(InterfaceC2014e<? super C12646g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BloodFatDetailsActivity.this.new C12646g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12646g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71651h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2278n> interfaceC2041k0M97386h0 = BloodFatDetailsActivity.this.m68641R().m97386h0();
                a aVar = new a(BloodFatDetailsActivity.this);
                this.f71651h = 1;
                if (interfaceC2041k0M97386h0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$h */
    public static final class C12647h extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71654f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12647h(ActivityC12919j activityC12919j) {
            super(0);
            this.f71654f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71654f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$i */
    public static final class C12648i extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71655f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12648i(ActivityC12919j activityC12919j) {
            super(0);
            this.f71655f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71655f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BloodFatDetailsActivity$j */
    public static final class C12649j extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71656f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71657g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12649j(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71656f = interfaceC16556a;
            this.f71657g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71656f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71657g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68635K(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/DetailsDataActivity").m93735w("type", 6), null, null, 3, null);
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ int m68639Q(BloodFatDetailsActivity bloodFatDetailsActivity, long j10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return bloodFatDetailsActivity.m68640P(j10, str);
    }

    /* JADX INFO: renamed from: P */
    public final int m68640P(long j10, String str) {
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

    /* JADX INFO: renamed from: R */
    public final C20714f m68641R() {
        return (C20714f) this.f71628h.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final void m68642S(List<C16507f> list) {
        C14808c c14808c = new C14808c();
        c14808c.m76790g(false);
        getMBind().f7368E.setDescription(c14808c);
        getMBind().f7368E.setDragEnabled(true);
        ArrayList arrayList = new ArrayList();
        List<C16507f> list2 = list;
        ArrayList arrayList2 = new ArrayList(C20804s.m97735v(list2, 10));
        for (C16507f c16507f : list2) {
            arrayList2.add(new Entry(m68639Q(this, c16507f.m82972e(), null, 2, null), c16507f.m82973f()));
        }
        C15281i c15281i = new C15281i(arrayList2, "");
        c15281i.m79047H0(false);
        c15281i.m79105U0(false);
        c15281i.m79126O0(10.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        c15281i.m79127P0(false);
        c15281i.m79045G0(C14784f.m76622a(R.color.color_spot_bf_cholesterol));
        c15281i.m79119T0(1.5f);
        arrayList.add(c15281i);
        ArrayList arrayList3 = new ArrayList(C20804s.m97735v(list2, 10));
        for (C16507f c16507f2 : list2) {
            arrayList3.add(new Entry(m68639Q(this, c16507f2.m82972e(), null, 2, null), c16507f2.m82974g()));
        }
        C15281i c15281i2 = new C15281i(arrayList3, "");
        c15281i2.m79047H0(false);
        c15281i2.m79105U0(false);
        c15281i2.m79126O0(10.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        c15281i2.m79127P0(false);
        c15281i2.m79045G0(C14784f.m76622a(R.color.color_spot_bf_triglyceride));
        c15281i2.m79119T0(1.5f);
        arrayList.add(c15281i2);
        ArrayList arrayList4 = new ArrayList(C20804s.m97735v(list2, 10));
        for (C16507f c16507f3 : list2) {
            arrayList4.add(new Entry(m68639Q(this, c16507f3.m82972e(), null, 2, null), c16507f3.m82968a()));
        }
        C15281i c15281i3 = new C15281i(arrayList4, "");
        c15281i3.m79047H0(false);
        c15281i3.m79105U0(false);
        c15281i3.m79126O0(10.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        c15281i3.m79127P0(false);
        c15281i3.m79045G0(C14784f.m76622a(R.color.color_spot_bf_high_cholesterol));
        c15281i3.m79119T0(1.5f);
        arrayList.add(c15281i3);
        ArrayList arrayList5 = new ArrayList(C20804s.m97735v(list2, 10));
        for (C16507f c16507f4 : list2) {
            arrayList5.add(new Entry(m68639Q(this, c16507f4.m82972e(), null, 2, null), c16507f4.m82970c()));
        }
        C15281i c15281i4 = new C15281i(arrayList5, "");
        c15281i4.m79047H0(false);
        c15281i4.m79105U0(false);
        c15281i4.m79126O0(10.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        c15281i4.m79127P0(false);
        c15281i4.m79045G0(C14784f.m76622a(R.color.color_spot_bf_low_cholesterol));
        c15281i4.m79119T0(1.5f);
        arrayList.add(c15281i4);
        C15280h c15280h = new C15280h(arrayList);
        getMBind().f7368E.setBackgroundColor(C14784f.m76622a(R.color.card_bg_color));
        m68643T();
        getMBind().f7368E.m45031e(1000);
        getMBind().f7368E.setData(c15280h);
        getMBind().f7368E.invalidate();
        C14810e legend = getMBind().f7368E.getLegend();
        legend.m76801G(C14810e.c.CIRCLE);
        legend.m76790g(false);
    }

    /* JADX INFO: renamed from: T */
    public final void m68643T() {
        C14813h xAxis = getMBind().f7368E.getXAxis();
        xAxis.m76830Q(C14813h.a.BOTTOM);
        xAxis.m76759G(false);
        xAxis.m76757E(LlmConfig.TEMPERATURE_MIN);
        xAxis.m76756D(86400.0f);
        xAxis.m76762J(5, true);
        xAxis.m76765M(new C21280d());
        xAxis.m76791h(C14784f.m76622a(R.color.gray_3));
        C14814i axisLeft = getMBind().f7368E.getAxisLeft();
        axisLeft.m76759G(true);
        axisLeft.m76758F(false);
        axisLeft.m76757E(LlmConfig.TEMPERATURE_MIN);
        axisLeft.m76756D(6.0f);
        axisLeft.m76762J(6, false);
        axisLeft.m76791h(C14784f.m76622a(R.color.gray_3));
        getMBind().f7368E.getAxisRight().m76790g(false);
    }

    /* JADX INFO: renamed from: U */
    public final void m68644U(C2278n c2278n) {
        getMBind().f7380Q.setText(m68645V(c2278n.m9513c()));
        getMBind().f7384U.setText(m68645V(c2278n.m9517g()));
        getMBind().f7381R.setText(m68645V(c2278n.m9514d()));
        getMBind().f7385V.setText(m68645V(c2278n.m9518h()));
        getMBind().f7382S.setText(m68645V(c2278n.m9511a()));
        getMBind().f7386W.setText(m68645V(c2278n.m9515e()));
        getMBind().f7383T.setText(m68645V(c2278n.m9512b()));
        getMBind().f7387X.setText(m68645V(c2278n.m9516f()));
    }

    /* JADX INFO: renamed from: V */
    public final CharSequence m68645V(float f10) {
        C15518n0 c15518n0 = C15518n0.f83341a;
        return C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1)), new ColorSpan(getColor(R.color.font_color_black)), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_blood_fat_details;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.blood_fat_title);
        string.getClass();
        Toolbar toolbar = getMBind().f7389Z.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f7375L.setOnDateChangeListener(m68641R().m97387i0());
        getMBind().f7373J.setOnClickListener(new View.OnClickListener() { // from class: ym.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BloodFatDetailsActivity.m68635K(view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12640a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12641b(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12642c(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12643d(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12644e(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12645f(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12646g(null), 3, null);
    }
}
