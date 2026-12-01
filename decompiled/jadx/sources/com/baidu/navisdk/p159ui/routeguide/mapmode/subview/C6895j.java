package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.model.C6935f;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.lightfeedback.AbstractC6220c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.navimageloader.C7376b;
import com.baidu.navisdk.util.navimageloader.C7377c;
import com.baidu.navisdk.util.navimageloader.InterfaceC7379e;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.j */
/* JADX INFO: loaded from: classes3.dex */
public class C6895j extends AbstractC6220c {

    /* JADX INFO: renamed from: A */
    private ImageView f33007A;

    /* JADX INFO: renamed from: B */
    private TextView f33008B;

    /* JADX INFO: renamed from: C */
    private TextView f33009C;

    /* JADX INFO: renamed from: D */
    private TextView f33010D;

    /* JADX INFO: renamed from: E */
    private LottieAnimationView f33011E;

    /* JADX INFO: renamed from: F */
    private LinearLayout f33012F;

    /* JADX INFO: renamed from: G */
    private String f33013G;

    /* JADX INFO: renamed from: H */
    private String f33014H;

    /* JADX INFO: renamed from: I */
    private String f33015I;

    /* JADX INFO: renamed from: J */
    private int f33016J;

    /* JADX INFO: renamed from: K */
    private int f33017K;

    /* JADX INFO: renamed from: L */
    private int f33018L;

    /* JADX INFO: renamed from: M */
    private Drawable f33019M;

    /* JADX INFO: renamed from: N */
    private String f33020N;

    /* JADX INFO: renamed from: O */
    private int f33021O;

    /* JADX INFO: renamed from: P */
    private String f33022P;

    /* JADX INFO: renamed from: Q */
    private C7376b f33023Q;

    /* JADX INFO: renamed from: R */
    private InterfaceC7379e f33024R;

    /* JADX INFO: renamed from: S */
    private g f33025S;

    /* JADX INFO: renamed from: T */
    private LinearLayout f33026T;

    /* JADX INFO: renamed from: U */
    private View f33027U;

    /* JADX INFO: renamed from: V */
    private ImageView f33028V;

    /* JADX INFO: renamed from: W */
    private TextView f33029W;

    /* JADX INFO: renamed from: X */
    protected String f33030X;

    /* JADX INFO: renamed from: Y */
    private C6935f f33031Y;

    /* JADX INFO: renamed from: Z */
    private int f33032Z;

    /* JADX INFO: renamed from: a0 */
    private C6935f.c f33033a0;

    /* JADX INFO: renamed from: b0 */
    private final CountDownTimer f33034b0;

    /* JADX INFO: renamed from: y */
    private final int f33035y;

