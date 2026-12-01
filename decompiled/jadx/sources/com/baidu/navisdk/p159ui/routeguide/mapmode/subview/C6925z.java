package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNScaleLevelViewPlugin;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.z */
/* JADX INFO: loaded from: classes3.dex */
public class C6925z extends AbstractC7059d {

    /* JADX INFO: renamed from: i */
    private View f33497i;

    /* JADX INFO: renamed from: j */
    private RelativeLayout f33498j;

    /* JADX INFO: renamed from: k */
    private TextView f33499k;

    /* JADX INFO: renamed from: l */
    private TextView f33500l;

    /* JADX INFO: renamed from: m */
    private View f33501m;

    /* JADX INFO: renamed from: n */
    private BNScaleLevelViewPlugin f33502n;

    /* JADX INFO: renamed from: o */
    private boolean f33503o;

    /* JADX INFO: renamed from: p */
    private final C5978b f33504p;

    /* JADX INFO: renamed from: q */
    private C5474o f33505q;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.z$a */
    public class a implements BNScaleLevelViewPlugin.SwitchModeCallback {
        public a() {
        }

        @Override // com.baidu.navisdk.ui.widget.BNScaleLevelViewPlugin.SwitchModeCallback
        public void switchMode(int i10) {
            C6925z.this.m36378h(i10);
        }
    }

    public C6925z(Context context, C5978b c5978b, ViewGroup viewGroup) {
        super(context, viewGroup);
        this.f33497i = null;
        this.f33498j = null;
        this.f33499k = null;
        this.f33500l = null;
        this.f33501m = null;
        this.f33503o = false;
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            this.f33503o = interfaceC4704lM21161k.mo19965Y();
        }
        m36375U();
        m36374T();
        this.f33504p = c5978b;
        if (c5978b != null) {
            this.f33505q = (C5474o) c5978b.m25968b(C5474o.class);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m36374T() {
        this.f33502n = new BNScaleLevelViewPlugin(new a());
    }

    /* JADX INFO: renamed from: U */
    private void m36375U() {
        View view;
        RelativeLayout relativeLayout;
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup != null && this.f33497i == null) {
            View viewFindViewById = viewGroup.findViewById(C4662R.id.bnav_scale_and_logo_layout);
            this.f33497i = viewFindViewById;
            if (viewFindViewById == null) {
                return;
            }
            this.f33498j = (RelativeLayout) this.f34375b.findViewById(C4662R.id.bnav_rg_map_scale_layout);
            this.f33499k = (TextView) this.f34375b.findViewById(C4662R.id.bnav_rg_scale_title);
            this.f33500l = (TextView) this.f34375b.findViewById(C4662R.id.bnav_rg_scale_indicator);
            ImageView imageView = (ImageView) this.f34375b.findViewById(C4662R.id.app_name);
            this.f33501m = this.f34375b.findViewById(C4662R.id.bnav_rg_baidu_map_logo);
            if (imageView != null && C4820j.m21710e()) {
                imageView.setVisibility(8);
            }
            if (C7255b0.m38005s() && (relativeLayout = this.f33498j) != null) {
                relativeLayout.setVisibility(8);
            }
            if (C6813d.m34556K().m34635n() && (view = this.f33497i) != null) {
                view.setVisibility(8);
            }
            mo23857a(C7080b.m37800b());
        }
    }

    /* JADX INFO: renamed from: V */
    private boolean m36376V() {
        C5474o c5474o = this.f33505q;
        return c5474o != null && c5474o.m26565i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m36378h(int i10) {
        m36375U();
        View view = this.f33497i;
        if (view != null) {
            view.setVisibility(0);
        }
        if (i10 != 1 && (C7050b.m37609q() || m36376V())) {
            i10 = 1;
        }
        if (i10 == 1) {
            RelativeLayout relativeLayout = this.f33498j;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            View view2 = this.f33501m;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        View view3 = this.f33501m;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        if (this.f33498j == null || C7255b0.m38005s() || this.f33503o) {
            return;
        }
        this.f33498j.setVisibility(0);
    }

    /* JADX INFO: renamed from: R */
    public void m36379R() {
        m36375U();
        View view = this.f33497i;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: S */
    public void m36380S() {
        int i10;
        String str;
        m36375U();
        int screenWidth = BNMapController.getInstance().getScreenWidth();
        int zoomLevel = BNMapController.getInstance().getZoomLevel();
        double zoomUnitsInMeter = BNMapController.getInstance().getZoomUnitsInMeter();
        int iM40014n = ViewOnKeyListenerC7547l.m40014n(zoomLevel);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("Map", "room updateScale dis=" + iM40014n + " level=" + zoomLevel + " u=" + zoomUnitsInMeter);
        }
        double dCeil = Math.ceil(((double) iM40014n) / zoomUnitsInMeter);
        while (true) {
            i10 = (int) dCeil;
            if (i10 <= screenWidth / 2 || zoomLevel < 4 || zoomLevel > 21) {
                break;
            }
            zoomLevel++;
            iM40014n = ViewOnKeyListenerC7547l.m40014n(zoomLevel);
            dCeil = Math.ceil(((double) iM40014n) / zoomUnitsInMeter);
        }
        if (iM40014n >= 1000) {
            str = (iM40014n / 1000) + JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_kilometer);
        } else {
            str = iM40014n + JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_meter);
        }
        TextView textView = this.f33499k;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.f33500l;
        if (textView2 != null) {
            textView2.setWidth(i10 + 4);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        TextView textView = this.f33499k;
        if (textView != null) {
            textView.setTextColor(z10 ? -13223362 : -1052432);
        }
        TextView textView2 = this.f33500l;
        if (textView2 != null) {
            textView2.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_drawable_rg_ic_scale_indicator));
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        BNScaleLevelViewPlugin bNScaleLevelViewPlugin = this.f33502n;
        if (bNScaleLevelViewPlugin != null) {
            bNScaleLevelViewPlugin.release();
            this.f33502n = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m36381e(int i10) {
        m36378h(i10);
    }

    /* JADX INFO: renamed from: f */
    public void m36382f(int i10) {
        BNScaleLevelViewPlugin bNScaleLevelViewPlugin;
        if ((RGFSMTable.FsmState.NearbySearch.equalsIgnoreCase(RouteGuideFSM.getInstance().getCurrentState()) || RGFSMTable.FsmState.DynamicLayer.equalsIgnoreCase(RouteGuideFSM.getInstance().getCurrentState())) && (bNScaleLevelViewPlugin = this.f33502n) != null) {
            bNScaleLevelViewPlugin.switchScaleViewMode(i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m36383g(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMScaleLevelLogoView", "setMarginLeft: " + i10);
        }
        View view = this.f33497i;
        if (view == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null || marginLayoutParams.leftMargin == i10) {
            return;
        }
        marginLayoutParams.leftMargin = i10;
        this.f33497i.requestLayout();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        this.f33497i = null;
        m36375U();
    }
}
