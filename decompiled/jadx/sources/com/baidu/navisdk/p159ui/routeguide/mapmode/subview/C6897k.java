package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.k */
/* JADX INFO: loaded from: classes3.dex */
public class C6897k extends AbstractC7059d {

    /* JADX INFO: renamed from: n */
    private static final String f33043n = "k";

    /* JADX INFO: renamed from: i */
    private final int[] f33044i;

    /* JADX INFO: renamed from: j */
    private View f33045j;

    /* JADX INFO: renamed from: k */
    private View f33046k;

    /* JADX INFO: renamed from: l */
    private final boolean[] f33047l;

    /* JADX INFO: renamed from: m */
    private C5978b f33048m;

    public C6897k(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, C5978b c5978b) {
        super(context, viewGroup, interfaceC7030a);
        this.f33044i = new int[12];
        this.f33045j = null;
        this.f33046k = null;
        this.f33047l = new boolean[12];
        this.f33048m = c5978b;
        m35932T();
    }

    /* JADX INFO: renamed from: S */
    private void m35931S() {
        C4330h c4330hM19126a;
        C5978b c5978b = this.f33048m;
        m35939e((c5978b == null || (c4330hM19126a = c5978b.m20786j().m19141e("RGNormalLaneLineComponent").m19123a(10001).m19126a()) == null) ? false : c4330hM19126a.m19165b("resultA"));
    }

