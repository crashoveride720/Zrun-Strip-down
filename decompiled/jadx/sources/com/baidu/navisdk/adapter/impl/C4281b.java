package com.baidu.navisdk.adapter.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.C4815i;
import com.baidu.navisdk.adapter.IBNOuterSettingManager;
import com.baidu.navisdk.adapter.IBNOuterSettingParams;
import com.baidu.navisdk.adapter.impl.base.BNaviAuthManager;
import com.baidu.navisdk.adapter.struct.BNChargingPreferInfo;
import com.baidu.navisdk.adapter.struct.BNMotorInfo;
import com.baidu.navisdk.adapter.struct.BNTruckInfo;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.module.motorbike.logic.calcroute.C5110a;
import com.baidu.navisdk.module.motorbike.preferences.C5114a;
import com.baidu.navisdk.module.routepreference.C5265d;
import com.baidu.navisdk.module.routepreference.C5270h;
import com.baidu.navisdk.module.trucknavi.logic.calcroute.C5348a;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import com.baidu.navisdk.module.trucknavi.preferences.C5352a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.C6799c;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4281b implements IBNOuterSettingManager {

    /* JADX INFO: renamed from: a */
    private static b f21064a;

    /* JADX INFO: renamed from: b */
    private static d f21065b;

    /* JADX INFO: renamed from: c */
    private static e f21066c;

    /* JADX INFO: renamed from: d */
    private static c f21067d;

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.b$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f21068a;

        static {
            int[] iArr = new int[IBNOuterSettingParams.BNavSettingItem.values().length];
            f21068a = iArr;
            try {
                iArr[IBNOuterSettingParams.BNavSettingItem.FUNC_NAVI_ANGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21068a[IBNOuterSettingParams.BNavSettingItem.FUNC_DAY_NIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21068a[IBNOuterSettingParams.BNavSettingItem.FUNC_NAVI_SCALE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21068a[IBNOuterSettingParams.BNavSettingItem.FUNC_VOICE_SELECTOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21068a[IBNOuterSettingParams.BNavSettingItem.FUNC_DIY_SPEAK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21068a[IBNOuterSettingParams.BNavSettingItem.FUNC_ROUTE_PREFER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21068a[IBNOuterSettingParams.BNavSettingItem.FUNC_GROUP_SHORTCUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21068a[IBNOuterSettingParams.BNavSettingItem.FUNC_ROAD_CONDITION_SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21068a[IBNOuterSettingParams.BNavSettingItem.FUNC_BLUETOOTH_SOUND.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21068a[IBNOuterSettingParams.BNavSettingItem.FUNC_HD_NAVI_SETTING_ITEM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.b$c */
    public static class c implements IBNOuterSettingManager.IBNLightNaviSetting {
        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNLightNaviSetting
        public boolean isLightQuite() {
            C4815i.m21698b().m21701a("BNLightNaviSetting -> isLightQuite");
            return BNSettingManager.isLightQuietEnabled();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNLightNaviSetting
        public void setCarIconOffsetForLightNavi(int i10, int i11) {
            C4815i.m21698b().m21701a("BNLightNaviSetting -> setCarIconOffsetForLightNavi");
            C6799c.m34298f().m34300a(i10, i11);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNLightNaviSetting
        public void setLightQuiet(boolean z10) {
            C4815i.m21698b().m21701a("BNLightNaviSetting -> setLightQuiet");
            if (!C5098a.m23421a()) {
                LogUtil.out("BNOuterSettingManager", "setLightQuiet --> init is failed.");
                return;
            }
            BNSettingManager.setLightQuiet(z10);
            if (z10) {
                BNRouteGuider.getInstance().setVoiceMode(2);
            } else {
                BNRouteGuider.getInstance().setVoiceMode(3);
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNLightNaviSetting
        public void setRouteMargin(int i10, int i11, int i12, int i13) {
            C4815i.m21698b().m21701a("BNLightNaviSetting -> setRouteMargin");
            if (!C5098a.m23421a()) {
                LogUtil.out("BNOuterSettingManager", "setRouteMargin --> init is failed.");
                return;
            }
            BNSettingManager.setLightNaviRouteMargin(i10, i11, i12, i13);
            int screenHeight = BNMapController.getInstance().getScreenHeight() - i13;
            BNMapController.getInstance().setMapShowScreenRect(i10, i11, BNMapController.getInstance().getScreenWidth() - i12, screenHeight);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.b$d */
    public static class d implements IBNOuterSettingManager.IBNProfessionalNaviSetting {

        /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.b$d$a */
        public class a extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f21069a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ int f21070b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, int i10, int i11) {
                super(str, str2);
                this.f21069a = i10;
                this.f21070b = i11;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                if (d.this.getGuideViewMode(this.f21069a) == 1) {
                    RouteGuideFSM.getInstance().cacheBackMapState(RGFSMTable.FsmState.North2D);
                } else if (d.this.getGuideViewMode(this.f21069a) == 2) {
                    RouteGuideFSM.getInstance().cacheBackMapState(RGFSMTable.FsmState.Car3D);
                }
                BNCommSettingManager.getInstance().setMapMode(this.f21070b);
                C6784b.m34169g0().m34244u().m37277n();
                return null;
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void enableBottomBarOpen(boolean z10) {
            C4815i.m21698b().m21701a("enableBottomBarOpen");
            BNSettingManager.enableBottomBarOpen(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void enableMoreSettings(boolean z10) {
            EnumC4802b.FUNC_SETTING_MORE.m21674b(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void enableReceiveVoiceOnCalling(boolean z10) {
            EnumC4802b.FUNC_RECEIVE_VOICE_ON_CALLING.m21673a(false);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void enableRouteSearch(boolean z10) {
            EnumC4802b.FUNC_SETTING_ROUTE_SEARCH.m21674b(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void enableRouteSort(boolean z10) {
            EnumC4802b.FUNC_SETTING_ROUTE_SORT.m21674b(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public int getDayNightMode(int i10) {
            C4815i.m21698b().m21701a("getDayNightMode");
            if (i10 == 2) {
                return C5114a.m23500p0().m23605p();
            }
            return i10 == 3 ? C5352a.m25551m0().m25647o() : BNSettingManager.getNaviDayAndNightMode();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public int getFullViewMode(int i10) {
            C4815i.m21698b().m21701a("getFullViewMode");
            if (i10 == 2) {
                return C5114a.m23500p0().m23590l();
            }
            return i10 == 3 ? C5352a.m25551m0().m25638l() : BNSettingManager.getIsShowMapSwitch();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public int getGuideViewMode(int i10) {
            C4815i.m21698b().m21701a("getGuideViewMode");
            return BNCommSettingManager.getInstance().getMapMode();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public int getVoiceMode(int i10) {
            C4815i.m21698b().m21701a("getVoiceMode");
            if (i10 == 2) {
                return C5114a.m23500p0().m23509G();
            }
            return i10 == 3 ? C5352a.m25551m0().m25556D() : BNSettingManager.getVoiceMode();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isAnalogQuitButtonVisible() {
            C4815i.m21698b().m21701a("isAnalogQuitButtonVisible");
            return BNSettingManager.isAnalogQuitButtonVisible();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isAnalogSpeedButtonVisible() {
            C4815i.m21698b().m21701a("isAnalogSpeedButtonVisible");
            return BNSettingManager.isAnalogSpeedButtonVisible();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isAnalogSwitchButtonVisible() {
            C4815i.m21698b().m21701a("isAnalogSwitchButtonVisible");
            return BNSettingManager.isAnalogSwitchButtonVisible();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isAutoQuitWhenArrived() {
            C4815i.m21698b().m21701a("isAutoQuitWhenArrived");
            return BNSettingManager.isAutoQuitWhenArrived();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isAutoScale(int i10) {
            C4815i.m21698b().m21701a("isAutoScale");
            if (i10 == 2) {
                return C5114a.m23500p0().m23510H();
            }
            return i10 == 3 ? C5352a.m25551m0().m25557E() : BNSettingManager.isAutoLevelMode();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isAvoidanceNotificationVisible() {
            C4815i.m21698b().m21701a("isAvoidanceNotificationVisible");
            return BNSettingManager.isAvoidanceNotificationVisible();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isAvoidanceReminderVisible() {
            C4815i.m21698b().m21701a("isAvoidanceReminderVisible");
            return BNSettingManager.isAvoidanceReminderVisible();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isBottomBarOpen() {
            C4815i.m21698b().m21701a("isBottomBarOpen");
            return BNSettingManager.isBottomBarOpen();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isHighwayEnable() {
            C4815i.m21698b().m21701a("isHighwayEnable");
            return BNCommSettingManager.getInstance().isShowHighSpeedPanel();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isLaneLineEnable() {
            C4815i.m21698b().m21701a("isLaneLineEnable");
            return BNCommSettingManager.getInstance().isShowLaneLine();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isMeasurementEnable() {
            C4815i.m21698b().m21701a("isMeasurementEnable");
            return BNSettingManager.isMeasurementEnable();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isQuitNaviEnable() {
            C4815i.m21698b().m21701a("isQuitNaviEnable");
            return BNSettingManager.isQuitNaviEnable();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isRealRoadConditionOpen(int i10) {
            C4815i.m21698b().m21701a("isRealRoadConditionOpen");
            if (i10 == 2) {
                return C5114a.m23500p0().m23525W();
            }
            return i10 == 3 ? C5352a.m25551m0().m25572T() : BNSettingManager.isRoadCondOnOrOff();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isRefreshButtonVisible() {
            C4815i.m21698b().m21701a("isRefreshButtonVisible");
            return BNSettingManager.isRefreshButtonVisible();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isRoadConditionButtonVisible() {
            C4815i.m21698b().m21701a("isRoadConditionButtonVisible");
            return BNSettingManager.isRoadConditionButtonVisible();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isRoadNameEnable() {
            C4815i.m21698b().m21701a("isRoadNameEnable");
            return BNSettingManager.isRoadNameEnable();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isSettingButtonVisible() {
            C4815i.m21698b().m21701a("isSettingButtonVisible");
            return BNSettingManager.isSettingButtonVisible();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isShowCarLogoToEndRedLine(int i10) {
            C4815i.m21698b().m21701a("isShowCarLogoToEndRedLine");
            if (i10 == 2) {
                return C5114a.m23500p0().m23505C();
            }
            return i10 == 3 ? C5352a.m25551m0().m25670x() : BNSettingManager.getShowCarLogoToEnd();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isShowMainAuxiliaryOrBridge() {
            C4815i.m21698b().m21701a("isShowMainAuxiliaryOrBridge");
            return BNSettingManager.isMainAuxiliaryOrBridgeEnable();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isShowRemindDialog() {
            C4815i.m21698b().m21701a("isShowRemindDialog");
            boolean zIsShowRemindDialog = BNSettingManager.isShowRemindDialog();
            LogUtil.out("BNOuterSettingManager", "isShowRemindDialog = " + zIsShowRemindDialog);
            return zIsShowRemindDialog;
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isShowRoadEnlargeView(int i10) {
            C4815i.m21698b().m21701a("isShowRoadEnlargeView");
            if (i10 == 2) {
                return C5114a.m23500p0().m23623w();
            }
            return i10 == 3 ? C5352a.m25551m0().m25660s() : BNSettingManager.getPrefRealEnlargementNavi();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isUseOldSetting() {
            C4815i.m21698b().m21701a("isUseOldSetting");
            return BNSettingManager.isUseOldSetting();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isVoiceButtonVisible() {
            C4815i.m21698b().m21701a("isVoiceButtonVisible");
            return BNSettingManager.isVoiceButtonVisible();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public boolean isZoomButtonVisible() {
            C4815i.m21698b().m21701a("isZoomButtonVisible");
            return BNSettingManager.isZoomButtonVisible();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setAnalogQuitButtonVisible(boolean z10) {
            C4815i.m21698b().m21701a("setAnalogQuitButtonVisible");
            BNSettingManager.setAnalogQuitButtonVisible(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setAnalogSpeedButtonVisible(boolean z10) {
            C4815i.m21698b().m21701a("setAnalogSpeedButtonVisible");
            BNSettingManager.setAnalogSpeedButtonVisible(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setAnalogSwitchButtonVisible(boolean z10) {
            C4815i.m21698b().m21701a("setAnalogSwitchButtonVisible");
            BNSettingManager.setAnalogSwitchButtonVisible(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setAutoScale(boolean z10, int i10) {
            C4815i.m21698b().m21701a("setAutoScale");
            if (!C5098a.m23421a()) {
                LogUtil.out("BNOuterSettingManager", "setAutoScale --> init is failed.");
                return;
            }
            if (i10 == 2) {
                C5114a.m23500p0().m23544b(z10);
            } else if (i10 == 3) {
                C5352a.m25551m0().m25592b(z10);
            } else {
                BNSettingManager.setAutoLevelMode(z10);
            }
            BNMapController.getInstance().getMapController().m40136m(z10);
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo20000f(z10);
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setAvoidanceNotificationVisible(boolean z10) {
            C4815i.m21698b().m21701a("isAvoidanceReminderVisible");
            BNSettingManager.setAvoidanceNotificationVisible(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setAvoidanceReminderVisible(boolean z10) {
            C4815i.m21698b().m21701a("setAvoidanceReminderVisible");
            BNSettingManager.setAvoidanceReminderVisible(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setBottomBarType(int i10) {
            C4815i.m21698b().m21701a("setBottomBarType");
            BNSettingManager.setBottomBarType(i10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setBottomMoreBtnEnable(boolean z10) {
            EnumC4802b.FUNC_SETTING_BOTTOM_BAR.m21674b(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setCarIconOffsetForNavi(int i10, int i11) {
            C4815i.m21698b().m21701a("setCarIconOffsetForNavi");
            BNSettingManager.userSetCarIconOffsetForNavi(i10, i11);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setDayNightMode(int i10, int i11) {
            C4815i.m21698b().m21701a("setDayNightMode");
            if (i11 == 2) {
                C5114a.m23500p0().m23582j(i10);
            } else if (i11 == 3) {
                C5352a.m25551m0().m25630j(i10);
            } else {
                BNSettingManager.setNaviDayAndNightMode(i10);
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setFullViewMarginSize(int i10, int i11, int i12, int i13) {
            C4815i.m21698b().m21701a("setFullViewMarginSize");
            BNSettingManager.setProfessionalNaviRouteMargin(i10, i11, i12, i13);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setFullViewMode(int i10, int i11) {
            C4815i.m21698b().m21701a("setFullViewMode");
            if (i11 == 2) {
                C5114a.m23500p0().m23571g(i10);
            } else if (i11 == 3) {
                C5352a.m25551m0().m25619g(i10);
            } else {
                BNSettingManager.setIsShowMapSwitch(i10);
            }
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo20008j(i10);
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setGuideViewMode(int i10, int i11) {
            C4815i.m21698b().m21701a("setGuideViewMode");
            C7418c.m39119a().mo18732a((AbstractC7421f) new a("setGuideViewMode", null, i11, i10), new C7420e(14, 0));
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setHighwayEnable(boolean z10) {
            C4815i.m21698b().m21701a("setHighwayEnable");
            BNCommSettingManager.getInstance().putIsShowHighSpeedPanel(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setIsAutoQuitWhenArrived(boolean z10) {
            C4815i.m21698b().m21701a("setIsAutoQuitWhenArrived");
            BNSettingManager.setIsAutoQuitWhenArrived(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setLaneLineEnable(boolean z10) {
            C4815i.m21698b().m21701a("setLaneLineEnable");
            BNCommSettingManager.getInstance().putIsShowLaneLine(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setMeasurementEnable(boolean z10) {
            C4815i.m21698b().m21701a("setMeasurementEnable");
            BNSettingManager.setMeasurementEnable(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setQuitNaviEnable(boolean z10) {
            C4815i.m21698b().m21701a("setQuitNaviEnable");
            BNSettingManager.setQuitNaviEnable(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setRealRoadCondition(boolean z10) {
            C4815i.m21698b().m21701a("setRealRoadCondition");
            C6784b.m34169g0().m34238o().mo21284a(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setRefreshButtonVisible(boolean z10) {
            C4815i.m21698b().m21701a("setRefreshButtonVisible");
            BNSettingManager.setRefreshButtonVisible(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setRoadConditionButtonVisible(boolean z10) {
            C4815i.m21698b().m21701a("setRoadConditionButtonVisible");
            BNSettingManager.setRoadConditionButtonVisible(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setRoadConditionUgcEnable(boolean z10, boolean z11) {
            C4815i.m21698b().m21701a("setRoadConditionUgcEnable");
            BNSettingManager.setRoadConditionShowAvoid(z10);
            BNSettingManager.setRoadConditionAllowClick(z11);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setRoadNameEnable(boolean z10) {
            C4815i.m21698b().m21701a("setRoadNameEnable");
            BNSettingManager.setRoadNameEnable(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setSettingButtonVisible(boolean z10) {
            C4815i.m21698b().m21701a("setSettingButtonVisible");
            BNSettingManager.setSettingButtonVisible(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setSettingPageItemVisible(Map<IBNOuterSettingParams.BNavSettingItem, Boolean> map) {
            if (map == null) {
                return;
            }
            C4815i.m21698b().m21701a("setSettingPageItemVisible");
            for (IBNOuterSettingParams.BNavSettingItem bNavSettingItem : map.keySet()) {
                C4281b.m18863b(bNavSettingItem, Boolean.TRUE.equals(map.get(bNavSettingItem)));
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setShowCarLogoToEndRedLine(boolean z10, int i10) {
            C4815i.m21698b().m21701a("setShowCarLogoToEndRedLine");
            if (!C5098a.m23421a()) {
                LogUtil.out("BNOuterSettingManager", "setShowCarLogoToEndRedLine --> init is failed.");
                return;
            }
            if (i10 == 2) {
                C5114a.m23500p0().m23625x(z10);
            } else if (i10 == 3) {
                C5352a.m25551m0().m25666v(z10);
            } else {
                BNSettingManager.setShowCarLogoToEnd(z10);
            }
            BNMapController.getInstance().setRedLineRender(z10);
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo20003h(z10);
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setShowMainAuxiliaryOrBridge(boolean z10) {
            C4815i.m21698b().m21701a("setShowMainAuxiliaryOrBridge");
            BNSettingManager.setMainAuxiliaryOrBridgeEnable(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setShowRemindDialog(boolean z10) {
            C4815i.m21698b().m21701a("setShowRemindDialog");
            LogUtil.out("BNOuterSettingManager", "setShowRemindDialog = " + z10);
            BNSettingManager.setShowRemindDialog(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setShowRoadEnlargeView(boolean z10, int i10) {
            C4815i.m21698b().m21701a("setShowRoadEnlargeView");
            if (i10 == 2) {
                C5114a.m23500p0().m23615s(z10);
            } else if (i10 == 3) {
                C5352a.m25551m0().m25655q(z10);
            } else {
                BNSettingManager.setPrefRealEnlargementNavi(z10);
            }
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo19994d(z10);
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setStartByFullView(boolean z10) {
            C4815i.m21698b().m21701a("setStartByFullView");
            BNSettingManager.enableStartByFullView(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setUgcButtonEnable(boolean z10) {
            C4815i.m21698b().m21701a("setUgcButtonEnable");
            BNSettingManager.setUgcButtonEnable(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setVoiceButtonVisible(boolean z10) {
            C4815i.m21698b().m21701a("setVoiceButtonVisible");
            BNSettingManager.setVoiceButtonVisible(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setVoiceMode(int i10, int i11) {
            C4815i.m21698b().m21701a("setVoiceMode");
            if (i11 == 2) {
                C5114a.m23500p0().m23612r(i10);
            } else if (i11 == 3) {
                C5352a.m25551m0().m25657r(i10);
            } else {
                BNSettingManager.setVoiceMode(i10);
            }
            BNRouteGuider.getInstance().setVoiceMode(i10);
            if (i10 == 0) {
                BNSettingManager.setDiyVoiceMode(1);
            } else if (i10 == 1) {
                BNSettingManager.setDiyVoiceMode(7);
            }
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo19995e(i10);
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setYawSoundEnable(boolean z10) {
            C4815i.m21698b().m21701a("setYawSoundEnable");
            TTSPlayerControl.setYawSoundEnable(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void setZoomButtonVisible(boolean z10) {
            C4815i.m21698b().m21701a("setZoomButtonVisible");
            BNSettingManager.setZoomButtonVisible(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNProfessionalNaviSetting
        public void useOldSetting(boolean z10) {
            C4815i.m21698b().m21701a("useOldSetting");
            BNSettingManager.useOldSetting(z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.b$e */
    public static class e implements IBNOuterSettingManager.IBNRouteResultSetting {

        /* JADX INFO: renamed from: a */
        private Rect f21072a;

        /* JADX INFO: renamed from: a */
        public Rect m18866a() {
            return this.f21072a;
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNRouteResultSetting
        public boolean isRealRoadConditionOpen() {
            C4815i.m21698b().m21701a("BNRouteResultSetting -> isRealRoadConditionOpen");
            return BNSettingManager.isIpoRoadCondOnOrOff();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNRouteResultSetting
        public void setRealRoadCondition(Context context, boolean z10) {
            C4815i.m21698b().m21701a("BNRouteResultSetting -> setRealRoadCondition");
            if (!C5098a.m23421a()) {
                LogUtil.out("BNOuterSettingManager", "setRealRoadCondition --> init is failed.");
                return;
            }
            if (context != null) {
                C7411b.m39083r().m39089b("4.2");
                if (!z10) {
                    BNMapController.getInstance().showTrafficMap(false);
                    BNSettingManager.setIpoRoadCondOnOff(false);
                } else if (C7269i0.m38129a(context).m38137a(SettingParams.Key.NAVI_REAL_HISTORY_ITS, true)) {
                    if (BNSettingManager.isFirstItsOn()) {
                        BNSettingManager.setFirstItsOn(false);
                    }
                    if (C7257c0.m38017d(context)) {
                        BNMapController.getInstance().showTrafficMap(true);
                        BNSettingManager.setIpoRoadCondOnOff(true);
                    }
                }
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNRouteResultSetting
        public void setRouteMargin(int i10, int i11, int i12, int i13) {
            C4815i.m21698b().m21701a("BNRouteResultSetting -> setRouteMargin");
            if (this.f21072a == null) {
                this.f21072a = new Rect();
            }
            Rect rect = this.f21072a;
            rect.left = i10;
            rect.top = i11;
            rect.right = i12;
            rect.bottom = i13;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m18860a() {
        if (f21064a == null) {
            f21064a = new b();
        }
        return f21064a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m18863b(IBNOuterSettingParams.BNavSettingItem bNavSettingItem, boolean z10) {
        switch (a.f21068a[bNavSettingItem.ordinal()]) {
            case 1:
                EnumC4802b.FUNC_NAVI_ANGLE.m21673a(z10);
                break;
            case 2:
                EnumC4802b.FUNC_DAY_NIGHT.m21673a(z10);
                break;
            case 3:
                EnumC4802b.FUNC_NAVI_SCALE.m21673a(z10);
                break;
            case 4:
                EnumC4802b.FUNC_VOICE_SELECTOR.m21673a(z10);
                break;
            case 5:
                EnumC4802b.FUNC_DIY_SPEAK.m21673a(z10);
                break;
            case 6:
                EnumC4802b.FUNC_ROUTE_PREFER.m21673a(z10);
                break;
            case 7:
                EnumC4802b.FUNC_GROUP_SHORTCUT.m21673a(z10);
                break;
            case 8:
                EnumC4802b.FUNC_ROAD_CONDITION_SWITCH.m21673a(z10);
                break;
            case 9:
                EnumC4802b.FUNC_BLUETOOTH_SOUND.m21673a(z10);
                break;
            case 10:
                if (BNaviAuthManager.getInstance().hasHdNaviPermission()) {
                    EnumC4802b.FUNC_HD_NAVI_SETTING_ITEM.m21673a(z10);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public static d m18864c() {
        if (f21065b == null) {
            f21065b = new d();
        }
        return f21065b;
    }

    /* JADX INFO: renamed from: d */
    public static e m18865d() {
        if (f21066c == null) {
            f21066c = new e();
        }
        return f21066c;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.b$b */
    public static class b implements IBNOuterSettingManager.IBNCommonSetting {

        /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.b$b$a */
        public class a extends AbstractC7421f<String, String> {
            public a(b bVar, String str, String str2) {
                super(str, str2);
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                RGRoutePlanFunc rGRoutePlanFunc;
                RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
                if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                    rGRoutePlanFunc.m28226C();
                }
                C6823s.m34780f0().m34862a(false, false, false);
                return null;
            }
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public boolean clearDIYImage(int i10) {
            C4815i.m21698b().m21701a("clearDIYImage");
            if (C5098a.m23421a()) {
                return BNMapController.getInstance().getSDKMapController().m40169a(i10);
            }
            LogUtil.out("BNOuterSettingManager", "clearDIYImage --> init is failed.");
            return false;
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public int getRouteSortMode() {
            C4815i.m21698b().m21701a("getRouteSortMode");
            return C4814h.m21689b();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public boolean isMultiRouteEnable() {
            C4815i.m21698b().m21701a("isMultiRouteEnable");
            return BNSettingManager.isMultiRouteEnable();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public boolean isNodeClick() {
            C4815i.m21698b().m21701a("isNodeClick");
            return BNSettingManager.isNodeClick();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public boolean set3DCarImageToMap(List<Bitmap> list) {
            C4815i.m21698b().m21701a("set3DCarImageToMap");
            if (C5098a.m23421a()) {
                return BNMapController.getInstance().set3DCarToMap(list);
            }
            LogUtil.out("BNOuterSettingManager", "set3DCarImageToMap --> init is failed.");
            return false;
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setCarNum(String str, int i10) {
            C4815i.m21698b().m21701a("setCarNum -> powerType");
            BNSettingManager.setCarPlateToLocal(str);
            BNSettingManager.setCarPowerTypeToLocal(i10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setChargingPreferInfo(BNChargingPreferInfo bNChargingPreferInfo) {
            C4815i.m21698b().m21701a("setChargingPreferInfo");
            C5270h c5270hM25073a = C5270h.m25073a("", BNSettingManager.getLocalChargingPrefer());
            c5270hM25073a.f25744b = bNChargingPreferInfo.getChargeStart();
            c5270hM25073a.f25745c = bNChargingPreferInfo.getChargeEnd();
            c5270hM25073a.f25743a = bNChargingPreferInfo.getMileage();
            ArrayList<Integer> arrayList = new ArrayList<>();
            if (bNChargingPreferInfo.getPileList() != null) {
                for (int i10 = 0; i10 < bNChargingPreferInfo.getPileList().size(); i10++) {
                    arrayList.add(Integer.valueOf(bNChargingPreferInfo.getPileList().get(i10).getValue()));
                }
                c5270hM25073a.f25746d = arrayList;
            }
            BNSettingManager.setLocalChargingPrefer(C5270h.m25074a(c5270hM25073a));
            BNSettingManager.setNewEnergyRemainMileage(bNChargingPreferInfo.getRemainMileage());
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public boolean setDIYImageStatus(boolean z10, int i10) {
            C4815i.m21698b().m21701a("setDIYImageStatus");
            if (C5098a.m23421a()) {
                return BNMapController.getInstance().getSDKMapController().m40172a(z10, i10);
            }
            LogUtil.out("BNOuterSettingManager", "setDIYImageStatus --> init is failed.");
            return false;
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public boolean setDIYImageToMap(Bitmap bitmap, int i10) {
            C4815i.m21698b().m21701a("setDIYImageToMap -> pngBitmap");
            if (C5098a.m23421a() && BNMapController.getInstance().getSDKMapController() != null) {
                return BNMapController.getInstance().getSDKMapController().m40170a(bitmap, i10);
            }
            LogUtil.out("BNOuterSettingManager", "setDIYImageToMap --> init is failed.");
            return false;
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setEnergyDefaultPlate(String str) {
            C4815i.m21698b().m21701a("setEnergyDefaultPlate");
            BNSettingManager.setEnergyDefaultPlate(str);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setForceSwitch(boolean z10) {
            C4815i.m21698b().m21701a("setForceSwitch");
            BNCommSettingManager.getInstance().setForceSwitch(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setMotorInfo(BNMotorInfo bNMotorInfo) {
            C4815i.m21698b().m21701a("setMotorInfo");
            C5114a.m23500p0().m23538a(bNMotorInfo.getPlate(), bNMotorInfo.getPlateType(), bNMotorInfo.getMotorType(), bNMotorInfo.getDisplacement());
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setMultiRouteEnable(boolean z10) {
            C4815i.m21698b().m21701a("setMultiRouteEnable");
            if (!C5098a.m23421a()) {
                LogUtil.out("BNOuterSettingManager", "setMultiRouteEnable --> init is failed.");
                return;
            }
            BNSettingManager.setMultiRouteEnable(z10);
            BNRoutePlaner.getInstance().m20362n(JNIGuidanceControl.getInstance().getSelectRouteIdx());
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setNodeClick(boolean z10) {
            C4815i.m21698b().m21701a("setNodeClick");
            BNSettingManager.setNodeClick(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public boolean setRouteSortMode(int i10) {
            C4815i.m21698b().m21701a("setRouteSortMode");
            LogUtil.out("BNOuterSettingManager", "setRouteSortMode() mode=" + i10);
            if (C6799c.m34298f().m34306e()) {
                LogUtil.out("BNOuterSettingManager", "setRouteSortMode() return for car freedom.");
                return false;
            }
            if ((C5265d.m25064i().m25046e() & 32) != 0) {
                i10 |= 32;
            }
            C4814h.m21684a(i10);
            C5265d.m25064i().m25049f(i10);
            C5348a.m25526i().m25049f(i10);
            C5110a.m23478i().m25049f(i10);
            C6929b0.f33534B = true;
            C6929b0.f33537E = 2;
            C6818n.m34704f().m34715d();
            C7418c.m39119a().mo18732a((AbstractC7421f) new a(this, "setRouteSortMode", null), new C7420e(1, 0));
            return true;
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setTestEnvironment(boolean z10, String str) {
            BNSettingManager.setTestEnvironment(z10, str);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setTruckInfo(BNTruckInfo bNTruckInfo) {
            C4815i.m21698b().m21701a("setTruckInfo");
            String vehicleInfoJsonStr = bNTruckInfo.getVehicleInfoJsonStr();
            if (LogUtil.LOGGABLE) {
                LogUtil.out("BNOuterSettingManager", "setPlateToLocal-> " + vehicleInfoJsonStr);
            }
            ((C5350b) C5350b.m25536f()).m25541a(vehicleInfoJsonStr);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setTruckLimitSwitch(boolean z10) {
            C4815i.m21698b().m21701a("setTruckLimitSwitch");
            C5350b.m25536f().mo25532b(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setTruckWeightLimitSwitch(boolean z10) {
            C4815i.m21698b().m21701a("setTruckWeightLimitSwitch");
            C5350b.m25536f().mo25530a(z10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setViaPointCount(int i10) {
            if (i10 < 4 || i10 > 18) {
                return;
            }
            C4815i.m21698b().m21701a("setViaPointCount");
            BNSettingManager.setViaPointCount(i10);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setYawingUseUserData(int i10) {
            C4815i.m21698b().m21701a("setYawingUseUserData");
            if (!C5098a.m23421a()) {
                LogUtil.out("BNOuterSettingManager", "setYawingUseUserData --> init is failed.");
                return;
            }
            EnumC7268i.OPEN_SDK.m38126f("BNOuterSettingManager", "setYawingUseUserData = " + i10);
            int[] iArr = {i10};
            BNCommSettingManager.getInstance().setYawingUseMode(i10);
            JNIGuidanceControl.getInstance().setMultiRoutePlanUserSetting(BNCommSettingManager.getInstance().getForceSwitch(1), new int[]{1}, new int[]{3}, iArr);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void stopLocationMonitor() {
            C7369k.m38753r().mo38676i();
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public boolean updateLayer(int i10) {
            C4815i.m21698b().m21701a("updateLayer");
            if (C5098a.m23421a()) {
                return BNMapController.getInstance().updateLayer(i10);
            }
            LogUtil.out("BNOuterSettingManager", "updateLayer --> init is failed.");
            return false;
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public void setCarNum(String str) {
            C4815i.m21698b().m21701a("setCarNum");
            BNSettingManager.setCarPlateToLocal(str);
        }

        @Override // com.baidu.navisdk.adapter.IBNOuterSettingManager.IBNCommonSetting
        public boolean setDIYImageToMap(List<Bitmap> list, int[] iArr) {
            C4815i.m21698b().m21701a("setDIYImageToMap -> pngBitmaps");
            if (!C5098a.m23421a()) {
                LogUtil.out("BNOuterSettingManager", "setDIYImageToMap --> init is failed.");
                return false;
            }
            return BNMapController.getInstance().setDIYImageToMap(list, iArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public static c m18862b() {
        if (f21067d == null) {
            f21067d = new c();
        }
        return f21067d;
    }
}
