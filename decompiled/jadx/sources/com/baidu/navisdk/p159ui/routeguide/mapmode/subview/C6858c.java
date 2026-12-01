package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.view.View;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4690f;
import com.baidu.navisdk.module.carlogo.control.C5008a;
import com.baidu.navisdk.module.carlogo.control.C5010c;
import com.baidu.navisdk.module.carlogo.views.BN3DCarLogoLayout;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.utils.C7431a;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6858c extends AbstractC6872g {

    /* JADX INFO: renamed from: e */
    private BN3DCarLogoLayout f32702e;

    /* JADX INFO: renamed from: f */
    private C5008a f32703f;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.c$a */
    public class a implements View.OnClickListener {
        public a(C6858c c6858c) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMM3DCarLogoCard", "onClick: ");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.c$b */
    public class b implements BN3DCarLogoLayout.InterfaceC5027d {
        public b() {
        }

        @Override // com.baidu.navisdk.module.carlogo.views.BN3DCarLogoLayout.InterfaceC5027d
        /* JADX INFO: renamed from: a */
        public void mo23069a() {
            C6858c.this.m35646o();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.c$c */
    public class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMM3DCarLogoCard", "onAnimationEnd: ");
            }
            if (C6858c.this.f32702e != null) {
                C6858c.this.f32702e.clearAnimation();
            }
            C6815k.m34664g().m34669b(1006);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public C6858c(InterfaceC4690f interfaceC4690f) {
        this.f32821a = 1006;
        m35507a(interfaceC4690f);
    }

    /* JADX INFO: renamed from: a */
    private void m35507a(InterfaceC4690f interfaceC4690f) {
        BN3DCarLogoLayout bN3DCarLogoLayout = (BN3DCarLogoLayout) C7080b.m37781a(C6784b.m34169g0().m34220c(), C4662R.layout.nsdk_layout_rg_3d_car_logo_panel);
        this.f32702e = bN3DCarLogoLayout;
        if (bN3DCarLogoLayout != null) {
            bN3DCarLogoLayout.setOnClickListener(new a(this));
            if (this.f32703f == null) {
                this.f32703f = new C5008a(C6784b.m34169g0().m34220c(), this.f32702e, C5010c.m22980c());
            }
            this.f32703f.m22939a(interfaceC4690f);
            this.f32702e.setOnTouchDownListener(new b());
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: d */
    public RelativeLayout.LayoutParams mo35432d() {
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_toolbox_margin_left);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (C6828x.m34987a().m35163G0()) {
            layoutParams.setMargins(0, dimensionPixelOffset, 0, 0);
        } else {
            int iM37578a = C7050b.m37578a(false, C6378a.f29433a.m31110k());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C7050b.m37599g(), -2);
            layoutParams2.setMargins(iM37578a, dimensionPixelOffset, iM37578a, 0);
            layoutParams = layoutParams2;
        }
        layoutParams.addRule(12);
        return layoutParams;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: e */
    public View mo35433e() {
        return this.f32702e;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: g */
    public void mo35508g() {
        super.mo35508g();
        C5008a c5008a = this.f32703f;
        if (c5008a != null) {
            c5008a.m22951e();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: h */
    public void mo35434h() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMM3DCarLogoCard", "onDestory: ");
        }
        BN3DCarLogoLayout bN3DCarLogoLayout = this.f32702e;
        if (bN3DCarLogoLayout != null) {
            bN3DCarLogoLayout.setOnTouchDownListener(null);
        }
        C5008a c5008a = this.f32703f;
        if (c5008a != null) {
            c5008a.m22950d();
            this.f32703f = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6872g, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: j */
    public void mo35435j() {
        super.mo35435j();
        mo35434h();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6872g, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: k */
    public void mo35436k() {
        super.mo35436k();
        if (this.f32702e != null) {
            this.f32702e.startAnimation(C7431a.m39143a(C7431a.b.ANIM_DOWN_IN, 0L, 600L));
        }
        C5008a c5008a = this.f32703f;
        if (c5008a != null) {
            c5008a.m22949c(C5369b.m25766i().mo21370c());
        }
    }

    /* JADX INFO: renamed from: p */
    public void m35509p() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMM3DCarLogoCard", "hideOnAnimation: ");
        }
        Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_OUT, 0L, 500L);
        animationM39143a.setFillAfter(true);
        animationM39143a.setAnimationListener(new c());
        BN3DCarLogoLayout bN3DCarLogoLayout = this.f32702e;
        if (bN3DCarLogoLayout != null) {
            bN3DCarLogoLayout.startAnimation(animationM39143a);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: a */
    public void mo35431a(boolean z10) {
        super.mo35431a(z10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMM3DCarLogoCard", "updateStyle: " + z10);
        }
        C5008a c5008a = this.f32703f;
        if (c5008a != null) {
            c5008a.m22947b(z10);
        }
    }
}
