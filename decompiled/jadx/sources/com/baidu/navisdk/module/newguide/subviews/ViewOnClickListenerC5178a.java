package com.baidu.navisdk.module.newguide.subviews;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.module.pronavi.InterfaceC5235c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.pronavi.util.C6380c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.a */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC5178a extends AbstractC7059d implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    private RelativeLayout f25170i;

    /* JADX INFO: renamed from: j */
    private View f25171j;

    /* JADX INFO: renamed from: k */
    private TextView f25172k;

    /* JADX INFO: renamed from: l */
    private View f25173l;

    /* JADX INFO: renamed from: m */
    private TextView f25174m;

    /* JADX INFO: renamed from: n */
    private View f25175n;

    /* JADX INFO: renamed from: o */
    private TextView f25176o;

    /* JADX INFO: renamed from: p */
    private boolean f25177p;

    /* JADX INFO: renamed from: q */
    private boolean f25178q;

    /* JADX INFO: renamed from: r */
    private boolean f25179r;

    /* JADX INFO: renamed from: s */
    private boolean f25180s;

    /* JADX INFO: renamed from: t */
    private String f25181t;

    /* JADX INFO: renamed from: u */
    private InterfaceC5235c f25182u;

    /* JADX INFO: renamed from: v */
    private c f25183v;

    /* JADX INFO: renamed from: w */
    private b f25184w;

    /* JADX INFO: renamed from: x */
    private boolean f25185x;

    /* JADX INFO: renamed from: y */
    private C5978b f25186y;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.a$a */
    public class a implements C6851a.n {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a.n
        /* JADX INFO: renamed from: a */
        public void mo24411a() {
            ViewOnClickListenerC5178a.this.m24398S();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo24412a();

        /* JADX INFO: renamed from: b */
        void mo24413b();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.a$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo24414a();

        /* JADX INFO: renamed from: b */
        void mo24415b();

        /* JADX INFO: renamed from: c */
        void mo24416c();
    }

    public ViewOnClickListenerC5178a(C5978b c5978b, Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f25171j = null;
        this.f25172k = null;
        this.f25175n = null;
        this.f25176o = null;
        this.f25177p = false;
        this.f25178q = false;
        this.f25179r = false;
        this.f25180s = false;
        this.f25181t = null;
        this.f25185x = false;
        this.f25186y = c5978b;
    }

    /* JADX INFO: renamed from: Y */
    private void m24373Y() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "addClearPoiView: ");
        }
        m24391l0();
        if (this.f25172k == null) {
            TextView textView = (TextView) C7080b.m37783a(this.f34374a, C4662R.layout.bnav_layout_rg_bottombar_clear_poi, this.f25170i, false);
            this.f25172k = textView;
            textView.setOnClickListener(this);
            C7080b.m37787a((View) this.f25172k, C4662R.color.nsdk_bottom_bar_status_bg);
        }
        ViewParent parent = this.f25172k.getParent();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "addClearPoiView: " + parent);
        }
        boolean z10 = parent instanceof ViewGroup;
        RelativeLayout relativeLayout = this.f25170i;
        if (!z10) {
            relativeLayout.addView(this.f25172k);
            return;
        }
        TextView textView2 = this.f25172k;
        if (parent != relativeLayout) {
            ((ViewGroup) parent).removeView(textView2);
            this.f25170i.addView(this.f25172k);
        } else {
            textView2.setVisibility(0);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGBottomBarStatusView", "addClearPoiView parent is mStatusViewContainer");
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m24374Z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "addHasProgressView: ");
        }
        m24391l0();
        if (this.f25175n == null) {
            View viewM37783a = C7080b.m37783a(this.f34374a, C4662R.layout.nsdk_layout_rg_mapmode_toolbox_rp_watting, this.f25170i, false);
            this.f25175n = viewM37783a;
            viewM37783a.setOnClickListener(this);
            this.f25176o = (TextView) this.f25175n.findViewById(C4662R.id.bnav_rg_toolbox_rp_watting_tv);
            this.f25175n.findViewById(C4662R.id.bnav_rg_toolbox_rp_watting_cancle).setOnClickListener(this);
            C7080b.m37787a(this.f25175n, C4662R.color.nsdk_bottom_bar_status_bg);
        }
        ViewParent parent = this.f25175n.getParent();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "addHasProgressView: " + parent);
        }
        boolean z10 = parent instanceof ViewGroup;
        RelativeLayout relativeLayout = this.f25170i;
        if (!z10) {
            relativeLayout.addView(this.f25175n);
        } else if (parent != relativeLayout) {
            ((ViewGroup) parent).removeView(this.f25175n);
            this.f25170i.addView(this.f25175n);
        } else {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGBottomBarStatusView", "addHasProgressView parent is mStatusViewContainer");
            }
            this.f25175n.setVisibility(0);
        }
        this.f25175n.setVisibility(0);
    }

    /* JADX INFO: renamed from: a */
    private Pair<Integer, Integer> m24375a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "getLandStatusViewWidthMarginLeft: " + i10 + ", hdViewSize:" + i11);
        }
        int iM37607o = C7050b.m37607o();
        int iM31099d = i10 == 2 ? (C6378a.f29433a.m31099d() - iM37607o) - i11 : C7050b.m37596e() - (C7050b.m37585b(false, this.f25186y.m26182G()) * 2);
        if (i10 != 2) {
            iM37607o = i10 == 3 ? iM37607o + (((C7050b.m37573a(C6784b.m34169g0().m34220c()) - iM37607o) - iM31099d) / 2) : C6854a.m35415c().m35416a() + C7050b.m37578a(false, this.f25186y.m26182G());
        }
        return new Pair<>(Integer.valueOf(iM31099d), Integer.valueOf(iM37607o));
    }

    /* JADX INFO: renamed from: a0 */
    private void m24377a0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "addMultRouteSwitchView: ");
        }
        m24391l0();
        if (this.f25171j == null) {
            View viewM37783a = C7080b.m37783a(this.f34374a, C4662R.layout.bnav_layout_rg_bottombar_multi_route_switch, this.f25170i, false);
            this.f25171j = viewM37783a;
            View viewFindViewById = viewM37783a.findViewById(C4662R.id.bnav_rg_toolbox_resume_tv);
            View viewFindViewById2 = this.f25171j.findViewById(C4662R.id.bnav_rg_toolbox_switch_route_tv);
            viewFindViewById.setOnClickListener(this);
            viewFindViewById2.setOnClickListener(this);
            this.f25171j.setOnClickListener(this);
            C7080b.m37787a(this.f25171j, C4662R.color.nsdk_bottom_bar_status_bg);
        }
        ViewParent parent = this.f25171j.getParent();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "addMultRouteSwitchView: " + parent);
        }
        boolean z10 = parent instanceof ViewGroup;
        RelativeLayout relativeLayout = this.f25170i;
        if (!z10) {
            relativeLayout.addView(this.f25171j);
            return;
        }
        if (parent != relativeLayout) {
            ((ViewGroup) parent).removeView(this.f25171j);
            this.f25170i.addView(this.f25171j);
        } else {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGBottomBarStatusView", "addMultRouteSwitchView parent is mStatusViewContainer");
            }
            this.f25171j.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m24378b(int i10, int i11) {
        boolean z10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "setContainerMarginLeftRight: " + i10 + SystemInfoUtil.COLON + i11);
        }
        if (this.f25170i == null) {
            return;
        }
        Pair<Integer, Integer> pairM24375a = m24375a(i10, i11);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25170i.getLayoutParams();
        boolean z11 = true;
        if (marginLayoutParams.leftMargin != ((Integer) pairM24375a.second).intValue()) {
            marginLayoutParams.leftMargin = ((Integer) pairM24375a.second).intValue();
            z10 = true;
        } else {
            z10 = false;
        }
        if (marginLayoutParams.width != ((Integer) pairM24375a.first).intValue()) {
            marginLayoutParams.width = ((Integer) pairM24375a.first).intValue();
        } else {
            z11 = z10;
        }
        if (z11) {
            this.f25170i.requestLayout();
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m24379b0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "addNoProgressView: ");
        }
        m24391l0();
        if (this.f25173l == null) {
            View viewM37783a = C7080b.m37783a(this.f34374a, C4662R.layout.nsdk_layout_rg_bottom_loading_no_progress, this.f25170i, false);
            this.f25173l = viewM37783a;
            viewM37783a.setOnClickListener(this);
            this.f25174m = (TextView) this.f25173l.findViewById(C4662R.id.bnav_rg_loading_no_progress_txt);
            View viewFindViewById = this.f25173l.findViewById(C4662R.id.bnav_rg_loading_no_progress_exit_btn);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
            C7080b.m37787a(this.f25173l, C4662R.color.nsdk_bottom_bar_status_bg);
        }
        ViewParent parent = this.f25173l.getParent();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "addNoProgressView: " + parent);
        }
        boolean z10 = parent instanceof ViewGroup;
        RelativeLayout relativeLayout = this.f25170i;
        if (!z10) {
            relativeLayout.addView(this.f25173l);
            return;
        }
        if (parent != relativeLayout) {
            ((ViewGroup) parent).removeView(this.f25173l);
            this.f25170i.addView(this.f25173l);
        } else {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGBottomBarStatusView", "addNoProgressView parent is mStatusViewContainer");
            }
            this.f25173l.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: d0 */
    private void m24380d0() {
        RelativeLayout relativeLayout = this.f25170i;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        m24392m0();
        m24393n0();
        m24394o0();
        m24395p0();
        this.f25170i = null;
        this.f25175n = null;
        this.f25171j = null;
        this.f25173l = null;
        this.f25172k = null;
    }

    /* JADX INFO: renamed from: e */
    private void m24381e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "setClearPoiVIewText: " + z10);
        }
        m24373Y();
        TextView textView = this.f25172k;
        if (z10) {
            textView.setText(C4662R.string.nsdk_string_route_search_has_results_in_clear_view);
        } else {
            textView.setText(C4662R.string.nsdk_string_route_search_no_results_in_clear_view);
        }
        this.f25172k.setVisibility(0);
    }

    /* JADX INFO: renamed from: e0 */
    private void m24382e0() {
        RelativeLayout relativeLayout = this.f25170i;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            return;
        }
        int childCount = this.f25170i.getChildCount();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "hideStatusContainerView childCount: " + childCount);
        }
        if (childCount == 0) {
            this.f25170i.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m24383f(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "showClearPoiView: " + z10);
        }
        this.f25185x = false;
        this.f25178q = z10;
        if (z10 || m24387h0()) {
            if (z10) {
                m24381e(C5415a.m26041k().m26057g() > 0);
            } else {
                m24392m0();
            }
            b bVar = this.f25184w;
            if (bVar != null) {
                if (z10) {
                    bVar.mo24413b();
                } else {
                    bVar.mo24412a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    private void m24384f0() {
        C4723c c4723cM37699L = m37699L();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "initStatusViewLocation: " + c4723cM37699L);
        }
        if (!m24386g0() || c4723cM37699L.m21273g(true)) {
            boolean zM24386g0 = m24386g0();
            m24376a(c4723cM37699L.f22389c, zM24386g0, zM24386g0 ? c4723cM37699L.f22390d : c4723cM37699L.f22391e);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m24385g(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "setTopBarState: " + i10);
        }
        if (i10 == 0) {
            m24408d(false);
        }
    }

    /* JADX INFO: renamed from: g0 */
    private boolean m24386g0() {
        return this.f34379f == 1;
    }

    /* JADX INFO: renamed from: h0 */
    private boolean m24387h0() {
        TextView textView = this.f25172k;
        return textView != null && (textView.getParent() instanceof ViewGroup) && this.f25172k.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: i0 */
    private boolean m24388i0() {
        View view = this.f25175n;
        return view != null && (view.getParent() instanceof ViewGroup) && this.f25175n.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: j0 */
    private boolean m24389j0() {
        View view = this.f25171j;
        return view != null && (view.getParent() instanceof ViewGroup) && this.f25171j.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: k0 */
    private boolean m24390k0() {
        View view = this.f25173l;
        return view != null && (view.getParent() instanceof ViewGroup) && this.f25173l.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: l0 */
    private void m24391l0() {
        if (this.f25170i == null) {
            ViewStub viewStub = (ViewStub) this.f34375b.findViewById(C4662R.id.bnav_rg_bottombar_status_stub);
            if (viewStub != null) {
                try {
                    C7080b.m37784a(viewStub);
                } catch (Exception e10) {
                    if (EnumC7268i.PRO_NAV.m38117c()) {
                        EnumC7268i.PRO_NAV.m38116c("RGBottomBarStatusView", "loadLandViewContainer: " + e10);
                    }
                }
            }
            this.f25170i = (RelativeLayout) this.f34375b.findViewById(C4662R.id.bnav_rg_bottombar_status_view);
            a aVar = new a();
            m24398S();
            C6828x.m34987a().m35237a(aVar);
            m24384f0();
        }
        if (this.f25170i.getVisibility() != 0) {
            this.f25170i.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: m0 */
    private void m24392m0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "removeMultRouteSwitchView: ");
        }
        TextView textView = this.f25172k;
        if (textView != null) {
            ViewParent parent = textView.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f25172k);
            }
        }
        m24382e0();
    }

    /* JADX INFO: renamed from: n0 */
    private void m24393n0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "removeHasProgressView: ");
        }
        View view = this.f25175n;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f25175n);
            }
        }
        m24382e0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m24394o0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "removeMultRouteSwitchView: ");
        }
        View view = this.f25171j;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f25171j);
            }
        }
        m24382e0();
    }

    /* JADX INFO: renamed from: p0 */
    private void m24395p0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "removeNoProgressView: ");
        }
        View view = this.f25173l;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f25173l);
            }
        }
        m24382e0();
    }

    /* JADX INFO: renamed from: q0 */
    private void m24396q0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "updateCurrentStatus: " + this.f25185x);
        }
        if (this.f25185x) {
            return;
        }
        m24408d(this.f25177p);
        m24383f(this.f25178q);
        InterfaceC5235c interfaceC5235c = this.f25182u;
        if (this.f25180s) {
            m24406a(this.f25181t, interfaceC5235c);
        } else {
            m24399T();
        }
        if (this.f25179r) {
            m24407b(this.f25181t, this.f25182u);
        } else {
            m24400U();
        }
        if (this.f25180s || this.f25179r) {
            this.f25182u = interfaceC5235c;
        }
    }

    /* JADX INFO: renamed from: R */
    public void m24397R() {
        this.f25185x = false;
        m24396q0();
    }

    /* JADX INFO: renamed from: S */
    public void m24398S() {
        if (C6851a.m35113X1().m35329o() == 0 || C6828x.m34987a().m35144A() != 1) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.f34375b.findViewById(C4662R.id.bnav_rg_bottombar_status_view);
        this.f25170i = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.getLayoutParams().height = C7080b.m37804d(C4662R.dimen.nsdk_rg_bottom_no_progress_new_height) + C6851a.m35113X1().m35329o();
        }
    }

    /* JADX INFO: renamed from: T */
    public void m24399T() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "hideLoadingViewHasProgress: ");
        }
        this.f25182u = null;
        this.f25180s = false;
        if (m24388i0()) {
            m24393n0();
        }
        b bVar = this.f25184w;
        if (bVar != null) {
            bVar.mo24412a();
        }
    }

    /* JADX INFO: renamed from: U */
    public void m24400U() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "hideLoadingViewNoProgress: ");
        }
        this.f25179r = false;
        if (m24390k0()) {
            m24395p0();
        }
        b bVar = this.f25184w;
        if (bVar != null) {
            bVar.mo24412a();
        }
    }

    /* JADX INFO: renamed from: V */
    public boolean m24401V() {
        View view = this.f25171j;
        return view != null && (view.getParent() instanceof ViewGroup) && this.f25171j.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: W */
    public boolean m24402W() {
        RelativeLayout relativeLayout = this.f25170i;
        return relativeLayout != null && relativeLayout.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: X */
    public void m24403X() {
        if (this.f25185x) {
            return;
        }
        this.f25185x = true;
        m24380d0();
    }

    /* JADX INFO: renamed from: d */
    public void m24408d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "showResumeSwitchView: " + z10);
        }
        this.f25185x = false;
        this.f25177p = z10;
        if (z10 || m24389j0()) {
            if (z10) {
                m24377a0();
                this.f25171j.setVisibility(0);
            } else {
                m24394o0();
            }
            b bVar = this.f25184w;
            if (bVar != null) {
                if (z10) {
                    bVar.mo24413b();
                } else {
                    bVar.mo24412a();
                }
            }
            if (z10) {
                C7411b.m39083r().m39087a("3.s.c", "", null, null);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "onClick: " + view);
        }
        int id2 = view.getId();
        if (id2 == C4662R.id.bnav_rg_toolbox_resume_tv) {
            c cVar = this.f25183v;
            if (cVar != null) {
                cVar.mo24416c();
                return;
            }
            return;
        }
        if (id2 == C4662R.id.bnav_rg_toolbox_switch_route_tv) {
            c cVar2 = this.f25183v;
            if (cVar2 != null) {
                cVar2.mo24414a();
                return;
            }
            return;
        }
        if (id2 == C4662R.id.bnav_rg_toolbox_rp_watting_cancle) {
            InterfaceC5235c interfaceC5235c = this.f25182u;
            if (interfaceC5235c != null) {
                interfaceC5235c.mo24813a();
            }
            m24399T();
            return;
        }
        if (id2 == C4662R.id.bnav_rg_toolbox_clear_poi_tv) {
            c cVar3 = this.f25183v;
            if (cVar3 != null) {
                cVar3.mo24415b();
                return;
            }
            return;
        }
        if (id2 == C4662R.id.bnav_rg_loading_no_progress_exit_btn) {
            m24403X();
            InterfaceC5235c interfaceC5235c2 = this.f25182u;
            if (interfaceC5235c2 != null) {
                interfaceC5235c2.mo24813a();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m24409e(int i10) {
        if (i10 == 0) {
            m24383f(false);
            m24385g(i10);
            C6823s.m34780f0().m34916f(143);
        } else {
            if (i10 != 1) {
                return;
            }
            if (C5415a.m26041k().m26058h()) {
                m24383f(true);
            } else {
                m24383f(false);
                m24385g(i10);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m24410f(int i10) {
        RelativeLayout relativeLayout = this.f25170i;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24407b(String str, InterfaceC5235c interfaceC5235c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "showLoadingViewNoProgress: " + str);
        }
        this.f25185x = false;
        this.f25181t = str;
        this.f25179r = true;
        b bVar = this.f25184w;
        if (bVar != null) {
            bVar.mo24413b();
        }
        this.f25182u = interfaceC5235c;
        m24379b0();
        this.f25174m.setText(str);
        this.f25173l.setVisibility(0);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        m24380d0();
        this.f25185x = false;
        this.f25177p = false;
        this.f25178q = false;
        this.f25179r = false;
        this.f25180s = false;
        b bVar = this.f25184w;
        if (bVar != null) {
            bVar.mo24412a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24404a(b bVar) {
        this.f25184w = bVar;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        m24380d0();
        m24396q0();
    }

    /* JADX INFO: renamed from: a */
    public void m24406a(String str, InterfaceC5235c interfaceC5235c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "showLoadingViewHasProgress: " + str);
        }
        this.f25185x = false;
        this.f25182u = interfaceC5235c;
        this.f25181t = str;
        this.f25180s = true;
        b bVar = this.f25184w;
        if (bVar != null) {
            bVar.mo24413b();
        }
        m24374Z();
        this.f25175n.setVisibility(0);
        this.f25176o.setText(str);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        RelativeLayout relativeLayout = this.f25170i;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        b bVar = this.f25184w;
        if (bVar != null) {
            bVar.mo24412a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24376a(int i10, boolean z10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarStatusView", "setContainerMargin: " + i10 + ", " + z10 + ", " + i11);
        }
        if (!z10) {
            m24378b(i10, i11);
            return;
        }
        if (i10 == 2) {
            C6380c.f29443a.m31121a(this.f25170i, i11);
        } else if (i10 == 3) {
            C6380c.f29443a.m31121a(this.f25170i, 0);
        } else {
            C6380c.f29443a.m31121a(this.f25170i, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24405a(c cVar) {
        this.f25183v = cVar;
    }
}
