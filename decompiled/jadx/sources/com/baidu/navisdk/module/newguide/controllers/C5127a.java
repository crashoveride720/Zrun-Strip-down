package com.baidu.navisdk.module.newguide.controllers;

import android.content.SharedPreferences;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pronavi.logic.service.currentroad.RGCurRoadService;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.controllers.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5127a implements InterfaceC5233a {

    /* JADX INFO: renamed from: a */
    private InterfaceC7030a f24678a;

    /* JADX INFO: renamed from: b */
    private SharedPreferences.OnSharedPreferenceChangeListener f24679b;

    /* JADX INFO: renamed from: c */
    private HashMap<String, Object> f24680c;

    /* JADX INFO: renamed from: f */
    private boolean f24683f;

    /* JADX INFO: renamed from: g */
    private boolean f24684g;

    /* JADX INFO: renamed from: h */
    private boolean f24685h;

    /* JADX INFO: renamed from: i */
    private boolean f24686i;

    /* JADX INFO: renamed from: j */
    private boolean f24687j;

    /* JADX INFO: renamed from: k */
    private boolean f24688k;

    /* JADX INFO: renamed from: d */
    private int f24681d = -1;

    /* JADX INFO: renamed from: e */
    private int f24682e = -1;

    /* JADX INFO: renamed from: l */
    private boolean f24689l = false;

    /* JADX INFO: renamed from: b */
    private void m23755b() {
        InterfaceC7030a interfaceC7030a;
        if (!RouteGuideParams.NavState.NAV_STATE_OPERATE.equals(C6936g.m36525g().m36531b()) || (interfaceC7030a = this.f24678a) == null) {
            return;
        }
        interfaceC7030a.mo37326a(3, 0, 0, null);
    }

    /* JADX INFO: renamed from: a */
    public void m23756a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCustomNaviViewControl", "handlerUserSettingChange: " + this.f24689l);
        }
        if (this.f24689l) {
            this.f24689l = false;
            int isShowMapSwitch = BNCommSettingManager.getInstance().getIsShowMapSwitch();
            if (this.f24681d != isShowMapSwitch) {
                C6784b.m34169g0().m34214b(isShowMapSwitch);
                C6828x.m34987a().m35241a(24, 23, 22);
                m23755b();
                if (isShowMapSwitch == 0) {
                    C4505a.m19873a().m19879a(new C4488b("asr_e_c_roadconditon_mapmini"));
                    C7411b.m39083r().m39087a("3.5.p.1", null, null, "1");
                } else {
                    C4505a.m19873a().m19879a(new C4488b("asr_e_c_roadconditon_bar"));
                    C7411b.m39083r().m39087a("3.5.p.2", null, null, "1");
                }
            }
            int simpleGuideMode = BNCommSettingManager.getInstance().getSimpleGuideMode();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGCustomNaviViewControl", "handlerUserSettingChange:mSimpleGuideMode " + this.f24682e + ",mode: " + simpleGuideMode + ",isEnable: " + EnumC4802b.FUNC_SIMPLE_GUIDE_MODE.m21675b());
            }
            if (this.f24682e != simpleGuideMode && EnumC4802b.FUNC_SIMPLE_GUIDE_MODE.m21675b()) {
                C6828x.m34987a().m35179L1();
                m23755b();
                BNMapController.getInstance().setSimpleModeGuide(simpleGuideMode == 1);
                C6821q.m34723c().m34730b();
                C7411b.m39083r().m39087a("3.5.k", simpleGuideMode == 1 ? "0" : "1", null, null);
                if (simpleGuideMode == 0) {
                    C4505a.m19873a().m19879a(new C4488b("asr_e_c_standard_mode"));
                } else {
                    C4505a.m19873a().m19879a(new C4488b("asr_e_c_simple_mode"));
                }
            }
            boolean prefRealEnlargementNavi = BNCommSettingManager.getInstance().getPrefRealEnlargementNavi();
            if (this.f24683f != prefRealEnlargementNavi) {
                BNRouteGuider.getInstance().enableExpandmapDownload(prefRealEnlargementNavi);
            }
            boolean zIsShowSpeedClock = BNCommSettingManager.getInstance().isShowSpeedClock();
            if (this.f24685h != zIsShowSpeedClock) {
                if (zIsShowSpeedClock && C5254j.m24998g().m25009d()) {
                    C6851a.m35113X1().m35306j(0);
                } else {
                    C6851a.m35113X1().m35306j(8);
                }
            }
            boolean zIsShowHighSpeedPanel = BNCommSettingManager.getInstance().isShowHighSpeedPanel();
            if (C6784b.m34169g0().m34233j() != null) {
                C6784b.m34169g0().m34233j().m20786j().m19141e("RGSettingsService").m19123a(528386).m19124a(Boolean.valueOf(!zIsShowHighSpeedPanel)).m19126a();
            }
            boolean zIsShowCurrentRoad = BNCommSettingManager.getInstance().isShowCurrentRoad();
            if (zIsShowCurrentRoad != this.f24686i) {
                C6784b.m34169g0().m34233j().m20786j().m19141e(RGCurRoadService.f27835r).m19123a(zIsShowCurrentRoad ? 11111 : 22222).m19126a();
            }
            boolean showCarLogoToEnd = BNCommSettingManager.getInstance().getShowCarLogoToEnd();
            if (this.f24688k != showCarLogoToEnd) {
                BNMapController.getInstance().setRedLineRender(showCarLogoToEnd);
            }
            boolean zIsShowCarDirCompass = BNCommSettingManager.getInstance().isShowCarDirCompass();
            if (this.f24687j != zIsShowCarDirCompass) {
                BNMapController.getInstance().setCompassVisible(zIsShowCarDirCompass);
            }
            boolean zIsShowLaneLine = BNCommSettingManager.getInstance().isShowLaneLine();
            if (zIsShowLaneLine != this.f24684g) {
                if (!zIsShowLaneLine) {
                    C6828x.m34987a().m35268c(false);
                } else if (C6828x.m34987a().m35160F0()) {
                    C6828x.m34987a().m35268c(true);
                }
            }
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = this.f24679b;
        if (onSharedPreferenceChangeListener != null) {
            BNSettingManager.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            this.f24679b = null;
        }
        HashMap<String, Object> map = this.f24680c;
        if (map == null || map.isEmpty()) {
            return;
        }
        this.f24680c.clear();
        this.f24680c = null;
    }

    /* JADX INFO: renamed from: a */
    public void m23757a(InterfaceC7030a interfaceC7030a) {
        this.f24678a = interfaceC7030a;
        this.f24689l = true;
        this.f24681d = BNCommSettingManager.getInstance().getIsShowMapSwitch();
        this.f24682e = BNCommSettingManager.getInstance().getSimpleGuideMode();
        this.f24683f = BNCommSettingManager.getInstance().getPrefRealEnlargementNavi();
        this.f24684g = BNCommSettingManager.getInstance().isShowLaneLine();
        this.f24685h = BNCommSettingManager.getInstance().isShowSpeedClock();
        BNCommSettingManager.getInstance().isShowHighSpeedPanel();
        this.f24686i = BNCommSettingManager.getInstance().isShowCurrentRoad();
        this.f24687j = BNCommSettingManager.getInstance().isShowCarDirCompass();
        this.f24688k = BNCommSettingManager.getInstance().getShowCarLogoToEnd();
        BNCommSettingManager.getInstance().isShowXiaoDu();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCustomNaviViewControl", "loadCurrentSetting: " + this.f24682e);
        }
    }
}
