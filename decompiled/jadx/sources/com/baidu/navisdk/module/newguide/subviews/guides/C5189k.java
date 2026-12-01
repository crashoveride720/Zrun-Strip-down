package com.baidu.navisdk.module.newguide.subviews.guides;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.subview.util.C7035b;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5590f;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.C6166e;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.k */
/* JADX INFO: loaded from: classes2.dex */
public class C5189k extends AbstractC5180b {

    /* JADX INFO: renamed from: j */
    private ViewGroup f25277j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f25278k;

    /* JADX INFO: renamed from: l */
    private ImageView f25279l;

    /* JADX INFO: renamed from: m */
    private TextView f25280m;

    /* JADX INFO: renamed from: n */
    private TextView f25281n;

    /* JADX INFO: renamed from: o */
    private ImageView f25282o;

    /* JADX INFO: renamed from: p */
    private View f25283p;

    /* JADX INFO: renamed from: q */
    private boolean f25284q;

    /* JADX INFO: renamed from: r */
    private InterfaceC5953a f25285r;

    /* JADX INFO: renamed from: s */
    private C6166e f25286s;

    /* JADX INFO: renamed from: t */
    private boolean f25287t;

    /* JADX INFO: renamed from: u */
    private InterfaceC1017b0<C5586b> f25288u;

    /* JADX INFO: renamed from: v */
    private Animation f25289v;

