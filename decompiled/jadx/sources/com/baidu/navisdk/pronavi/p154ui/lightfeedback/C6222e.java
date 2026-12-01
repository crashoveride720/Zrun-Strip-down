package com.baidu.navisdk.pronavi.p154ui.lightfeedback;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6222e extends AbstractC6220c {

    /* JADX INFO: renamed from: A */
    private LightFeedbackView f28951A;

    /* JADX INFO: renamed from: B */
    private int f28952B;

    /* JADX INFO: renamed from: y */
    private final C6221d f28953y;

    /* JADX INFO: renamed from: z */
    private CountDownTimer f28954z;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.e$b */
    public static final class b extends CountDownTimer {
        public b(long j10) {
            super(j10, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNotificationView", "[onFinish]");
            }
            if (((AbstractC6919t) C6222e.this).f33325k == null || ((AbstractC6919t) C6222e.this).f33325k.getParent() == null) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("LightNotificationView", "[onFinish] no execute dispose");
                }
                C6222e.this.mo23860b();
            } else {
                InterfaceC6219b interfaceC6219bM30375d = C6222e.this.m30390X().m30375d();
                if (interfaceC6219bM30375d != null) {
                    interfaceC6219bM30375d.mo30349a();
                }
                C6222e.this.mo30391a(2, (Bundle) null);
                cancel();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNotificationView", "[onTick] millisUntilFinished = " + j10);
            }
            C6222e.this.m30392g((int) j10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.e$c */
    public static final class c implements LightFeedbackView.InterfaceC6206b {
        public c() {
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.lightfeedback.LightFeedbackView.InterfaceC6206b
        /* JADX INFO: renamed from: a */
        public void mo30345a(int i10, C6218a c6218a) {
            c6218a.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNotificationView", "[onClickButton] index=" + i10 + ", buttonModel=" + c6218a);
            }
            InterfaceC6219b interfaceC6219bM30375d = C6222e.this.m30390X().m30375d();
            if (interfaceC6219bM30375d != null) {
                interfaceC6219bM30375d.mo30350a(i10, c6218a);
            }
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.lightfeedback.LightFeedbackView.InterfaceC6206b
        /* JADX INFO: renamed from: b */
        public void mo30346b() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNotificationView", "[onClickClose]");
            }
            InterfaceC6219b interfaceC6219bM30375d = C6222e.this.m30390X().m30375d();
            if (interfaceC6219bM30375d != null) {
                interfaceC6219bM30375d.mo30351b();
            }
            C6222e.this.mo30391a(1, (Bundle) null);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6222e(Context context, ViewGroup viewGroup, C6221d c6221d) {
        super(context, viewGroup, null);
        context.getClass();
        viewGroup.getClass();
        c6221d.getClass();
        this.f28953y = c6221d;
        String.valueOf(hashCode());
        c6221d.m30368a(this);
        m30381Z();
        m30383a(c6221d);
        View viewM30360V = m30360V();
        if (viewM30360V == null) {
            return;
        }
        viewM30360V.setClickable(true);
    }

    /* JADX INFO: renamed from: Y */
    private final LightFeedbackView m30380Y() {
        Context context = this.f34374a;
        context.getClass();
        LightFeedbackView lightFeedbackView = new LightFeedbackView(context, null, 0, 6, null);
        lightFeedbackView.m30344a(this.f28953y);
        lightFeedbackView.setOnClickListener(new c());
        return lightFeedbackView;
    }

    /* JADX INFO: renamed from: Z */
    private final void m30381Z() {
        if (this.f33323i == null || this.f34374a == null) {
            return;
        }
        this.f33334t = this.f28953y.m30377f();
        this.f33329o = this.f28953y.m30365a();
        LightFeedbackView lightFeedbackViewM30380Y = m30380Y();
        this.f28951A = lightFeedbackViewM30380Y;
        this.f33325k = lightFeedbackViewM30380Y;
        m30362a(lightFeedbackViewM30380Y);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C7080b.m37804d(C4662R.dimen.navi_dimens_75dp));
        layoutParams.bottomMargin = m30359U();
        this.f33323i.addView(this.f33325k, layoutParams);
    }

    /* JADX INFO: renamed from: a */
    private final void m30383a(C6221d c6221d) {
        if (!c6221d.m30374c()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNotificationView", "hasCountDown false");
                return;
            }
            return;
        }
        if (c6221d.m30365a() > 0) {
            this.f28954z = m30384h(c6221d.m30365a());
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("LightNotificationView", "autoHideTimeSec <= 0");
        }
    }

    /* JADX INFO: renamed from: h */
    private final b m30384h(int i10) {
        return new b(i10);
    }

    /* JADX INFO: renamed from: i */
    private final void m30385i(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNotificationView", "[resumeCountDown] " + i10);
        }
        b bVarM30384h = m30384h(i10);
        this.f28954z = bVarM30384h;
        if (bVarM30384h != null) {
            bVarM30384h.start();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: K */
    public void mo30386K() {
        super.mo30386K();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNotificationView", "[cancelAutoHide] " + this.f28952B);
        }
        CountDownTimer countDownTimer = this.f28954z;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f28954z = null;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: S */
    public void mo30387S() {
        int i10;
        if (!C6823s.m34780f0().m34864a()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNotificationView", "[recoveryView] not allow show light notification");
            }
            mo35920f((Bundle) null);
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("LightNotificationView", "[recoveryView] " + this.f28953y.m30374c() + ' ' + this.f28952B);
        }
        super.mo30387S();
        mo30364f(this.f34379f);
        if (!this.f28953y.m30374c() || (i10 = this.f28952B) <= 0) {
            return;
        }
        m30385i(i10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: T */
    public void mo30388T() {
        C6823s.m34780f0().m34890c(this.f28953y);
        this.f28953y.m30379h();
    }

    /* JADX INFO: renamed from: W */
    public final int m30389W() {
        return this.f28952B;
    }

    /* JADX INFO: renamed from: X */
    public final C6221d m30390X() {
        return this.f28953y;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        CountDownTimer countDownTimer = this.f28954z;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f28954z = null;
        this.f28951A = null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lightfeedback.AbstractC6220c
    /* JADX INFO: renamed from: f */
    public void mo30364f(int i10) {
        super.mo30364f(i10);
        LightFeedbackView lightFeedbackView = this.f28951A;
        if (lightFeedbackView != null) {
            lightFeedbackView.m30343a(i10, m37701O());
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        CountDownTimer countDownTimer;
        boolean zMo23955g = false;
        if (C4338e.m19198E().m19259t()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("LightNotificationView", "BNAsrManager isWakeUp");
            }
            return false;
        }
        if (!C6823s.m34780f0().m34864a() || C6823s.m34780f0().m34933o() || C6823s.m34780f0().m34929m() || C6823s.m34780f0().m34931n()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("LightNotificationView", "not allow show or has other notification showing");
            }
            mo35920f((Bundle) null);
            return false;
        }
        C6823s.m34780f0().m34922h(this.f33334t);
        if (C6823s.m34780f0().m34879b(this.f28953y)) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38117c()) {
                enumC7268i3.m38116c("LightNotificationView", "该通知model已经存在，不重复显示");
            }
        } else {
            C6823s.m34780f0().m34839a(this.f28953y);
            zMo23955g = super.mo23955g();
        }
        if (zMo23955g) {
            mo30364f(this.f34379f);
        }
        if (this.f28953y.m30374c() && this.f33329o > 0 && (countDownTimer = this.f28954z) != null) {
            countDownTimer.start();
        }
        return zMo23955g;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: a */
    public void mo30391a(int i10, Bundle bundle) {
        CountDownTimer countDownTimer;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("LightNotificationView", "hide");
        }
        if (i10 != 3 && (countDownTimer = this.f28954z) != null) {
            countDownTimer.cancel();
        }
        View viewM30360V = m30360V();
        if (viewM30360V != null) {
            viewM30360V.setClickable(false);
        }
        super.mo30391a(i10, bundle);
    }

    /* JADX INFO: renamed from: g */
    public final void m30392g(int i10) {
        this.f28952B = i10;
    }
}
