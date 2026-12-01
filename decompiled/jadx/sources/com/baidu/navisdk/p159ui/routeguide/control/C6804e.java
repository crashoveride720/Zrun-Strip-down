package com.baidu.navisdk.p159ui.routeguide.control;

import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4690f;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4720h;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6858c;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.pronavi.icar.p140ui.fragment.RGICarFragmentAdapterComponent;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C6804e implements InterfaceC5233a, InterfaceC4690f {
    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4690f
    /* JADX INFO: renamed from: a */
    public boolean mo21179a(String str, String str2, String str3) {
        boolean zMo21259a;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RG3DCarLogoPanelControl", "onClickChangeCarLogo(), filePath = " + str + " configName = " + str2 + " name = " + str3);
        }
        if (!C6784b.m34170h0()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RG3DCarLogoPanelControl", "onClickChangeCarLogo isNaviBegin: false ");
            }
            return false;
        }
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        InterfaceC4720h interfaceC4720hM37249e = c7008cM34236m != null ? c7008cM34236m.m37249e() : null;
        if (interfaceC4720hM37249e != null) {
            zMo21259a = interfaceC4720hM37249e.mo21259a(str, str2);
        } else {
            zMo21259a = BNMapController.getInstance().set3DCarLogoToMap(str, str2);
            if (zMo21259a) {
                C5254j.m24998g().m25003a(true);
                C6851a.m35113X1().m35306j(0);
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RG3DCarLogoPanelControl", "onClickChangeCarLogo result:" + zMo21259a);
        }
        if (zMo21259a) {
            TipTool.onCreateToastDialog(C6784b.m34169g0().m34226e(), JarUtils.getResources().getString(C4662R.string.nsdk_3d_car_logo_used, str3));
        }
        return zMo21259a;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4690f
    /* JADX INFO: renamed from: b */
    public void mo21180b() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RG3DCarLogoPanelControl", "onClickMore: ");
        }
        m34429b(false);
        C6784b.m34169g0().m34221c(false);
        C6784b.m34169g0().m34237n().m21322c(RGICarFragmentAdapterComponent.f27328u.m27547d());
    }

    /* JADX INFO: renamed from: c */
    public void m34430c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RG3DCarLogoPanelControl", "onClickCarLogo: " + C5044f.m23195c().f24150s.f24252d + SystemInfoUtil.COMMA + EnumC4802b.FUNC_CLICK_CARLOGO.m21675b());
        }
        if (C5044f.m23195c().f24150s.f24252d && EnumC4802b.FUNC_CLICK_CARLOGO.m21675b()) {
            if (RouteGuideFSM.getInstance().getCurrentState().equals(RGFSMTable.FsmState.EnlargeRoadmap)) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RG3DCarLogoPanelControl", "onClickCarLogo is RGFSMTable.FsmState.EnlargeRoadmap");
                    return;
                }
                return;
            }
            if (C6823s.m34780f0().m34932n(127)) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RG3DCarLogoPanelControl", "showPanel: is show TYPE_3D_CAR_LOGO_RECOMMEND");
                    return;
                }
                return;
            }
            if (RouteGuideFSM.getInstance().getCurrentState().equals(RGFSMTable.FsmState.ArriveDest)) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RG3DCarLogoPanelControl", "onClickCarLogo is RGFSMTable.FsmState.ArriveDest");
                    return;
                }
                return;
            }
            if (C6813d.m34556K().m34634m()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RG3DCarLogoPanelControl", "onClickCarLogo isIndoorParkState");
                }
            } else if (C4338e.m19198E().m19259t()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RG3DCarLogoPanelControl", "onClickCarLogo isXDWakeUp");
                }
            } else {
                C4338e.m19198E().m19219a(1);
                C6823s.m34780f0().m34939s();
                C6815k.m34664g().m34667a(new C6858c(this));
                C7411b.m39083r().m39087a("b.f.3", "0", null, null);
            }
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
    }

    /* JADX INFO: renamed from: b */
    private void m34429b(boolean z10) {
        AbstractC6874h abstractC6874hM34665a = C6815k.m34664g().m34665a(1006);
        if (z10 && (abstractC6874hM34665a instanceof C6858c)) {
            ((C6858c) abstractC6874hM34665a).m35509p();
        } else {
            C6815k.m34664g().m34669b(1006);
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4690f
    /* JADX INFO: renamed from: a */
    public void mo21177a(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RG3DCarLogoPanelControl", "onClickCancel: " + z10);
        }
        m34429b(z10);
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4690f
    /* JADX INFO: renamed from: a */
    public boolean mo21178a() {
        return C7080b.m37800b();
    }
}
