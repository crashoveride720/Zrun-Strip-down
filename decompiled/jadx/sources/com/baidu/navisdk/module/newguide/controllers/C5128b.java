package com.baidu.navisdk.module.newguide.controllers;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.module.newguide.abs.AbstractC5124c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6952w;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.pronavi.util.C6379b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.controllers.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5128b extends AbstractC5124c {

    /* JADX INFO: renamed from: i */
    public static C6952w f24690i;

    /* JADX INFO: renamed from: a */
    private View f24691a;

    /* JADX INFO: renamed from: b */
    private View f24692b;

    /* JADX INFO: renamed from: c */
    private View f24693c;

    /* JADX INFO: renamed from: d */
    private View f24694d;

    /* JADX INFO: renamed from: e */
    private View f24695e;

    /* JADX INFO: renamed from: f */
    private View f24696f;

    /* JADX INFO: renamed from: g */
    private View f24697g;

    /* JADX INFO: renamed from: h */
    private View f24698h;

    public C5128b(View view) {
        this.f24691a = view;
        m23761q();
    }

    /* JADX INFO: renamed from: p */
    private void m23760p() {
        C4723c c4723cM37602j = C7050b.m37602j();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelManager", "handleHdNaviStateLayout: " + c4723cM37602j);
        }
        if (c4723cM37602j == null) {
            return;
        }
        int i10 = c4723cM37602j.f22389c;
        if (i10 == 2) {
            m23759b(c4723cM37602j.f22391e);
            m23758a(C7050b.m37607o());
        } else if (i10 == 3) {
            m23758a(C7050b.m37607o());
        }
    }

    /* JADX INFO: renamed from: q */
    private void m23761q() {
        this.f24696f = null;
        this.f24697g = null;
        this.f24698h = null;
        if (this.f24691a != null) {
            boolean zM35163G0 = C6828x.m34987a().m35163G0();
            View view = this.f24691a;
            if (zM35163G0) {
                this.f24692b = view.findViewById(C4662R.id.bnav_rg_top_panel);
                this.f24693c = null;
            } else {
                this.f24692b = view.findViewById(C4662R.id.bnav_rg_top_panel);
                this.f24693c = this.f24691a.findViewById(C4662R.id.bnav_rg_left_panel);
                this.f24694d = this.f24691a.findViewById(C4662R.id.bnav_rg_right_panel);
                m23758a(mo23723a());
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("initPanel -> mRootViewGroup = ");
            sb2.append(this.f24691a);
            sb2.append("isOrientationPortrait = ");
            sb2.append(C6828x.m34987a().m35163G0());
            sb2.append(", mTopPanel = ");
            View view2 = this.f24692b;
            sb2.append(view2 == null ? "null" : Integer.valueOf(view2.getVisibility()));
            sb2.append(", mLandspaceLeftPanel = ");
            View view3 = this.f24693c;
            sb2.append(view3 != null ? Integer.valueOf(view3.getVisibility()) : "null");
            enumC7268i.m38122e("RGGuidePanelManager", sb2.toString());
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: a */
    public int mo23723a() {
        if (mo23732h()) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_simple_model_guide_panel_width);
        }
        return C6378a.f29433a.m31110k() ? JarUtils.getResources().getDimensionPixelOffset(C6379b.f29442a.m31117c()) : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_land_left_panel_width_new);
    }

    /* JADX INFO: renamed from: b */
    public void m23762b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelManager", "hideSimpleGuideLeftPanelView -> mLandspaceLeftPanel = " + this.f24693c + ", isInvisible = " + z10);
        }
        View view = this.f24693c;
        if (view != null) {
            if (z10) {
                view.setVisibility(4);
            } else {
                view.setVisibility(8);
            }
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: c */
    public int mo23727c() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        return (c5978bM34245v != null ? c5978bM34245v.m29107b("RGNormalLaneLineComponent", 10002) : 0) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_panel_margin_top) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_shadow_bottom);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: d */
    public View mo23728d() {
        return this.f24692b;
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: e */
    public void mo23729e() {
        m23762b(true);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: f */
    public void mo23730f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelManager", "hideSimpleModeGuidePanelLayout -> mSimpleModeGuidePanelLayout = " + this.f24695e);
        }
        View view = this.f24695e;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: g */
    public void mo23731g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelManager", "hideTopPanel -> mTopPanel = " + this.f24692b);
        }
        View view = this.f24692b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: h */
    public boolean mo23732h() {
        return !C7050b.m37611s();
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: i */
    public void mo23733i() {
        f24690i = null;
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: j */
    public void mo23734j() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelManager", "showSimpleGuideLeftPanelView -> mLandspaceLeftPanel = " + this.f24693c);
        }
        View view = this.f24693c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        View view;
        if (C6828x.m34987a().m35163G0()) {
            View view2 = this.f24692b;
            if (view2 != null && view2.isShown()) {
                view = this.f24692b;
            } else if (C7050b.m37611s()) {
                view = null;
            } else if (m23764n() != null && this.f24696f.isShown()) {
                view = this.f24696f;
            } else if (m23765o() != null && this.f24697g.isShown()) {
                view = this.f24697g;
            } else if (m23763m() == null || !this.f24698h.isShown()) {
                view = null;
            } else {
                view = this.f24698h;
            }
        } else {
            View view3 = this.f24693c;
            if (view3 == null || !view3.isShown()) {
                view = null;
            } else {
                view = this.f24693c;
            }
        }
        if (view != null) {
            return new View[]{view};
        }
        return null;
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: l */
    public void mo23735l() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelManager", "showTopPanel -> mTopPanel = " + this.f24692b);
        }
        View view = this.f24692b;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: m */
    public View m23763m() {
        View view;
        if (this.f24698h == null && C6828x.m34987a().m35163G0() && (view = this.f24691a) != null) {
            this.f24698h = view.findViewById(C4662R.id.bnav_rg_simple_model_exit_main_road_panel);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelManager", "getSimpleModeHighwayPanel -> isOrientationPortrait = " + C6828x.m34987a().m35163G0() + ", mRootViewGroup = " + this.f24691a + ", panel = " + this.f24698h);
        }
        return this.f24698h;
    }

    /* JADX INFO: renamed from: n */
    public View m23764n() {
        View view;
        if (this.f24696f == null && C6828x.m34987a().m35163G0() && (view = this.f24691a) != null) {
            this.f24696f = view.findViewById(C4662R.id.bnav_rg_simple_model_guide_panel);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelManager", "getSimpleModeGuidePanel -> isOrientationPortrait = " + C6828x.m34987a().m35163G0() + ", mRootViewGroup = " + this.f24691a + ", panel = " + this.f24696f);
        }
        return this.f24696f;
    }

    /* JADX INFO: renamed from: o */
    public View m23765o() {
        View view;
        if (this.f24697g == null && C6828x.m34987a().m35163G0() && (view = this.f24691a) != null) {
            this.f24697g = view.findViewById(C4662R.id.bnav_rg_simple_model_highway_view);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelManager", "getSimpleModeHighwayPanel -> isOrientationPortrait = " + C6828x.m34987a().m35163G0() + ", mRootViewGroup = " + this.f24691a + ", panel = " + this.f24697g);
        }
        return this.f24697g;
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: a */
    public void mo23724a(View view, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelManager", "orientationChanged -> rootViewGroup = " + view + ", orien = " + i10);
        }
        this.f24691a = view;
        m23761q();
        if (i10 == 2) {
            m23760p();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: b */
    public View mo23726b() {
        return this.f24693c;
    }

    /* JADX INFO: renamed from: b */
    private void m23759b(int i10) {
        View view = this.f24694d;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.rightMargin != i10) {
                marginLayoutParams.rightMargin = i10;
                this.f24694d.requestLayout();
            }
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5124c
    /* JADX INFO: renamed from: a */
    public void mo23725a(boolean z10) {
    }

    /* JADX INFO: renamed from: a */
    private void m23758a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelManager", "changeLandLeftPanelWidth: " + i10);
        }
        View view = this.f24693c;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.width != i10) {
                marginLayoutParams.width = i10;
                this.f24693c.requestLayout();
            }
        }
    }
}
