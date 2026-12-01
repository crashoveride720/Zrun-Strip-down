package com.baidu.navisdk.pronavi.p154ui.guidepanel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.helper.C6176b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.helper.InterfaceC6175a;
import com.baidu.navisdk.pronavi.util.C6379b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class RGGuidePanelICarView extends RGGuidePanel2DView {

    /* JADX INFO: renamed from: q */
    private boolean f28691q;

    /* JADX INFO: renamed from: r */
    private C6176b f28692r;

    /* JADX INFO: renamed from: s */
    private int f28693s;

    /* JADX INFO: renamed from: t */
    private final AbstractRunnableC7425b f28694t;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.RGGuidePanelICarView$a */
    public static final class C6149a extends AnimatorListenerAdapter {
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            animator.getClass();
            super.onAnimationEnd(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            animator.getClass();
            super.onAnimationStart(animator);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.RGGuidePanelICarView$b */
    public static final class C6150b extends AnimatorListenerAdapter {
        public C6150b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            animator.getClass();
            super.onAnimationEnd(animator);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(RGGuidePanelICarView.this.getTAG(), "onAnimationEnd guideBottomContainer gone ");
            }
            RelativeLayout guideBottomContainer = RGGuidePanelICarView.this.getGuideBottomContainer();
            if (guideBottomContainer == null) {
                return;
            }
            guideBottomContainer.setVisibility(8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            animator.getClass();
            super.onAnimationStart(animator);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.RGGuidePanelICarView$c */
    public static final class C6151c extends AbstractRunnableC7425b {
        public C6151c(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "update bottom container base margin");
            }
            C6176b c6176b = RGGuidePanelICarView.this.f28692r;
            if (c6176b != null) {
                c6176b.m30172a(RGGuidePanelICarView.this.f28693s, true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGGuidePanelICarView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, null, 8, null);
        context.getClass();
        this.f28691q = true;
        this.f28693s = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_land_height) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_top);
        this.f28694t = new C6151c("BNWorkerCenter-onReallytoUpdateBaseMargin");
    }

    /* JADX INFO: renamed from: g */
    private final void m30026g() {
        C6176b c6176b = this.f28692r;
        if (c6176b != null) {
            c6176b.m30176b(new C6149a());
        }
        C6176b c6176b2 = this.f28692r;
        if (c6176b2 != null) {
            c6176b2.m30173a(new C6150b());
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m30027h() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(getTAG(), "changeLandLeftPanelWidth: " + getWidth());
        }
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C6379b.f29442a.m31116b());
        if (getMainGuideView() != null) {
            View mainGuideView = getMainGuideView();
            ViewGroup.LayoutParams layoutParams = mainGuideView != null ? mainGuideView.getLayoutParams() : null;
            if (layoutParams == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.width != dimensionPixelOffset) {
                marginLayoutParams.width = dimensionPixelOffset;
                View mainGuideView2 = getMainGuideView();
                if (mainGuideView2 != null) {
                    mainGuideView2.requestLayout();
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m30028i() {
        RelativeLayout guideBottomContainer = getGuideBottomContainer();
        guideBottomContainer.getClass();
        this.f28692r = new C6176b(this, guideBottomContainer, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_top) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_land_height), JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_bottom_container_height), JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_lane_container_height));
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView, com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30004a(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(getTAG(), "setBottomContainerMarginTop margin = " + i10);
        }
        this.f28693s = i10;
        if (z10) {
            C7424a.m39134a(this.f28694t, 500L);
            return;
        }
        C6176b c6176b = this.f28692r;
        if (c6176b != null) {
            c6176b.m30172a(i10, true);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView
    /* JADX INFO: renamed from: c */
    public void mo30012c() {
        C6176b c6176b = this.f28692r;
        if (c6176b != null) {
            C6176b.m30156a(c6176b, this.f28691q, false, 2, (Object) null);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView
    /* JADX INFO: renamed from: f */
    public void mo30016f() {
        if (m30014d()) {
            RelativeLayout guideBottomContainer = getGuideBottomContainer();
            if (guideBottomContainer != null) {
                guideBottomContainer.setVisibility(0);
            }
            C6176b c6176b = this.f28692r;
            if (c6176b != null) {
                C6176b.m30161b(c6176b, this.f28691q, false, 2, null);
            }
        }
    }

    public final AbstractRunnableC7425b getDelayRunnable() {
        return this.f28694t;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView
    public int layoutId() {
        return C4662R.layout.nsdk_layout_rg_mapmode_guide_panel_carlife;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView, com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    public void setSupportAnimator(boolean z10) {
        super.setSupportAnimator(z10);
        this.f28691q = z10;
    }

    public /* synthetic */ RGGuidePanelICarView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView
    /* JADX INFO: renamed from: a */
    public void mo30007a(C5978b c5978b) {
        super.mo30007a(c5978b);
        C7080b.m37787a(getRootView(), C4662R.drawable.nsdk_rg_icar_guide_panel_bg);
        m30028i();
        m30026g();
        m30027h();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGGuidePanelICarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView, com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30010a(boolean z10) {
        setCarPointShow(z10);
        if (z10) {
            mo30016f();
            return;
        }
        RelativeLayout guideBottomContainer = getGuideBottomContainer();
        if (guideBottomContainer == null || guideBottomContainer.getVisibility() != 0) {
            return;
        }
        mo30012c();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView, com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30008a(InterfaceC6175a interfaceC6175a) {
        C6176b c6176b = this.f28692r;
        if (c6176b != null) {
            c6176b.m30174a(interfaceC6175a);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel2DView, com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b
    /* JADX INFO: renamed from: a */
    public void mo30002a() {
        super.mo30002a();
        C6176b c6176b = this.f28692r;
        if (c6176b != null) {
            c6176b.m30171a();
        }
    }
}