    /* JADX INFO: renamed from: w */
    private Animation f25290w;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.k$a */
    public class a implements InterfaceC1017b0<C5586b> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5586b c5586b) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleModeExitMainRoa", "update RGSimpleModeExitMainRoa data:" + c5586b);
            }
            C5189k.this.m24540b(c5586b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.k$b */
    public class b implements View.OnClickListener {
        public b(C5189k c5189k) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.k$c */
    public class c implements View.OnClickListener {
        public c(C5189k c5189k) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSimpleModeExitMainRoa", "onClick:mTurnIcon ");
            }
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo20026r();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.k$d */
    public class d implements Animation.AnimationListener {
        public d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            LogUtil.m37974e("RGSimpleModeExitMainRoa", "随后-startNextTurnExitAnim onAnimationEnd, isShowFollowView（） = " + C6929b0.m36405D().m36454w());
            C5189k.this.m24558f(8);
            C6828x.m34987a().m35332o1();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            LogUtil.m37974e("RGSimpleModeExitMainRoa", "随后-startNextTurnExitAnim onAnimationStart");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.k$e */
    public class e extends AbstractC5950c {
        public e(Integer... numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "RGSimpleExitMainRoadGuide";
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            C5189k.this.m24546j0();
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
            mo28990b(C5189k.this.f25277j);
        }
    }

    public C5189k(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f25284q = false;
        this.f25287t = false;
        this.f25288u = new a();
        this.f25289v = null;
        this.f25290w = null;
        C6784b.m34169g0().m34245v();
        m24543g0();
        if (m37702P()) {
            m24549X();
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleModeExitMainRoa", "RGMMDefaultModeGuideNewView: not main thead");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24538a(C5586b c5586b) {
        int iM27242n = c5586b.m27242n();
        ImageView imageView = this.f25279l;
        if (imageView != null) {
            if (iM27242n != 0) {
                imageView.setVisibility(0);
                try {
                    if (C7035b.m37503a()) {
                        Drawable drawable = JarUtils.getResources().getDrawable(iM27242n);
                        this.f25279l.setImageDrawable(drawable);
                        if (drawable == null) {
                            C7411b.m39083r().m39086a("11.0.3.1359", "3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                        }
                    } else {
                        this.f25279l.setImageDrawable(C7035b.m37501a(iM27242n));
                    }
                } catch (OutOfMemoryError unused) {
                }
            } else {
                C7411b.m39083r().m39086a("11.0.3.1359", "3", "0");
            }
        }
        TextView textView = this.f25280m;
        if (textView == null || this.f25281n == null) {
            return;
        }
        textView.setText(c5586b.m27220c());
        this.f25281n.setText(c5586b.m27224d());
        this.f25280m.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_text_size_simple_mode_guide));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m24540b(C5586b c5586b) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGSimpleModeExitMainRoa", "updatePanelData = " + c5586b);
        }
        if (c5586b == null) {
            LogUtil.m37974e("RGSimpleModeExitMainRoa", "updatePanelData --> guideData==null");
            return;
        }
        if (this.f25284q || this.f25277j == null) {
            return;
        }
        int iM27237j = c5586b.m27237j();
        if (iM27237j == 4 || iM27237j == 3) {
            if (iM27237j == 3) {
                m24544h0();
            } else if (iM27237j == 4) {
                m24542f0();
                m24538a(c5586b);
            }
            m24418W();
            mo24417a(c5586b.m27231g(), c5586b.m27245q());
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m24541e0() {
        Animation animation = this.f25289v;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.f25290w;
        if (animation2 != null) {
            animation2.cancel();
        }
    }

    /* JADX INFO: renamed from: f0 */
    private void m24542f0() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "default simple exitVdrLowPrecisionGuide: ");
        }
        C6166e c6166e = this.f25286s;
        if (c6166e != null) {
            c6166e.m30103b();
        }
        View view = this.f25283p;
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        this.f25283p.setVisibility(0);
    }

    /* JADX INFO: renamed from: g0 */
    private void m24543g0() {
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup == null) {
            LogUtil.m37974e("RGSimpleModeExitMainRoa", "mRootViewGroup == null");
            return;
        }
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(C4662R.id.bnav_rg_simple_mode_exit_main_road_stub);
        if (viewStub != null) {
            try {
                viewStub.inflate();
            } catch (Exception e10) {
                e10.printStackTrace();
                if (EnumC7268i.PRO_NAV.m38120d()) {
                    EnumC7268i.PRO_NAV.m38122e("RGSimpleModeExitMainRoa", "initView Exception: " + e10);
                }
            }
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f34375b.findViewById(C4662R.id.bnav_rg_simple_model_exit_main_road_panel);
        this.f25277j = viewGroup2;
        if (viewGroup2 == null) {
            LogUtil.m37974e("RGSimpleModeExitMainRoa", "mSimpleModeGuideView == null");
            return;
        }
        m24547k0();
        this.f25277j.setOnClickListener(new b(this));
        C6166e c6166e = this.f25286s;
        if (c6166e != null) {
            c6166e.m30101a();
        }
        this.f25286s = new C6166e(this.f34374a, this.f25277j, null);
        this.f25278k = (LinearLayout) this.f25277j.findViewById(C4662R.id.bnav_rg_next_turn_layout);
        this.f25279l = (ImageView) this.f25277j.findViewById(C4662R.id.bnav_rg_turn_icon);
        this.f25280m = (TextView) this.f25277j.findViewById(C4662R.id.bnav_rg_distance_num_text);
        this.f25281n = (TextView) this.f25277j.findViewById(C4662R.id.bnav_rg_after_label_info);
        this.f25282o = (ImageView) this.f25277j.findViewById(C4662R.id.bnav_rg_sg_next_turn_icon);
        this.f25283p = this.f25277j.findViewById(C4662R.id.bnav_rg_simple_info_layout);
        ImageView imageView = this.f25279l;
        if (imageView != null) {
            imageView.setOnClickListener(new c(this));
        }
        m24545i0();
    }

    /* JADX INFO: renamed from: h0 */
    private void m24544h0() {
        C6166e c6166e = this.f25286s;
        boolean z10 = c6166e != null && c6166e.m30107f();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "default simple intoVdrLowPrecisionGuide: " + z10);
        }
        View view = this.f25283p;
        if (view != null && view.getVisibility() != 8) {
            this.f25283p.setVisibility(8);
        }
        if (!z10) {
            ImageView imageView = this.f25279l;
            if (imageView != null) {
                try {
                    imageView.setImageDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_rg_ic_turn_along));
                } catch (Throwable unused) {
                }
            }
            m24556d0();
        }
        C6166e c6166e2 = this.f25286s;
        if (c6166e2 != null) {
            c6166e2.m30106e();
        }
    }

    /* JADX INFO: renamed from: i0 */
    private void m24545i0() {
        if (this.f25285r == null) {
            e eVar = new e(new Integer[0]);
            this.f25285r = eVar;
            C5952e.f28160a.m29024a("RGSimpleExitRoad", eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public void m24546j0() {
        Drawable background;
        ViewGroup viewGroup = this.f25277j;
        if (viewGroup == null || (background = viewGroup.getBackground()) == null) {
            return;
        }
        background.setAlpha(255);
    }

    /* JADX INFO: renamed from: k0 */
    private void m24547k0() {
        if (this.f25277j != null) {
            C5121a.m23683e().m23688a(this.f25277j, C4662R.drawable.bn_bg_rg_exit_main_road_simple_guide_view);
        }
    }

    /* JADX INFO: renamed from: l0 */
    private void m24548l0() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            this.f25287t = false;
            ((C5590f) c5978bM34245v.mo25969c(C5590f.class)).m27274d().removeObserver(this.f25288u);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: R */
    public View mo24425R() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGSimpleModeExitMainRoa", "getCurrentPanelView() mSimpleModeGuideView:" + this.f25277j);
        }
        return this.f25277j;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: S */
    public int mo24426S() {
        ViewGroup viewGroup = this.f25277j;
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
        mo24431b(C6929b0.m36405D().m36435g());
    }

    /* JADX INFO: renamed from: X */
    public void m24549X() {
        C5590f c5590f;
        if (this.f25287t) {
            return;
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        LifecycleOwner lifecycleOwnerM34231h = C6784b.m34169g0().m34231h();
        if (c5978bM34245v == null || (c5590f = (C5590f) c5978bM34245v.mo25969c(C5590f.class)) == null || lifecycleOwnerM34231h == null) {
            return;
        }
        this.f25287t = true;
        c5590f.m27274d().observe(lifecycleOwnerM34231h, this.f25288u);
    }

    /* JADX INFO: renamed from: Y */
    public void m24550Y() {
        C6166e c6166e = this.f25286s;
        if (c6166e != null) {
            c6166e.m30105d();
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m24551Z() {
        if (this.f25277j == null || !m37700N()) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25277j.getLayoutParams();
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_panel_margin_top);
        if (marginLayoutParams == null || marginLayoutParams.topMargin == dimensionPixelOffset) {
            return;
        }
        marginLayoutParams.topMargin = dimensionPixelOffset;
        this.f25277j.requestLayout();
    }

    /* JADX INFO: renamed from: a0 */
    public void m24553a0() {
        C6166e c6166e = this.f25286s;
        if (c6166e != null) {
            c6166e.m30109h();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m24554b0() {
        LinearLayout linearLayout;
        Animation animation = this.f25290w;
        if (animation != null && animation.hasStarted() && !this.f25290w.hasEnded()) {
            this.f25290w.cancel();
        }
        StringBuilder sb2 = new StringBuilder("随后-NextTurnAnim - startNextTurnEnterAnim, mNextTurnLayout.getVisibility() = ");
        LinearLayout linearLayout2 = this.f25278k;
        sb2.append(linearLayout2 != null ? Integer.valueOf(linearLayout2.getVisibility()) : "null");
        LogUtil.m37974e("RGSimpleModeExitMainRoa", sb2.toString());
        if (C4665a.m20958c().m20959a() == null || (linearLayout = this.f25278k) == null || linearLayout.getVisibility() == 0) {
            return;
        }
        Animation animation2 = this.f25289v;
        if (animation2 != null && animation2.hasStarted() && !this.f25289v.hasEnded()) {
            LogUtil.m37974e("RGSimpleModeExitMainRoa", "随后-enterNextTurnAnim running! ,return");
            return;
        }
        m24558f(0);
        C6828x.m34987a().m35186O();
        this.f25289v = JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_rg_land_next_turn_enter);
        this.f25278k.clearAnimation();
        this.f25278k.startAnimation(this.f25289v);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: d */
    public void mo24555d(Bundle bundle) {
        m24548l0();
        super.mo24555d(bundle);
        C6166e c6166e = this.f25286s;
        if (c6166e != null) {
            c6166e.m30104c();
        }
    }

    /* JADX INFO: renamed from: d0 */
    public void m24556d0() {
        LinearLayout linearLayout;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("随后-startNextTurnExitAnim - getVisibility() = ");
            LinearLayout linearLayout2 = this.f25278k;
            sb2.append(linearLayout2 != null ? Integer.valueOf(linearLayout2.getVisibility()) : "null");
            enumC7268i.m38122e("RGSimpleModeExitMainRoa", sb2.toString());
        }
        Animation animation = this.f25289v;
        if (animation != null && animation.hasStarted() && !this.f25289v.hasEnded()) {
            this.f25289v.cancel();
        }
        if (C4665a.m20958c().m20959a() == null || (linearLayout = this.f25278k) == null || linearLayout.getVisibility() != 0) {
            return;
        }
        Animation animation2 = this.f25290w;
        if (animation2 != null && animation2.hasStarted() && !this.f25290w.hasEnded()) {
            LogUtil.m37974e("RGSimpleModeExitMainRoa", "随后-exitNextTurnAnim running! - return");
            return;
        }
        LogUtil.m37974e("RGSimpleModeExitMainRoa", "随后-startNextTurnExitAnim!");
        Animation animationLoadAnimation = JarUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_rg_land_next_turn_exit);
        this.f25290w = animationLoadAnimation;
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setAnimationListener(new d());
            this.f25278k.clearAnimation();
            this.f25278k.startAnimation(this.f25290w);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m24557e(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup = this.f25277j;
        if (viewGroup == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()) == null || marginLayoutParams.topMargin == i10) {
            return;
        }
        marginLayoutParams.topMargin = i10;
        this.f25277j.setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: renamed from: f */
    public void m24558f(int i10) {
        if (this.f25278k != null) {
            if (LogUtil.LOGGABLE) {
                StringBuilder sb2 = new StringBuilder("随后-setNextTurnVisible - visible=");
                sb2.append(i10 == 0);
                LogUtil.m37974e("RGSimpleModeExitMainRoa", sb2.toString());
            }
            this.f25278k.setVisibility(i10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f25284q) {
            return false;
        }
        super.mo23955g();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleModeExitMainRoa", "show() - mSimpleModeGuideView = " + this.f25277j);
        }
        if (this.f25277j == null) {
            LogUtil.m37974e("RGSimpleModeExitMainRoa", "mSimpleModeGuideView == null , 重新 initviews()");
            m24543g0();
        }
        ViewGroup viewGroup = this.f25277j;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        C6166e c6166e = this.f25286s;
        if (c6166e != null) {
            c6166e.m30108g();
        }
        mo24429V();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a
    /* JADX INFO: renamed from: v */
    public GuidePanelMessage mo24433v() {
        GuidePanelMessage guidePanelMessage = new GuidePanelMessage();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        guidePanelMessage.setStringBuilder(spannableStringBuilder);
        try {
            guidePanelMessage.setIcon(this.f25279l.getDrawable().mutate().getConstantState().newDrawable());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        m37688a(this.f25280m, spannableStringBuilder);
        m37688a(this.f25281n, spannableStringBuilder);
        return guidePanelMessage;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7056a
    /* JADX INFO: renamed from: b */
    public void mo24432b(String str) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        m24548l0();
        super.mo23860b();
        m24541e0();
        ImageView imageView = this.f25279l;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        C6166e c6166e = this.f25286s;
        if (c6166e != null) {
            c6166e.m30101a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        boolean zMo23858a = super.mo23858a(bundle);
        C6166e c6166e = this.f25286s;
        if (c6166e != null) {
            c6166e.m30108g();
        }
        m24549X();
        return zMo23858a;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleModeExitMainRoa", "hide:  - mSimpleModeGuideView = " + this.f25277j);
        }
        ViewGroup viewGroup = this.f25277j;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        C6166e c6166e = this.f25286s;
        if (c6166e != null) {
            c6166e.m30104c();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m24552a(Drawable drawable) {
        ImageView imageView;
        if (drawable == null || (imageView = this.f25282o) == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }
}
