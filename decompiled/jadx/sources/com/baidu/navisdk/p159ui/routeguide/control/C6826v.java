package com.baidu.navisdk.p159ui.routeguide.control;

import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.module.pronavi.model.C5248d;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.MapItem;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.v */
/* JADX INFO: loaded from: classes3.dex */
public class C6826v implements InterfaceC5233a, InterfaceC4726k {

    /* JADX INFO: renamed from: a */
    private C6825u f32418a;

    /* JADX INFO: renamed from: b */
    private C6825u.d f32419b;

    /* JADX INFO: renamed from: c */
    private C5248d f32420c;

    /* JADX INFO: renamed from: d */
    private C5978b f32421d = C6784b.m34169g0().m34245v();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.v$a */
    public class a implements C6825u.d {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.control.C6825u.d
        /* JADX INFO: renamed from: a */
        public void mo34977a() {
            C6828x.m34987a().m35248b();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.control.C6825u.d
        /* JADX INFO: renamed from: b */
        public void mo34978b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.control.C6825u.d
        /* JADX INFO: renamed from: c */
        public void mo34979c() {
            C6826v.this.mo21327c();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m34980b(C5248d c5248d) {
        if (C6828x.m34987a().m35187O0()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (!enumC7268i.m38120d()) {
                return false;
            }
            enumC7268i.m38122e("RGRoadConditionControl", "clickAvoidJam isVdrGuide()");
            return false;
        }
        if (this.f32418a == null) {
            this.f32418a = new C6825u();
        }
        m34982e();
        this.f32418a.m34974a(this.f32419b);
        return this.f32418a.m34975a(c5248d);
    }

    /* JADX INFO: renamed from: c */
    private boolean m34981c(C5248d c5248d) {
        C6823s.m34780f0().m34939s();
        Bundle bundle = new Bundle();
        bundle.putInt(MapParams.PanoramaKeys.EVENT_TYPE, c5248d.f25594b);
        bundle.putInt("onroute", 1);
        bundle.putInt("source", 16);
        bundle.putInt(MapItem.KEY_JAM_INDEX, c5248d.f25600h);
        bundle.putInt("jamVersion", c5248d.f25601i);
        bundle.putString("routeMD5", c5248d.f25602j);
        bundle.putInt("page", 1);
        bundle.putInt("ridx", 0);
        bundle.putBoolean("isZoomBaseMap", false);
        bundle.putBoolean("isHighlightedState", false);
        C6784b.m34169g0().m34209a(c5248d.f25593a, true, bundle);
        C7411b.m39083r().m39086a("3.16.3", String.valueOf(c5248d.f25595c), String.valueOf(c5248d.f25594b));
        return true;
    }

    /* JADX INFO: renamed from: e */
    private void m34982e() {
        if (this.f32419b != null) {
            return;
        }
        this.f32419b = new a();
    }

    /* JADX INFO: renamed from: f */
    private boolean m34983f() {
        if (!BNSettingManager.isRoadConditionAllowClick()) {
            return false;
        }
        if (C7255b0.m38005s()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadConditionControl", "isAllowShowPanel: isMockGuide");
            }
            return false;
        }
        if (C6813d.m34556K().m34634m()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGRoadConditionControl", "isAllowShowPanel:isIndoorParkState ");
            }
            return false;
        }
        if (!C6784b.m34169g0().m34171A() && !C6929b0.m36405D().f33557r) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGRoadConditionControl", "isAllowShowPanel hasCalcRouteOk -- > false ,  cannot updateData!");
            }
            return false;
        }
        if (C6929b0.m36405D().m36456y() && !C6929b0.m36405D().m36445n()) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGRoadConditionControl", "isAllowShowPanel Yawing now! cannot updateData!");
            }
            return false;
        }
        if (RGFSMTable.FsmState.EnlargeRoadmap.equals(RouteGuideFSM.getInstance().getTopState())) {
            EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e("RGRoadConditionControl", "isAllowShowPanel: EnlargeRoadmap");
            }
            return false;
        }
        C5978b c5978b = this.f32421d;
        if (c5978b == null || !c5978b.m29106a0()) {
            return true;
        }
        EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
        if (enumC7268i6.m38120d()) {
            enumC7268i6.m38122e("RGRoadConditionControl", "isAllowShowPanel: isShowEnlargeRoadMap");
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private boolean m34984g() {
        C5978b c5978b = this.f32421d;
        C5612w c5612w = c5978b != null ? (C5612w) c5978b.mo25969c(C5612w.class) : null;
        return (c5612w != null ? c5612w.m27363f() : BNCommSettingManager.getInstance().getIsShowMapSwitch()) == 1;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k
    /* JADX INFO: renamed from: a */
    public boolean mo21325a(C5248d c5248d) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionControl", "handleClickJamIcon: " + c5248d);
        }
        if (c5248d == null || !c5248d.m24844c()) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGRoadConditionControl", "handleClickJamIcon: jamModel == null");
            }
            C7411b.m39083r().mo21702a("3.16.4", "0");
            return false;
        }
        if (!m34983f()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGRoadConditionControl", "handleClickJamIcon not allow show panel");
            }
            C7411b.m39083r().mo21702a("3.16.4", "1");
            return false;
        }
        if (c5248d.f25606n) {
            boolean zM34980b = m34980b(c5248d);
            C7411b.m39083r().m39087a("3.16.2", "0", String.valueOf(c5248d.f25595c), String.valueOf(c5248d.f25594b));
            return zM34980b;
        }
        boolean zM34981c = m34981c(c5248d);
        this.f32420c = c5248d;
        return zM34981c;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k
    /* JADX INFO: renamed from: d */
    public void mo21328d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionControl", "showBigLabel: " + BNavigatorLogic.f33983z0 + ", " + this.f32420c);
        }
        if (BNavigatorLogic.f33983z0 && this.f32420c != null && m34984g()) {
            ((C5612w) this.f32421d.mo25969c(C5612w.class)).m27360a(this.f32420c);
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k
    /* JADX INFO: renamed from: b */
    public void mo21326b() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionControl", "hideAvoidJamPanel: ");
        }
        C6825u c6825u = this.f32418a;
        if (c6825u != null) {
            c6825u.m34972a();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k
    /* JADX INFO: renamed from: c */
    public void mo21327c() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionControl", "resetBigLabel: " + BNavigatorLogic.f33983z0);
        }
        this.f32420c = null;
        if (BNavigatorLogic.f33983z0 && m34984g()) {
            ((C5612w) this.f32421d.mo25969c(C5612w.class)).m27369l();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k
    /* JADX INFO: renamed from: a */
    public void mo21323a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGRoadConditionControl", "handleAvoidJamRouteDisappear: " + i10);
        }
        C6825u c6825u = this.f32418a;
        if (c6825u != null) {
            c6825u.m34973a(i10);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4726k
    /* JADX INFO: renamed from: a */
    public boolean mo21324a() {
        C6825u c6825u = this.f32418a;
        return c6825u != null && c6825u.m34976b();
    }
}
