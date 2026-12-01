package com.baidu.navisdk.comapi.setting;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.motorbike.preferences.C5114a;
import com.baidu.navisdk.module.trucknavi.preferences.C5352a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class BNCommSettingManager {
    private static final String TAG = "BNCommSettingManager";
    private boolean isICar;

    public static final class SingleHolder {
        private static final BNCommSettingManager INSTANCE = new BNCommSettingManager();

        private SingleHolder() {
        }
    }

    private BNCommSettingManager() {
        this.isICar = false;
    }

    private boolean getBoolean(String str, boolean z10) {
        if (isMotor()) {
            return C5114a.m23500p0().m23539a(str, z10);
        }
        return isTruck() ? C5352a.m25551m0().m25587a(str, z10) : BNSettingManager.getBoolean(str, z10);
    }

    public static BNCommSettingManager getInstance() {
        return SingleHolder.INSTANCE;
    }

    private int getInt(String str, int i10) {
        if (isMotor()) {
            return C5114a.m23500p0().m23530a(str, i10);
        }
        return isTruck() ? C5352a.m25551m0().m25580a(str, i10) : BNSettingManager.getInt(str, i10);
    }

    private long getLong(String str, long j10) {
        if (isMotor()) {
            return C5114a.m23500p0().m23532a(str, j10);
        }
        return isTruck() ? C5352a.m25551m0().m25582a(str, j10) : BNSettingManager.getLong(str, j10);
    }

    private String getString(String str, String str2) {
        if (isMotor()) {
            return C5114a.m23500p0().m23533a(str, str2);
        }
        return isTruck() ? C5352a.m25551m0().m25583a(str, str2) : BNSettingManager.getString(str, str2);
    }

    private boolean isMotor() {
        return C5369b.m25766i().mo21371d();
    }

    private boolean isTruck() {
        return C5369b.m25766i().mo21375h();
    }

    private boolean putBoolean(String str, boolean z10) {
        if (isMotor()) {
            return C5114a.m23500p0().m23554c(str, z10);
        }
        return isTruck() ? C5352a.m25551m0().m25602c(str, z10) : BNSettingManager.putBoolean(str, z10);
    }

    private boolean putInt(String str, int i10) {
        if (isMotor()) {
            return C5114a.m23500p0().m23545b(str, i10);
        }
        return isTruck() ? C5352a.m25551m0().m25593b(str, i10) : BNSettingManager.putInt(str, i10);
    }

    private boolean putLong(String str, long j10) {
        if (isMotor()) {
            return C5114a.m23500p0().m23546b(str, j10);
        }
        return isTruck() ? C5352a.m25551m0().m25594b(str, j10) : BNSettingManager.putLong(str, j10);
    }

    private boolean putString(String str, String str2) {
        if (isMotor()) {
            return C5114a.m23500p0().m23547b(str, str2);
        }
        return isTruck() ? C5352a.m25551m0().m25595b(str, str2) : BNSettingManager.putString(str, str2);
    }

    public void addOrientationChangedDialogShow() {
        if (isMotor()) {
            C5114a.m23500p0().m23534a();
        } else if (isTruck()) {
            C5352a.m25551m0().m25584a();
        } else {
            BNSettingManager.addOrientationChangedDialogShow();
        }
    }

    public boolean containsKey(String str) {
        if (isMotor()) {
            return C5114a.m23500p0().m23537a(str);
        }
        return isTruck() ? C5352a.m25551m0().m25586a(str) : BNSettingManager.containsKey(str);
    }

    public boolean deviceSupportPipMode() {
        if (C5032a.m23099b().m23105a("pip_open", true)) {
            try {
                return C4665a.m20958c().m20959a().getPackageManager().hasSystemFeature("android.software.picture_in_picture");
            } catch (Throwable th2) {
                th2.printStackTrace();
                return false;
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("kpkkikkpk", "cloud no");
        }
        return false;
    }

    public int getBluetoothChannelMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23541b();
        }
        return isTruck() ? C5352a.m25551m0().m25589b() : BNSettingManager.getBluetoothChannelMode();
    }

    public String getDataInterventionStrategyLabelByAk(String str) {
        return getString("data_intervention_strategy_label-" + str, "");
    }

    public long getDiyCustomModeValue() {
        if (isMotor()) {
            return C5114a.m23500p0().m23556d();
        }
        return isTruck() ? C5352a.m25551m0().m25604d() : BNSettingManager.getDiyCustomModeValue();
    }

    public int getDiySpeakAutoChangAidCancelCount() {
        if (isMotor()) {
            return C5114a.m23500p0().m23562e();
        }
        return isTruck() ? C5352a.m25551m0().m25610e() : BNSettingManager.getDiySpeakAutoChangAidCancelCount();
    }

    public int getDiySpeakMusicAidCount() {
        if (isMotor()) {
            return C5114a.m23500p0().m23566f();
        }
        return isTruck() ? C5352a.m25551m0().m25614f() : BNSettingManager.getDiySpeakMusicAidCount();
    }

    @Deprecated
    public int getDiyVoiceMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23570g();
        }
        return isTruck() ? C5352a.m25551m0().m25618g() : BNSettingManager.getDiyVoiceMode();
    }

    public boolean getDiyVoiceModeOpen() {
        if (isMotor()) {
            return C5114a.m23500p0().m23576h();
        }
        return isTruck() ? C5352a.m25551m0().m25624h() : BNSettingManager.getDiyVoiceModeOpen();
    }

    public boolean getFirstGuide(String str, boolean z10) {
        if (isMotor()) {
            return C5114a.m23500p0().m23548b(str, z10);
        }
        return isTruck() ? C5352a.m25551m0().m25596b(str, z10) : BNSettingManager.getFirstGuide(str, z10);
    }

    public boolean getFirstVoiceGuide() {
        if (isMotor()) {
            return C5114a.m23500p0().m23580i();
        }
        return isTruck() ? C5352a.m25551m0().m25628i() : BNSettingManager.getFirstVoiceGuide();
    }

    public boolean getFirstVoiceNotifyGuide() {
        if (isMotor()) {
            return C5114a.m23500p0().m23584j();
        }
        return isTruck() ? C5352a.m25551m0().m25632j() : BNSettingManager.getFirstVoiceNotifyGuide();
    }

    public int getFloatMode() {
        if (deviceSupportPipMode() && C4820j.m21710e()) {
            return getInt(SettingParams.Key.RG_FLOAT_MODE, 0);
        }
        return 1;
    }

    public int[] getForceSwitch(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = getInstance().getForceSwitch() ? 1 : 0;
        }
        return iArr;
    }

    public boolean getHasVoiceRecommendClicked() {
        if (isMotor()) {
            return C5114a.m23500p0().m23587k();
        }
        return isTruck() ? C5352a.m25551m0().m25635k() : BNSettingManager.getHasVoiceRecommendClicked();
    }

    public int getHdCloseDialogShowTimes() {
        return getInt(SettingParams.Key.HD_CLOSE_DIALOG_SHOW_TIMES, 0);
    }

    public int getHdScreenMode() {
        if (isMotor() || isTruck()) {
            return -1;
        }
        return BNSettingManager.getHdScreenMode();
    }

    public int getIsShowMapSwitch() {
        if (!C7255b0.m38005s()) {
            if (isMotor()) {
                return C5114a.m23500p0().m23531a(this.isICar);
            }
            return isTruck() ? C5352a.m25551m0().m25581a(this.isICar) : BNSettingManager.getIsShowMapSwitch(this.isICar);
        }
        if (!LogUtil.LOGGABLE) {
            return 1;
        }
        LogUtil.m37974e(TAG, "getIsShowMapSwitch NE_Locate_Mode_RouteDemoGPS");
        return 1;
    }

    public String getJCall() {
        return (isMotor() || isTruck()) ? "" : BNSettingManager.getJCall();
    }

    public int getJStyle() {
        if (isMotor() || isTruck()) {
            return 2;
        }
        return BNSettingManager.getJStyle();
    }

    public String getKeyByVehicle(String str) {
        if (isMotor()) {
            return C5114a.m23500p0().m23542b(str);
        }
        return isTruck() ? C5352a.m25551m0().m25590b(str) : BNSettingManager.getCarKey(str);
    }

    public int getLastQuiteMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23594m();
        }
        return isTruck() ? C5352a.m25551m0().m25641m() : BNSettingManager.getLastQuiteMode();
    }

    public int getMapMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23598n();
        }
        return isTruck() ? C5352a.m25551m0().m25644n() : BNSettingManager.getMapMode();
    }

    public int getNaviDayAndNightMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23605p();
        }
        return isTruck() ? C5352a.m25551m0().m25647o() : BNSettingManager.getNaviDayAndNightMode();
    }

    public int getOrientationChangedDialogShowCount() {
        if (isMotor()) {
            return C5114a.m23500p0().m23608q();
        }
        return isTruck() ? C5352a.m25551m0().m25650p() : BNSettingManager.getOrientationChangedDialogShowCount();
    }

    public int getPlayTTsVoiceMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23618u();
        }
        return isTruck() ? C5352a.m25551m0().m25653q() : BNSettingManager.getPlayTTsVoiceMode();
    }

    public int getPowerSaveMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23620v();
        }
        return isTruck() ? C5352a.m25551m0().m25656r() : BNSettingManager.getPowerSaveMode();
    }

    public boolean getPrefFloatSwitch() {
        if (getFloatMode() == 0) {
            if (!hasPipPermission()) {
                return false;
            }
        } else if (!C4666b.m21057f("android.settings.action.MANAGE_OVERLAY_PERMISSION")) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 30 ? getBoolean(SettingParams.Key.NAVI_PIP_SWITCH, false) : getBoolean(SettingParams.Key.NAVI_PIP_SWITCH, false);
    }

    public boolean getPrefParkSearch() {
        if (isMotor() || isTruck()) {
            return false;
        }
        return BNSettingManager.getPrefParkSearch();
    }

    public boolean getPrefRealEnlargementNavi() {
        if (isMotor()) {
            return C5114a.m23500p0().m23623w();
        }
        return isTruck() ? C5352a.m25551m0().m25660s() : BNSettingManager.getPrefRealEnlargementNavi();
    }

    public int getPrefRoutPlanMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23624x();
        }
        return isTruck() ? C5352a.m25551m0().m25661t() : BNSettingManager.getPrefRoutPlanMode();
    }

    public int getPrefSearchMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23626y();
        }
        return isTruck() ? C5352a.m25551m0().m25663u() : BNSettingManager.getPrefSearchMode();
    }

    public String getProCustomShortcutFun(String str) {
        return getString(SettingParams.Key.NAVI_PRO_SHORTCUT_FUN, str);
    }

    public String getProSettingGroupRank() {
        return getString(SettingParams.Key.NAVI_PRO_SETTING_GROUP_RANK, null);
    }

    public int getRGSettingBubbleShowTimes() {
        return getInt(SettingParams.Key.RG_SETTING_BUBBLE_SHOW_TIMES, 0);
    }

    public int getRouteChargePrefer() {
        int iM25665v;
        if (isMotor()) {
            iM25665v = C5114a.m23500p0().m23628z();
        } else {
            iM25665v = isTruck() ? C5352a.m25551m0().m25665v() : BNSettingManager.getRouteChargePrefer();
        }
        if (C5044f.m23195c().f24105Q.m23136a(iM25665v) == null) {
            return 1;
        }
        return iM25665v;
    }

    @SettingParams.ScreenOrientation
    public int getScreenOrientationMode() {
        return getInt(SettingParams.Key.RG_SCREEN_ORIENTATION, 0);
    }

    public int getServiceAreaTipDisplayCount() {
        if (isMotor()) {
            return C5114a.m23500p0().m23504B();
        }
        return isTruck() ? C5352a.m25551m0().m25667w() : BNSettingManager.getServiceAreaTipDisplayCount();
    }

    public boolean getSettingBoolean(String str, boolean z10) {
        return getBoolean(str, z10);
    }

    public boolean getShowCarLogoToEnd() {
        if (isMotor()) {
            return C5114a.m23500p0().m23505C();
        }
        return isTruck() ? C5352a.m25551m0().m25670x() : BNSettingManager.getShowCarLogoToEnd();
    }

    public int getSimpleGuideMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23506D();
        }
        return isTruck() ? C5352a.m25551m0().m25671y() : BNSettingManager.getSimpleGuideMode();
    }

    public int getUserSetMultiMapState(int i10) {
        return getInt(SettingParams.Key.USER_SET_MULTI_MAP_STATE, i10);
    }

    public String getVdrLowNotificationShowDate() {
        if (isMotor()) {
            return C5114a.m23500p0().m23507E();
        }
        return isTruck() ? C5352a.m25551m0().m25554B() : BNSettingManager.getVdrLowNotificationShowDate();
    }

    public boolean getVectorExpandMapVisible() {
        if (isMotor()) {
            return C5114a.m23500p0().m23508F();
        }
        return isTruck() ? C5352a.m25551m0().m25555C() : BNSettingManager.getVectorExpandMapVisible();
    }

    public int getVehicle() {
        return C5369b.m25766i().mo21370c();
    }

    public int getVoiceMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23509G();
        }
        return isTruck() ? C5352a.m25551m0().m25556D() : BNSettingManager.getVoiceMode();
    }

    public int[] getYawingUseMode(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = getInstance().getYawingUseMode();
        }
        return iArr;
    }

    public boolean hasPipPermission() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        AppOpsManager appOpsManager = (AppOpsManager) contextM20959a.getSystemService("appops");
        return appOpsManager != null && appOpsManager.checkOpNoThrow("android:picture_in_picture", Process.myUid(), contextM20959a.getPackageName()) == 0;
    }

    public boolean isAutoLevelMode() {
        if (isMotor()) {
            return C5114a.m23500p0().m23510H();
        }
        return isTruck() ? C5352a.m25551m0().m25557E() : BNSettingManager.isAutoLevelMode();
    }

    public boolean isBluetoothGuideShowed() {
        if (isMotor()) {
            return C5114a.m23500p0().m23511I();
        }
        return isTruck() ? C5352a.m25551m0().m25558F() : BNSettingManager.isBluetoothGuideShowed();
    }

    public boolean isClickedSettingItemInToolBox() {
        if (isMotor()) {
            return C5114a.m23500p0().m23512J();
        }
        return isTruck() ? C5352a.m25551m0().m25559G() : BNSettingManager.isClickedSettingItemInToolBox();
    }

    public boolean isDayNightGuideHasShowed() {
        if (isMotor()) {
            return C5114a.m23500p0().m23513K();
        }
        return isTruck() ? C5352a.m25551m0().m25560H() : BNSettingManager.isDayNightGuideHasShowed();
    }

    public boolean isDiySpeakAutoChangeInMusic() {
        if (isMotor()) {
            return C5114a.m23500p0().m23514L();
        }
        return isTruck() ? C5352a.m25551m0().m25561I() : BNSettingManager.isDiySpeakAutoChangeInMusic();
    }

    public boolean isDiyVoiceSwitchGuideHasShowed() {
        if (isMotor()) {
            return C5114a.m23500p0().m23515M();
        }
        return isTruck() ? C5352a.m25551m0().m25562J() : BNSettingManager.isDiyVoiceSwitchGuideHasShowed();
    }

    public boolean isFirstItsOn() {
        if (isMotor()) {
            return C5114a.m23500p0().m23516N();
        }
        return isTruck() ? C5352a.m25551m0().m25563K() : BNSettingManager.isFirstItsOn();
    }

    public boolean isHdNaviEnable() {
        return getBoolean(SettingParams.Key.HD_NAVI_ENABLE, C5044f.m23195c().f24096H.f24434b);
    }

    public boolean isLocationShareBtnNeedNewTag() {
        if (isMotor()) {
            return C5114a.m23500p0().m23517O();
        }
        return isTruck() ? C5352a.m25551m0().m25564L() : BNSettingManager.isLocationShareBtnNeedNewTag();
    }

    public boolean isMoreBtnNeedNewTag() {
        if (isMotor()) {
            return C5114a.m23500p0().m23518P();
        }
        return isTruck() ? C5352a.m25551m0().m25565M() : BNSettingManager.isMoreBtnNeedNewTag();
    }

    public boolean isNaviRealHistoryITS() {
        if (isMotor()) {
            return C5114a.m23500p0().m23519Q();
        }
        return isTruck() ? C5352a.m25551m0().m25566N() : BNSettingManager.isNaviRealHistoryITS();
    }

    public boolean isNaviSafeTipsShowed() {
        return BNSettingManager.isNaviSafeTipsShowed();
    }

    public boolean isNormalHdNaviEnable() {
        return getBoolean(SettingParams.Key.NORMAL_HD_NAVI_ENABLE, C5044f.m23195c().f24108T.f24379a);
    }

    public boolean isNormalHdNaviEnableVerifyPanel() {
        return getBoolean(SettingParams.Key.NORMAL_HD_NAVI_VERIFY_PANEL, true);
    }

    public boolean isNoviceMode() {
        if (isMotor() || isTruck()) {
            return false;
        }
        return BNSettingManager.isNoviceMode();
    }

    public boolean isOrientationBtnNeedNewTag() {
        if (isMotor()) {
            return C5114a.m23500p0().m23520R();
        }
        return isTruck() ? C5352a.m25551m0().m25567O() : BNSettingManager.isOrientationBtnNeedNewTag();
    }

    public boolean isPhoneStateDeclareShow() {
        if (isMotor()) {
            return C5114a.m23500p0().m23521S();
        }
        return isTruck() ? C5352a.m25551m0().m25568P() : BNSettingManager.isPhoneStateDeclareShow();
    }

    public boolean isPlayBackgroundSpeak() {
        if (isMotor()) {
            return C5114a.m23500p0().m23522T();
        }
        return isTruck() ? C5352a.m25551m0().m25569Q() : BNSettingManager.isPlayBackgroundSpeak();
    }

    public boolean isPlayVoiceWhenCalling() {
        if (isMotor()) {
            return C5114a.m23500p0().m23523U();
        }
        return isTruck() ? C5352a.m25551m0().m25570R() : BNSettingManager.isPlayVoiceWhenCalling();
    }

    public boolean isRGFloatOpenGuideHasShow() {
        if (isMotor()) {
            return C5114a.m23500p0().m23524V();
        }
        return isTruck() ? C5352a.m25551m0().m25571S() : BNSettingManager.isRGFloatOpenGuideHasShow();
    }

    public boolean isRoadCondOnOrOff() {
        if (!C4820j.m21710e()) {
            return BNSettingManager.isRoadCondOnOrOff();
        }
        if (isMotor()) {
            return C5114a.m23500p0().m23525W();
        }
        return isTruck() ? C5352a.m25551m0().m25572T() : BNSettingManager.isRoadCondOnOrOff();
    }

    public boolean isScenicBroadcastOpen() {
        if (isMotor()) {
            return C5114a.m23500p0().m23526X();
        }
        return isTruck() ? C5352a.m25551m0().m25573U() : BNSettingManager.isScenicBroadcastOpen();
    }

    public boolean isShowCarDirCompass() {
        if (C7255b0.m38008v()) {
            return getBoolean(SettingParams.Key.RG_IS_SHOW_CAR_DIRE_COMPASS, true);
        }
        return true;
    }

    public boolean isShowCurrentRoad() {
        if (C7255b0.m38008v()) {
            return getBoolean(SettingParams.Key.RG_IS_SHOW_CURRENT_ROAD, true);
        }
        return true;
    }

    public boolean isShowHighSpeedPanel() {
        if (C7255b0.m38008v()) {
            return getBoolean(SettingParams.Key.RG_IS_SHOW_HIGH_PANEL, true);
        }
        return true;
    }

    public boolean isShowLaneLine() {
        if (C7255b0.m38008v()) {
            return getBoolean(SettingParams.Key.RG_IS_SHOW_LANE_LINE, true);
        }
        return true;
    }

    public boolean isShowNaviWeatherTips() {
        if (isMotor()) {
            return C5114a.m23500p0().m23527Y();
        }
        return isTruck() ? C5352a.m25551m0().m25574V() : BNSettingManager.isShowNaviWeatherTips();
    }

    public boolean isShowSpeedClock() {
        if (C7255b0.m38008v()) {
            return getBoolean(SettingParams.Key.RG_IS_SHOW_SPEED_CLOCK, true);
        }
        return true;
    }

    public boolean isShowXiaoDu() {
        if (C7255b0.m38008v()) {
            return getBoolean(SettingParams.Key.RG_IS_SHOW_XIAODU, true);
        }
        return true;
    }

    public boolean isVoiceBtnNeedNewTag() {
        if (isMotor()) {
            return C5114a.m23500p0().m23528Z();
        }
        return isTruck() ? C5352a.m25551m0().m25575W() : BNSettingManager.isVoiceBtnNeedNewTag();
    }

    public boolean isVoiceBtnTipsPlayed() {
        if (isMotor()) {
            return C5114a.m23500p0().m23540a0();
        }
        return isTruck() ? C5352a.m25551m0().m25576X() : BNSettingManager.isVoiceBtnTipsPlayed();
    }

    public boolean isVoiceBtnTipsShowed() {
        if (isMotor()) {
            return C5114a.m23500p0().m23549b0();
        }
        return isTruck() ? C5352a.m25551m0().m25577Y() : BNSettingManager.isVoiceBtnTipsShowed();
    }

    public boolean isXDAwakened() {
        if (isMotor()) {
            return C5114a.m23500p0().m23555c0();
        }
        return isTruck() ? C5352a.m25551m0().m25578Z() : BNSettingManager.isXDAwakened();
    }

    public void putIsShowCarDirCompass(boolean z10) {
        putBoolean(SettingParams.Key.RG_IS_SHOW_CAR_DIRE_COMPASS, z10);
    }

    public void putIsShowCurrentRoad(boolean z10) {
        putBoolean(SettingParams.Key.RG_IS_SHOW_CURRENT_ROAD, z10);
    }

    public void putIsShowHighSpeedPanel(boolean z10) {
        putBoolean(SettingParams.Key.RG_IS_SHOW_HIGH_PANEL, z10);
    }

    public void putIsShowLaneLine(boolean z10) {
        putBoolean(SettingParams.Key.RG_IS_SHOW_LANE_LINE, z10);
    }

    public void putIsShowSpeedClock(boolean z10) {
        putBoolean(SettingParams.Key.RG_IS_SHOW_SPEED_CLOCK, z10);
    }

    public void putIsShowXiaoDu(boolean z10) {
        putBoolean(SettingParams.Key.RG_IS_SHOW_XIAODU, z10);
    }

    public void putRGSettingBubbleShowTimes(int i10) {
        putInt(SettingParams.Key.RG_SETTING_BUBBLE_SHOW_TIMES, i10);
    }

    public void putScreenOrientationMode(@SettingParams.ScreenOrientation int i10) {
        putInt(SettingParams.Key.RG_SCREEN_ORIENTATION, i10);
    }

    public void saveDataInterventionStrategyLabelByAk(String str, String str2) {
        putString("data_intervention_strategy_label-" + str, str2);
    }

    public boolean saveFirstGuide(String str, boolean z10) {
        if (isMotor()) {
            return C5114a.m23500p0().m23560d(str, z10);
        }
        return isTruck() ? C5352a.m25551m0().m25608d(str, z10) : BNSettingManager.saveFirstGuide(str, z10);
    }

    public void saveProCustomShortcutFun(String str) {
        putString(SettingParams.Key.NAVI_PRO_SHORTCUT_FUN, str);
    }

    public void saveProSettingGroupRank(String str) {
        putString(SettingParams.Key.NAVI_PRO_SETTING_GROUP_RANK, str);
    }

    public void setAutoLevelMode(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23544b(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25592b(z10);
        } else {
            BNSettingManager.setAutoLevelMode(z10);
        }
    }

    public void setBluetoothChannelMode(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23543b(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25591b(i10);
        } else {
            BNSettingManager.setBluetoothChannelMode(i10);
        }
    }

    public void setBluetoothGuideShowed() {
        if (isMotor()) {
            C5114a.m23500p0().m23561d0();
        } else if (isTruck()) {
            C5352a.m25551m0().m25588a0();
        } else {
            BNSettingManager.setBluetoothGuideShowed();
        }
    }

    public void setDayNightGuideHasShow() {
        if (isMotor()) {
            C5114a.m23500p0().m23565e0();
        } else if (isTruck()) {
            C5352a.m25551m0().m25597b0();
        } else {
            BNSettingManager.setDayNightGuideHasShow();
        }
    }

    public void setDestParkClicked() {
        if (isMotor()) {
            C5114a.m23500p0().m23569f0();
        } else if (isTruck()) {
            C5352a.m25551m0().m25603c0();
        } else {
            BNSettingManager.setDestParkClicked();
        }
    }

    public void setDiyCustomModeValue(long j10) {
        if (isMotor()) {
            C5114a.m23500p0().m23535a(j10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25585a(j10);
        } else {
            BNSettingManager.setDiyCustomModeValue(j10);
        }
    }

    public void setDiySpeakAutoChangeAidCancelCount(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23557d(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25605d(i10);
        } else {
            BNSettingManager.setDiySpeakAutoChangeAidCancelCount(i10);
        }
    }

    public void setDiySpeakAutoChangeInMusic(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23553c(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25601c(z10);
        } else {
            BNSettingManager.setDiySpeakAutoChangeInMusic(z10);
        }
    }

    public void setDiySpeakMusicAidCount(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23563e(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25611e(i10);
        } else {
            BNSettingManager.setDiySpeakMusicAidCount(i10);
        }
    }

    public void setDiyVoiceMode(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23567f(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25615f(i10);
        } else {
            BNSettingManager.setDiyVoiceMode(i10);
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19995e(i10);
        }
    }

    public void setDiyVoiceModeOpen(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23559d(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25607d(z10);
        } else {
            BNSettingManager.setDiyVoiceModeOpen(z10);
        }
    }

    public void setDiyVoiceSwitchGuideShow() {
        if (isMotor()) {
            C5114a.m23500p0().m23573g0();
        } else if (isTruck()) {
            C5352a.m25551m0().m25609d0();
        } else {
            BNSettingManager.setDiyVoiceSwitchGuideShow();
        }
    }

    public void setFirstCarLogoGuide(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23564e(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25612e(z10);
        } else {
            BNSettingManager.setFirstCarLogoGuide(z10);
        }
    }

    public void setFirstItsOn(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23568f(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25616f(z10);
        } else {
            BNSettingManager.setFirstItsOn(z10);
        }
    }

    public void setFirstVoiceGuide(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23572g(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25620g(z10);
        } else {
            BNSettingManager.setFirstVoiceGuide(z10);
        }
    }

    public void setFirstVoiceNotifyGuide(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23575h(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25623h(z10);
        } else {
            BNSettingManager.setFirstVoiceNotifyGuide(z10);
        }
    }

    public void setFloatMode(int i10) {
        putInt(SettingParams.Key.RG_FLOAT_MODE, i10);
    }

    public boolean setForceSwitch(boolean z10) {
        if (!BNSettingManager.putBoolean(SettingParams.Key.RP_IS_FORCE_SWITCH_CLOSE, z10)) {
            return false;
        }
        int prefRoutPlanMode = BNSettingManager.getPrefRoutPlanMode();
        if (prefRoutPlanMode != 2) {
            prefRoutPlanMode = 3;
        }
        int[] iArr = {3};
        int[] iArr2 = {prefRoutPlanMode};
        int[] forceSwitch = getInstance().getForceSwitch(1);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setForceSwitch: " + Arrays.toString(iArr) + ", netModes:" + Arrays.toString(iArr2) + ", forceSwitch:" + Arrays.toString(forceSwitch));
        }
        JNIGuidanceControl.getInstance().setMultiRoutePlanUserSetting(forceSwitch, iArr2, iArr, getYawingUseMode(1));
        return true;
    }

    public void setHasVoiceRecommendClicked(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23579i(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25588a0();
        } else {
            BNSettingManager.setHasVoiceRecommendClicked(z10);
        }
    }

    public boolean setHdNaviEnable(boolean z10) {
        return putBoolean(SettingParams.Key.HD_NAVI_ENABLE, z10);
    }

    public void setHdScreenMode(int i10) {
        if (isMotor() || isTruck()) {
            return;
        }
        BNSettingManager.setHdScreenMode(i10);
    }

    public void setICar(boolean z10) {
        this.isICar = z10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setICar: " + z10);
        }
    }

    public void setIsEnteredBroadcastContentSettingPage(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23583j(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25627i(z10);
        } else {
            BNSettingManager.setIsEnteredBroadcastContentSettingPage(z10);
        }
    }

    public void setIsShowMapSwitch(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23571g(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25619g(i10);
        } else {
            BNSettingManager.setIsShowMapSwitch(i10);
        }
    }

    public void setLastQuietMode(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23574h(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25622h(i10);
        } else {
            BNSettingManager.setLastQuietMode(i10);
        }
    }

    public void setLocationShareBtnNeedNewTag(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23591l(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25631j(z10);
        } else {
            BNSettingManager.setLocationShareBtnNeedNewTag(z10);
        }
    }

    public void setMapMode(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23578i(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25626i(i10);
        } else {
            BNSettingManager.setMapMode(i10);
        }
        if (i10 == 3) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("bShow", true);
            BNMapController.getInstance().setMapFuncInfoMapStrategy(6, bundle);
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19988c(i10);
        }
    }

    public void setMoreBtnNeedNewTag(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23596m(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25634k(z10);
        } else {
            BNSettingManager.setMoreBtnNeedNewTag(z10);
        }
    }

    public void setNaviDayAndNightMode(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23582j(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25630j(i10);
        } else {
            BNSettingManager.setNaviDayAndNightMode(i10);
        }
    }

    public void setNaviDebugDigitalUsePng(boolean z10) {
        putBoolean(SettingParams.Key.NAVI_DEBUG_DIGITAL_USE_PNG, z10);
    }

    public void setNaviSafeTipsShowed() {
        BNSettingManager.setNaviSafeTipsShowed();
    }

    public boolean setNormalHdNaviEnable(boolean z10) {
        return putBoolean(SettingParams.Key.NORMAL_HD_NAVI_ENABLE, z10);
    }

    public boolean setNormalHdNaviEnableVerifyPanel(boolean z10) {
        return putBoolean(SettingParams.Key.NORMAL_HD_NAVI_VERIFY_PANEL, z10);
    }

    public void setOrientationBtnNeedNewTag() {
        if (isMotor()) {
            C5114a.m23500p0().m23577h0();
        } else if (isTruck()) {
            C5352a.m25551m0().m25613e0();
        } else {
            BNSettingManager.setOrientationBtnNeedNewTag();
        }
    }

    public void setPhoneStateDeclareShow(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23600n(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25640l(z10);
        } else {
            BNSettingManager.setPhoneStateDeclareShow(z10);
        }
    }

    public void setPlayBackgroundSpeak(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23607p(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25646n(z10);
        } else {
            BNSettingManager.setPlayBackgroundSpeak(z10);
        }
    }

    public boolean setPlayTTsVoiceMode(int i10) {
        if (isMotor()) {
            return C5114a.m23500p0().m23592l(i10);
        }
        return isTruck() ? C5352a.m25551m0().m25636k(i10) : BNSettingManager.setPlayTTsVoiceMode(i10);
    }

    public void setPlayVoiceWhenCalling(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23609q(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25648o(z10);
        } else {
            BNSettingManager.setPlayVoiceWhenCalling(z10);
        }
    }

    public void setPowerSaveMode(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23595m(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25639l(i10);
        } else {
            BNSettingManager.setPowerSaveMode(i10);
        }
    }

    public void setPrefFloatSwitch(boolean z10) {
        putBoolean(SettingParams.Key.NAVI_PIP_SWITCH, z10);
    }

    public void setPrefParkSearch(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23613r(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25652p(z10);
        } else {
            BNSettingManager.setPrefParkSearch(z10);
        }
    }

    public boolean setPrefRealEnlargementNavi(boolean z10) {
        if (isMotor()) {
            return C5114a.m23500p0().m23615s(z10);
        }
        return isTruck() ? C5352a.m25551m0().m25655q(z10) : BNSettingManager.setPrefRealEnlargementNavi(z10);
    }

    public void setPrefRoutePlanMode(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23599n(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25642m(i10);
        } else {
            BNSettingManager.setPrefRoutePlanMode(i10);
        }
    }

    public void setRGFloatOpenGuideHasShow() {
        if (isMotor()) {
            C5114a.m23500p0().m23581i0();
        } else if (isTruck()) {
            C5352a.m25551m0().m25617f0();
        } else {
            BNSettingManager.setRGFloatOpenGuideHasShow();
        }
    }

    public void setRPNetMode(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23617t(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25658r(z10);
        } else {
            BNSettingManager.setRPNetMode(z10);
        }
    }

    public void setRoadCondOnOff(boolean z10) {
        if (!C4820j.m21710e()) {
            BNSettingManager.setRoadCondOnOff(z10);
            return;
        }
        if (isMotor()) {
            C5114a.m23500p0().m23619u(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25659s(z10);
        } else {
            BNSettingManager.setRoadCondOnOff(z10);
        }
    }

    public void setRouteChargePrefer(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23603o(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25645n(i10);
        } else {
            BNSettingManager.setRouteChargePrefer(i10);
        }
    }

    public void setSaveParkingSwitch(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23621v(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25662t(z10);
        } else {
            BNSettingManager.setSaveParkingSwitch(z10);
        }
    }

    public void setScenicBroadcastOpen(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23622w(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25664u(z10);
        } else {
            BNSettingManager.setScenicBroadcastOpen(z10);
        }
    }

    public boolean setServiceAreaTipDisplay() {
        if (isMotor()) {
            return C5114a.m23500p0().m23585j0();
        }
        return isTruck() ? C5352a.m25551m0().m25621g0() : BNSettingManager.setServiceAreaTipDisplay();
    }

    public void setShowCarLogoToEnd(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23625x(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25666v(z10);
        } else {
            BNSettingManager.setShowCarLogoToEnd(z10);
        }
    }

    public void setShowNaviWeatherTips() {
        if (isMotor()) {
            C5114a.m23500p0().m23589k0();
        } else if (isTruck()) {
            C5352a.m25551m0().m25625h0();
        } else {
            BNSettingManager.setShowNaviWeatherTips();
        }
    }

    public boolean setSimpleGuideMode(int i10) {
        if (isMotor()) {
            if (!C5114a.m23500p0().m23610q(i10)) {
                return false;
            }
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo20005i(i10);
            }
            return true;
        }
        if (isTruck()) {
            if (!C5352a.m25551m0().m25649o(i10)) {
                return false;
            }
            InterfaceC4704l interfaceC4704lM21161k2 = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k2 != null) {
                interfaceC4704lM21161k2.mo20005i(i10);
            }
            return true;
        }
        if (!BNSettingManager.setSimpleGuideMode(i10)) {
            return false;
        }
        InterfaceC4704l interfaceC4704lM21161k3 = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k3 != null) {
            interfaceC4704lM21161k3.mo20005i(i10);
        }
        return true;
    }

    public void setVdrLowNotificationShowDate(String str) {
        if (isMotor()) {
            C5114a.m23500p0().m23558d(str);
        } else if (isTruck()) {
            C5352a.m25551m0().m25606d(str);
        } else {
            BNSettingManager.setVdrLowNotificationShowDate(str);
        }
    }

    public boolean setVectorExpandMapVisible(boolean z10) {
        if (isMotor()) {
            return C5114a.m23500p0().m23627y(z10);
        }
        return isTruck() ? C5352a.m25551m0().m25668w(z10) : BNSettingManager.setVectorExpandMapVisible(z10);
    }

    public void setVoiceBtnNeedNewTag(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23629z(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25669x(z10);
        } else {
            BNSettingManager.setVoiceBtnNeedNewTag(z10);
        }
    }

    public void setVoiceBtnTipsPlayed() {
        if (isMotor()) {
            C5114a.m23500p0().m23593l0();
        } else if (isTruck()) {
            C5352a.m25551m0().m25629i0();
        } else {
            BNSettingManager.setVoiceBtnTipsPlayed();
        }
    }

    public void setVoiceBtnTipsShowed() {
        if (isMotor()) {
            C5114a.m23500p0().m23597m0();
        } else if (isTruck()) {
            C5352a.m25551m0().m25633j0();
        } else {
            BNSettingManager.setVoiceBtnTipsShowed();
        }
    }

    public void setVoiceMode(int i10) {
        if (isMotor()) {
            C5114a.m23500p0().m23612r(i10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25657r(i10);
        } else {
            BNSettingManager.setVoiceMode(i10);
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo20019n(i10);
        }
    }

    public void setXDAwakened() {
        if (isMotor()) {
            C5114a.m23500p0().m23601n0();
        } else if (isTruck()) {
            C5352a.m25551m0().m25637k0();
        } else {
            BNSettingManager.setXDAwakened();
        }
    }

    public boolean setYawingUseMode(int i10) {
        return BNSettingManager.putInt(SettingParams.Key.RP_YAWING_USE_DATA, i10);
    }

    public void setsNaviRealHistoryITS(boolean z10) {
        if (isMotor()) {
            C5114a.m23500p0().m23503A(z10);
        } else if (isTruck()) {
            C5352a.m25551m0().m25672y(z10);
        } else {
            BNSettingManager.setsNaviRealHistoryITS(z10);
        }
    }

    public boolean updateHdCloseDialogShowTimes(int i10) {
        return putInt(SettingParams.Key.HD_CLOSE_DIALOG_SHOW_TIMES, i10);
    }

    public boolean updateUserSetMultiMapState(int i10) {
        return putInt(SettingParams.Key.USER_SET_MULTI_MAP_STATE, i10);
    }

    @SettingParams.ScreenOrientation
    public int getScreenOrientationMode(int i10) {
        return getInt(i10, SettingParams.Key.RG_SCREEN_ORIENTATION, 0);
    }

    public boolean getForceSwitch() {
        return BNSettingManager.getBoolean(SettingParams.Key.RP_IS_FORCE_SWITCH_CLOSE, false);
    }

    public int getYawingUseMode() {
        return BNSettingManager.getInt(SettingParams.Key.RP_YAWING_USE_DATA, 0);
    }

    public void setPhoneStateDeclareShow(int i10, boolean z10) {
        if (i10 == 2) {
            C5114a.m23500p0().m23600n(z10);
        } else if (i10 == 3) {
            C5352a.m25551m0().m25640l(z10);
        } else {
            BNSettingManager.setPhoneStateDeclareShow(z10);
        }
    }

    private int getInt(int i10, String str, int i11) {
        if (i10 == 2) {
            return C5114a.m23500p0().m23530a(str, i11);
        }
        if (i10 == 3) {
            return C5352a.m25551m0().m25580a(str, i11);
        }
        return BNSettingManager.getInt(str, i11);
    }

    public boolean isPhoneStateDeclareShow(int i10) {
        if (i10 == 2) {
            return C5114a.m23500p0().m23521S();
        }
        if (i10 == 3) {
            return C5352a.m25551m0().m25568P();
        }
        return BNSettingManager.isPhoneStateDeclareShow();
    }
}
