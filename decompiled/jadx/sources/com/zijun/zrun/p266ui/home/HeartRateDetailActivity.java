package com.zijun.zrun.p266ui.home;

import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1724g1;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.mapapi.http.HttpClient;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.HeartRateDetailActivity;
import com.zijun.zrun.p266ui.view.CircleProgressView;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import nl.C16515n;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p583qj.C17709h;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p683vj.C19531e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p764ym.C20715f0;
import p765yn.C20771a0;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21318t0;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class HeartRateDetailActivity extends AbstractActivityC12349a<AbstractC1724g1> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71710h = new C1066y0(C15512k0.m79893b(C20715f0.class), new C12673e(this), new C12672d(this), new C12674f(null, this));

    /* JADX INFO: renamed from: i */
    public boolean f71711i;

    /* JADX INFO: renamed from: j */
    public CustomDialog f71712j;

    /* JADX INFO: renamed from: k */
    public InterfaceC20820b2 f71713k;

    /* JADX INFO: renamed from: l */
    public InterfaceC20820b2 f71714l;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.HeartRateDetailActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.HeartRateDetailActivity$init$2", m71961f = "HeartRateDetailActivity.kt", m71962l = {63}, m71963m = "invokeSuspend")
    public static final class C12669a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71715h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.HeartRateDetailActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ HeartRateDetailActivity f71717a;

            public a(HeartRateDetailActivity heartRateDetailActivity) {
                this.f71717a = heartRateDetailActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16515n> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (list.isEmpty()) {
                    this.f71717a.getMBind().f7899A.setText(HttpClient.ENDFLAG);
                    this.f71717a.getMBind().f7907I.setText(HttpClient.ENDFLAG);
                    this.f71717a.getMBind().f7909K.setText(HttpClient.ENDFLAG);
                } else {
                    this.f71717a.getMBind().f7904F.m69622h(list, 0, C21328y0.f103277a.m99416l(((C16515n) C20771a0.m97532X(list)).m83033d()));
                    this.f71717a.getMBind().f7899A.setText(String.valueOf(this.f71717a.m68705T().m97399U(list)));
                    this.f71717a.getMBind().f7907I.setText(String.valueOf(this.f71717a.m68705T().m97400V(list)));
                    this.f71717a.getMBind().f7909K.setText(String.valueOf(this.f71717a.m68705T().m97401W(list)));
                }
                return C20221e0.f100007a;
            }
        }

        public C12669a(InterfaceC2014e<? super C12669a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return HeartRateDetailActivity.this.new C12669a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12669a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71715h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<List<C16515n>> interfaceC2026dM97402X = HeartRateDetailActivity.this.m68705T().m97402X();
                a aVar = new a(HeartRateDetailActivity.this);
                this.f71715h = 1;
                if (interfaceC2026dM97402X.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.HeartRateDetailActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.HeartRateDetailActivity$init$3", m71961f = "HeartRateDetailActivity.kt", m71962l = {PoiResult.Contents.FAV_NUM_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class C12670b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71718h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.HeartRateDetailActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ HeartRateDetailActivity f71720a;

            public a(HeartRateDetailActivity heartRateDetailActivity) {
                this.f71720a = heartRateDetailActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16515n c16515n, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                String string;
                TextView textView = this.f71720a.getMBind().f7906H;
                if (c16515n == null || (string = C13431b.m71958e(c16515n.m83030a()).toString()) == null) {
                    string = HttpClient.ENDFLAG;
                }
                textView.setText(string);
                if (c16515n != null) {
                    this.f71720a.getMBind().f7902D.setText(C21318t0.f103244a.m99338d(c16515n.m83033d()));
                }
                return C20221e0.f100007a;
            }
        }

        public C12670b(InterfaceC2014e<? super C12670b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return HeartRateDetailActivity.this.new C12670b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12670b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71718h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<C16515n> interfaceC2026dM97403Y = HeartRateDetailActivity.this.m68705T().m97403Y();
                a aVar = new a(HeartRateDetailActivity.this);
                this.f71718h = 1;
                if (interfaceC2026dM97403Y.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.HeartRateDetailActivity$c */
    public static final class C12671c extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.HeartRateDetailActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.HeartRateDetailActivity$showMeasurementDialog$1$onBind$2", m71961f = "HeartRateDetailActivity.kt", m71962l = {144}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f71722h;

            /* JADX INFO: renamed from: i */
            public long f71723i;

            /* JADX INFO: renamed from: j */
            public int f71724j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TextView f71725k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ CircleProgressView f71726l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Button f71727m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ HeartRateDetailActivity f71728n;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.home.HeartRateDetailActivity$c$a$a, reason: collision with other inner class name */
            public static final class C21645a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ long f71729a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ TextView f71730b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ CircleProgressView f71731c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ Button f71732d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HeartRateDetailActivity f71733e;

                public C21645a(long j10, TextView textView, CircleProgressView circleProgressView, Button button, HeartRateDetailActivity heartRateDetailActivity) {
                    this.f71729a = j10;
                    this.f71730b = textView;
                    this.f71731c = circleProgressView;
                    this.f71732d = button;
                    this.f71733e = heartRateDetailActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(C16515n c16515n, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (c16515n != null && c16515n.m83033d() >= this.f71729a) {
                        this.f71730b.setText(c16515n.m83030a() + " BPM");
                        this.f71731c.setProgress(c16515n.m83030a());
                        this.f71732d.setText(this.f71733e.getString(R.string.finish_measurement));
                        InterfaceC20820b2 interfaceC20820b2 = this.f71733e.f71714l;
                        if (interfaceC20820b2 != null) {
                            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                        }
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TextView textView, CircleProgressView circleProgressView, Button button, HeartRateDetailActivity heartRateDetailActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71725k = textView;
                this.f71726l = circleProgressView;
                this.f71727m = button;
                this.f71728n = heartRateDetailActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f71725k, this.f71726l, this.f71727m, this.f71728n, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f71724j;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                    String str = strM99174n != null ? strM99174n : "";
                    long j10 = 60;
                    long jCurrentTimeMillis = ((System.currentTimeMillis() / ((long) 1000)) / j10) * j10;
                    InterfaceC2026d<C16515n> interfaceC2026dMo81942c = C17726d0.f90531a.m86442b().mo66944r().mo81942c(str);
                    C21645a c21645a = new C21645a(jCurrentTimeMillis, this.f71725k, this.f71726l, this.f71727m, this.f71728n);
                    this.f71722h = C13441l.m71974a(str);
                    this.f71723i = jCurrentTimeMillis;
                    this.f71724j = 1;
                    if (interfaceC2026dMo81942c.mo1397a(c21645a, this) == objM10689f) {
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

        public C12671c(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68711a(HeartRateDetailActivity heartRateDetailActivity, View view) {
            heartRateDetailActivity.m68708W();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ImageView imageView = (ImageView) view.findViewById(R.id.iv_heart);
            TextView textView = (TextView) view.findViewById(R.id.tv_bpm_value);
            CircleProgressView circleProgressView = (CircleProgressView) view.findViewById(R.id.progress_heart_rate);
            Button button = (Button) view.findViewById(R.id.btn_stop_measurement);
            circleProgressView.setMax(200);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.3f, 1.0f, 1.3f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(500L);
            scaleAnimation.setRepeatCount(-1);
            scaleAnimation.setRepeatMode(2);
            imageView.startAnimation(scaleAnimation);
            final HeartRateDetailActivity heartRateDetailActivity = HeartRateDetailActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: ym.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HeartRateDetailActivity.C12671c.m68711a(heartRateDetailActivity, view2);
                }
            });
            C17762r.f90892k1.m86958a().m86829T2(true);
            HeartRateDetailActivity.this.f71711i = true;
            HeartRateDetailActivity.this.m68707V(customDialog);
            HeartRateDetailActivity heartRateDetailActivity2 = HeartRateDetailActivity.this;
            heartRateDetailActivity2.f71713k = C20852i.m97865d(C1049q.m5330a(heartRateDetailActivity2), null, null, new a(textView, circleProgressView, button, HeartRateDetailActivity.this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.HeartRateDetailActivity$d */
    public static final class C12672d extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71734f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12672d(ActivityC12919j activityC12919j) {
            super(0);
            this.f71734f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71734f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.HeartRateDetailActivity$e */
    public static final class C12673e extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71735f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12673e(ActivityC12919j activityC12919j) {
            super(0);
            this.f71735f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71735f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.HeartRateDetailActivity$f */
    public static final class C12674f extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71736f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71737g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12674f(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71736f = interfaceC16556a;
            this.f71737g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71736f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71737g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.HeartRateDetailActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.HeartRateDetailActivity$startTimeoutTimer$1", m71961f = "HeartRateDetailActivity.kt", m71962l = {175}, m71963m = "invokeSuspend")
    public static final class C12675g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71738h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CustomDialog f71739i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HeartRateDetailActivity f71740j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12675g(CustomDialog customDialog, HeartRateDetailActivity heartRateDetailActivity, InterfaceC2014e<? super C12675g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71739i = customDialog;
            this.f71740j = heartRateDetailActivity;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C12675g(this.f71739i, this.f71740j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12675g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71738h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f71738h = 1;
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
            if (this.f71739i.isShow()) {
                this.f71740j.m68708W();
                PopTip.show(this.f71740j.getString(R.string.measurement_failed)).iconError();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68697K(HeartRateDetailActivity heartRateDetailActivity, View view) {
        if (!C17762r.f90892k1.m86958a().m86784F2()) {
            PopTip.show(heartRateDetailActivity.getString(R.string.device_not_connected)).iconSuccess();
        } else {
            if (heartRateDetailActivity.f71711i) {
                return;
            }
            heartRateDetailActivity.m68706U();
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m68698M(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/DetailsDataActivity").m93735w("type", 0), null, null, 3, null);
    }

    /* JADX INFO: renamed from: T */
    public final C20715f0 m68705T() {
        return (C20715f0) this.f71710h.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final void m68706U() {
        CustomDialog customDialog = this.f71712j;
        if (customDialog != null) {
            customDialog.getClass();
            if (customDialog.isShow()) {
                return;
            }
        }
        this.f71712j = CustomDialog.show(new C12671c(R.layout.dialog_heart_rate_measure)).setAlign(CustomDialog.ALIGN.CENTER).setCancelable(false).setMaskColor(getColor(R.color.dialog_mask_color));
    }

    /* JADX INFO: renamed from: V */
    public final void m68707V(CustomDialog customDialog) {
        InterfaceC20820b2 interfaceC20820b2 = this.f71714l;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f71714l = C20852i.m97865d(C1049q.m5330a(this), null, null, new C12675g(customDialog, this, null), 3, null);
    }

    /* JADX INFO: renamed from: W */
    public final void m68708W() {
        CustomDialog customDialog = this.f71712j;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.f71712j = null;
        C17762r.f90892k1.m86958a().m86829T2(false);
        this.f71711i = false;
        InterfaceC20820b2 interfaceC20820b2 = this.f71713k;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        InterfaceC20820b2 interfaceC20820b3 = this.f71714l;
        if (interfaceC20820b3 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_heart_rate_detail;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.home_heart_rate);
        string.getClass();
        Toolbar toolbar = getMBind().f7911M.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        View viewM4557s = getMBind().m4557s();
        viewM4557s.getClass();
        m66915D(viewM4557s);
        getMBind().f7903E.setOnDateChangeListener(m68705T().m97404Z());
        getMBind().f7904F.setRest(false);
        getMBind().f7901C.setOnClickListener(new View.OnClickListener() { // from class: ym.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartRateDetailActivity.m68698M(view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12669a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12670b(null), 3, null);
        getMBind().f7908J.setOnClickListener(new View.OnClickListener() { // from class: ym.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartRateDetailActivity.m68697K(this.f101703a, view);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f71711i) {
            C17762r.f90892k1.m86958a().m86829T2(false);
        }
        InterfaceC20820b2 interfaceC20820b2 = this.f71713k;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        InterfaceC20820b2 interfaceC20820b3 = this.f71714l;
        if (interfaceC20820b3 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
        }
    }
}
