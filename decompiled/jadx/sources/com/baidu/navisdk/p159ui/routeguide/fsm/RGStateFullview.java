package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.graphics.Rect;
import android.os.Bundle;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.locationshare.InterfaceC4706a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.jmode.p145vm.C5739a;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.nplatform.comapi.map.C7549n;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateFullview extends RGGlassState {
    private static final String TAG = "RGStateFullview";

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void enter() {
        super.enter();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void excute(Bundle bundle) {
        C5739a c5739a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "excute by reflection");
        }
        C6936g.m36525g().m36532b(true);
        C5978b uiContext = getUiContext();
        if (uiContext != null && C6784b.m34169g0().m34179I()) {
            if (!RGFSMTable.FsmState.DynamicLayer.equals(bundle != null ? bundle.getString("destState", "") : null) && (c5739a = (C5739a) uiContext.mo25969c(C5739a.class)) != null) {
                c5739a.m27971d().postValue(Boolean.TRUE);
            }
        }
        super.excute(bundle);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void exit() {
        super.exit();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionLayers() {
        boolean z10;
        BNRouteGuider.getInstance().setBrowseStatus(RouteGuideFSM.getInstance().isBrowseState());
        boolean z11 = true;
        if (C6784b.m34169g0().m34181K()) {
            Bundle bundle = this.enterParams;
            boolean z12 = false;
            if (bundle != null) {
                z10 = !bundle.containsKey("key_type_show_views");
                z12 = this.enterParams.getBoolean("key_type_is_talos", false);
            } else {
                z10 = true;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "onActionLayers: " + z12 + SystemInfoUtil.COMMA + RouteGuideFSM.getInstance().getCurrentState());
            }
            if (z12 || RouteGuideFSM.getInstance().isEqualCurrentState(RGFSMTable.FsmState.NearbySearch)) {
                BNRoutePlaner.getInstance().m20364o(2);
            } else {
                BNRoutePlaner.getInstance().m20364o(1);
            }
            z11 = z10;
        }
        C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
        if (c5758aM34233j == null || !((C5474o) c5758aM34233j.m25951b(C5474o.class)).m26561e()) {
            return;
        }
        c5758aM34233j.m20786j().m19141e("RGMultiMapStateService").m19123a(524290).m19124a((Object) "fullView").m19131b(Boolean.valueOf(z11)).m19126a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionMapStatus() {
        int iM35362x;
        int iM31101e;
        int iDip2px;
        int iDip2px2;
        int iM23694d;
        int iDip2px3;
        int i10;
        if (!C6936g.m36525g().m36534d()) {
            BNRouteGuider.getInstance().setFullViewState(true);
            C4751a.m21395a().m21396d(new C7549n(true));
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "onActionMapStatus SetFullViewState true");
            }
        }
        if (C6936g.m36525g().m36530a()) {
            C6803d.m34416j().m34419a(RouteGuideFSM.getInstance().isBrowseState());
            C6378a c6378a = C6378a.f29433a;
            int iM31099d = c6378a.m31099d();
            if (1 == C5255k.f25691a) {
                iM23694d = (C6828x.m34987a().m35366y0() || C6828x.m34987a().m35184N0() || C7050b.m37611s()) ? C5121a.m23683e().m23694d() : ScreenUtil.getInstance().dip2px(52);
                iM35362x = 10;
                iM31101e = c6378a.m31101e() - 10;
                if (C6954y.m36851z().f33846a) {
                    iDip2px3 = ScreenUtil.getInstance().dip2px(138);
                } else if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getTopState())) {
                    iM23694d += ScreenUtil.getInstance().dip2px(60);
                    iDip2px3 = ScreenUtil.getInstance().dip2px(160);
                } else {
                    iDip2px3 = ScreenUtil.getInstance().dip2px(72);
                }
                iDip2px2 = iM31099d - iDip2px3;
                if (!C4820j.m21710e()) {
                    int[] professionalNaviRouteMargin = BNSettingManager.getProfessionalNaviRouteMargin();
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e("RGStateFullView", "left = " + professionalNaviRouteMargin[0] + ", top = " + professionalNaviRouteMargin[1] + ", right = " + professionalNaviRouteMargin[2] + ", bottom = " + professionalNaviRouteMargin[3]);
                    }
                    int i11 = professionalNaviRouteMargin[0];
                    if (i11 != 0 && (i10 = professionalNaviRouteMargin[1]) != 0 && professionalNaviRouteMargin[2] != 0 && professionalNaviRouteMargin[3] != 0) {
                        iM31101e = c6378a.m31101e() - professionalNaviRouteMargin[2];
                        iDip2px2 = iM31099d - (C6954y.m36851z().f33846a ? professionalNaviRouteMargin[3] + ScreenUtil.getInstance().dip2px(60) : professionalNaviRouteMargin[3]);
                        iM35362x = i11;
                        iM23694d = i10;
                    }
                }
            } else {
                iM35362x = C6828x.m34987a().m35362x();
                iM31101e = iM31099d - 10;
                int iM31101e2 = c6378a.m31101e();
                if (C6954y.m36851z().f33846a) {
                    iDip2px = ScreenUtil.getInstance().dip2px(138);
                } else {
                    iDip2px = RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getTopState()) ? ScreenUtil.getInstance().dip2px(160) : ScreenUtil.getInstance().dip2px(72);
                }
                iDip2px2 = iM31101e2 - iDip2px;
                iM23694d = 20;
            }
            Rect rect = new Rect(iM35362x, iM23694d, iM31101e, iDip2px2);
            boolean z10 = 1 == C5255k.f25691a;
            if (!C5415a.m26041k().m26058h() || C5415a.m26041k().m26057g() > 0) {
                BNMapController.getInstance().zoomToFullView(rect, z10, iM31099d, c6378a.m31101e(), C6936g.m36525g().f33636a);
            }
        }
        C6936g.m36525g().f33636a = true;
        C5978b uiContext = getUiContext();
        if (uiContext != null) {
            uiContext.m20786j().m19141e("RGParkingLotListComponent").m19123a(7).m19126a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionNaviEngine() {
        C6818n.m34704f().m34713b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.fsm.RGGlassState, com.baidu.navisdk.p159ui.routeguide.fsm.RGState
    public void onActionUI() {
        ProNaviStatItem.m38884L().m38894C();
        C6936g.m36525g().m36526a(3);
        C6828x.m34987a().m35248b();
        InterfaceC4706a interfaceC4706aM21159i = C4678c.m21147p().m21159i();
        if (interfaceC4706aM21159i != null) {
            interfaceC4706aM21159i.m21239h();
        }
    }
}