    /* JADX INFO: renamed from: T */
    private void m35932T() {
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup != null) {
            this.f33045j = viewGroup.findViewById(C4662R.id.bnav_extends_info_panel);
            this.f33046k = this.f34375b.findViewById(C4662R.id.bnav_rg_consecutive_lane_ll);
        }
        for (int i10 = 0; i10 < 12; i10++) {
            this.f33047l[i10] = false;
            this.f33044i[i10] = -1;
        }
    }

    /* JADX INFO: renamed from: U */
    private boolean m35933U() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        C5543m c5543m = c5978bM34245v != null ? (C5543m) c5978bM34245v.mo25969c(C5543m.class) : null;
        return c5543m != null && c5543m.m27008k();
    }

    /* JADX INFO: renamed from: b */
    private void m35937b(int i10, boolean z10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGLaneInfoNewModel", "handleEnlargeCanShowView " + i10 + SystemInfoUtil.COMMA + z10 + SystemInfoUtil.COMMA + i11);
        }
        if (i10 == 7 && i11 == 2) {
            if (enumC7268i.m38120d() && this.f33046k != null) {
                enumC7268i.m38122e("RGLaneInfoNewModel", "handleEnlargeCanShowView visible " + this.f33046k.getVisibility());
            }
            if (this.f33046k != null) {
                m35939e(true);
                C6851a.m35113X1().m35268c(z10);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m35938c(int i10, boolean z10) {
        if (i10 < 0 || i10 >= 12) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f33043n, "RGMMCommonView.showExpendViewInner() type=" + i10 + ", show=" + z10 + ", sOrientation=" + C5255k.f25691a);
        }
        if (i10 == 7 && this.f33046k != null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGLaneInfoNewModel", "source is " + this.f33044i[7] + SystemInfoUtil.COMMA + z10);
            }
            if (z10) {
                C6851a.m35113X1().m35268c(m35933U());
            } else {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGLaneInfoNewModel", "false hide source is " + this.f33044i[7]);
                }
                int i11 = this.f33044i[7];
                if (i11 == 2 || i11 == 0 || i11 == 4) {
                    C6851a.m35113X1().m35268c(false);
                } else if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGLaneInfoNewModel", "anther source is " + this.f33044i[7]);
                }
                this.f33044i[7] = -1;
            }
            m35931S();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m35939e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGLaneInfoNewModel", "lane  handleFollowLaneShow : " + z10 + ", mFollowLaneContainer = " + this.f33046k);
        }
        View view = this.f33046k;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m35941f(boolean z10) {
        if (z10) {
            boolean z11 = false;
            for (int i10 = 0; i10 <= 3; i10++) {
                if (z11) {
                    m35938c(i10, false);
                } else if (this.f33047l[i10]) {
                    z11 = true;
                    m35938c(i10, true);
                } else {
                    m35938c(i10, false);
                }
            }
            View view = this.f33045j;
            if (view != null) {
                view.setVisibility(z11 ? 0 : 8);
                return false;
            }
        } else {
            View view2 = this.f33045j;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x005b, please report this as an issue */
    /* JADX INFO: renamed from: g */
    private boolean m35942g(boolean z10) {
        boolean z11;
        int dimensionPixelOffset;
        int iM23694d;
        EnumC7268i enumC7268i;
        if (z10) {
            if (this.f33047l[7]) {
                m35938c(7, true);
                z11 = true;
            } else {
                m35938c(7, false);
            }
            if (z11) {
                dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_not_intervene_height);
            } else {
                dimensionPixelOffset = 0;
            }
            iM23694d = dimensionPixelOffset + (1 == C6828x.m34987a().m35144A() ? C5121a.m23683e().m23694d() : 0);
            enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(f33043n, "RGCommonView.showCommonView()  carDiff  " + iM23694d);
            }
            return z11;
        }
        if (this.f33046k != null) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGLaneInfoNewModel", "mFollowLaneContainer dismiss it");
            }
            m35939e(false);
        }
        C6828x.m34987a().m35268c(false);
        z11 = false;
        if (z11) {
            dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_not_intervene_height);
        } else {
            dimensionPixelOffset = 0;
        }
        iM23694d = dimensionPixelOffset + (1 == C6828x.m34987a().m35144A() ? C5121a.m23683e().m23694d() : 0);
        enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f33043n, "RGCommonView.showCommonView()  carDiff  " + iM23694d);
        }
        return z11;
    }

    /* JADX INFO: renamed from: R */
    public boolean m35943R() {
        View view = this.f33045j;
        return view != null && view.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m35944a(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGLaneInfoNewModel", "handleFollowLaneOrientation " + i10 + SystemInfoUtil.COMMA + z10);
        }
        if (this.f33046k == null) {
            return;
        }
        boolean z11 = z10 && C6851a.m35113X1().m35354u0();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f33046k.getLayoutParams();
        if (i10 == 2) {
            if (z11) {
                marginLayoutParams.leftMargin = C6828x.m34987a().m35345s() - C6828x.m34987a().m35362x();
                m35934a(marginLayoutParams, z11, false);
                return;
            } else {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.topMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_hw_simple_board_margin_top);
                m35934a(marginLayoutParams, z11, false);
                return;
            }
        }
        if (z11) {
            marginLayoutParams.topMargin = (C6378a.f29433a.m31099d() / 2) - ScreenUtil.getInstance().dip2px(138);
            m35934a(marginLayoutParams, z11, true);
        } else {
            if (C7050b.m37611s()) {
                marginLayoutParams.topMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_shadow_bottom);
            } else {
                marginLayoutParams.topMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_hw_simple_board_margin_top);
            }
            m35934a(marginLayoutParams, z11, true);
        }
        C6851a.m35113X1().m35275d(z11);
    }

    /* JADX INFO: renamed from: d */
    public void m35946d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGLaneInfoNewModel", "showCommonView tag are " + z10);
        }
        if (z10 && C6828x.m34987a().m35354u0()) {
            return;
        }
        if (z10 && m35940e(100)) {
            m35935a(true, 100);
            m35935a(false, 101);
        } else if (z10 && m35940e(101)) {
            m35935a(false, 100);
            m35935a(true, 101);
        } else {
            m35935a(false, 100);
            m35935a(false, 101);
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m35940e(int i10) {
        if (i10 != 100) {
            if (i10 == 101 && this.f33047l[7]) {
                return true;
            }
        } else if (this.f33047l[0]) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m35936b(int i10, boolean z10) {
        if (i10 < 0 || i10 >= 12 || i10 != 7) {
            return;
        }
        boolean[] zArr = this.f33047l;
        zArr[i10] = (z10 || zArr[i10]) && m35933U();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        m35932T();
    }

    /* JADX INFO: renamed from: a */
    private void m35934a(ViewGroup.MarginLayoutParams marginLayoutParams, boolean z10, boolean z11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f33043n, "setFollowLaneLayout: " + z10 + SystemInfoUtil.COMMA + z11 + "，" + marginLayoutParams.leftMargin);
        }
        if (this.f33046k != null) {
            if (this.f33047l[7]) {
                boolean z12 = true;
                if (z11 && z10 && C5032a.m23099b().m23105a("is_hide_normal_lane_show_enlarge", true)) {
                    z12 = false;
                }
                m35939e(z12);
            }
            this.f33046k.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m35935a(boolean z10, int i10) {
        if (i10 == 100) {
            return m35941f(z10);
        }
        if (i10 != 101) {
            return false;
        }
        this.f33044i[7] = 4;
        return m35942g(z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m35945a(int i10, boolean z10, int i11) {
        boolean z11;
        if (i10 >= 0 && i10 < 12) {
            this.f33044i[i10] = i11;
            m35936b(i10, z10);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(f33043n, "RGMMCommonView.requestShowExpendView() type=" + i10 + ", show=" + z10 + ", actShow=" + this.f33047l[i10]);
            }
            if (C6828x.m34987a().m35354u0()) {
                m35937b(i10, z10, i11);
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11 && RouteGuideParams.NavState.NAV_STATE_NAVING.equals(C6936g.m36525g().m36531b()) && !C6828x.m34987a().m35354u0() && !m35941f(true)) {
                m35942g(true);
            }
            if (i10 == -1) {
                return true;
            }
        }
        return false;
    }
}
