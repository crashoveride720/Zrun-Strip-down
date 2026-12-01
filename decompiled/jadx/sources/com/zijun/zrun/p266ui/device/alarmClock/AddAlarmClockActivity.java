package com.zijun.zrun.p266ui.device.alarmClock;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import bm.AbstractC1694e;
import bo.InterfaceC2014e;
import co.C2524c;
import com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.sdk.BTCommandManager;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.alarmClock.AddAlarmClockActivity;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16060f;
import nl.C16499b;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p048cb.C2161b;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p583qj.C17709h;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21307o;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class AddAlarmClockActivity extends AbstractActivityC12349a<AbstractC1694e> {

    /* JADX INFO: renamed from: h */
    public boolean f69844h;

    /* JADX INFO: renamed from: i */
    public C16499b f69845i;

    /* JADX INFO: renamed from: j */
    public int f69846j;

    /* JADX INFO: renamed from: k */
    public final Integer[] f69847k = {0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: l */
    public int f69848l;

    /* JADX INFO: renamed from: m */
    public int f69849m;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity$iniToolbarView$1$1", m71961f = "AddAlarmClockActivity.kt", m71962l = {100, 111, 113, 114}, m71963m = "invokeSuspend")
    public static final class C12390a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69850h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity$a$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity$iniToolbarView$1$1$2", m71961f = "AddAlarmClockActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69852h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AddAlarmClockActivity f69853i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AddAlarmClockActivity addAlarmClockActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69853i = addAlarmClockActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69853i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f69852h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f69853i.finish();
                return C20221e0.f100007a;
            }
        }

        public C12390a(InterfaceC2014e<? super C12390a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AddAlarmClockActivity.this.new C12390a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12390a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0108, code lost:
        
            if (p766yo.C20842g.m97842g(r2, r4, r17) == r1) goto L26;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69850h;
            if (i10 != 0) {
                if (i10 == 1 || i10 == 2) {
                    C20234p.m95621b(obj);
                } else if (i10 == 3) {
                    C20234p.m95621b(obj);
                    AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                    a aVar = new a(AddAlarmClockActivity.this, null);
                    this.f69850h = 4;
                } else {
                    if (i10 != 4) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            AddAlarmClockActivity addAlarmClockActivity = AddAlarmClockActivity.this;
            if (addAlarmClockActivity.f69845i != null) {
                C16499b c16499bM67240Z = addAlarmClockActivity.m67240Z();
                AddAlarmClockActivity addAlarmClockActivity2 = AddAlarmClockActivity.this;
                c16499bM67240Z.m82918i(addAlarmClockActivity2.getMBind().f7704J.getSelectedHour());
                c16499bM67240Z.m82919j(addAlarmClockActivity2.getMBind().f7704J.getSelectedMinute());
                c16499bM67240Z.m82922m(addAlarmClockActivity2.getMBind().f7703I.isChecked());
                c16499bM67240Z.m82923n(addAlarmClockActivity2.f69846j);
                c16499bM67240Z.m82921l(addAlarmClockActivity2.f69848l);
                InterfaceC16060f interfaceC16060fMo66932f = C17726d0.f90531a.m86442b().mo66932f();
                C16499b c16499bM67240Z2 = AddAlarmClockActivity.this.m67240Z();
                this.f69850h = 1;
                if (interfaceC16060fMo66932f.mo81792j(c16499bM67240Z2, this) != objM10689f) {
                }
            } else {
                addAlarmClockActivity.m67248h0(new C16499b(0, 0, addAlarmClockActivity.getMBind().f7704J.getSelectedHour(), AddAlarmClockActivity.this.getMBind().f7704J.getSelectedMinute(), AddAlarmClockActivity.this.f69848l, true, AddAlarmClockActivity.this.getMBind().f7703I.isChecked(), AddAlarmClockActivity.this.f69846j, 1, null));
                InterfaceC16060f interfaceC16060fMo66932f2 = C17726d0.f90531a.m86442b().mo66932f();
                C16499b c16499bM67240Z3 = AddAlarmClockActivity.this.m67240Z();
                this.f69850h = 2;
                if (interfaceC16060fMo66932f2.mo81787e(c16499bM67240Z3, this) != objM10689f) {
                }
            }
            return objM10689f;
            AddAlarmClockActivity addAlarmClockActivity3 = AddAlarmClockActivity.this;
            this.f69850h = 3;
            if (addAlarmClockActivity3.m67247g0(this) != objM10689f) {
                AbstractC20875m2 abstractC20875m2M97805c2 = C20834e1.m97805c();
                a aVar2 = new a(AddAlarmClockActivity.this, null);
                this.f69850h = 4;
            }
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity$initDeleteButton$1$1", m71961f = "AddAlarmClockActivity.kt", m71962l = {153, 154}, m71963m = "invokeSuspend")
    public static final class C12391b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69854h;

        public C12391b(InterfaceC2014e<? super C12391b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AddAlarmClockActivity.this.new C12391b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12391b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (r5.m67247g0(r4) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69854h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC16060f interfaceC16060fMo66932f = C17726d0.f90531a.m86442b().mo66932f();
                C16499b c16499bM67240Z = AddAlarmClockActivity.this.m67240Z();
                this.f69854h = 1;
                if (interfaceC16060fMo66932f.mo81791i(c16499bM67240Z, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            AddAlarmClockActivity.this.finish();
            return C20221e0.f100007a;
            AddAlarmClockActivity addAlarmClockActivity = AddAlarmClockActivity.this;
            this.f69854h = 2;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity$initRingView$1", m71961f = "AddAlarmClockActivity.kt", m71962l = {Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP}, m71963m = "invokeSuspend")
    public static final class C12392c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69856h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AddAlarmClockActivity f69858a;

            public a(AddAlarmClockActivity addAlarmClockActivity) {
                this.f69858a = addAlarmClockActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67252a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f69858a.getMBind().f7702H.setVisibility(i10 > 0 ? 0 : 8);
                this.f69858a.getMBind().f7700F.setVisibility(i10 > 0 ? 0 : 8);
                this.f69858a.f69849m = i10;
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67252a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12392c(InterfaceC2014e<? super C12392c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AddAlarmClockActivity.this.new C12392c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12392c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69856h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M86892j2 = C17762r.f90892k1.m86958a().m86892j2();
                a aVar = new a(AddAlarmClockActivity.this);
                this.f69856h = 1;
                if (interfaceC2041k0M86892j2.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity", m71961f = "AddAlarmClockActivity.kt", m71962l = {173}, m71963m = "setAlarmClock")
    public static final class C12393d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public /* synthetic */ Object f69859h;

        /* JADX INFO: renamed from: j */
        public int f69861j;

        public C12393d(InterfaceC2014e<? super C12393d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f69859h = obj;
            this.f69861j |= Integer.MIN_VALUE;
            return AddAlarmClockActivity.this.m67247g0(this);
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m67226K(AddAlarmClockActivity addAlarmClockActivity, View view) {
        TextView textView = addAlarmClockActivity.getMBind().f7706L;
        textView.getClass();
        addAlarmClockActivity.m67251k0(textView, 4);
    }

    /* JADX INFO: renamed from: M */
    public static void m67227M(AddAlarmClockActivity addAlarmClockActivity, View view) {
        TextView textView = addAlarmClockActivity.getMBind().f7708N;
        textView.getClass();
        addAlarmClockActivity.m67251k0(textView, 5);
    }

    /* JADX INFO: renamed from: N */
    public static void m67228N(AddAlarmClockActivity addAlarmClockActivity, View view) {
        TextView textView = addAlarmClockActivity.getMBind().f7712R;
        textView.getClass();
        addAlarmClockActivity.m67251k0(textView, 2);
    }

    /* JADX INFO: renamed from: O */
    public static void m67229O(AddAlarmClockActivity addAlarmClockActivity, View view) {
        TextView textView = addAlarmClockActivity.getMBind().f7711Q;
        textView.getClass();
        addAlarmClockActivity.m67251k0(textView, 1);
    }

    /* JADX INFO: renamed from: P */
    public static void m67230P(AddAlarmClockActivity addAlarmClockActivity, View view) {
        C20852i.m97865d(C1049q.m5330a(addAlarmClockActivity), null, null, addAlarmClockActivity.new C12391b(null), 3, null);
    }

    /* JADX INFO: renamed from: Q */
    public static void m67231Q(AddAlarmClockActivity addAlarmClockActivity, View view) {
        TextView textView = addAlarmClockActivity.getMBind().f7710P;
        textView.getClass();
        addAlarmClockActivity.m67251k0(textView, 3);
    }

    /* JADX INFO: renamed from: R */
    public static void m67232R(AddAlarmClockActivity addAlarmClockActivity, View view) {
        TextView textView = addAlarmClockActivity.getMBind().f7707M;
        textView.getClass();
        addAlarmClockActivity.m67251k0(textView, 0);
    }

    /* JADX INFO: renamed from: S */
    public static void m67233S(AddAlarmClockActivity addAlarmClockActivity, View view) {
        C19531e.m93721r(C17709h.m86336c("/app/SelectRingActivity").m93735w("ringIndex", addAlarmClockActivity.f69846j).m93735w("count", addAlarmClockActivity.f69849m), addAlarmClockActivity, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, null, 4, null);
    }

    /* JADX INFO: renamed from: T */
    public static void m67234T(AddAlarmClockActivity addAlarmClockActivity, View view) {
        C20852i.m97865d(C1049q.m5330a(addAlarmClockActivity), C20834e1.m97804b(), null, addAlarmClockActivity.new C12390a(null), 2, null);
    }

    /* JADX INFO: renamed from: U */
    public static void m67235U(AddAlarmClockActivity addAlarmClockActivity, View view) {
        TextView textView = addAlarmClockActivity.getMBind().f7709O;
        textView.getClass();
        addAlarmClockActivity.m67251k0(textView, 6);
    }

    /* JADX INFO: renamed from: Z */
    public final C16499b m67240Z() {
        C16499b c16499b = this.f69845i;
        if (c16499b != null) {
            return c16499b;
        }
        C15526s.m79949m("alarmClockEntity");
        return null;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m67241a0() {
        String string = getString(R.string.alarm_clock_set);
        string.getClass();
        Toolbar toolbar = getMBind().f7705K.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        BTCommandManager.getInstance().command_a2d_getAlarmRingNumber();
        getMBind().f7705K.f8958A.setVisibility(0);
        getMBind().f7705K.f8958A.setImageResource(R.mipmap.sure_icon);
        getMBind().f7705K.f8958A.setOnClickListener(new View.OnClickListener() { // from class: gm.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAlarmClockActivity.m67234T(this.f77628a, view);
            }
        });
    }

    /* JADX INFO: renamed from: b0 */
    public final void m67242b0() {
        getMBind().f7695A.setVisibility(this.f69844h ? 0 : 8);
        getMBind().f7695A.setOnClickListener(new View.OnClickListener() { // from class: gm.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAlarmClockActivity.m67230P(this.f77629a, view);
            }
        });
    }

    /* JADX INFO: renamed from: c0 */
    public final void m67243c0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12392c(null), 3, null);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m67244d0(TextView textView, int i10) {
        if (i10 == 0) {
            textView.setBackgroundColor(getColor(R.color.font_color_1));
            textView.setTextColor(getColor(R.color.font_color_2));
        } else {
            textView.setBackgroundResource(R.drawable.theme_color_week_bg);
            textView.setTextColor(getColor(R.color.font_color_1));
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m67245e0() {
        TimeWheelLayout timeWheelLayout = getMBind().f7704J;
        timeWheelLayout.setTextColor(getColor(R.color.theme_color));
        timeWheelLayout.setSelectedTextColor(getColor(R.color.theme_color));
        timeWheelLayout.setCurvedEnabled(true);
        timeWheelLayout.setCurtainEnabled(true);
        timeWheelLayout.setSelectedTextBold(true);
        timeWheelLayout.setTextSize(C21307o.m99312c(24.0f));
        timeWheelLayout.setSelectedTextSize(C21307o.m99312c(24.0f));
        timeWheelLayout.getHourWheelView().setCurtainCorner(4);
        timeWheelLayout.getHourWheelView().setCurtainRadius(C21307o.m99312c(12.0f));
        timeWheelLayout.getMinuteWheelView().setCurtainCorner(5);
        timeWheelLayout.getMinuteWheelView().setCurtainRadius(C21307o.m99312c(12.0f));
        if (this.f69844h) {
            getMBind().f7704J.setDefaultValue(C2161b.m9192h(m67240Z().m82910a(), m67240Z().m82912c(), 0));
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m67246f0() {
        getMBind().f7707M.setOnClickListener(new View.OnClickListener() { // from class: gm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAlarmClockActivity.m67232R(this.f77621a, view);
            }
        });
        getMBind().f7711Q.setOnClickListener(new View.OnClickListener() { // from class: gm.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAlarmClockActivity.m67229O(this.f77622a, view);
            }
        });
        getMBind().f7712R.setOnClickListener(new View.OnClickListener() { // from class: gm.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAlarmClockActivity.m67228N(this.f77623a, view);
            }
        });
        getMBind().f7710P.setOnClickListener(new View.OnClickListener() { // from class: gm.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAlarmClockActivity.m67231Q(this.f77624a, view);
            }
        });
        getMBind().f7706L.setOnClickListener(new View.OnClickListener() { // from class: gm.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAlarmClockActivity.m67226K(this.f77625a, view);
            }
        });
        getMBind().f7708N.setOnClickListener(new View.OnClickListener() { // from class: gm.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAlarmClockActivity.m67227M(this.f77626a, view);
            }
        });
        getMBind().f7709O.setOnClickListener(new View.OnClickListener() { // from class: gm.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAlarmClockActivity.m67235U(this.f77627a, view);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g0 */
    public final Object m67247g0(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C12393d c12393d;
        if (interfaceC2014e instanceof C12393d) {
            c12393d = (C12393d) interfaceC2014e;
            int i10 = c12393d.f69861j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12393d.f69861j = i10 - Integer.MIN_VALUE;
            } else {
                c12393d = new C12393d(interfaceC2014e);
            }
        } else {
            c12393d = new C12393d(interfaceC2014e);
        }
        Object objMo81790h = c12393d.f69859h;
        Object objM10689f = C2524c.m10689f();
        int i11 = c12393d.f69861j;
        if (i11 == 0) {
            C20234p.m95621b(objMo81790h);
            InterfaceC16060f interfaceC16060fMo66932f = C17726d0.f90531a.m86442b().mo66932f();
            c12393d.f69861j = 1;
            objMo81790h = interfaceC16060fMo66932f.mo81790h(c12393d);
            if (objMo81790h == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo81790h);
        }
        C17762r.f90892k1.m86958a().m86804L3((List) objMo81790h);
        return C20221e0.f100007a;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_add_alarm_clock;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m67248h0(C16499b c16499b) {
        c16499b.getClass();
        this.f69845i = c16499b;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m67249i0() {
        getMBind().f7699E.setText(getString(R.string.alarm_clock_ring) + (this.f69846j + 1));
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        m67241a0();
        m67242b0();
        m67245e0();
        m67243c0();
        if (this.f69845i != null) {
            getMBind().f7703I.setChecked(m67240Z().m82914e());
            this.f69846j = m67240Z().m82915f();
            getMBind().f7699E.setText(getString(R.string.alarm_clock_ring) + (this.f69846j + 1));
            this.f69848l = m67240Z().m82913d();
            TextView[] textViewArr = {getMBind().f7707M, getMBind().f7711Q, getMBind().f7712R, getMBind().f7710P, getMBind().f7706L, getMBind().f7708N, getMBind().f7709O};
            for (int i10 = 0; i10 < 7; i10++) {
                int iM99411g = C21328y0.f103277a.m99411g(this.f69848l, i10);
                TextView textView = textViewArr[i10];
                textView.getClass();
                m67244d0(textView, iM99411g);
            }
        }
        m67246f0();
        getMBind().f7700F.setOnClickListener(new View.OnClickListener() { // from class: gm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAlarmClockActivity.m67233S(this.f77620a, view);
            }
        });
    }

    /* JADX INFO: renamed from: j0 */
    public final void m67250j0(boolean z10) {
        this.f69844h = z10;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m67251k0(TextView textView, int i10) {
        if (this.f69847k[i10].intValue() == 0) {
            textView.setBackgroundResource(R.drawable.theme_color_week_bg);
            textView.setTextColor(getColor(R.color.font_color_1));
        } else {
            textView.setBackgroundColor(getColor(R.color.font_color_1));
            textView.setTextColor(getColor(R.color.font_color_2));
        }
        Integer[] numArr = this.f69847k;
        numArr[i10] = Integer.valueOf(numArr[i10].intValue() == 1 ? 0 : 1);
        this.f69848l = C21328y0.f103277a.m99422r(this.f69848l, i10, this.f69847k[i10].intValue());
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 120 && i11 == -1 && intent != null) {
            this.f69846j = intent.getIntExtra("ring_value", -1);
            C15836a.f84054a.m80962q(getTAG()).mo80953a("返回结果是：" + this.f69846j, new Object[0]);
            m67249i0();
        }
    }
}
