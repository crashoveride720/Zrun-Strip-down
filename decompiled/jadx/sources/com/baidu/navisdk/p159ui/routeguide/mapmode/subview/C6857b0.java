package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.subview.util.C7035b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5590f;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.C6165d;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.C6166e;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.b0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6857b0 extends AbstractC7056a {

    /* JADX INFO: renamed from: A */
    private InterfaceC1017b0<C5586b> f32680A;

    /* JADX INFO: renamed from: B */
    private Animation f32681B;

    /* JADX INFO: renamed from: C */
    private Animation f32682C;

    /* JADX INFO: renamed from: j */
    private ViewGroup f32683j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f32684k;

    /* JADX INFO: renamed from: l */
    private LinearLayout f32685l;

    /* JADX INFO: renamed from: m */
    private LinearLayout f32686m;

    /* JADX INFO: renamed from: n */
    private ImageView f32687n;

    /* JADX INFO: renamed from: o */
    private TextView f32688o;

    /* JADX INFO: renamed from: p */
    private TextView f32689p;

    /* JADX INFO: renamed from: q */
    private TextView f32690q;

    /* JADX INFO: renamed from: r */
    private ImageView f32691r;

    /* JADX INFO: renamed from: s */
    private TextView f32692s;

    /* JADX INFO: renamed from: t */
    private ImageView f32693t;

    /* JADX INFO: renamed from: u */
    private Animation f32694u;

    /* JADX INFO: renamed from: v */
    private View f32695v;

    /* JADX INFO: renamed from: w */
    private boolean f32696w;

    /* JADX INFO: renamed from: x */
    private C6165d f32697x;

    /* JADX INFO: renamed from: y */
    private C6166e f32698y;

    /* JADX INFO: renamed from: z */
    private boolean f32699z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.b0$a */
    public class a implements InterfaceC1017b0<C5586b> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5586b c5586b) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMSimpleModeGuideView", "update simpleModeGuide data:" + c5586b);
            }
            C6857b0.this.m35486b(c5586b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.b0$b */
    public class b implements View.OnClickListener {
        public b(C6857b0 c6857b0) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.b0$c */
    public class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGMMSimpleModeGuideView", "随后-startNextTurnExitAnim onAnimationEnd, isShowFollowView（） = " + C6929b0.m36405D().m36454w());
            }
            C6857b0.this.m35504f(8);
            C6828x.m34987a().m35332o1();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            LogUtil.m37974e("RGMMSimpleModeGuideView", "随后-startNextTurnExitAnim onAnimationStart");
        }
    }

    public C6857b0(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f32696w = false;
        this.f32699z = false;
        this.f32680A = new a();
        this.f32681B = null;
        this.f32682C = null;
        C6784b.m34169g0().m34245v();
        m35490g0();
        if (m37702P()) {
            m35493W();
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMSimpleModeGuideView", "RGFuzzyGuideBaseViewV2: not main thead");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX INFO: renamed from: b */
    public void m35486b(C5586b c5586b) {
        int iM27237j;
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("updatePanelData = ");
            sb2.append(c5586b != null ? c5586b.toString() : "null");
            LogUtil.m37974e("RGMMSimpleModeGuideView", sb2.toString());
        }
        if (c5586b == null || this.f32683j == null) {
            LogUtil.m37974e("RGMMSimpleModeGuideView", "updatePanelData --> guideData==null || mSimpleModeGuideView == null");
            return;
        }
        if (this.f32696w || (iM27237j = c5586b.m27237j()) == 4 || iM27237j == 5 || iM27237j == 1) {
            return;
        }
        if (iM27237j == 0) {
            m35489f0();
            m35484a(c5586b);
            m35494X();
        } else if (iM27237j == 3) {
            m35491h0();
            m35494X();
        } else if (iM27237j == 5) {
            m35489f0();
            m35484a(c5586b);
            m35494X();
        } else if (iM27237j == 6) {
            m35498a(c5586b.m27246r(), c5586b.m27240l());
        } else if (iM27237j == 7) {
            m35487c(C7080b.m37807g(C4662R.string.nsdk_string_rg_carlogo_free));
        }
        mo24417a(c5586b.m27231g(), c5586b.m27245q());
    }

    /* JADX INFO: renamed from: c */
    private void m35487c(String str) {
        m35498a(true, str);
        if (C6929b0.m36405D().m36449r()) {
            return;
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_NAVI_READY);
    }

    /* JADX INFO: renamed from: e0 */
    private void m35488e0() {
        Animation animation = this.f32681B;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.f32682C;
        if (animation2 != null) {
            animation2.cancel();
        }
    }

    /* JADX INFO: renamed from: f0 */
    private void m35489f0() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "default simple exitVdrLowPrecisionGuide: ");
        }
        C6166e c6166e = this.f32698y;
        if (c6166e != null) {
            c6166e.m30103b();
        }
        View view = this.f32695v;
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        m37687a(this.f32695v, 0);
    }

    /* JADX INFO: renamed from: g0 */
    private void m35490g0() {
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup == null) {
            LogUtil.m37974e("RGMMSimpleModeGuideView", "mRootViewGroup == null");
            return;
        }
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(C4662R.id.bnav_rg_simple_mode_guide_stub);
        if (viewStub != null) {
            viewStub.inflate();
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f34375b.findViewById(C4662R.id.bnav_rg_simple_model_guide_panel);
        this.f32683j = viewGroup2;
        if (viewGroup2 == null) {
            LogUtil.m37974e("RGMMSimpleModeGuideView", "mSimpleModeGuideView == null");
            return;
        }
        viewGroup2.setOnClickListener(new b(this));
        C6166e c6166e = this.f32698y;
        if (c6166e != null) {
            c6166e.m30101a();
        }
        this.f32698y = new C6166e(this.f34374a, this.f32683j, null);
        this.f32685l = (LinearLayout) this.f32683j.findViewById(C4662R.id.bnav_rg_loading_bar_layout);
        this.f32684k = (LinearLayout) this.f32683j.findViewById(C4662R.id.bnav_rg_guide_info_layout);
        this.f32686m = (LinearLayout) this.f32683j.findViewById(C4662R.id.bnav_rg_next_turn_layout);
        this.f32687n = (ImageView) this.f32683j.findViewById(C4662R.id.bnav_rg_turn_icon);
        this.f32688o = (TextView) this.f32683j.findViewById(C4662R.id.bnav_rg_indoor_floor_icon);
        this.f32689p = (TextView) this.f32683j.findViewById(C4662R.id.bnav_rg_distance_num_text);
        this.f32690q = (TextView) this.f32683j.findViewById(C4662R.id.bnav_rg_after_label_info);
        this.f32691r = (ImageView) this.f32683j.findViewById(C4662R.id.bnav_rg_progress_cycle);
        this.f32692s = (TextView) this.f32683j.findViewById(C4662R.id.bnav_rg_loading_info);
        this.f32695v = this.f32683j.findViewById(C4662R.id.bnav_rg_simple_info_layout);
        this.f32693t = (ImageView) this.f32683j.findViewById(C4662R.id.bnav_rg_sg_next_turn_icon);
        C6165d c6165d = this.f32697x;
        if (c6165d == null) {
            this.f32697x = new C6165d("CommonSimpleGuide", this.f32683j);
        } else {
            c6165d.m30079a(this.f32683j);
        }
        this.f32697x.m30078a();
    }

    /* JADX INFO: renamed from: h0 */
    private void m35491h0() {
        C6166e c6166e = this.f32698y;
        boolean z10 = c6166e != null && c6166e.m30107f();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "default simple intoVdrLowPrecisionGuide: " + z10);
        }
        View view = this.f32695v;
        if (view != null && view.getVisibility() != 8) {
            m37687a(this.f32695v, 8);
        }
        if (!z10) {
            ImageView imageView = this.f32687n;
            if (imageView != null) {
                try {
                    imageView.setImageDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_rg_ic_turn_along));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
            m35501d0();
        }
        C6166e c6166e2 = this.f32698y;
        if (c6166e2 != null) {
            c6166e2.m30106e();
        }
    }

    /* JADX INFO: renamed from: i0 */
    private void m35492i0() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            this.f32699z = false;
            ((C5590f) c5978bM34245v.mo25969c(C5590f.class)).m27274d().removeObserver(this.f32680A);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: R */
    public View mo24425R() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMSimpleModeGuideView", "getCurrentPanelView() mSimpleModeGuideView:" + this.f32683j);
        }
        return this.f32683j;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: S */
    public int mo24426S() {
        ViewGroup viewGroup = this.f32683j;
        return viewGroup != null ? viewGroup.getBottom() : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_simple_model_guide_panel_height);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: T */
    public void mo24427T() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: U */
    public void mo24428U() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: V */
    public void mo24429V() {
    }

    /* JADX INFO: renamed from: W */
    public void m35493W() {
        C5590f c5590f;
        if (this.f32699z) {
            return;
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        LifecycleOwner lifecycleOwnerM34231h = C6784b.m34169g0().m34231h();
        if (c5978bM34245v == null || (c5590f = (C5590f) c5978bM34245v.mo25969c(C5590f.class)) == null || lifecycleOwnerM34231h == null) {
            return;
        }
        this.f32699z = true;
        c5590f.m27274d().observe(lifecycleOwnerM34231h, this.f32680A);
    }

    /* JADX INFO: renamed from: X */
    public void m35494X() {
        LinearLayout linearLayout = this.f32685l;
        if (linearLayout != null && linearLayout.getVisibility() == 0 && this.f32691r != null) {
            LogUtil.m37974e("RGMMSimpleModeGuideView", "simpleModeGuideView dismissProgressView - mLoadingBarLayout.setVisibility(View.GONE)");
            this.f32691r.clearAnimation();
            m37687a((View) this.f32685l, 8);
        }
        LinearLayout linearLayout2 = this.f32684k;
        if (linearLayout2 == null || linearLayout2.getVisibility() == 0) {
            return;
        }
        LogUtil.m37974e("RGMMSimpleModeGuideView", "simpleModeGuideView dismissProgressView - mGuideInfoLayout.setVisibility(View.VISIBLE)");
        m37687a((View) this.f32684k, 0);
    }

    /* JADX INFO: renamed from: Y */
    public void m35495Y() {
        C6166e c6166e = this.f32698y;
        if (c6166e != null) {
            c6166e.m30105d();
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m35496Z() {
        if (this.f32683j == null || !m37700N()) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f32683j.getLayoutParams();
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_panel_margin_top);
        if (marginLayoutParams == null || marginLayoutParams.topMargin == dimensionPixelOffset) {
            return;
        }
        marginLayoutParams.topMargin = dimensionPixelOffset;
        this.f32683j.requestLayout();
    }

    /* JADX INFO: renamed from: a */
    public void m35498a(boolean z10, String str) {
        Context context;
        LogUtil.m37974e("RGMMSimpleModeGuideView", "SimpleModeGuideView - showProgressView() isYawing=" + z10 + ", text=" + str);
        View view = this.f32684k;
        if (view == null || this.f32685l == null || this.f32691r == null || this.f32692s == null) {
            return;
        }
        m37687a(view, 8);
        m37687a(this.f32685l, 0);
        m37687a(this.f32691r, 0);
        m37687a(this.f32692s, 0);
        if (z10 && C6813d.m34556K().m34633l()) {
            this.f32691r.clearAnimation();
            this.f32691r.setImageDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_rg_indoor_yawing));
        } else {
            if (this.f32691r.getAnimation() != null && this.f32691r.getAnimation().hasStarted() && !this.f32691r.getAnimation().hasEnded()) {
                return;
            }
            this.f32691r.setImageDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.bnav_common_progress_cycle));
            if (this.f32694u == null && (context = this.f34374a) != null) {
                this.f32694u = C7080b.m37798b(context, C4662R.anim.nsdk_anim_satellite_progress_wait);
            }
            LinearInterpolator linearInterpolator = new LinearInterpolator();
            Animation animation = this.f32694u;
            if (animation != null) {
                animation.setInterpolator(linearInterpolator);
            }
            if (this.f32694u != null) {
                this.f32691r.clearAnimation();
                this.f32691r.startAnimation(this.f32694u);
            }
        }
        if (this.f32692s != null) {
            boolean zM38228d = C7283p0.m38228d(str);
            TextView textView = this.f32692s;
            if (zM38228d) {
                m37687a(textView, 8);
            } else {
                textView.setText(str);
                m37687a(this.f32692s, 0);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m35499a0() {
        C6166e c6166e = this.f32698y;
        if (c6166e != null) {
            c6166e.m30109h();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m35500b0() {
        LinearLayout linearLayout;
        Animation animation = this.f32682C;
        if (animation != null && animation.hasStarted() && !this.f32682C.hasEnded()) {
            this.f32682C.cancel();
        }
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("随后-NextTurnAnim - startNextTurnEnterAnim, mNextTurnLayout.getVisibility() = ");
            LinearLayout linearLayout2 = this.f32686m;
            sb2.append(linearLayout2 != null ? Integer.valueOf(linearLayout2.getVisibility()) : "null");
            LogUtil.m37974e("RGMMSimpleModeGuideView", sb2.toString());
        }
        if (C4665a.m20958c().m20959a() == null || (linearLayout = this.f32686m) == null || linearLayout.getVisibility() == 0) {
            return;
        }
        Animation animation2 = this.f32681B;
        if (animation2 != null && animation2.hasStarted() && !this.f32681B.hasEnded()) {
            LogUtil.m37974e("RGMMSimpleModeGuideView", "随后-enterNextTurnAnim running! ,return");
            return;
        }
        m35504f(0);
        C6828x.m34987a().m35186O();
        this.f32681B = JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_rg_land_next_turn_enter);
        this.f32686m.clearAnimation();
        this.f32686m.startAnimation(this.f32681B);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: d */
    public void mo24555d(Bundle bundle) {
        super.mo24555d(bundle);
        C6166e c6166e = this.f32698y;
        if (c6166e != null) {
            c6166e.m30104c();
        }
        m35492i0();
    }

    /* JADX INFO: renamed from: d0 */
    public void m35501d0() {
        LinearLayout linearLayout;
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("随后-startNextTurnExitAnim - getVisibility() = ");
            LinearLayout linearLayout2 = this.f32686m;
            sb2.append(linearLayout2 != null ? Integer.valueOf(linearLayout2.getVisibility()) : "null");
            LogUtil.m37974e("RGMMSimpleModeGuideView", sb2.toString());
        }
        Animation animation = this.f32681B;
        if (animation != null && animation.hasStarted() && !this.f32681B.hasEnded()) {
            this.f32681B.cancel();
        }
        if (C4665a.m20958c().m20959a() == null || (linearLayout = this.f32686m) == null || linearLayout.getVisibility() != 0) {
            C6828x.m34987a().m35332o1();
            return;
        }
        Animation animation2 = this.f32682C;
        if (animation2 != null && animation2.hasStarted() && !this.f32682C.hasEnded()) {
            LogUtil.m37974e("RGMMSimpleModeGuideView", "随后-exitNextTurnAnim running! - return");
            return;
        }
        LogUtil.m37974e("RGMMSimpleModeGuideView", "随后-startNextTurnExitAnim!");
        Animation animationLoadAnimation = JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_rg_land_next_turn_exit);
        this.f32682C = animationLoadAnimation;
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setAnimationListener(new c());
            this.f32686m.clearAnimation();
            this.f32686m.startAnimation(this.f32682C);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m35502e(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup = this.f32683j;
        if (viewGroup == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()) == null || marginLayoutParams.topMargin == i10) {
            return;
        }
        marginLayoutParams.topMargin = i10;
        this.f32683j.setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: renamed from: f */
    public void m35504f(int i10) {
        if (this.f32686m != null) {
            if (LogUtil.LOGGABLE) {
                StringBuilder sb2 = new StringBuilder("随后-setNextTurnVisible - visible=");
                sb2.append(i10 == 0);
                LogUtil.m37974e("RGMMSimpleModeGuideView", sb2.toString());
            }
            m37687a((View) this.f32686m, i10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f32696w) {
            return false;
        }
        super.mo23955g();
        m35493W();
        LogUtil.m37974e("RGMMSimpleModeGuideView", "show() - mSimpleModeGuideView = " + this.f32683j);
        if (this.f32683j == null) {
            LogUtil.m37974e("RGMMSimpleModeGuideView", "mSimpleModeGuideView == null , 重新 initviews()");
            m35490g0();
        } else {
            C6165d c6165d = this.f32697x;
            if (c6165d != null) {
                c6165d.m30078a();
            }
        }
        ViewGroup viewGroup = this.f32683j;
        if (viewGroup != null) {
            m37687a((View) viewGroup, 0);
        }
        mo24429V();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a
    /* JADX INFO: renamed from: v */
    public GuidePanelMessage mo24433v() {
        Drawable drawableNewDrawable;
        GuidePanelMessage guidePanelMessage = new GuidePanelMessage();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        guidePanelMessage.setStringBuilder(spannableStringBuilder);
        if (m37689a(this.f32685l) && m37689a(this.f32691r)) {
            try {
                drawableNewDrawable = this.f32691r.getDrawable().mutate().getConstantState().newDrawable();
            } catch (Exception e10) {
                e10.printStackTrace();
                drawableNewDrawable = null;
            }
        } else {
            try {
                drawableNewDrawable = this.f32687n.getDrawable().mutate().getConstantState().newDrawable();
            } catch (Exception e11) {
                e11.printStackTrace();
                drawableNewDrawable = null;
            }
        }
        guidePanelMessage.setIcon(drawableNewDrawable);
        if (m37689a(this.f32688o)) {
            m37688a(this.f32688o, spannableStringBuilder);
        }
        if (m37689a(this.f32684k)) {
            m37688a(this.f32689p, spannableStringBuilder);
            m37688a(this.f32690q, spannableStringBuilder);
        }
        if (m37689a(this.f32692s) && m37689a(this.f32685l)) {
            m37688a(this.f32692s, spannableStringBuilder);
        }
        return guidePanelMessage;
    }

    /* JADX INFO: renamed from: e */
    public void m35503e(boolean z10) {
        this.f32696w = z10;
        if (z10) {
            mo23851a();
        } else {
            mo23955g();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: b */
    public void mo24432b(String str) {
        m35498a(true, str);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        m35492i0();
        super.mo23860b();
        m35488e0();
        ImageView imageView = this.f32687n;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        C6166e c6166e = this.f32698y;
        if (c6166e != null) {
            c6166e.m30101a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        m35493W();
        boolean zMo23858a = super.mo23858a(bundle);
        C6166e c6166e = this.f32698y;
        if (c6166e != null) {
            c6166e.m30108g();
        }
        return zMo23858a;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        LogUtil.m37974e("RGMMSimpleModeGuideView", "hide() - mSimpleModeGuideView = " + this.f32683j);
        ViewGroup viewGroup = this.f32683j;
        if (viewGroup != null) {
            m37687a((View) viewGroup, 8);
        }
        m35492i0();
    }

    /* JADX INFO: renamed from: a */
    private void m35484a(C5586b c5586b) {
        int iM27242n = c5586b.m27242n();
        if (this.f32687n != null && this.f32688o != null) {
            if (c5586b.m27243o() == 70) {
                this.f32687n.setVisibility(8);
                this.f32688o.setVisibility(0);
                this.f32688o.setBackground(JarUtils.getResources().getDrawable(C4662R.drawable.bnav_bg_indoor_floor_icon));
                this.f32688o.setText(c5586b.m27239k());
            } else if (iM27242n != 0) {
                this.f32687n.setVisibility(0);
                this.f32688o.setVisibility(8);
                try {
                    if (C7035b.m37503a()) {
                        Drawable drawable = JarUtils.getResources().getDrawable(iM27242n);
                        this.f32687n.setImageDrawable(drawable);
                        if (drawable == null) {
                            C7411b.m39083r().m39086a("11.0.3.1359", "3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                        }
                    } else {
                        this.f32687n.setImageDrawable(C7035b.m37501a(iM27242n));
                    }
                } catch (OutOfMemoryError unused) {
                }
            } else {
                C7411b.m39083r().m39086a("11.0.3.1359", "3", "0");
            }
        }
        TextView textView = this.f32689p;
        if (textView == null || this.f32690q == null) {
            return;
        }
        textView.setText(c5586b.m27220c());
        this.f32690q.setText(c5586b.m27224d());
        this.f32689p.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_text_size_simple_mode_guide));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m35497a(Drawable drawable) {
        ImageView imageView;
        if (drawable == null || (imageView = this.f32693t) == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }
}
