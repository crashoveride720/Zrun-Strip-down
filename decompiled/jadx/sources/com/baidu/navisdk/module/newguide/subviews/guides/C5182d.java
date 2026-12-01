package com.baidu.navisdk.module.newguide.subviews.guides;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.module.newguide.interfaces.InterfaceC5130a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6940k;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5182d extends AbstractC7059d implements InterfaceC5130a {

    /* JADX INFO: renamed from: i */
    private View f25204i;

    /* JADX INFO: renamed from: j */
    private TextView f25205j;

    /* JADX INFO: renamed from: k */
    private ImageView f25206k;

    /* JADX INFO: renamed from: l */
    private TextView f25207l;

    /* JADX INFO: renamed from: m */
    private TextView f25208m;

    /* JADX INFO: renamed from: n */
    private TextView f25209n;

    /* JADX INFO: renamed from: o */
    private Animation f25210o;

    /* JADX INFO: renamed from: p */
    private Animation f25211p;

    /* JADX INFO: renamed from: q */
    private float f25212q;

    /* JADX INFO: renamed from: r */
    private int f25213r;

    /* JADX INFO: renamed from: s */
    private int f25214s;

    /* JADX INFO: renamed from: t */
    private Drawable f25215t;

    /* JADX INFO: renamed from: u */
    private boolean f25216u;

    /* JADX INFO: renamed from: v */
    private int f25217v;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.d$a */
    public class a implements View.OnClickListener {
        public a(C5182d c5182d) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeFollowGuid", "onClick: ");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.d$b */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (C5182d.this.f25204i != null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGDefaultModeFollowGuid", "随后visibility设置为visible");
                }
                C5182d.this.f25204i.setVisibility(0);
            }
            C5182d.this.f25210o = null;
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGDefaultModeFollowGuid", "enter onAnimationEnd show1 mNextTurnLayout");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeFollowGuid", "enter onAnimationStart: ");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.d$c */
    public class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C5182d c5182d = C5182d.this;
            if (!c5182d.m24448a(c5182d.f25210o)) {
                C5182d.this.mo23851a();
            }
            C5182d.this.f25211p = null;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeFollowGuid", "随后-NextTurnAnim mExitAnim - onAnimationEnd, isShowFollowView（） = " + C6929b0.m36405D().m36454w());
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeFollowGuid", "随后-NextTurnAnim mExitAnim - onAnimationStart");
            }
        }
    }

    public C5182d(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f25212q = LlmConfig.TEMPERATURE_MIN;
        this.f25215t = null;
        this.f25216u = true;
        this.f25217v = -1;
        m24443Y();
        this.f25213r = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_follow_guide_height);
        this.f25214s = 0;
    }

    /* JADX INFO: renamed from: R */
    private void m24436R() {
        if (this.f25212q == LlmConfig.TEMPERATURE_MIN) {
            int i10 = this.f25213r;
            this.f25212q = -(((i10 - this.f25214s) * 1.0f) / i10);
        }
    }

    /* JADX INFO: renamed from: S */
    private void m24437S() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeFollowGuid", "cancelEnterAnim: ");
        }
        if (this.f25210o != null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeFollowGuid", "enterAnim hasStarted : " + this.f25210o.hasStarted() + " enterAnim hasEnded : " + this.f25210o.hasEnded());
            }
            this.f25210o.cancel();
        }
        this.f25210o = null;
    }

    /* JADX INFO: renamed from: T */
    private void m24438T() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeFollowGuid", "cancelExitAnim: ");
        }
        Animation animation = this.f25211p;
        if (animation != null) {
            animation.cancel();
        }
        this.f25211p = null;
    }

    /* JADX INFO: renamed from: U */
    private Animation m24439U() {
        m24436R();
        TranslateAnimation translateAnimation = new TranslateAnimation(1, LlmConfig.TEMPERATURE_MIN, 1, LlmConfig.TEMPERATURE_MIN, 1, this.f25212q, 1, LlmConfig.TEMPERATURE_MIN);
        translateAnimation.setDuration(400L);
        translateAnimation.setInterpolator(new DecelerateInterpolator());
        return translateAnimation;
    }

    /* JADX INFO: renamed from: V */
    private Animation m24440V() {
        m24436R();
        TranslateAnimation translateAnimation = new TranslateAnimation(1, LlmConfig.TEMPERATURE_MIN, 1, LlmConfig.TEMPERATURE_MIN, 1, LlmConfig.TEMPERATURE_MIN, 1, this.f25212q);
        translateAnimation.setDuration(400L);
        translateAnimation.setInterpolator(new DecelerateInterpolator());
        return translateAnimation;
    }

    /* JADX INFO: renamed from: W */
    private void m24441W() {
        Animation animation;
        View view = this.f25204i;
        if (view != null && (animation = view.getAnimation()) != null && animation == this.f25211p) {
            this.f25204i.clearAnimation();
            this.f25211p = null;
        }
        m24438T();
        if (this.f34374a == null || this.f25204i == null || m24448a(this.f25210o) || (this.f25204i.getVisibility() == 0 && !m24448a(this.f25211p))) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeFollowGuid", "startEnterAnim(),，isAnimRunning(mEnterAnim) = " + m24448a(this.f25210o) + ", getContext = " + C6784b.m34169g0().m34226e() + ", getVisibility = " + mo23778f() + ",isRunningExitAnim:" + m24448a(this.f25211p));
                return;
            }
            return;
        }
        m24437S();
        Animation animationM24439U = m24439U();
        this.f25210o = animationM24439U;
        animationM24439U.setAnimationListener(new b());
        m24444Z();
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGDefaultModeFollowGuid", "show mNextTurnLayout");
        }
        this.f25204i.setVisibility(0);
        this.f25204i.clearAnimation();
        if (!C4820j.m21708c()) {
            this.f25204i.startAnimation(this.f25210o);
        }
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGDefaultModeFollowGuid", " startEnterAnim()");
        }
    }

    /* JADX INFO: renamed from: X */
    private boolean m24442X() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeFollowGuid", "随后-NextDirectionIndicator - mExitAnim(), isVisibility - " + mo23778f() + ", isAnimRunning(mExitAnim) = " + m24448a(this.f25211p) + ", getContext = " + C6784b.m34169g0().m34226e());
        }
        if (this.f34374a == null || this.f25204i == null) {
            return false;
        }
        if (m24448a(this.f25211p)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeFollowGuid", "随后-enterNextTurnAnim running! ,不重复执行动画");
            }
            return true;
        }
        m24438T();
        m24437S();
        Animation animationM24440V = m24440V();
        this.f25211p = animationM24440V;
        animationM24440V.setAnimationListener(new c());
        this.f25204i.clearAnimation();
        this.f25204i.startAnimation(this.f25211p);
        return true;
    }

    /* JADX INFO: renamed from: Y */
    private void m24443Y() {
        if (this.f25204i == null) {
            View viewFindViewById = this.f34375b.findViewById(C4662R.id.bn_rg_exit_guide_follow_layout);
            this.f25204i = viewFindViewById;
            if (viewFindViewById == null) {
                return;
            }
            this.f25205j = (TextView) viewFindViewById.findViewById(C4662R.id.bn_rg_next_deriction);
            this.f25206k = (ImageView) this.f25204i.findViewById(C4662R.id.bn_rg_next_deriction_turn_icon);
            this.f25207l = (TextView) this.f25204i.findViewById(C4662R.id.bn_rg_next_deriction_go);
            this.f25208m = (TextView) this.f25204i.findViewById(C4662R.id.bn_rg_next_deriction_road_name);
            this.f25209n = (TextView) this.f25204i.findViewById(C4662R.id.bnav_rg_hw_exit_code);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeFollowGuid", "init hide mNextTurnLayout");
            }
            this.f25204i.setVisibility(8);
            this.f25204i.setOnClickListener(new a(this));
            m24444Z();
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m24444Z() {
        boolean zM35357v0 = C6828x.m34987a().m35357v0();
        boolean z10 = !zM35357v0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeFollowGuid", "updateViewStyle isNeedDefaultViewStyle: " + z10 + SystemInfoUtil.COMMA + this.f25216u);
        }
        View view = this.f25204i;
        int iHashCode = view != null ? view.hashCode() : -1;
        if (z10 == this.f25216u && this.f25217v == iHashCode) {
            return;
        }
        this.f25217v = iHashCode;
        this.f25216u = z10;
        if (zM35357v0) {
            C5121a.m23683e().m23688a(this.f25204i, C4662R.drawable.bn_bg_rg_exit_main_road_follow_guide_view);
        } else {
            C5121a.m23683e().m23688a(this.f25204i, C4662R.drawable.bn_bg_rg_default_guide_follow_view);
        }
        m24452d(z10);
    }

    /* JADX INFO: renamed from: d */
    private void m24452d(boolean z10) {
        TextView textView = this.f25205j;
        if (!z10) {
            if (textView != null) {
                C7080b.m37791a(textView, C4662R.color.nsdk_rg_exit_main_road_follow_guide_text_color);
            }
            TextView textView2 = this.f25208m;
            if (textView2 != null) {
                C7080b.m37791a(textView2, C4662R.color.nsdk_rg_exit_main_road_follow_guide_text_color);
                return;
            }
            return;
        }
        if (textView != null) {
            C7080b.m37791a(textView, C4662R.color.nsdk_rg_follow_guide_text_color);
        }
        TextView textView3 = this.f25207l;
        if (textView3 != null) {
            C7080b.m37791a(textView3, C4662R.color.nsdk_rg_follow_guide_direction_go_text_color);
        }
        TextView textView4 = this.f25208m;
        if (textView4 != null) {
            C7080b.m37791a(textView4, C4662R.color.nsdk_rg_follow_guide_text_color);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.interfaces.InterfaceC5130a
    /* JADX INFO: renamed from: D */
    public void mo23771D() {
        if (m24442X()) {
            return;
        }
        super.mo23851a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        if (this.f25204i != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeFollowGuid", "随后view hide()");
            }
            if (m24448a(this.f25210o)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGDefaultModeFollowGuid", "取消进入动画");
                }
                this.f25210o.setAnimationListener(null);
                m24437S();
            }
            this.f25204i.clearAnimation();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeFollowGuid", "随后view取消进入动画后 最后hide()");
            }
            this.f25204i.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24453b(C6940k c6940k) {
        if (c6940k == null) {
            c6940k = C6929b0.m36405D().m36428d();
        }
        m24444Z();
        TextView textView = this.f25205j;
        if (textView != null) {
            textView.setText(C4662R.string.nsdk_follow);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeFollowGuid", "updateData: " + c6940k);
        }
        if (this.f25206k != null) {
            Drawable drawableM36591d = c6940k.m36591d();
            this.f25215t = drawableM36591d;
            m24447a(drawableM36591d, C7080b.m37800b());
        }
        if (this.f25209n != null) {
            String strM36585a = c6940k.m36585a();
            boolean zIsEmpty = TextUtils.isEmpty(strM36585a);
            TextView textView2 = this.f25209n;
            if (zIsEmpty) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_hw_ic_code, strM36585a));
                this.f25209n.setVisibility(0);
            }
        }
        if (this.f25208m == null || this.f25207l == null) {
            return;
        }
        String strM36589b = c6940k.m36589b();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDefaultModeFollowGuid", "updateData: " + strM36589b);
        }
        if (TextUtils.isEmpty(strM36589b)) {
            this.f25207l.setVisibility(8);
            this.f25208m.setVisibility(8);
            return;
        }
        if (strM36589b.endsWith("方向")) {
            this.f25207l.setText(C4662R.string.nsdk_string_rg_destine_for);
        } else {
            boolean zEquals = "目的地".equals(strM36589b);
            TextView textView3 = this.f25207l;
            if (zEquals) {
                textView3.setText(C4662R.string.nsdk_string_rg_arrive);
            } else {
                textView3.setText(C4662R.string.nsdk_string_rg_enter);
            }
        }
        if (enumC7268i.m38120d() && C6929b0.f33536D) {
            strM36589b = strM36589b.concat("--测试路名超出效果测试路名超出效果测试路名超出效果测试路名超出效果");
        }
        this.f25207l.setVisibility(0);
        this.f25208m.setText(strM36589b);
        this.f25208m.setVisibility(0);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d, com.baidu.navisdk.module.newguide.interfaces.InterfaceC5130a
    /* JADX INFO: renamed from: f */
    public boolean mo23778f() {
        View view = this.f25204i;
        return view != null && view.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m24448a(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        super.mo23858a(bundle);
        m24441W();
        return true;
    }

    @Override // com.baidu.navisdk.module.newguide.interfaces.InterfaceC5130a
    /* JADX INFO: renamed from: a */
    public boolean mo23776a(C6940k c6940k) {
        m24453b(c6940k);
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        m24438T();
        m24437S();
        this.f25204i = null;
        m24443Y();
        if (C6929b0.m36405D().m36454w()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDefaultModeFollowGuid", "orientationChanged -> setNextTurnVisibility(View.VISIBLE)");
            }
            mo23776a((C6940k) null);
            C6828x.m34987a().m35311k(0);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        m24444Z();
    }

    /* JADX INFO: renamed from: a */
    private void m24447a(Drawable drawable, boolean z10) {
        if (drawable != null) {
            this.f25206k.setImageDrawable(drawable);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        m24437S();
        m24438T();
    }
}