    /* JADX INFO: renamed from: z */
    private RelativeLayout f33036z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.j$a */
    public class a implements AbstractC6919t.c {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: a */
        public void mo35845a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: b */
        public void mo35846b() {
            C6823s.m34780f0().m34874b(C6895j.this.f33031Y);
            if (C6895j.this.f33031Y != null) {
                C6895j c6895j = C6895j.this;
                c6895j.m35909a(c6895j.f33031Y.m36522a());
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: c */
        public void mo35847c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.c
        /* JADX INFO: renamed from: d */
        public void mo35848d() {
            C6895j.this.m35895b0();
            C6895j.this.m35892a0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.j$b */
    public class b extends AbstractC7421f<String, String> {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (C6895j.this.f33009C != null && C6895j.this.f33012F != null) {
                C6895j.this.f33009C.setMaxWidth((C6895j.this.f33012F.getWidth() / 3) * 2);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.j$c */
    public class c extends AbstractC7421f<String, String> {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (C6895j.this.f33010D != null && C6895j.this.f33012F != null) {
                C6895j.this.f33010D.setMaxWidth(C6895j.this.f33012F.getWidth() / 3);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.j$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6895j.this.f33033a0 != null) {
                C6895j.this.f33033a0.mo34947a(1);
            }
            if (C6895j.this.f33035y != 1) {
                C6895j.this.mo30391a(1, (Bundle) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.j$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6895j.this.f33033a0 != null) {
                C6895j.this.f33033a0.mo34947a(2);
            }
            C6895j.this.mo30391a(1, (Bundle) null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.j$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6895j.this.f33033a0 != null) {
                C6895j.this.f33033a0.mo34947a(2);
            }
            C6895j.this.mo30391a(1, (Bundle) null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.j$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        void mo35568a();
    }

    public C6895j(Context context, ViewGroup viewGroup, int i10, int i11) {
        super(context, viewGroup, null);
        this.f33036z = null;
        this.f33007A = null;
        this.f33008B = null;
        this.f33009C = null;
        this.f33010D = null;
        this.f33011E = null;
        this.f33012F = null;
        this.f33013G = null;
        this.f33014H = null;
        this.f33015I = null;
        this.f33016J = 0;
        this.f33017K = 0;
        this.f33018L = 0;
        this.f33019M = null;
        this.f33020N = null;
        this.f33021O = 0;
        this.f33022P = null;
        this.f33023Q = null;
        this.f33024R = null;
        this.f33025S = null;
        this.f33030X = null;
        this.f33031Y = null;
        this.f33032Z = -1;
        this.f33033a0 = null;
        this.f33034b0 = null;
        this.f33334t = i10;
        this.f33030X = String.valueOf(hashCode());
        this.f33035y = i11;
        m35890Z();
    }

    /* JADX INFO: renamed from: X */
    private void m35888X() {
        TextView textView = this.f33029W;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (this.f33335u) {
            return;
        }
        if (m30360V() != null) {
            m30360V().setElevation(LlmConfig.TEMPERATURE_MIN);
            C7080b.m37787a(m30360V(), C4662R.color.nsdk_rg_common_notification_low_priority);
        }
        View view = this.f33325k;
        if (view != null) {
            C7080b.m37787a(view, C4662R.drawable.nsdk_nav_notification_background);
        }
        LinearLayout linearLayout = this.f33026T;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m35889Y() {
        if (m30360V() != null) {
            m30360V().setClickable(true);
            m30360V().setOnClickListener(new d());
        }
        ImageView imageView = this.f33028V;
        if (imageView != null) {
            imageView.setOnClickListener(new e());
        }
        TextView textView = this.f33029W;
        if (textView != null) {
            textView.setOnClickListener(new f());
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m35890Z() {
        Context context;
        if (this.f33323i == null || (context = this.f34374a) == null) {
            return;
        }
        View viewM37781a = C7080b.m37781a(context, C4662R.layout.nsdk_layout_rg_mapmode_common_notification);
        this.f33325k = viewM37781a;
        if (viewM37781a == null) {
            return;
        }
        this.f33007A = (ImageView) viewM37781a.findViewById(C4662R.id.bnav_rg_common_notification_icon);
        this.f33008B = (TextView) this.f33325k.findViewById(C4662R.id.bnav_rg_common_notification_maintitle_text);
        this.f33009C = (TextView) this.f33325k.findViewById(C4662R.id.bnav_rg_common_notification_subtitle_text);
        this.f33010D = (TextView) this.f33325k.findViewById(C4662R.id.bnav_rg_common_notification_tips_text);
        m30362a(this.f33325k.findViewById(C4662R.id.bnav_rg_common_notification_layout));
        this.f33027U = this.f33325k.findViewById(C4662R.id.bnav_rg_common_notification_close_line);
        this.f33028V = (ImageView) this.f33325k.findViewById(C4662R.id.bnav_rg_common_notification_close_iv);
        this.f33029W = (TextView) this.f33325k.findViewById(C4662R.id.bnav_rg_common_notification_bottom_tv);
        this.f33011E = (LottieAnimationView) this.f33325k.findViewById(C4662R.id.lottie_animation_view);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = m30359U();
        layoutParams.gravity = 80;
        this.f33323i.addView(this.f33325k, layoutParams);
        if (this.f33035y == 1) {
            m35888X();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMCommonNotificationView", "initViews:addView mNotificationView, mViewContainer.views = " + this.f33323i.getChildCount());
        }
        m35889Y();
        this.f33331q = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public void m35892a0() {
        if (m30360V() == null) {
            return;
        }
        m30360V().setClickable(false);
    }

    /* JADX INFO: renamed from: b */
    private void m35894b(String str, boolean z10) {
        LottieAnimationView lottieAnimationView = this.f33011E;
        if (lottieAnimationView == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGMMCommonNotificationView", "showLottieAnimation: mLottieAnimationView is null");
                enumC7268i.m38108a("RGMMCommonNotificationView", new NullPointerException("mLottieAnimationView is null"));
                return;
            }
            return;
        }
        lottieAnimationView.setVisibility(0);
        this.f33011E.m10698k();
        this.f33011E.clearAnimation();
        this.f33011E.setSafeMode(true);
        this.f33011E.setAnimation(str);
        this.f33011E.m10707t();
        if (z10) {
            this.f33011E.m10706s();
            this.f33011E.setProgress(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public void m35895b0() {
        C6823s.m34780f0().m34891c(this);
    }

    /* JADX INFO: renamed from: d0 */
    private void m35898d0() {
        LottieAnimationView lottieAnimationView = this.f33011E;
        if (lottieAnimationView != null && lottieAnimationView.getVisibility() == 0) {
            this.f33011E.setVisibility(8);
            this.f33011E.m10698k();
            this.f33011E.clearAnimation();
            this.f33011E = null;
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m35900e0() {
        m35916c(this.f33013G);
        m35917d(this.f33014H);
        m35918e(this.f33015I);
        m35923i(this.f33016J);
        m35926l(this.f33017K);
        m35929o(this.f33018L);
        m35914b(this.f33019M);
        m35911a(this.f33022P, this.f33023Q, this.f33024R);
        m35924j(this.f33021O);
    }

    /* JADX INFO: renamed from: p */
    private void m35904p(int i10) {
        TextView textView = this.f33008B;
        if (textView != null) {
            if (i10 == 2) {
                textView.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_15dp));
            } else {
                textView.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_17dp));
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m35905q(int i10) {
        ConstraintLayout.C0718b c0718b;
        TextView textView = this.f33008B;
        if (textView == null || (c0718b = (ConstraintLayout.C0718b) textView.getLayoutParams()) == null) {
            return;
        }
        if (i10 == 170) {
            ((ViewGroup.MarginLayoutParams) c0718b).leftMargin = 0;
        } else {
            ((ViewGroup.MarginLayoutParams) c0718b).leftMargin = C7080b.m37804d(C4662R.dimen.navi_dimens_11dp);
        }
        this.f33008B.setLayoutParams(c0718b);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: S */
    public void mo30387S() {
        if (!C6823s.m34780f0().m34865a(this.f33334t)) {
            mo35920f((Bundle) null);
            return;
        }
        super.mo30387S();
        mo30364f(this.f34379f);
        C6935f c6935f = this.f33031Y;
        if (c6935f != null) {
            m35909a(c6935f.m36522a());
        }
        m35889Y();
        LogUtil.m37974e("caoyujieTodo", "recoveryView");
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: T */
    public void mo30388T() {
        C6823s.m34780f0().m34905d(this.f33031Y);
        C6935f c6935f = this.f33031Y;
        if (c6935f != null) {
            c6935f.m36524c();
            this.f33031Y = null;
        }
    }

    /* JADX INFO: renamed from: W */
    public void m35906W() {
        g gVar = this.f33025S;
        if (gVar != null) {
            gVar.mo35568a();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lightfeedback.AbstractC6220c
    /* JADX INFO: renamed from: a */
    public int mo30361a(C4723c c4723c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMCommonNotificationView", "getPortraitBottomEtaBarHeight: " + this.f33035y + SystemInfoUtil.COMMA + c4723c);
        }
        if (this.f33035y == 0) {
            return super.mo30361a(c4723c);
        }
        if (c4723c.f22387a == 3 && c4723c.f22389c == 2) {
            return c4723c.f22390d;
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public C6895j m35916c(String str) {
        if (this.f33008B != null && this.f33009C != null && this.f33010D != null && !TextUtils.isEmpty(str)) {
            this.f33013G = str;
            this.f33008B.setText(Html.fromHtml(str));
            this.f33008B.setVisibility(0);
            if (this.f33009C.getVisibility() == 8 && this.f33010D.getVisibility() == 8) {
                this.f33008B.setMaxLines(2);
                return this;
            }
            this.f33008B.setMaxLines(1);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C6895j m35917d(String str) {
        TextView textView;
        if (this.f33009C != null && !TextUtils.isEmpty(str) && (textView = this.f33008B) != null) {
            this.f33014H = str;
            textView.setMaxLines(1);
            this.f33009C.setText(str);
            this.f33009C.setVisibility(0);
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C6895j m35918e(String str) {
        if (this.f33008B != null && this.f33010D != null && !TextUtils.isEmpty(str)) {
            this.f33015I = str;
            this.f33008B.setMaxLines(1);
            this.f33010D.setText(str);
            this.f33010D.setVisibility(0);
            if (this.f33009C != null && this.f33012F != null) {
                C7418c.m39119a().mo18732a((AbstractC7421f) new b("setThirdTitleText1-".concat(C6895j.class.getSimpleName()), null), new C7420e(2, 0));
                C7418c.m39119a().mo18732a((AbstractC7421f) new c("setThirdTitleText2-".concat(C6895j.class.getSimpleName()), null), new C7420e(2, 0));
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C6895j m35919f(boolean z10) {
        View view = this.f33027U;
        if (view != null) {
            view.setVisibility(z10 ? 8 : 0);
        }
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        String str;
        String str2;
        C6935f c6935f;
        Handler handler;
        TextView textView;
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null && (textView = this.f33008B) != null) {
            interfaceC4704lM21161k.mo19990c(textView.getText().toString());
        }
        boolean zMo23955g = false;
        if (!BNSettingManager.isAvoidanceNotificationVisible() || C4338e.m19198E().m19259t()) {
            return false;
        }
        if (!C6823s.m34780f0().m34865a(this.f33334t) || C6823s.m34780f0().m34933o() || C6823s.m34780f0().m34929m()) {
            LogUtil.m37974e("RGMMCommonNotificationView", "not allow show or has operable notification showing");
            mo35920f((Bundle) null);
            return false;
        }
        C6823s.m34780f0().m34940t();
        C6823s.m34780f0().m34919g(this.f33334t);
        if (this.f33031Y == null) {
            str = "RGMMCommonNotificationView";
            this.f33031Y = new C6935f(this, this.f33030X, this.f33328n, this.f33329o, this.f33013G, this.f33014H, this.f33015I, this.f33016J, this.f33017K, this.f33018L, this.f33019M, this.f33021O, this.f33020N, this.f33332r, this.f33333s, this.f33022P, this.f33023Q, this.f33024R, this.f33334t, this.f33032Z, this.f33033a0, this.f33035y);
        } else {
            str = "RGMMCommonNotificationView";
        }
        if (C6823s.m34780f0().m34896c(this.f33031Y)) {
            str2 = str;
            LogUtil.m37974e(str2, "该通知model已经存在，不重复显示");
        } else {
            C6823s.m34780f0().m34847a(this.f33031Y);
            zMo23955g = super.mo23955g();
            str2 = str;
        }
        if (zMo23955g) {
            mo30364f(this.f34379f);
        }
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("AutoHide -> startAutoHideTime mHandler=");
            C6935f c6935f2 = this.f33031Y;
            sb2.append(c6935f2 == null ? "null" : c6935f2.f33627u.toString());
            sb2.append(", mAutoHideTime=");
            sb2.append(this.f33329o);
            sb2.append(", mView = ");
            sb2.append(this);
            LogUtil.m37974e(str2, sb2.toString());
            StringBuilder sb3 = new StringBuilder("show() model:");
            C6935f c6935f3 = this.f33031Y;
            sb3.append(c6935f3 != null ? c6935f3.toString() : "null");
            LogUtil.m37974e(str2, sb3.toString());
        }
        C6935f c6935f4 = this.f33031Y;
        if (c6935f4 != null && (handler = c6935f4.f33627u) != null) {
            handler.removeMessages(1000);
            int i10 = this.f33329o;
            if (i10 > 0) {
                this.f33031Y.f33627u.sendEmptyMessageDelayed(1000, i10);
            }
        }
        if (this.f33035y == 1 && (c6935f = this.f33031Y) != null) {
            m35913a(c6935f.f33610d);
            C6935f c6935f5 = this.f33031Y;
            if (c6935f5.f33610d > 0) {
                c6935f5.f33630x.start();
            }
        }
        return zMo23955g;
    }

    /* JADX INFO: renamed from: h */
    public C6895j m35922h(int i10) {
        ImageView imageView = this.f33028V;
        if (imageView != null) {
            if (i10 == 100) {
                C7080b.m37789a(imageView, C4662R.drawable.bnav_ugc_main_card_close_icon);
                return this;
            }
            if (i10 == 110) {
                C7080b.m37789a(imageView, C4662R.drawable.nsdk_drawable_toolbox_icon_quit_notification);
                return this;
            }
            if (i10 == 130 || i10 == 200) {
                C7080b.m37789a(imageView, C4662R.drawable.nsdk_drawable_common_notification_icon_close_light);
                return this;
            }
            if (i10 == 300) {
                C7080b.m37789a(imageView, C4662R.drawable.nsdk_drawable_common_notification_icon_close_light);
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C6895j m35923i(int i10) {
        TextView textView = this.f33008B;
        if (textView == null) {
            return this;
        }
        this.f33016J = i10;
        C7080b.m37791a(textView, i10);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C6895j m35924j(int i10) {
        if (m30360V() != null && this.f33035y != 1) {
            this.f33021O = i10;
            C7080b.m37787a(m30360V(), i10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMMCommonNotificationView", "OperableNotification setNotificationBackground, " + i10);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C6895j m35925k(int i10) {
        this.f33328n = i10;
        if (i10 == 100) {
            m35924j(C4662R.drawable.nsdk_nav_notification_background);
            m35923i(C4662R.color.nsdk_rg_common_notification_low_priority_main_text);
            m35926l(C4662R.color.nsdk_rg_common_notification_low_priority_sub_text);
            m35929o(C4662R.color.nsdk_rg_common_notification_low_priority_third_text);
            this.f33329o = 3000;
        } else if (i10 == 200) {
            m35924j(C4662R.drawable.nsdk_nav_notification_background_middle_priority);
            m35923i(C4662R.color.nsdk_rg_common_notification_middle_priority_main_text);
            m35926l(C4662R.color.nsdk_rg_common_notification_middle_priority_sub_text);
            m35929o(C4662R.color.nsdk_rg_common_notification_middle_priority_third_text);
            this.f33329o = 3000;
        } else if (i10 == 300) {
            m35924j(C4662R.drawable.nsdk_nav_notification_background_hight_priority);
            m35923i(C4662R.color.nsdk_rg_common_notification_high_priority_main_text);
            m35926l(C4662R.color.nsdk_rg_common_notification_high_priority_sub_text);
            m35929o(C4662R.color.nsdk_rg_common_notification_high_priority_third_text);
            this.f33329o = 10000;
        } else if (i10 == 130) {
            m35924j(C4662R.drawable.nsdk_nav_notification_background_blue_bg);
            m35923i(C4662R.color.nsdk_rg_common_notification_middle_priority_main_text);
            m35926l(C4662R.color.nsdk_rg_common_notification_middle_priority_sub_text);
            m35929o(C4662R.color.nsdk_rg_common_notification_middle_priority_third_text);
            this.f33329o = 3000;
        } else if (i10 == 160) {
            m35924j(C4662R.drawable.nsdk_nav_notification_background_positive_blue_bg);
            m35923i(C4662R.color.nsdk_rg_common_notification_middle_priority_main_text);
            m35926l(C4662R.color.nsdk_rg_common_notification_middle_priority_sub_text);
            m35929o(C4662R.color.nsdk_rg_common_notification_middle_priority_third_text);
            this.f33329o = 3000;
        } else if (i10 == 150) {
            m35924j(C4662R.drawable.nsdk_nav_notification_background_neutral_green_bg);
            m35923i(C4662R.color.nsdk_rg_common_notification_middle_priority_main_text);
            m35926l(C4662R.color.nsdk_rg_common_notification_middle_priority_sub_text);
            m35929o(C4662R.color.nsdk_rg_common_notification_middle_priority_third_text);
            this.f33329o = 3000;
        } else if (i10 == 170) {
            m35924j(C4662R.drawable.nsdk_nav_notification_gradient_blue_bg);
            m35923i(C4662R.color.nsdk_rg_common_notification_low_priority_main_text);
            this.f33329o = 3000;
        }
        m35922h(i10);
        m35905q(i10);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C6895j m35926l(int i10) {
        TextView textView = this.f33009C;
        if (textView != null) {
            this.f33017K = i10;
            C7080b.m37791a(textView, i10);
        }
        View view = this.f33027U;
        if (view != null) {
            C7080b.m37787a(view, i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C6895j m35927m(int i10) {
        this.f33032Z = i10;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C6895j m35928n(int i10) {
        RelativeLayout relativeLayout = this.f33036z;
        if (relativeLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) relativeLayout.getLayoutParams();
            marginLayoutParams.leftMargin = ScreenUtil.getInstance().dip2px(i10);
            this.f33036z.setLayoutParams(marginLayoutParams);
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C6895j m35929o(int i10) {
        TextView textView = this.f33010D;
        if (textView == null) {
            return this;
        }
        this.f33018L = i10;
        C7080b.m37791a(textView, i10);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: f */
    public void mo35920f(Bundle bundle) {
        super.mo35920f(bundle);
        m35892a0();
        m35895b0();
        mo23860b();
    }

    /* JADX INFO: renamed from: a */
    public void m35913a(long j10) {
        TextView textView = this.f33029W;
        if (textView == null || j10 <= 0) {
            return;
        }
        textView.setText("我知道了(" + ((int) (j10 / 1000)) + ")");
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: a */
    public void mo30391a(int i10, Bundle bundle) {
        CountDownTimer countDownTimer = this.f33034b0;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        super.mo30391a(i10, bundle);
        m35892a0();
        m35898d0();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
    }

    /* JADX INFO: renamed from: a */
    public C6895j m35911a(String str, C7376b c7376b, InterfaceC7379e interfaceC7379e) {
        if (this.f33007A == null) {
            return this;
        }
        this.f33022P = str;
        this.f33023Q = c7376b;
        this.f33024R = interfaceC7379e;
        C7377c.m38836d().m38841a(str, this.f33007A, c7376b, interfaceC7379e);
        this.f33007A.setVisibility(0);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
        m35900e0();
    }

    /* JADX INFO: renamed from: b */
    public C6895j m35914b(Drawable drawable) {
        ImageView imageView = this.f33007A;
        if (imageView != null && drawable != null) {
            this.f33019M = drawable;
            imageView.setImageDrawable(drawable);
            this.f33007A.setVisibility(0);
            C6935f c6935f = this.f33031Y;
            if (c6935f != null) {
                c6935f.f33617k = drawable;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6895j m35910a(C6935f c6935f) {
        if (c6935f == null) {
            return this;
        }
        this.f33031Y = c6935f;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6895j m35912a(String str, boolean z10) {
        if (this.f33011E != null && !TextUtils.isEmpty(str)) {
            this.f33020N = str;
            m35894b(str, z10);
            C6935f c6935f = this.f33031Y;
            if (c6935f != null) {
                c6935f.f33618l = str;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C6895j m35915b(String str) {
        return m35912a(str, false);
    }

    /* JADX INFO: renamed from: a */
    public C6895j m35907a(g gVar) {
        this.f33025S = gVar;
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t
    /* JADX INFO: renamed from: a */
    public C6895j mo35843a(AbstractC6919t.e eVar) {
        this.f33332r = eVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6895j m35908a(AbstractC6919t.d dVar) {
        this.f33333s = dVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6895j m35909a(C6935f.c cVar) {
        this.f33033a0 = cVar;
        return this;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.lightfeedback.AbstractC6220c
    /* JADX INFO: renamed from: e */
    public void mo30363e(int i10) {
        super.mo30363e(i10);
        m35904p(i10);
    }

    /* JADX INFO: renamed from: g */
    public C6895j m35921g(int i10) {
        this.f33329o = i10;
        return this;
    }
}
