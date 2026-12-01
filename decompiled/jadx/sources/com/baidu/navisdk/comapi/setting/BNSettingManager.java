package com.baidu.navisdk.comapi.setting;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.commontool.BNPowerSaver;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.module.routepreference.C5269g;
import com.baidu.navisdk.module.routeresult.logic.plate.C5276a;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.UIMsg;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BNSettingManager {
    public static int SIMPLE_GUIDE_MODE = -1;
    private static final String TAG = "BNSettingManager";
    public static int TTS_PLAY_MODE = -1;
    private static boolean isFirstGetNeChargeIntr = true;
    private static boolean isFirstGetNeRemainMileage = true;
    private static C7269i0 mPreferenceHelper;

    public static void SetTTSDataPath(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.NAVI_VOICE_TTS_DATA_PATH, str);
    }

    public static void add3DCarLogoBubbleTimes() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        mPreferenceHelper.m38141b(SettingParams.Key.SHOW_3D_CARLOGO_BUBBLE_TIMES, c7269i0.m38131a(SettingParams.Key.SHOW_3D_CARLOGO_BUBBLE_TIMES, 0) + 1);
    }

    public static boolean addNaviSafeYellowBarDisplayCount(int i10) {
        if (mPreferenceHelper == null) {
            return false;
        }
        return mPreferenceHelper.m38141b(SettingParams.Key.NAVI_SAFE_YELLOW_BAR_DISPLAY_COUNT, getNaviSafeYellowBarDisplayCount() + i10);
    }

    public static void addOrientationChangedDialogShow() {
        if (mPreferenceHelper == null) {
            return;
        }
        mPreferenceHelper.m38141b(SettingParams.Key.NAVI_ORIENTATIOJN_CHANGED_DIALOG_SHOW_COUNT, getOrientationChangedDialogShowCount() + 1);
    }

    public static boolean canAutoEnterMossNavi() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.COMMUTE_GUIDE_SETTING_AUTO_ENTER_NAVI, true);
    }

    public static boolean canShowCommuteEntrance() {
        return getBoolean(SettingParams.Key.COMMUTE_FUN, true);
    }

    public static boolean canShowVirtualMan() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_SHOW_VIRTUAL_MAN, true);
    }

    public static boolean containsIsShowRGZoomInBtnKey() {
        if (mPreferenceHelper == null) {
            return false;
        }
        return containsKey(SettingParams.Key.RG_ZOOM_IN_BTN_SHOW);
    }

    public static boolean containsKey(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38136a(str);
    }

    public static boolean deviceSupportPipMode() {
        if (!C4820j.m21710e()) {
            EnumC7268i enumC7268i = EnumC7268i.MAP;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "sdk no");
            }
            return false;
        }
        if (C5032a.m23099b().m23105a("pip_open", true)) {
            return C4665a.m20958c().m20959a().getPackageManager().hasSystemFeature("android.software.picture_in_picture");
        }
        EnumC7268i enumC7268i2 = EnumC7268i.MAP;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("kpkkikkpk", "cloud no");
        }
        return false;
    }

    public static void enableBottomBarOpen(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_SETTING_BOTTOM_BAR, z10);
    }

    public static void enableLeak(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.LEAK_CANARY_FUNCTION_STATUS, z10);
    }

    public static void enableStartByFullView(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVING_START_BY_FULLVIEW, z10);
    }

    public static boolean enableVDRMockForDebug(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.VDR_MOCK_FOR_DEBUG, z10);
    }

    public static void enableVDRg(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.VDR_FUNCTION_STATUS, z10);
    }

    public static int get3DCarLogoBubbleTimes() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.SHOW_3D_CARLOGO_BUBBLE_TIMES, 0);
    }

    public static String get3DCarLogoFilePath(String str, String str2) {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? str2 : c7269i0.m38134a(str, str2);
    }

    public static int getArNavOrientation() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 2;
        }
        return c7269i0.m38131a(SettingParams.Key.AR_NAV_ORIENTATION, 2);
    }

    public static int getArNavState() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 2;
        }
        return c7269i0.m38131a(SettingParams.Key.AR_NAV_STATE, 2);
    }

    public static boolean getAsrCloseWakeUpPowerSave() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.CLOSE_ASR_WAKEUP_POWER_SAVE, false);
    }

    public static int getAsrUploadAddress() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 2;
        }
        return c7269i0.m38131a(SettingParams.Key.HAS_UPLOAD_ADDRESS, 0);
    }

    public static boolean getAutoEnterLightNavi() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_AUTO_ENTER_LIGHT_NAVI, true);
    }

    public static String getBlueToothName() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAVI_BLUE_TOOTH_NAME, "");
    }

    public static int getBluetoothChannelMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_BLUETOOTH_CHANNEL_MODE, 0);
    }

    public static long getBluetoothDialogShowTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? j10 : c7269i0.m38132a(SettingParams.Key.NAVI_BLUETOOTH_DIALOG_SHOW_TIME, j10);
    }

    public static boolean getBoolean(String str, boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? z10 : c7269i0.m38137a(str, z10);
    }

    public static int getBottomBarType() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.BOTTOM_BAR_TYPE, 0);
    }

    public static int getBrandId() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAV_CAR_BRAND_ID, 0);
    }

    public static String getCarIcon() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAV_CAR_ICON, "");
    }

    public static int[] getCarIconOffsetForLightNavi() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? new int[]{0, 0} : parseStringToIntArray(c7269i0.m38134a(SettingParams.Key.LIGHT_NAV_ROUTE_VIEW_SIZE, "0:0"), 2);
    }

    public static int[] getCarIconOffsetForNavi() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? new int[]{0, 0} : parseStringToIntArray(c7269i0.m38134a(SettingParams.Key.PROFESSIONAL_NAV_CAR_ICON_OFFSET, "0:0"), 2);
    }

    public static String getCarKey(String str) {
        return str;
    }

    public static String getCarPassportIds() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAV_CAR_PASSPORT_IDS, "");
    }

    public static boolean getCarRouteUseCarOwnerPlate() {
        return mPreferenceHelper.m38137a(SettingParams.Key.ROUTE_USE_CAROWNER_PLATE, true);
    }

    public static int getChargeAreaTipDisplayCount() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_CHARGE_AREA_TIP_DISPLAY_COUNT, 0);
    }

    public static long getChargeAreaTipDisplayTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.NAVI_CHARGE_AREA_TIP_DISPLAY_TIME, 0L);
    }

    public static boolean getColladaStatus() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.COLLADA_SWITCH, true);
    }

    public static boolean getCruiseSafeGuardShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.CRUISE_SAFE_GUARD_SHOW, true);
    }

    public static int getCurrentUsingMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a(SettingParams.Key.SP_USING_MODE, 1);
    }

    public static String getDebugModeCalcRoadVersion() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "0" : c7269i0.m38134a(SettingParams.Key.DEBUG_MODE_CALC_ROAD_VERSION, "0");
    }

    public static String getDebugModeRouteGuideVersion() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "0" : c7269i0.m38134a(SettingParams.Key.DEBUG_MODE_ROUTE_GUIDE_VERSION, "0");
    }

    public static int getDefaultDayAndNightModeFromCloud() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_DEFAULT_MODE_DAY_AND_NIGHT_FROM_CLOUD, 0);
    }

    public static int getDefaultLaunchMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_DEFAULT_LAUNCH_MODE, 0);
    }

    public static int getDefaultRouteSort() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_DEFAULT_ROUTE_SORT, 1);
    }

    public static int getDispatchTag() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 10000;
        }
        return c7269i0.m38131a(SettingParams.Key.NAV_DISPATCH_TAG, 10000);
    }

    public static int getDistrictId() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 131;
        }
        return c7269i0.m38131a(SettingParams.Key.SEARCH_DISTRICT_ID, 131);
    }

    public static String getDistrictName() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "北京" : c7269i0.m38134a(SettingParams.Key.SEARCH_DISTRICT_NAME, "北京");
    }

    public static long getDiyCustomModeValue() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.NAVI_DIY_CUSTOM_MODE_VALUE, 0L);
    }

    public static int getDiySpeakAutoChangAidCancelCount() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_DIY_VOICE_AUTO_CHANGE_AID_CANCEL, 0);
    }

    public static int getDiySpeakMusicAidCount() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_DIY_VOICE_MUSIC_AID_COUNT, 0);
    }

    public static int getDiySwitchGuideShowTimes() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 2;
        }
        return c7269i0.m38131a(SettingParams.Key.DIY_SWITCH_GUIDE_SHOW_TIMES_IN_NAVI, 0);
    }

    @Deprecated
    public static int getDiyVoiceMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_DIY_VOICE_MODE, 0);
    }

    public static boolean getDiyVoiceModeOpen() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_DIY_VOICE_MODE_OPEN, false);
    }

    public static boolean getDynaPreload() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.DYNA_UI_PRELOAD, true);
    }

    public static RoutePlanNode getEndNode() {
        if (mPreferenceHelper == null) {
            return null;
        }
        RoutePlanNode routePlanNode = new RoutePlanNode();
        routePlanNode.mName = mPreferenceHelper.m38134a("mName", "");
        String[] strArrSplit = mPreferenceHelper.m38134a("location", "").split(SystemInfoUtil.COMMA);
        if (strArrSplit != null && strArrSplit.length == 2) {
            routePlanNode.setGeoPoint(new GeoPoint(Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[0])));
        }
        return routePlanNode;
    }

    public static String getEnergyDefaultPlate() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return "";
        }
        try {
            return new String(Base64.decode(c7269i0.m38134a(SettingParams.Key.NAV_ENERGY_DEFAULT_PLATE_NEW, ""), 0), StandardCharsets.UTF_8);
        } catch (Exception unused) {
            return "";
        }
    }

    public static int getEngBrandId() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAV_ENG_BRAND_ID, 0);
    }

    public static String getEngCarIcon() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAV_ENG_ICON, "");
    }

    public static int getEngEtcClass() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAV_ENG_ETC_CLASS, -1);
    }

    public static int getEngEtcColor() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAV_ENG_ETC_COLOR, -1);
    }

    public static int getEngIsEtc() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAV_ENG_IS_ETC, -1);
    }

    public static String getEngPassportIds() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAV_ENG_PASSPORT_IDS, "");
    }

    public static int getEtcClass() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAV_CAR_ETC_CLASS, -1);
    }

    public static int getEtcColor() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAV_CAR_ETC_COLOR, -1);
    }

    public static int getFellowCity() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 131;
        }
        return c7269i0.m38131a(SettingParams.Key.FELLOW_DEBUG_CITY_NAME, 131);
    }

    public static boolean getFellowSupport() {
        return false;
    }

    public static boolean getFellowSwitchStatus() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.FELLOW_SWITCH, true);
    }

    public static int getFellowTipsTTSPlayCount() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.FELLOW_PREFER_TIPS_TTS_COUNT, 0);
    }

    public static String getFellowTipsTTSStr() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.FELLOW_PREFER_TIPS_TTS_KEY, "");
    }

    public static boolean getFirsCarLogoGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_FIRST_CAR_LOGO_GUIDE, false);
    }

    public static boolean getFirstGuide(String str, boolean z10) {
        LogUtil.m37974e(TAG, "getFirstGuide-> key: " + str + ", defaultValue: " + z10);
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            LogUtil.m37974e(TAG, "getFirstGuide-> mPreferenceHelper == null, return false!");
            return z10;
        }
        String strTrim = c7269i0.m38134a(SettingParams.Key.BN_FIRST_GUIDE, "").trim();
        if (!C7283p0.m38228d(strTrim)) {
            try {
                boolean zOptBoolean = new JSONObject(strTrim).optBoolean(str, z10);
                if (!LogUtil.LOGGABLE) {
                    return zOptBoolean;
                }
                LogUtil.m37974e(TAG, "getFirstGuide-> firstGuideStr= " + strTrim + ", value= " + zOptBoolean + ", defaultValue= " + z10);
                return zOptBoolean;
            } catch (JSONException e10) {
                if (LogUtil.LOGGABLE) {
                    e10.printStackTrace();
                    LogUtil.printException("getFirstGuide", e10);
                }
            }
        }
        return z10;
    }

    public static boolean getFirstGuideModeChecked() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_FIRST_GUIDE_MODE_GUIDE, true);
    }

    public static boolean getFirstHolidayShow(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.HOLIDAY_RED_GIFT + i10, true);
    }

    public static boolean getFirstMoreMenuGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_FIRST_MORE_MENU_GUIDE, false);
    }

    public static int getFirstRCStyleGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.FIRST_GUIDE_PANEL_MODE_GUIDE_SHOW, 0);
    }

    public static boolean getFirstRoutePlanTag() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.FIRST_ROUTE_PLAN, true);
    }

    public static boolean getFirstVoiceGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_FIRST_VOICE_GUIDE, false);
    }

    public static boolean getFirstVoiceNotifyGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.FIRST_VOICE_NOTIFY_GUIDE, true);
    }

    public static int getFloatMode() {
        if (BNCommSettingManager.getInstance().deviceSupportPipMode()) {
            return getInt(SettingParams.Key.RG_FLOAT_MODE, 0);
        }
        return 1;
    }

    public static boolean getFristBlueToothChannelGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_FIRST_BLUE_TOOTH_CHANNEL_GUIDE, false);
    }

    public static boolean getFristMenuGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_FIRST_MENU_GUIDE, false);
    }

    public static String getFutureTripEtaDebugUrl() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAVI_FUTURE_TRIP_ETA_URL, "");
    }

    public static String getFutureTripInfo(String str) {
        return getString(SettingParams.Key.ROUTE_FUTURE_TRIP_INFO, str);
    }

    public static boolean getGPSHotStart() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_GPS_HOT_STAST, false);
    }

    public static int getGpsCloseVdrFunctionNormal() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.GPS_CLOSE_VDR_FUNCTION_NORMAL, 0);
    }

    private static int getHDDefaultMode() {
        int i10 = 0;
        if (containsKey(SettingParams.Key.HD_NAVI_DEFAULT_MODE)) {
            return mPreferenceHelper.m38131a(SettingParams.Key.HD_NAVI_DEFAULT_MODE, 0);
        }
        try {
            if (ScreenUtil.getInstance().getHeightPixels() / (ScreenUtil.getInstance().getWidthPixels() * 1.0f) <= 1.78d) {
                i10 = 2;
                EnumC7268i enumC7268i = EnumC7268i.COMMON;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "getHDDefaultMode:HD_FULL: " + ScreenUtil.getInstance().getHeightPixels() + SystemInfoUtil.COMMA + ScreenUtil.getInstance().getWidthPixels());
                }
            }
        } catch (Exception unused) {
        }
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 != null) {
            c7269i0.m38141b(SettingParams.Key.HD_NAVI_DEFAULT_MODE, i10);
        }
        return i10;
    }

    public static int getHUDSDKSwitch() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a(SettingParams.Key.HUD_SDK_SWITCH, 1);
    }

    public static boolean getHasRouteSortCardGuideShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_ROUTE_SORT_CAR_RESULT_CARD_GUIDE, false);
    }

    public static boolean getHasRouteSortSettingGuideShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_ROUTE_SORT_SETTING_PAGE_GUIDE, false);
    }

    public static boolean getHasShowUserGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.USER_GUIDE_STATE, false);
    }

    public static boolean getHasVoiceRecommendClicked() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_VOICE_RECOMMEN_HAS_CLICKED, false);
    }

    public static int getHdScreenMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? getHDDefaultMode() : c7269i0.m38131a(SettingParams.Key.HD_NAVI_SCREEN_MODE, getHDDefaultMode());
    }

    public static long getHighwayPlayTtsTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.NAVI_HIGHWAY_PLAY_TTS_TIME, 0L);
    }

    public static boolean getHudMirroShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.HUD_MIRRO_SHOW, false);
    }

    public static long getICBCCommercializeYellowBannerTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.YELLOW_BANNE_ICBC_COMMERCIALIZE_TIME, 0L);
    }

    private static int getICarShowMapSwitch() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_SHOW_NEW_MAP_SWITCH, 1);
    }

    public static int getIPOGuideShowTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 2;
        }
        return c7269i0.m38131a(SettingParams.Key.IPO_GUIDE_SHOW_TIME, 2);
    }

    public static int getIPOLockGuideTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.IPO_NAVI_LOCK_GUIDE, 2);
    }

    public static boolean getInitCloudCfg() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_INIT_CLOUD_CFG, false);
    }

    public static String getInitCloudCfgUrl() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "https://cq02-map-naviapp00.cq02.baidu.com:8320/mop/naviinit" : c7269i0.m38134a(SettingParams.Key.NAVI_INIT_CLOUD_CFG_URL, "https://cq02-map-naviapp00.cq02.baidu.com:8320/mop/naviinit");
    }

    public static int getInt(String str, int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? i10 : c7269i0.m38131a(str, i10);
    }

    public static int getIsEtc() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAV_CAR_IS_ETC, -1);
    }

    public static int getIsNewEnergyCar() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAV_CAR_IS_NEW_ENERGY, 0);
    }

    public static int getIsPickUp() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAV_CAR_IS_PICKUP, 0);
    }

    public static int getIsShowMapSwitch(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "getIsShowMapSwitch: " + z10);
        }
        if (z10) {
            return getICarShowMapSwitch();
        }
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 1;
        }
        if (c7269i0.m38136a(SettingParams.Key.NAVI_SHOW_NEW_MAP_SWITCH)) {
            return mPreferenceHelper.m38131a(SettingParams.Key.NAVI_SHOW_NEW_MAP_SWITCH, 3);
        }
        int iM38131a = mPreferenceHelper.m38131a(SettingParams.Key.NAVI_SHOW_MAP_SWITCH, 1);
        if (C5032a.m23099b().m23105a("NAVI_SUPPORT_DEFAULT_ARC_CONDITION", true)) {
            return iM38131a == 0 ? 0 : 3;
        }
        return iM38131a;
    }

    public static String getJCall() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.J_MODE_NAME, "");
    }

    public static boolean getJMutiplyMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.J_MUTIPLY_MODE, true);
    }

    public static int getJStyle() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 2;
        }
        return c7269i0.m38131a(SettingParams.Key.J_STYLE, 2);
    }

    public static String getLast3DCarLogoBubbleText() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return null;
        }
        return c7269i0.m38134a(SettingParams.Key.LAST_SHOW_3D_CARLOGO_BUBBLE_TEXT, (String) null);
    }

    public static long getLast3DCarLogoBubbleTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.LAST_SHOW_3D_CARLOGO_BUBBLE_TIME, 0L);
    }

    public static long getLastAddressUploadTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.ADDRESS_LAST_UPLOAD_TIME, 0L);
    }

    public static int getLastCloseCarHomeDialogVersion() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.LAST_CLOSE_CAR_HOME_DIALOG_VERSION, Integer.MIN_VALUE);
    }

    public static int getLastCloseCarHomeTipVersion() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.LAST_CLOSE_CAR_HOME_TIP_VERSION, Integer.MIN_VALUE);
    }

    public static int getLastCloseNeHomeDialogVersion() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.LAST_CLOSE_NE_HOME_DIALOG_VERSION, Integer.MIN_VALUE);
    }

    public static String getLastDrivingInfo() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return null;
        }
        return c7269i0.m38134a("driving_tool_info", (String) null);
    }

    public static int getLastQuiteMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 2;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_LAST_QUIET_MODE, 2);
    }

    public static int getLastRouteSearchMCarPrefer() {
        return C4666b.m21092w();
    }

    public static int getLightCommutePreferMode() {
        return getInt(SettingParams.Key.COMMUTE_FUN_PREFER, 0);
    }

    public static int[] getLightNaviRouteMargin() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? new int[]{0, 0, 0, 0} : parseStringToIntArray(c7269i0.m38134a(SettingParams.Key.LIGHT_NAV_ROUTE_VIEW_SIZE, "0:0:0:0"), 4);
    }

    public static boolean getLightUserGuideState() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.LIGHT_USER_GUIDE, false);
    }

    public static String getLocalChargingPrefer() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAV_CAR_NEW_ENERGY_CHARGE_PREFER, "");
    }

    public static long getLong(String str, long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? j10 : c7269i0.m38132a(str, j10);
    }

    public static Boolean getMaiDouGuideIsShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? Boolean.FALSE : Boolean.valueOf(c7269i0.m38137a(SettingParams.Key.NAVI_VOICE_MAIDOU_GUIDE, false));
    }

    @Deprecated
    public static int getMapMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_MAP_MODE, 1);
    }

    public static long getMapsStartTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.MAPS_INIT_TIME, 0L);
    }

    public static boolean getMiniMapLicense() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        boolean zM38137a = c7269i0.m38137a(SettingParams.Key.MINIMAP_LICENSE, false);
        LogUtil.m37973d(TAG, "getMiniMapLicense = " + zM38137a);
        return zM38137a;
    }

    public static int getNavPreferMode() {
        return getInt(SettingParams.Key.NAV_MODE_PREFER, 0);
    }

    public static int getNaviDayAndNightMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return C4820j.m21710e() ? 2 : 1;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_MODE_DAY_AND_NIGHT, C4820j.m21710e() ? 2 : 1);
    }

    public static int getNaviSafeYellowBarDisplayCount() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 100;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_SAFE_YELLOW_BAR_DISPLAY_COUNT, 0);
    }

    public static String getNewEnergyBrand() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAV_CAR_BRAND, "");
    }

    public static String getNewEnergyBrandModel() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAV_CAR_BRAND_MODEL, "");
    }

    public static String getNewEnergyBrandName() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAV_CAR_BRAND_NAME, "");
    }

    public static String getNewEnergyCarExt() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAV_CAR_NEW_ENERGY_EXT, "");
    }

    public static int getNewEnergyChargeIntr() {
        if (mPreferenceHelper == null) {
            return 0;
        }
        if (isFirstGetNeChargeIntr) {
            isFirstGetNeChargeIntr = false;
            setNewEnergyChargeIntr(0);
        }
        return mPreferenceHelper.m38131a(SettingParams.Key.NAV_CAR_NEW_ENERGY_CHARGE_INTERVAL, 0);
    }

    public static int getNewEnergyRemainMileage() {
        if (mPreferenceHelper == null) {
            return UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE;
        }
        C5269g c5269gM25115b = C5276a.m25105b().m25115b(1);
        if (!isFirstGetNeRemainMileage) {
            int iM38131a = mPreferenceHelper.m38131a(SettingParams.Key.NAV_CAR_NEW_ENERGY_REMAIN_MILEAGE, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE);
            return iM38131a > c5269gM25115b.m25069a().f25743a ? c5269gM25115b.m25069a().f25743a : iM38131a;
        }
        isFirstGetNeRemainMileage = false;
        int i10 = c5269gM25115b.m25069a().f25750h;
        setNewEnergyRemainMileage(i10);
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "getNewEnergyRemainMileage:mileage: " + i10);
        }
        return i10;
    }

    public static int getNewEngRemainDist() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NEW_ENG_REMAIN_DISTANCE, 0);
    }

    public static String getNewVoiceTaskIds() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return null;
        }
        return c7269i0.m38134a(SettingParams.Key.NAVI_VOICE_NEW_VOICE_TASKIDS, "");
    }

    public static boolean getOfflineRPUseCar() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_RP_NET_MODE_OFFLINE_USE_CAR, false);
    }

    public static int getOrientationChangedDialogShowCount() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_ORIENTATIOJN_CHANGED_DIALOG_SHOW_COUNT, 0);
    }

    public static String getPlateFromLocal() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return "";
        }
        try {
            return new String(Base64.decode(c7269i0.m38134a(SettingParams.Key.CAR_PLATE_NUM_NEW, ""), 0), StandardCharsets.UTF_8);
        } catch (Exception unused) {
            return "";
        }
    }

    public static int getPlayTTsVoiceMode() {
        int i10 = TTS_PLAY_MODE;
        if (i10 > -1) {
            return i10;
        }
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        int iM38131a = c7269i0.m38131a(SettingParams.Key.NAVI_TTS_PLAY_MODE, 0);
        TTS_PLAY_MODE = iM38131a;
        return iM38131a;
    }

    public static String getPluginMD5() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return null;
        }
        return c7269i0.m38134a(SettingParams.Key.NAVI_PLUGIN_MD5, (String) null);
    }

    public static int getPoiListSortRuleType() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 1;
        }
        return c7269i0.m38131a(SettingParams.Key.POI_SORT_RULE_TYPE, 1);
    }

    public static int getPowerSaveMode() {
        C7269i0 c7269i0;
        return (!EnumC4802b.FUNC_POWER_SAVE_MODE.m21675b() || (c7269i0 = mPreferenceHelper) == null || c7269i0.m38131a(SettingParams.Key.NAVI_POWER_SAVE_MODE, 2) == 2) ? 2 : 0;
    }

    public static int getPowerTypeFromLocal() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.CAR_POWER_TYPE, -1);
    }

    public static boolean getPrefFloatSwitch() {
        if (mPreferenceHelper == null) {
            return false;
        }
        if (getFloatMode() == 0) {
            if (!BNCommSettingManager.getInstance().hasPipPermission()) {
                return false;
            }
        } else if (!C4666b.m21057f("android.settings.action.MANAGE_OVERLAY_PERMISSION")) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 30 ? getBoolean(SettingParams.Key.NAVI_PIP_SWITCH, false) : getBoolean(SettingParams.Key.NAVI_PIP_SWITCH, true);
    }

    public static boolean getPrefParkSearch() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_PARK_SEARCH, false);
    }

    public static boolean getPrefRealEnlargementNavi() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.SP_SHOW_NAVING_REAL_ENLARGEMENT, true);
    }

    public static int getPrefRoutPlanMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 3;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_RP_NET_MODE, 3);
    }

    public static int getPrefSearchMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 3;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_SEARCH_NET_MODE, 3);
    }

    public static C7269i0 getPreferenceHelper() {
        if (!isPreferenceInited()) {
            init(C4665a.m20958c().m20959a());
        }
        return mPreferenceHelper;
    }

    public static int getPreferenceLocalCountTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a("local.count.time", 0);
    }

    public static boolean getPreferenceLocalRedPoint() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        if (c7269i0.m38136a("local.red.point")) {
            return mPreferenceHelper.m38137a("local.red.point", false);
        }
        mPreferenceHelper.m38144b("local.red.point", true);
        return true;
    }

    public static String getPreferenceLocalSubTitle() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a("local.count.title", "");
    }

    public static int[] getProfessionalNaviRouteMargin() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? new int[]{0, 0, 0, 0} : parseStringToIntArray(c7269i0.m38134a(SettingParams.Key.PROFESSIONAL_NAV_ROUTE_VIEW_SIZE, "0:0:0:0"), 4);
    }

    public static boolean getPushMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_PUSH_SERVICE, true);
    }

    public static boolean getQuitForExceptionInNaviMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.QUIT_FOR_EXCEPTION_IN_NAVIMODE, false);
    }

    public static int getRcPredictionBubbleShowTimes() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.ROUTE_RESULT_RC_PREDICTION_BUBBLE_SHOW_TIMES, 0);
    }

    public static int getRecommend3DCarLogoId() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.RECOMMEND_3D_CARLOGO_ID, 0);
    }

    public static int getRememberPreferBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_REMEMBER_PREFER_BUBBLE, 0);
    }

    public static long getRookieEventOpStartTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.ROOKIE_EVENT_OP_START_TIME, 0L);
    }

    public static int getRouteChargePrefer() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.CHARGE_PREFER, 1);
    }

    public static int getRouteDetailGuideTextShowTimes() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return -1;
        }
        return c7269i0.m38131a(SettingParams.Key.ROUTE_DETAIL_GUIDE_SHOW_TIME, 3);
    }

    public static boolean getRouteGuideEnd() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_GUIDE_END, true);
    }

    public static int getRoutePlanResultPref() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_ROUTEPLAN_RESULT_PREF, 0);
    }

    public static int getRouteSortDrivingHabitValue() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_ROUTE_SORT_DRIVING_HABIT, 0);
    }

    public static boolean getSaveParkingSwitch() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_SAVE_PARKING_SWITCH, true);
    }

    public static int getSearchResultSortPref() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_SEARCH_RESULT_SORT_PREF, 0);
    }

    public static int getServiceAreaTipDisplayCount() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_SERVICE_AREA_TIP_DISPLAY_COUNT, 0);
    }

    public static boolean getShowCarLogoToEnd() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_SHOW_CAR_LOGO_TO_END, true);
    }

    public static int getShowNoHighWayBubbleTimes() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.ROUTE_RESULT_SHOW_NO_HIGH_WAY_BUBBLE_TIMES, 0);
    }

    public static long getShowedFutureTripBubbleForeignLandTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.ROUTE_RESULT_SHOW_FUTURE_TRIP_BUBBLE_FOREIGN_LAND_TIME_MS, 0L);
    }

    public static long getShowedFutureTripBubbleLongDistanceTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.ROUTE_RESULT_SHOW_FUTURE_TRIP_BUBBLE_LONG_DISTANCE_TIME_MS, 0L);
    }

    public static long getShowedFutureTripBubbleStartNotMyLocTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.ROUTE_RESULT_SHOW_FUTURE_TRIP_BUBBLE_START_NOT_MY_LOC_TIME_MS, 0L);
    }

    public static long getShowedFutureTripBubbleTrafficOrViewpointTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.f21925x28899f09, 0L);
    }

    public static int getSimpleGuideMode() {
        int i10 = SIMPLE_GUIDE_MODE;
        if (i10 > -1) {
            return i10;
        }
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        int iM38131a = c7269i0.m38131a(SettingParams.Key.SIMPLE_GUIDE_MODE, 0);
        SIMPLE_GUIDE_MODE = iM38131a;
        return iM38131a;
    }

    public static String getString(String str, String str2) {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? str2 : c7269i0.m38134a(str, str2);
    }

    public static boolean getTLCruiseFirstEnter(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? z10 : c7269i0.m38137a(SettingParams.Key.TL_CRUISE_FIRST_TIME, z10);
    }

    public static float getTLCruiseLevel(float f10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? f10 : c7269i0.m38130a(SettingParams.Key.TL_CRUISE_USER_LEVEL, f10);
    }

    public static float getTLCruiseOverLooking(float f10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? f10 : c7269i0.m38130a(SettingParams.Key.TL_CRUISE_USER_OVERLOOKING, f10);
    }

    public static long getTTSCopyTime() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0L;
        }
        return c7269i0.m38132a(SettingParams.Key.TTS_COPY_TIME, 0L);
    }

    public static String getTTSDataPath() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "" : c7269i0.m38134a(SettingParams.Key.NAVI_VOICE_TTS_DATA_PATH, "");
    }

    public static int getTTSSpeedParam() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 5;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_TTS_SPEED, 5);
    }

    public static String getTTSVocoderParam() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "0" : c7269i0.m38134a(SettingParams.Key.NAVI_TTS_VOCODER, "0");
    }

    public static ArrayList<String> getToolboxMarkList() {
        String string = getString(SettingParams.Key.ROUTE_RESULT_TOOLBOX_ITEM_ARRAY, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String[] strArrSplit = string.split(SystemInfoUtil.COLON);
        if (strArrSplit.length == 0) {
            return null;
        }
        try {
            return new ArrayList<>(Arrays.asList(strArrSplit));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getTtsAppId() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? "0" : c7269i0.m38134a(SettingParams.Key.TTS_APP_ID, "0");
    }

    public static int getUgcReportedCount() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.UGC_REPORTED_COUNT, 0);
    }

    public static int[] getUserCarIconOffsetForNavi() {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? new int[]{0, 0} : parseStringToIntArray(c7269i0.m38134a(SettingParams.Key.PROFESSIONAL_NAV_CAR_ICON_OFFSET_USER_SET, "0:0"), 2);
    }

    public static String getVdrLowNotificationShowDate() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return null;
        }
        return c7269i0.m38134a(SettingParams.Key.NAVI_VDR_LOW_OPERABLE_NOTIFICATION_SHOW_DATE, (String) null);
    }

    public static boolean getVectorExpandMapVisible() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.SP_SHOW_NAVING_VECTOR_EXPAND, true);
    }

    public static int getViaPointCount() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 15;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_VIA_POINT_COUNT, 15);
    }

    public static int getVoiceMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_VOICE_MODE, 0);
    }

    public static boolean getVoiceModeQuite() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_VOICE_MODE_QUITE, false);
    }

    public static int getVoiceRecommendNotificationShowCnt() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.NAVI_VOICE_RECOMMEN_SHOW_COUNT, 0);
    }

    public static Map<String, String> getVoiceUrlMap() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return null;
        }
        String strM38134a = c7269i0.m38134a(SettingParams.Key.TYPE_VOICE_URLS, "");
        try {
            if (TextUtils.isEmpty(strM38134a)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM38134a);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return map;
        } catch (JSONException e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(TAG, "getVoiceUrlMap e = " + e10);
            }
            return null;
        }
    }

    public static int getXDInstructionCount(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return 0;
        }
        return c7269i0.m38131a(SettingParams.Key.XD_INSTRUCTION_PRE_SUFFIX + str, 0);
    }

    public static String grtTestEnvironmentUrl() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return null;
        }
        return c7269i0.m38134a(SettingParams.Key.NAVI_TEST_ENVIRONMENT_URL, (String) null);
    }

    public static boolean hasDestParkClicked() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_DEST_PARK_SWITCH_CLICKED, false);
    }

    public static boolean hasPipPermission() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        AppOpsManager appOpsManager = (AppOpsManager) contextM20959a.getSystemService("appops");
        return appOpsManager != null && appOpsManager.checkOpNoThrow("android:picture_in_picture", Process.myUid(), contextM20959a.getPackageName()) == 0;
    }

    public static void init(Context context) {
        if (mPreferenceHelper == null) {
            mPreferenceHelper = C7269i0.m38129a(context);
        }
        loadDefaultValue();
    }

    public static boolean isAlwaysBright() {
        return true;
    }

    public static boolean isAnalogQuitButtonVisible() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.ANALOG_QUIT_BUTTON, true);
    }

    public static boolean isAnalogSpeedButtonVisible() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.ANALOG_SPEED_BUTTON, true);
    }

    public static boolean isAnalogSwitchButtonVisible() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.ANALOG_SWITCH_BUTTON, true);
    }

    public static boolean isAntiCheatOpen() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_ANTI_CHEAT, true);
    }

    public static boolean isArMockEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_AR_MOCK, false);
    }

    public static boolean isArRecordEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_AR_RECORD, false);
    }

    public static boolean isAsrFirstUse() {
        return false;
    }

    public static boolean isAutoLevelMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_AUTO_LEVEL, true);
    }

    public static boolean isAutoQuitWhenArrived() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_AUTO_QUIT_ARRIVE, true);
    }

    public static boolean isAutoUpdateNewData() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_AUTO_UPDATE_NEW_DATA, false);
    }

    public static boolean isAvoidanceNotificationVisible() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_AVOIDANCE_NOTIFICATION, true);
    }

    public static boolean isAvoidanceReminderVisible() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_AVOIDANCE_REMINDER, true);
    }

    public static boolean isBlueToothPhoneChannel() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_BLUE_TOOTH_PHONE_CHANNEL, false);
    }

    public static boolean isBluetoothGuideShowed() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_BT_GUIDE_SHOWED, false);
    }

    public static boolean isBottomBarOpen() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_SETTING_BOTTOM_BAR, true);
    }

    public static boolean isClickedSettingItemInToolBox() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.IS_CLICKED_TOOLBOX_SETTING_ITEM, false);
    }

    public static boolean isClickedSettingPageNaviSettingItem() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.IS_CLICKED_SETTING_PAGE_NAVI_SETTING_ITEM, false);
    }

    @Deprecated
    public static boolean isCommuteEnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.COMMUTE_FUN, true);
    }

    public static boolean isCommuteRouteTabConcernRoadGuidViewNeverShown() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.COMMUTE_ROUTE_TAB_CONCERN_GUIDE, true);
    }

    public static boolean isCommuteSoundEnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.COMMUTE_GUIDE_SETTING_SOUND, false);
    }

    public static boolean isDayNightGuideHasShowed() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.DAY_NIGHT_GUIDE_HAS_SHOW, false);
    }

    public static boolean isDisclaimerShow(String str) {
        if (mPreferenceHelper == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return mPreferenceHelper.m38137a(str, true);
    }

    public static boolean isDiySpeakAutoChangeInMusic() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_DIY_VOICE_AUTO_CHANGE_IN_MUSIC, false);
    }

    public static boolean isDiyVoiceSwitchGuideHasShowed() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_DIY_VOICE_MODE_SWITCH_GUIDE, false);
    }

    public static boolean isDragFavoriteButton() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_IS_DRAG_FAVORITE_ROUTE_BUTTON, false);
    }

    public static boolean isElecCameraSpeakEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.Navi_ElecCamera_Speak, true);
    }

    public static boolean isEnable(String str) {
        if (mPreferenceHelper == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return mPreferenceHelper.m38137a(str, false);
    }

    public static boolean isEnteredAdditionSettingPage() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ADDITION_PAGE_VISITED, false);
    }

    public static boolean isEnteredBroadcastContentSettingPage() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_IS_ENTERED_BROADCAST_CONTENT_PAGE, false);
    }

    public static boolean isEnteredNaviVoiceSettingPage() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.IS_ENTERED_NAVI_VOICE_SETTING_PAGE, false);
    }

    public static boolean isEnteredNavingSettingPage() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVING_SETTING_VISITED, false);
    }

    public static boolean isExecutedCarForceToNewEng() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_CAR_FORCE_TO_NEW_ENG, false);
    }

    public static boolean isFellowButtonClick() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.FELLOW_IS_BUTTON_CLICK, false);
    }

    public static boolean isFellowDebug() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_FELLOW_DEBUG, false);
    }

    public static boolean isFellowTipsShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.FELLOW_TIPS_SHOW, true);
    }

    public static boolean isFirstClickChangePrefer() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("NAVI_XD_SCENE_AID_CHANGE_PREFER", true);
    }

    public static boolean isFirstClickDayNight() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_XD_SCENE_AID_DAYNIGHT, true);
    }

    public static boolean isFirstClickUgcUpload() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_XD_SCENE_AID_UGC_UPLOAD, true);
    }

    public static boolean isFirstClickVoiceMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_XD_SCENE_AID_VOICE_MODE, true);
    }

    public static boolean isFirstItsOn() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.FIRST_ITS_ON, true);
    }

    public static boolean isFirstRefeshRoute() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_XD_SCENE_AID_REFRESH_ROUTE, true);
    }

    public static boolean isFirstSwitchRoute() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_XD_SCENE_AID_SWITCH_ROUTE, true);
    }

    public static boolean isFistUseLightNaviPowerMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.IS_LIGHT_POWER_MODE_FIRST_ENABLE, true);
    }

    public static boolean isGPSDebug() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_GPS_DEBUG, false);
    }

    public static boolean isGpsNeverClose() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_NEVER_CLOSE_GPS, false);
    }

    public static boolean isHWSimpleBoardEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.HIGHWAY_SIMPLE_BOARD, true);
    }

    public static boolean isHighwayEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_HIGHWAY_ENABLE, true);
    }

    public static boolean isIPOGuideFirstShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.IS_IPO_GUIDE_FIRST_SHOW, true);
    }

    public static boolean isIpoRoadCondOnOrOff() {
        if (mPreferenceHelper == null) {
            return false;
        }
        return !C4820j.m21710e() ? mPreferenceHelper.m38137a(SettingParams.Key.NAVI_ROADCOND_ON_OFF, false) : mPreferenceHelper.m38137a(SettingParams.Key.NAVI_IPO_ROADCOND_ON_OFF, false);
    }

    public static boolean isJamRoadGuideShown() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.JAM_ROAD_GUIDE_IS_SHOWN, false);
    }

    public static boolean isLaneLineDebugEnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_USE_LANELINE_DEBUG, false);
    }

    public static boolean isLaneLineEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_LANE_LINE_ENABLE, true);
    }

    public static boolean isLargeScreenDebugEnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_LARGE_SCREEN_DEBUG, false);
    }

    public static boolean isLeakEnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.LEAK_CANARY_FUNCTION_STATUS, false);
    }

    public static boolean isLightQuietEnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.LIGHT_NAVI_QUIET, false);
    }

    public static boolean isLightRedPointEverShown() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.LIGHT_RED_POINT, false);
    }

    public static boolean isLightSavePowerEnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.LIGHT_NAVI_SAVE_POWER, false);
    }

    public static boolean isLocationShareBtnNeedNewTag() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_SHOW_LOCATION_SHARE_BTN_NEW_TAG, true);
    }

    public static boolean isLocationShareOnline() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_LOCATION_SHARE_FUNC_ONLINE, true);
    }

    public static boolean isLocationShareOpen() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_LOCATION_SHARE_FUNC_OPEN, true);
    }

    public static boolean isLocationShareUsing() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_LOCATION_SHARE_FUNC_USING, false);
    }

    public static boolean isMainAuxiliaryOrBridgeEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_MAIN_AUXILIARY_OR_BRIDGE, true);
    }

    public static boolean isMeasurementEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_MEASUREMENT_ENABLE, true);
    }

    public static boolean isMonkey() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_MONKEY, false);
    }

    public static boolean isMoreBtnNeedNewTag() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_SHOW_MORE_BTN_NEW_TAG, false);
    }

    public static boolean isMultiRouteEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_OPEN_MULTI_ROUTE, true);
    }

    public static boolean isNavEndYellowBannerFirstClick() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_END_YELLOW_BANNER_CLICK, true);
    }

    public static boolean isNavEndYellowBannerFirstShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_END_YELLOW_BANNER_SHOW, true);
    }

    public static boolean isNaviAutoCheckNewData() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_AUTO_CHECK_NEW_DATA, true);
    }

    public static boolean isNaviDisclaimerShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_SHOW_DISCLAIMER, true);
    }

    public static boolean isNaviRealHistoryITS() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_REAL_HISTORY_ITS, true);
    }

    public static boolean isNaviSafeTipsShowed() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_SAFEGUARD_TIPS_SHOWED, false);
    }

    public static boolean isNodeClick() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_OPEN_NODE_CLICK, true);
    }

    public static boolean isNoviceMode() {
        return getNavPreferMode() == 1;
    }

    public static boolean isOpenInquiryEventSwitch() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.BN_INQUIRY_EVENT_SWITCH_IS_OPEN, true);
    }

    public static boolean isOpenRememberRoutePrefer() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_ROUTE_PREFER_REMEMBER_IS_OPEN, false);
    }

    public static boolean isOrientationBtnNeedNewTag() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_ORITATION_BTN_NEW_TAG, true);
    }

    public static boolean isOrientationLandscapeByUser() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_ORIENTATION_LANDSCAPE_BY_USER, false);
    }

    public static boolean isPhoneStateDeclareShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_SHOW_PHONE_STATE_DECLARE, true);
    }

    public static boolean isPlayBackgroundSpeak() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_PLAY_BACKGROUND_SPEAK, true);
    }

    public static boolean isPlayVoiceWhenCalling() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_PLAY_VOICE_WHEN_CALLING, false);
    }

    public static boolean isPreferenceInited() {
        boolean z10 = true;
        if (mPreferenceHelper != null) {
            return true;
        }
        synchronized (BNSettingManager.class) {
            if (mPreferenceHelper == null) {
                z10 = false;
            }
        }
        return z10;
    }

    public static boolean isQuitNaviEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_QUIT_NAVI_ENABLE, true);
    }

    public static boolean isRGFloatOpenGuideHasShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.RG_FLOAT_OPEN_GUIDE_SHOW, false);
    }

    public static boolean isRecordingHighDefinition() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("video_high_definition", true);
    }

    public static boolean isRefreshButtonVisible() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_REFRESH_BUTTON, true);
    }

    public static boolean isRememberLaunchMode() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_REMEMBER_LAUNCH_MODE, false);
    }

    public static boolean isRoadBarStyle() {
        return getIsShowMapSwitch() != 0;
    }

    public static boolean isRoadCondOnOrOff() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_ROADCOND_ON_OFF, false);
    }

    public static boolean isRoadConditionAllowClick() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.RC_IS_ALLOW_CLICK, true);
    }

    public static boolean isRoadConditionButtonVisible() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_ROAD_CONDITION_BUTTON, true);
    }

    public static boolean isRoadConditionShowAvoid() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.RC_IS_SHOW_AVOID, true);
    }

    public static boolean isRoadConditionSpeakEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.Navi_RoadCondition_Speak, true);
    }

    public static boolean isRoadNameEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_ROAD_NAME_ENABLE, true);
    }

    public static boolean isRootScreenOpen() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_ROOT_SCREEN, false);
    }

    public static boolean isRootScreenshotPermitted() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a("screenshot_root_user_permission", true);
    }

    public static boolean isRpNoUidDialogDebugEnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_RP_NO_UID_DIALOG_DEBUG, false);
    }

    public static boolean isSaftyDriveSpeakEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.Navi_SaftyDrive_Speak, true);
    }

    public static boolean isScenicBroadcastOpen() {
        if (mPreferenceHelper == null) {
            return false;
        }
        if (C5044f.m23195c().f24119c.f24260H) {
            return mPreferenceHelper.m38137a(SettingParams.Key.BN_SCENIC_BROADCAST_OPEN, true);
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "scenic_broadcast cloud close");
        }
        return false;
    }

    public static boolean isSensorCheckDebugEnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_SENSOR_CHECK_DEBUG, true);
    }

    public static boolean isSettingButtonVisible() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_SETTING_BUTTON, true);
    }

    public static boolean isShowJavaLog() {
        if (mPreferenceHelper == null) {
            return false;
        }
        return C4820j.m21710e() ? mPreferenceHelper.m38137a(SettingParams.Key.NAVI_SHOW_JAVA_LOG, false) : LogUtil.LOGGABLE;
    }

    public static boolean isShowNativeLog() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_SHOW_NATIVE_LOG, false);
    }

    public static boolean isShowNaviAsr() {
        return true;
    }

    public static boolean isShowNaviWeatherTips() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_WEATHER_BTN_TIPS_HAS_SHOW, false);
    }

    public static boolean isShowNoHighWayBubbleLast() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_LAST_IS_SHOW_NO_HIGH_WAY_BUBBLE, false);
    }

    public static boolean isShowPersonalizeVoiceGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.VOICE_PERSONALIZE_VOICE_GUIDE, true);
    }

    public static boolean isShowRGZoomInBtn() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.RG_ZOOM_IN_BTN_SHOW, true);
    }

    public static boolean isShowRemindDialog() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_REMIND_DIALOG, true);
    }

    public static boolean isShowRouteResultAvoidJamBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_IS_SHOW_AVOID_JAM_BUBBLE, false);
    }

    public static boolean isShowRouteResultCancelFavoriteBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_IS_SHOW_CANCEL_FAVORITE_BUBBLE, false);
    }

    public static boolean isShowRouteResultFavoriteBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_IS_SHOW_FAVORITE_BUBBLE, false);
    }

    public static boolean isShowRouteResultNearbySearchChargeBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_IS_SHOW_NEARBY_SEARCH_CHARGE_BUBBLE, false);
    }

    public static boolean isShowRouteResultToOnlineBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_IS_SHOW_TO_ONLINE_BUBBLE, false);
    }

    public static boolean isShowRouteResultWeatherGuideBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_IS_SHOW_WEATHER_GUIDE_BUBBLE, false);
    }

    public static boolean isShowedBroadcastContentBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_IS_SHOW_BROADCAST_CONTENT_BUBBLE_IN_RR, false);
    }

    public static boolean isShowedDrivingHabitEnter() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_ROUTE_SORT__IS_SHOW_DRIVING_HABIT, false);
    }

    public static boolean isShowedLessChargeBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_IS_SHOW_LESS_CHARGE_BUBBLE, false);
    }

    public static boolean isShowedLightNaviBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_IS_SHOW_LIGHT_NAVI_BUBBLE, false);
    }

    public static boolean isShowedRouteResultFavoriteGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_FAVORITE_GUIDE, false);
    }

    public static boolean isShowedRouteResultFutureTripGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_FUTURE_TRIP_GUIDE, false);
    }

    public static boolean isShowedRouteResultIntelliDriveGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_INTELLI_DRIVE_GUIDE, false);
    }

    public static boolean isShowedRouteResultPickUpLimitGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_PICKUP_LIMIT_GUIDE, false);
    }

    public static boolean isShowedRouteResultRcPredictionGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_RC_PREDICTION_GUIDE, false);
    }

    public static boolean isShowedRouteResultRefreshGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_REFRESH_GUIDE, false);
    }

    public static boolean isShowedRouteResultTruckGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_APPROACH_GUIDE, false);
    }

    public static boolean isShowedRouteResultWeatherAndDownloadGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_WEATHER_AND_DOWNLOAD_GUIDE, false);
    }

    public static boolean isShowedTruckProPlateGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.TRUCK_PRO_PLATE_GUIDE, false);
    }

    public static boolean isShowedTruckProUseGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.TRUCK_PRO_USE_GUIDE, false);
    }

    public static boolean isShowingDrivingTool() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a("showing_driving_tool", false);
    }

    public static boolean isSpeedCameraSpeakEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.Navi_SpeedCamera_Speak, true);
    }

    public static boolean isStartByFullView() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVING_START_BY_FULLVIEW, true);
    }

    public static boolean isStraightDirectSpeakEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.Navi_StraightDirect_Speak, true);
    }

    public static boolean isTestEnvironment() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_TEST_ENVIRONMENT, false);
    }

    public static boolean isToolboxChargingMoveToBack() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.ROUTE_RESULT_TOOLBOX_CHARGING_MOVE_TO_BACK, false);
    }

    public static boolean isTrackLocateGuide() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.SP_TRACK_LOCATE_GUIDE, false);
    }

    public static boolean isUgcButtonEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_UGC_BUTTON_ENABLE, false);
    }

    public static boolean isUseHttpsOfflineURL() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_USE_HTTPS_OFFLINE_URL, false);
    }

    public static boolean isUseOldSetting() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.USE_OLD_SETTING, false);
    }

    public static boolean isUseTextureViewDebugEnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_USE_TEXTUREVIEW_DEBUG, false);
    }

    public static boolean isUserAccountOnline() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.SP_ACCOUNT_ONLINE, true);
    }

    public static boolean isUsingMapMode() {
        return mPreferenceHelper == null || getCurrentUsingMode() == 1;
    }

    public static boolean isVDREnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.VDR_FUNCTION_STATUS, true);
    }

    public static boolean isVDRMockForDebugEnabled() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.VDR_MOCK_FOR_DEBUG, false);
    }

    public static boolean isViaPreferRoutePlanEnable() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_VIA_PREFER_ROUTE_PLAN, false);
    }

    public static boolean isVoiceBtnNeedNewTag() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_VOICE_BTN_NEW_TAG, false);
    }

    public static boolean isVoiceBtnTipsPlayed() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_VOICE_BTN_TIPS_PLAYED, false);
    }

    public static boolean isVoiceBtnTipsShowed() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_VOICE_BTN_TIPS_SHOWED, false);
    }

    public static boolean isVoiceButtonVisible() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_VOICE_BUTTON, true);
    }

    public static boolean isXDAwakened() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.NAVI_XD_AWAKEND, false);
    }

    public static boolean isZoomButtonVisible() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38137a(SettingParams.Key.NAV_ZOOM_BUTTON, true);
    }

    private static void loadDefaultValue() {
        mPreferenceHelper.m38144b(SettingParams.Key.FIRST_INSTALL_USER, C7261e0.m38059g(C4665a.m20958c().m20959a()));
        if (containsKey(SettingParams.Key.NAVI_DIY_VOICE_MODE)) {
            return;
        }
        int voiceMode = getVoiceMode();
        if (voiceMode == 0 || voiceMode == 1) {
            setDiyVoiceMode(voiceMode);
        } else if (C4820j.m21708c()) {
            setDiyVoiceMode(1);
        } else {
            setDiyVoiceMode(0);
        }
    }

    private static int[] parseStringToIntArray(String str, int i10) {
        int[] iArr = new int[i10];
        String[] strArrSplit = str.split(SystemInfoUtil.COLON);
        if (strArrSplit == null || strArrSplit.length != i10) {
            return new int[i10];
        }
        for (int i11 = 0; i11 < i10; i11++) {
            try {
                iArr[i11] = Integer.parseInt(strArrSplit[i11]);
            } catch (NumberFormatException unused) {
                LogUtil.m37974e("BNSettingMananger", "parseStringToIntArray = " + str + ", can not format to int[]");
                return new int[i10];
            }
        }
        return iArr;
    }

    public static void putBluetoothDialogShowTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 != null) {
            c7269i0.m38142b(SettingParams.Key.NAVI_BLUETOOTH_DIALOG_SHOW_TIME, j10);
        }
    }

    public static boolean putBoolean(String str, boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(str, z10);
    }

    public static boolean putFloat(String str, float f10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38140b(str, f10);
    }

    public static void putHighwayPlayTtsTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 != null) {
            c7269i0.m38142b(SettingParams.Key.NAVI_HIGHWAY_PLAY_TTS_TIME, j10);
        }
    }

    public static boolean putInt(String str, int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(str, i10);
    }

    public static boolean putLightCommutePreferMode(int i10) {
        return putInt(SettingParams.Key.COMMUTE_FUN_PREFER, i10);
    }

    public static boolean putLong(String str, long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38142b(str, j10);
    }

    public static boolean putNavPreferMode(int i10) {
        if (i10 != 0) {
            getPreferenceHelper().m38144b(SettingParams.Key.HAS_TURN_ON_ROOKIE_MODE, true);
        } else if (getPreferenceHelper().m38136a(SettingParams.Key.ENTER_NAVI_BY_ROOKIE_MODE)) {
            C7411b.m39083r().mo21702a("13.2.0", "1");
        } else {
            C7411b.m39083r().mo21702a("13.2.0", "0");
        }
        return putInt(SettingParams.Key.NAV_MODE_PREFER, i10);
    }

    public static void putRookieEventOpStartTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38142b(SettingParams.Key.ROOKIE_EVENT_OP_START_TIME, j10);
    }

    public static boolean putString(String str, String str2) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(str, str2);
    }

    public static void putTLCruiseFirstEnter(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 != null) {
            c7269i0.m38144b(SettingParams.Key.TL_CRUISE_FIRST_TIME, z10);
        }
    }

    public static void putTLCruiseLevel(float f10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 != null) {
            c7269i0.m38140b(SettingParams.Key.TL_CRUISE_USER_LEVEL, f10);
        }
    }

    public static void putTLCruiseOverLooking(float f10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 != null) {
            c7269i0.m38140b(SettingParams.Key.TL_CRUISE_USER_OVERLOOKING, f10);
        }
    }

    public static void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38135a(onSharedPreferenceChangeListener);
    }

    public static void removeKey(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38145c(str);
    }

    public static boolean saveFirstGuide(String str, boolean z10) {
        LogUtil.m37974e(TAG, "saveFirstGuide-> key: " + str + ", value: " + z10);
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            LogUtil.m37974e(TAG, "saveFirstGuide-> mPreferenceHelper == null, return false!");
            return false;
        }
        String strTrim = c7269i0.m38134a(SettingParams.Key.BN_FIRST_GUIDE, "").trim();
        try {
            JSONObject jSONObject = C7283p0.m38228d(strTrim) ? new JSONObject() : new JSONObject(strTrim);
            jSONObject.put(str, z10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "saveFirstGuide-> firstGuideStr= " + strTrim + ", mJsonObj= " + jSONObject);
            }
            mPreferenceHelper.m38143b(SettingParams.Key.BN_FIRST_GUIDE, jSONObject.toString());
            return true;
        } catch (JSONException e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
                LogUtil.printException("saveFirstGuide", e10);
            }
            return false;
        }
    }

    public static boolean saveLocalPreferenceLocal(int i10, String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38141b("local.count.time", i10);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return mPreferenceHelper.m38143b("local.count.title", str);
    }

    public static void set3DCarLogoBubbleTimes(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.SHOW_3D_CARLOGO_BUBBLE_TIMES, i10);
    }

    public static boolean set3DCarLogoFilePath(String str, String str2) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(str, str2);
    }

    public static void setAddressUploadTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38142b(SettingParams.Key.ADDRESS_LAST_UPLOAD_TIME, j10);
    }

    public static void setAlwaysBright(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_ALWAYS_BRIGHT, z10);
    }

    public static void setAnalogQuitButtonVisible(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ANALOG_QUIT_BUTTON, z10);
    }

    public static void setAnalogSpeedButtonVisible(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ANALOG_SPEED_BUTTON, z10);
    }

    public static void setAnalogSwitchButtonVisible(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ANALOG_SWITCH_BUTTON, z10);
    }

    public static void setAntiCheatOpen(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_ANTI_CHEAT, z10);
    }

    public static boolean setArMock(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.NAV_AR_MOCK, z10);
    }

    public static boolean setArNavOrientation(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.AR_NAV_ORIENTATION, i10);
    }

    public static boolean setArNavState(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.AR_NAV_STATE, i10);
    }

    public static boolean setArRecord(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.NAV_AR_RECORD, z10);
    }

    public static void setAsrFirstUse(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ASR_FIRST_USE, z10);
    }

    public static void setAutoEnterLightNavi(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_AUTO_ENTER_LIGHT_NAVI, z10);
    }

    public static void setAutoLevelMode(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_AUTO_LEVEL, z10);
    }

    public static void setAutoUpdateNewData(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_AUTO_UPDATE_NEW_DATA, z10);
    }

    public static void setAvoidanceNotificationVisible(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_AVOIDANCE_NOTIFICATION, z10);
    }

    public static void setAvoidanceReminderVisible(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_AVOIDANCE_REMINDER, z10);
    }

    public static void setBlueToothName(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.NAVI_BLUE_TOOTH_NAME, str);
    }

    public static void setBlueToothPhoneChannel(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_BLUE_TOOTH_PHONE_CHANNEL, z10);
    }

    public static void setBluetoothChannelMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_BLUETOOTH_CHANNEL_MODE, i10);
    }

    public static void setBluetoothGuideShowed() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_BT_GUIDE_SHOWED, true);
    }

    public static void setBottomBarType(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.BOTTOM_BAR_TYPE, i10);
    }

    public static boolean setBrandId(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAV_CAR_BRAND_ID, i10);
    }

    public static boolean setCanShowCommuteEntrance(boolean z10) {
        return putBoolean(SettingParams.Key.COMMUTE_FUN, z10);
    }

    public static boolean setCarIcon(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(SettingParams.Key.NAV_CAR_ICON, str);
    }

    public static void setCarIconOffsetForLightNavi(int i10, int i11) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.LIGHT_NAV_CAR_ICON_OFFSET, i10 + SystemInfoUtil.COLON + i11);
    }

    public static void setCarIconOffsetForNavi(int i10, int i11) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.PROFESSIONAL_NAV_CAR_ICON_OFFSET, i10 + SystemInfoUtil.COLON + i11);
    }

    public static boolean setCarPassportIds(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(SettingParams.Key.NAV_CAR_PASSPORT_IDS, str);
    }

    public static void setCarPlateToLocal(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null || str == null) {
            return;
        }
        c7269i0.m38139b(SettingParams.Key.CAR_PLATE_NUM);
        mPreferenceHelper.m38143b(SettingParams.Key.CAR_PLATE_NUM_NEW, Base64.encodeToString(str.getBytes(), 0));
    }

    public static void setCarPowerTypeToLocal(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.CAR_POWER_TYPE, i10);
    }

    public static void setCarRouteUseCarOwnerPlate(boolean z10) {
        mPreferenceHelper.m38144b(SettingParams.Key.ROUTE_USE_CAROWNER_PLATE, z10);
    }

    public static boolean setChargeAreaTipDisplay(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAVI_CHARGE_AREA_TIP_DISPLAY_COUNT, i10);
    }

    public static boolean setChargeAreaTipTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38142b(SettingParams.Key.NAVI_CHARGE_AREA_TIP_DISPLAY_TIME, j10);
    }

    public static void setCloseAsrWakeUpPowerSave(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.CLOSE_ASR_WAKEUP_POWER_SAVE, z10);
    }

    public static void setColladaStatus(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.COLLADA_SWITCH, z10);
    }

    public static boolean setCommuteRouteTabConcernRoadGuidCanShowState(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.COMMUTE_ROUTE_TAB_CONCERN_GUIDE, z10);
    }

    public static void setCruiseSafeGuardShow(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.CRUISE_SAFE_GUARD_SHOW, z10);
    }

    public static void setCurrentUsingMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 1 || i10 == 2) {
            c7269i0.m38141b(SettingParams.Key.SP_USING_MODE, i10);
        }
    }

    public static void setDayNightGuideHasShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.DAY_NIGHT_GUIDE_HAS_SHOW, true);
    }

    public static void setDebugModeCalcRoadVersion(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.DEBUG_MODE_CALC_ROAD_VERSION, str);
    }

    public static void setDebugModeRouteGuideVersion(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.DEBUG_MODE_ROUTE_GUIDE_VERSION, str);
    }

    public static void setDefaultDayAndNightModeFromCloud(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_DEFAULT_MODE_DAY_AND_NIGHT_FROM_CLOUD, i10);
    }

    public static void setDefaultLaunchMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            c7269i0.m38141b(SettingParams.Key.NAVI_DEFAULT_LAUNCH_MODE, i10);
        }
    }

    public static void setDefaultRouteSort(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_DEFAULT_ROUTE_SORT, i10);
    }

    public static void setDestParkClicked() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_DEST_PARK_SWITCH_CLICKED, true);
    }

    public static void setDisclaimerShow(String str, boolean z10) {
        if (mPreferenceHelper == null || TextUtils.isEmpty(str)) {
            return;
        }
        mPreferenceHelper.m38144b(str, z10);
    }

    public static void setDispatchTag(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAV_DISPATCH_TAG, i10);
    }

    public static void setDistrictId(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.SEARCH_DISTRICT_ID, i10);
    }

    public static void setDistrictName(String str) {
        if (mPreferenceHelper == null || TextUtils.isEmpty(str)) {
            return;
        }
        mPreferenceHelper.m38143b(SettingParams.Key.SEARCH_DISTRICT_NAME, str);
    }

    public static void setDiyCustomModeValue(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38142b(SettingParams.Key.NAVI_DIY_CUSTOM_MODE_VALUE, j10);
    }

    public static void setDiySpeakAutoChangeAidCancelCount(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_DIY_VOICE_AUTO_CHANGE_AID_CANCEL, i10);
    }

    public static void setDiySpeakAutoChangeInMusic(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_DIY_VOICE_AUTO_CHANGE_IN_MUSIC, z10);
    }

    public static void setDiySpeakMusicAidCount(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_DIY_VOICE_MUSIC_AID_COUNT, i10);
    }

    public static boolean setDiySwitchGuideShowTimes(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.DIY_SWITCH_GUIDE_SHOW_TIMES_IN_NAVI, i10);
    }

    public static void setDiyVoiceMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_DIY_VOICE_MODE, i10);
    }

    public static void setDiyVoiceModeOpen(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_DIY_VOICE_MODE_OPEN, z10);
    }

    public static void setDiyVoiceSwitchGuideShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_DIY_VOICE_MODE_SWITCH_GUIDE, true);
    }

    public static void setDragFavoriteButton() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_IS_DRAG_FAVORITE_ROUTE_BUTTON, true);
    }

    public static void setDynaPreload(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.DYNA_UI_PRELOAD, z10);
    }

    public static void setElecCameraSpeakEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.Navi_ElecCamera_Speak, z10);
    }

    public static boolean setEnable(String str, boolean z10) {
        if (mPreferenceHelper == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return mPreferenceHelper.m38144b(str, z10);
    }

    public static void setEndNode(RoutePlanNode routePlanNode) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b("mName", routePlanNode.getName());
        if (routePlanNode.getGeoPoint() != null) {
            mPreferenceHelper.m38143b("location", routePlanNode.getLatitudeE6() + SystemInfoUtil.COMMA + routePlanNode.getLongitudeE6());
        }
    }

    public static boolean setEnergyDefaultPlate(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null || str == null) {
            return false;
        }
        c7269i0.m38139b(SettingParams.Key.NAV_ENERGY_DEFAULT_PLATE);
        return mPreferenceHelper.m38143b(SettingParams.Key.NAV_ENERGY_DEFAULT_PLATE_NEW, Base64.encodeToString(str.getBytes(), 0));
    }

    public static boolean setEngBrandId(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAV_ENG_BRAND_ID, i10);
    }

    public static boolean setEngCarIcon(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(SettingParams.Key.NAV_ENG_ICON, str);
    }

    public static boolean setEngEtcClass(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAV_ENG_ETC_CLASS, i10);
    }

    public static boolean setEngEtcColor(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAV_ENG_ETC_COLOR, i10);
    }

    public static boolean setEngIsEtc(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAV_ENG_IS_ETC, i10);
    }

    public static boolean setEngPassportIds(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(SettingParams.Key.NAV_ENG_PASSPORT_IDS, str);
    }

    public static boolean setEtcClass(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAV_CAR_ETC_CLASS, i10);
    }

    public static boolean setEtcColor(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAV_CAR_ETC_COLOR, i10);
    }

    public static void setExecutedCarForceToNewEng(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_CAR_FORCE_TO_NEW_ENG, z10);
    }

    public static void setFellowButtonClick(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.FELLOW_IS_BUTTON_CLICK, z10);
    }

    public static void setFellowCity(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.FELLOW_DEBUG_CITY_NAME, i10);
    }

    public static void setFellowDebug(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_FELLOW_DEBUG, z10);
    }

    public static void setFellowSupport(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.FELLOW_SUPPORT, z10);
    }

    public static void setFellowSwitchStatus(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.FELLOW_SWITCH, z10);
    }

    public static void setFellowTipsShow(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.FELLOW_TIPS_SHOW, z10);
    }

    public static void setFellowTipsTTSPlayCount(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.FELLOW_PREFER_TIPS_TTS_COUNT, i10);
    }

    public static void setFellowTipsTTSStr(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.FELLOW_PREFER_TIPS_TTS_KEY, str);
    }

    public static void setFirstCarLogoGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_FIRST_CAR_LOGO_GUIDE, z10);
    }

    public static void setFirstClickChangePrefer(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("NAVI_XD_SCENE_AID_CHANGE_PREFER", z10);
    }

    public static void setFirstClickDayNight(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_XD_SCENE_AID_DAYNIGHT, z10);
    }

    public static void setFirstClickUgcUpload(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_XD_SCENE_AID_UGC_UPLOAD, z10);
    }

    public static void setFirstClickVoiceMode(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_XD_SCENE_AID_VOICE_MODE, z10);
    }

    public static void setFirstGuideModeChecked(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_FIRST_GUIDE_MODE_GUIDE, z10);
    }

    public static void setFirstHolidayShow(int i10, boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.HOLIDAY_RED_GIFT + i10, z10);
    }

    public static void setFirstItsOn(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.FIRST_ITS_ON, z10);
    }

    public static void setFirstMoreMenuGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_FIRST_MORE_MENU_GUIDE, z10);
    }

    public static void setFirstRCStyleGuide(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.FIRST_GUIDE_PANEL_MODE_GUIDE_SHOW, i10);
    }

    public static void setFirstRefreshRoute(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_XD_SCENE_AID_REFRESH_ROUTE, z10);
    }

    public static void setFirstRoutePlanTag(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.FIRST_ROUTE_PLAN, z10);
    }

    public static void setFirstSwitchRoute(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_XD_SCENE_AID_SWITCH_ROUTE, z10);
    }

    public static void setFirstUseLightNaviPowerMode(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.IS_LIGHT_POWER_MODE_FIRST_ENABLE, z10);
    }

    public static void setFirstVoiceGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_FIRST_VOICE_GUIDE, z10);
    }

    public static void setFirstVoiceNotifyGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.FIRST_VOICE_NOTIFY_GUIDE, z10);
    }

    public static void setFloatMode(int i10) {
        putInt(SettingParams.Key.RG_FLOAT_MODE, i10);
    }

    public static void setFristBlueToothChannelGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_FIRST_BLUE_TOOTH_CHANNEL_GUIDE, z10);
    }

    public static void setFristMenuGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_FIRST_MENU_GUIDE, z10);
    }

    public static boolean setFutureTripEtaDebugUrl(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(SettingParams.Key.NAVI_FUTURE_TRIP_ETA_URL, str);
    }

    public static boolean setFutureTripInfo(String str) {
        return putString(SettingParams.Key.ROUTE_FUTURE_TRIP_INFO, str);
    }

    public static void setGPSDebug(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_GPS_DEBUG, z10);
    }

    public static void setGPSHotStart(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_GPS_HOT_STAST, z10);
    }

    public static void setGpsCloseVdrFunctionNormal(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.GPS_CLOSE_VDR_FUNCTION_NORMAL, i10);
    }

    public static void setGpsNeverClose(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_NEVER_CLOSE_GPS, z10);
    }

    public static void setHUDSDKSwitch(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.HUD_SDK_SWITCH, i10);
    }

    public static void setHWSimpleBoardEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.HIGHWAY_SIMPLE_BOARD, z10);
    }

    public static void setHasAsrUploadAddress(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.HAS_UPLOAD_ADDRESS, i10);
    }

    public static void setHasRouteSortCardGuideShow(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_ROUTE_SORT_CAR_RESULT_CARD_GUIDE, z10);
    }

    public static void setHasRouteSortSettingGuideShow(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_ROUTE_SORT_SETTING_PAGE_GUIDE, z10);
    }

    public static void setHasShowUserGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.USER_GUIDE_STATE, z10);
    }

    public static void setHasVoiceRecommendClicked(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_VOICE_RECOMMEN_HAS_CLICKED, z10);
    }

    public static void setHdScreenMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.HD_NAVI_SCREEN_MODE, i10);
    }

    public static void setHighwayEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_HIGHWAY_ENABLE, z10);
    }

    public static void setHudMirroShow(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.HUD_MIRRO_SHOW, z10);
    }

    public static void setICBCCommercializeYellowBannerTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38142b(SettingParams.Key.YELLOW_BANNE_ICBC_COMMERCIALIZE_TIME, j10);
    }

    public static void setIPOGuideFirstShow(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.IS_IPO_GUIDE_FIRST_SHOW, z10);
    }

    public static void setIPOGuideShowTime(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.IPO_GUIDE_SHOW_TIME, i10);
    }

    public static void setIPOLockGuideTime(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.IPO_NAVI_LOCK_GUIDE, i10);
    }

    public static void setInitCloudCfg(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_INIT_CLOUD_CFG, z10);
    }

    public static void setInitCloudCfgUrl(String str) {
        if (mPreferenceHelper == null || TextUtils.isEmpty(str)) {
            return;
        }
        mPreferenceHelper.m38143b(SettingParams.Key.NAVI_INIT_CLOUD_CFG_URL, str);
    }

    public static void setInquiryEventSwitch(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.BN_INQUIRY_EVENT_SWITCH_IS_OPEN, z10);
    }

    public static void setIpoRoadCondOnOff(boolean z10) {
        if (mPreferenceHelper == null) {
            return;
        }
        if (C4820j.m21710e()) {
            mPreferenceHelper.m38144b(SettingParams.Key.NAVI_IPO_ROADCOND_ON_OFF, z10);
        } else {
            mPreferenceHelper.m38144b(SettingParams.Key.NAVI_ROADCOND_ON_OFF, z10);
        }
    }

    public static void setIsAutoQuitWhenArrived(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_AUTO_QUIT_ARRIVE, z10);
    }

    public static boolean setIsBroadcastContentBubbleShown(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_IS_SHOW_BROADCAST_CONTENT_BUBBLE_IN_RR, z10);
    }

    public static boolean setIsClickedSettingItemInToolBox(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.IS_CLICKED_TOOLBOX_SETTING_ITEM, z10);
    }

    public static boolean setIsClickedSettingPageNaviSettingItem(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.IS_CLICKED_SETTING_PAGE_NAVI_SETTING_ITEM, z10);
    }

    public static boolean setIsEnteredAdditionSettingPage(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.ADDITION_PAGE_VISITED, z10);
    }

    public static boolean setIsEnteredBroadcastContentSettingPage(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_IS_ENTERED_BROADCAST_CONTENT_PAGE, z10);
    }

    public static boolean setIsEnteredNaviVoiceSettingPage(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.IS_ENTERED_NAVI_VOICE_SETTING_PAGE, z10);
    }

    public static boolean setIsEnteredNavingSettingPage(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.NAVING_SETTING_VISITED, z10);
    }

    public static boolean setIsEtc(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAV_CAR_IS_ETC, i10);
    }

    public static boolean setIsNewEnergyCar(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAV_CAR_IS_NEW_ENERGY, i10);
    }

    public static void setIsOpenRememberRoutePrefer(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_ROUTE_PREFER_REMEMBER_IS_OPEN, z10);
    }

    public static boolean setIsPickUp(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAV_CAR_IS_PICKUP, i10);
    }

    public static void setIsShowMapSwitch(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_SHOW_NEW_MAP_SWITCH, i10);
    }

    public static void setIsShowRGZoomInBtn(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.RG_ZOOM_IN_BTN_SHOW, z10);
    }

    public static boolean setIsShowedDrivingHabitEnter(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_ROUTE_SORT__IS_SHOW_DRIVING_HABIT, z10);
        return true;
    }

    public static boolean setIsShowedLessChargeBubble(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_IS_SHOW_LESS_CHARGE_BUBBLE, z10);
        return true;
    }

    public static boolean setIsShowedLightNaviBubble(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_IS_SHOW_LIGHT_NAVI_BUBBLE, z10);
        return true;
    }

    public static void setJMutiplyMode(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.J_MUTIPLY_MODE, z10);
    }

    public static void setJamRoadGuideIsShown(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.JAM_ROAD_GUIDE_IS_SHOWN, z10);
    }

    public static boolean setLaneLineDebugEnabled(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.NAVI_USE_LANELINE_DEBUG, z10);
    }

    public static void setLaneLineEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_LANE_LINE_ENABLE, z10);
    }

    public static boolean setLargeScreenDebugEnabled(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.NAVI_LARGE_SCREEN_DEBUG, z10);
    }

    public static void setLast3DCarLogoBubbleText(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.LAST_SHOW_3D_CARLOGO_BUBBLE_TEXT, str);
    }

    public static void setLast3DCarLogoBubbleTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38142b(SettingParams.Key.LAST_SHOW_3D_CARLOGO_BUBBLE_TIME, j10);
    }

    public static void setLastCloseCarHomeDialogVersion(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.LAST_CLOSE_CAR_HOME_DIALOG_VERSION, i10);
    }

    public static void setLastCloseCarHomeTipVersion(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.LAST_CLOSE_CAR_HOME_TIP_VERSION, i10);
    }

    public static void setLastCloseNeHomeDialogVersion(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.LAST_CLOSE_NE_HOME_DIALOG_VERSION, i10);
    }

    public static void setLastDrivingInfo(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b("driving_tool_info", str);
    }

    public static void setLastQuietMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 2 || i10 == 3) {
            c7269i0.m38141b(SettingParams.Key.NAVI_LAST_QUIET_MODE, i10);
        }
    }

    public static void setLastRouteSearchMCarPrefer(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("", "routesort setLastRouteSearchMCarPrefer " + i10);
        }
        C4666b.m21065h(i10);
    }

    public static void setLightNaviRouteMargin(int i10, int i11, int i12, int i13) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.LIGHT_NAV_ROUTE_VIEW_SIZE, i10 + SystemInfoUtil.COLON + i11 + SystemInfoUtil.COLON + i12 + SystemInfoUtil.COLON + i13);
    }

    public static void setLightQuiet(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.LIGHT_NAVI_QUIET, z10);
    }

    public static boolean setLightRedPointEverShown(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.LIGHT_RED_POINT, z10);
    }

    public static void setLightSavePowerState(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.LIGHT_NAVI_SAVE_POWER, z10);
    }

    public static boolean setLightUserGuideState(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.LIGHT_USER_GUIDE, z10);
        return true;
    }

    public static boolean setLocalChargingPrefer(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(SettingParams.Key.NAV_CAR_NEW_ENERGY_CHARGE_PREFER, str);
    }

    public static void setLocationShareBtnNeedNewTag(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_SHOW_LOCATION_SHARE_BTN_NEW_TAG, z10);
    }

    public static void setLocationShareOnline(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_LOCATION_SHARE_FUNC_ONLINE, z10);
    }

    public static void setLocationShareOpen(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_LOCATION_SHARE_FUNC_OPEN, z10);
    }

    public static void setLocationShareUsing(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_LOCATION_SHARE_FUNC_USING, z10);
    }

    public static Boolean setMaiDouGuideIsShow(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        return c7269i0 == null ? Boolean.FALSE : Boolean.valueOf(c7269i0.m38144b(SettingParams.Key.NAVI_VOICE_MAIDOU_GUIDE, z10));
    }

    public static void setMainAuxiliaryOrBridgeEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_MAIN_AUXILIARY_OR_BRIDGE, z10);
    }

    @Deprecated
    public static void setMapMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_MAP_MODE, i10);
    }

    public static void setMapsStartTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38142b(SettingParams.Key.MAPS_INIT_TIME, j10);
    }

    public static void setMeasurementEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_MEASUREMENT_ENABLE, z10);
    }

    public static void setMiniMapLicense(boolean z10) {
        if (mPreferenceHelper == null) {
            return;
        }
        LogUtil.m37973d(TAG, "setMiniMapLicense = " + z10);
        mPreferenceHelper.m38144b(SettingParams.Key.MINIMAP_LICENSE, z10);
    }

    public static void setMonkey(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_MONKEY, z10);
    }

    public static void setMoreBtnNeedNewTag(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_SHOW_MORE_BTN_NEW_TAG, z10);
    }

    public static void setMultiRouteEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_OPEN_MULTI_ROUTE, z10);
        C5256l.m25012f().m25017d();
    }

    public static void setNavEndYellowBannerFirstClick(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_END_YELLOW_BANNER_CLICK, z10);
    }

    public static void setNavEndYellowBannerFirstShow(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_END_YELLOW_BANNER_SHOW, z10);
    }

    public static void setNaviAutoCheckNewData(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_AUTO_CHECK_NEW_DATA, z10);
    }

    public static void setNaviDayAndNightMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        if (1 == i10 || 2 == i10 || 3 == i10) {
            c7269i0.m38141b(SettingParams.Key.NAVI_MODE_DAY_AND_NIGHT, i10);
            C4547a.getInstance().m20138c(i10);
        }
    }

    public static void setNaviDisclaimerShow(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_SHOW_DISCLAIMER, z10);
    }

    public static void setNaviSafeTipsShowed() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_SAFEGUARD_TIPS_SHOWED, true);
    }

    public static boolean setNewEnergyBrand(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(SettingParams.Key.NAV_CAR_BRAND, str);
    }

    public static boolean setNewEnergyBrandModel(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(SettingParams.Key.NAV_CAR_BRAND_MODEL, str);
    }

    public static boolean setNewEnergyBrandName(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(SettingParams.Key.NAV_CAR_BRAND_NAME, str);
    }

    public static boolean setNewEnergyCarExt(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38143b(SettingParams.Key.NAV_CAR_NEW_ENERGY_EXT, str);
    }

    public static boolean setNewEnergyChargeIntr(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38141b(SettingParams.Key.NAV_CAR_NEW_ENERGY_CHARGE_INTERVAL, i10);
    }

    public static boolean setNewEnergyRemainMileage(int i10) {
        if (mPreferenceHelper == null) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setNewEnergyRemainMileage:remainMileage: " + i10);
        }
        return mPreferenceHelper.m38141b(SettingParams.Key.NAV_CAR_NEW_ENERGY_REMAIN_MILEAGE, i10);
    }

    public static void setNewEngRemainDist(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NEW_ENG_REMAIN_DISTANCE, i10);
    }

    public static void setNewVoiceTaskIds(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.NAVI_VOICE_NEW_VOICE_TASKIDS, str);
    }

    public static void setNodeClick(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_OPEN_NODE_CLICK, z10);
    }

    public static void setOfflineRPUseCar(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_RP_NET_MODE_OFFLINE_USE_CAR, z10);
    }

    public static void setOrientationBtnNeedNewTag() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_ORITATION_BTN_NEW_TAG, false);
    }

    public static void setOrientationLandscapeByUser(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_ORIENTATION_LANDSCAPE_BY_USER, z10);
    }

    public static void setPhoneStateDeclareShow(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_SHOW_PHONE_STATE_DECLARE, z10);
    }

    public static boolean setPlateLimitOpen(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b("plate_limit_open", z10);
        if (z10) {
            return true;
        }
        saveLocalPreferenceLocal(0, "");
        return true;
    }

    public static void setPlayBackgroundSpeak(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_PLAY_BACKGROUND_SPEAK, z10);
    }

    public static boolean setPlayTTsVoiceMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        if (!c7269i0.m38141b(SettingParams.Key.NAVI_TTS_PLAY_MODE, i10)) {
            return true;
        }
        TTS_PLAY_MODE = i10;
        return true;
    }

    public static void setPlayVoiceWhenCalling(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_PLAY_VOICE_WHEN_CALLING, z10);
    }

    public static void setPluginMD5(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null || str == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.NAVI_PLUGIN_MD5, str);
    }

    public static void setPoiListSortRuleType(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.POI_SORT_RULE_TYPE, i10);
    }

    public static void setPowerSaveMode(int i10) {
        if (mPreferenceHelper == null) {
            return;
        }
        if (i10 == 0 || 1 == i10 || 2 == i10) {
            if (EnumC4802b.FUNC_POWER_SAVE_MODE.m21675b()) {
                mPreferenceHelper.m38141b(SettingParams.Key.NAVI_POWER_SAVE_MODE, i10);
            } else {
                mPreferenceHelper.m38141b(SettingParams.Key.NAVI_POWER_SAVE_MODE, 2);
            }
            BNPowerSaver.getInstance().m20124a(i10);
            C5231f.m24805o().mo24782a(i10);
        }
    }

    public static void setPrefFloatSwitch(boolean z10) {
        putBoolean(SettingParams.Key.NAVI_PIP_SWITCH, z10);
    }

    public static void setPrefParkSearch(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_PARK_SEARCH, z10);
    }

    public static boolean setPrefRealEnlargementNavi(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38144b(SettingParams.Key.SP_SHOW_NAVING_REAL_ENLARGEMENT, z10);
    }

    public static void setPrefRoutePlanMode(int i10) {
        if (!C5098a.m23421a()) {
            LogUtil.out(TAG, "setPrefRoutePlanMode --> init is failed.");
            return;
        }
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 2 || i10 == 0) {
            i10 = 2;
        } else if (i10 == 3 || i10 == 1) {
            i10 = 3;
        }
        if (i10 == 2 || i10 == 3) {
            c7269i0.m38141b(SettingParams.Key.NAVI_RP_NET_MODE, i10);
            int[] iArr = {1};
            int[] iArr2 = {i10};
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "setPrefRoutePlanMode set vehicles: " + Arrays.toString(iArr) + ", netModes:" + Arrays.toString(iArr2));
            }
            JNIGuidanceControl.getInstance().setMultiRoutePlanUserSetting(BNCommSettingManager.getInstance().getForceSwitch(1), iArr2, iArr, BNCommSettingManager.getInstance().getYawingUseMode(1));
        }
    }

    public static void setPrefSearchMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 2 || i10 == 0) {
            c7269i0.m38141b(SettingParams.Key.NAVI_SEARCH_NET_MODE, 2);
        } else if (i10 == 3 || i10 == 1) {
            c7269i0.m38141b(SettingParams.Key.NAVI_SEARCH_NET_MODE, 3);
        }
    }

    public static boolean setPreferenceLocalRedPoint(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b("local.red.point", z10);
    }

    public static void setProfessionalNaviRouteMargin(int i10, int i11, int i12, int i13) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.PROFESSIONAL_NAV_ROUTE_VIEW_SIZE, i10 + SystemInfoUtil.COLON + i11 + SystemInfoUtil.COLON + i12 + SystemInfoUtil.COLON + i13);
    }

    public static void setPushMode(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_PUSH_SERVICE, z10);
    }

    public static void setQuitForExceptionInNaviMode(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.QUIT_FOR_EXCEPTION_IN_NAVIMODE, z10);
    }

    public static void setQuitNaviEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_QUIT_NAVI_ENABLE, z10);
    }

    public static void setRGFloatOpenGuideHasShow() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.RG_FLOAT_OPEN_GUIDE_SHOW, true);
    }

    public static void setRPNetMode(boolean z10) {
        setPrefRoutePlanMode(z10 ? 2 : 3);
    }

    public static void setRcPredictionBubbleShowTimes(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.ROUTE_RESULT_RC_PREDICTION_BUBBLE_SHOW_TIMES, i10);
    }

    public static void setRecommend3DCarLogoId(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.RECOMMEND_3D_CARLOGO_ID, i10);
    }

    public static void setRecordingHighDefinition(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("video_high_definition", z10);
    }

    public static void setRefreshButtonVisible(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_REFRESH_BUTTON, z10);
    }

    public static void setRememberLaunchMode(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_REMEMBER_LAUNCH_MODE, z10);
    }

    public static void setRememberPreferBubble(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_REMEMBER_PREFER_BUBBLE, i10);
    }

    public static void setRoadCondOnOff(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_ROADCOND_ON_OFF, z10);
    }

    public static void setRoadConditionAllowClick(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.RC_IS_ALLOW_CLICK, z10);
    }

    public static void setRoadConditionButtonVisible(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_ROAD_CONDITION_BUTTON, z10);
    }

    public static void setRoadConditionShowAvoid(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.RC_IS_SHOW_AVOID, z10);
    }

    public static void setRoadConditionpeakEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.Navi_RoadCondition_Speak, z10);
    }

    public static void setRoadNameEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_ROAD_NAME_ENABLE, z10);
    }

    public static void setRootScreenOpen(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_ROOT_SCREEN, z10);
    }

    public static void setRootScreenshotState(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("screenshot_root_user_permission", z10);
    }

    public static void setRouteChargePrefer(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.CHARGE_PREFER, i10);
    }

    public static void setRouteDetailGuideTextShowTimes(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.ROUTE_DETAIL_GUIDE_SHOW_TIME, i10);
    }

    public static void setRouteGuideEnd(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_GUIDE_END, z10);
    }

    public static void setRoutePlanResultPref(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            c7269i0.m38141b(SettingParams.Key.NAVI_ROUTEPLAN_RESULT_PREF, i10);
        }
    }

    public static void setRouteSortDrivingHabitValue(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_ROUTE_SORT_DRIVING_HABIT, i10);
    }

    public static boolean setRpNoUidDialogDebugEnabled(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.NAVI_RP_NO_UID_DIALOG_DEBUG, z10);
    }

    public static void setSaftyDriveSpeakEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.Navi_SaftyDrive_Speak, z10);
    }

    public static void setSaveParkingSwitch(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_SAVE_PARKING_SWITCH, z10);
    }

    public static void setScenicBroadcastOpen(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.BN_SCENIC_BROADCAST_OPEN, z10);
    }

    public static void setSearchResultSortPref(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 0 || i10 == 1) {
            c7269i0.m38141b(SettingParams.Key.NAVI_SEARCH_RESULT_SORT_PREF, i10);
        }
    }

    public static boolean setSensorCheckDebugEnabled(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.NAVI_SENSOR_CHECK_DEBUG, z10);
    }

    public static boolean setServiceAreaTipDisplay() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return mPreferenceHelper.m38141b(SettingParams.Key.NAVI_SERVICE_AREA_TIP_DISPLAY_COUNT, c7269i0.m38131a(SettingParams.Key.NAVI_SERVICE_AREA_TIP_DISPLAY_COUNT, 0) + 1);
    }

    public static void setSettingButtonVisible(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_SETTING_BUTTON, z10);
    }

    public static void setShowCarLogoToEnd(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_SHOW_CAR_LOGO_TO_END, z10);
    }

    public static boolean setShowFutureTripBubbleForeignLandTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38142b(SettingParams.Key.ROUTE_RESULT_SHOW_FUTURE_TRIP_BUBBLE_FOREIGN_LAND_TIME_MS, j10);
        return true;
    }

    public static boolean setShowFutureTripBubbleLongDistanceTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38142b(SettingParams.Key.ROUTE_RESULT_SHOW_FUTURE_TRIP_BUBBLE_LONG_DISTANCE_TIME_MS, j10);
        return true;
    }

    public static boolean setShowFutureTripBubbleStartNotMyLocTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38142b(SettingParams.Key.ROUTE_RESULT_SHOW_FUTURE_TRIP_BUBBLE_START_NOT_MY_LOC_TIME_MS, j10);
        return true;
    }

    public static boolean setShowFutureTripBubbleTrafficOrViewpointTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38142b(SettingParams.Key.f21925x28899f09, j10);
        return true;
    }

    public static void setShowJavaLog(boolean z10) {
        if (mPreferenceHelper == null) {
            return;
        }
        LogUtil.setLoggable(z10);
        EnumC7268i.m38103b(z10);
        mPreferenceHelper.m38144b(SettingParams.Key.NAVI_SHOW_JAVA_LOG, z10);
    }

    public static void setShowNativeLog(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_SHOW_NATIVE_LOG, z10);
    }

    public static void setShowNaviAsr(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_ASR_SHOW, z10);
    }

    public static void setShowNaviWeatherTips() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_WEATHER_BTN_TIPS_HAS_SHOW, true);
    }

    public static void setShowNoHighWayBubble(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_LAST_IS_SHOW_NO_HIGH_WAY_BUBBLE, z10);
    }

    public static void setShowPersonalizeVoiceGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.VOICE_PERSONALIZE_VOICE_GUIDE, z10);
    }

    public static void setShowRemindDialog(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_REMIND_DIALOG, z10);
    }

    public static void setShowRouteResultAvoidJamBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_IS_SHOW_AVOID_JAM_BUBBLE, true);
    }

    public static void setShowRouteResultCancelFavoriteBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_IS_SHOW_CANCEL_FAVORITE_BUBBLE, true);
    }

    public static void setShowRouteResultFavoriteBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_IS_SHOW_FAVORITE_BUBBLE, true);
    }

    public static void setShowRouteResultNearbySearchChargeBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_IS_SHOW_NEARBY_SEARCH_CHARGE_BUBBLE, true);
    }

    public static void setShowRouteResultToOnlineBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_IS_SHOW_TO_ONLINE_BUBBLE, true);
    }

    public static void setShowRouteResultWeatherGuideBubble() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_IS_SHOW_WEATHER_GUIDE_BUBBLE, true);
    }

    public static boolean setShowedNoHighWayBubbleTimes(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38141b(SettingParams.Key.ROUTE_RESULT_SHOW_NO_HIGH_WAY_BUBBLE_TIMES, i10);
        return true;
    }

    public static boolean setShowedRouteResultFavoriteGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_FAVORITE_GUIDE, z10);
        return true;
    }

    public static boolean setShowedRouteResultFutureTripGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_FUTURE_TRIP_GUIDE, z10);
        return true;
    }

    public static boolean setShowedRouteResultIntelliDriveGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_INTELLI_DRIVE_GUIDE, z10);
        return true;
    }

    public static boolean setShowedRouteResultPickUpLimitGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_PICKUP_LIMIT_GUIDE, z10);
        return true;
    }

    public static boolean setShowedRouteResultRcPredictionGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_RC_PREDICTION_GUIDE, z10);
        return true;
    }

    public static boolean setShowedRouteResultRefreshGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_REFRESH_GUIDE, z10);
        return true;
    }

    public static boolean setShowedRouteResultTruckGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_APPROACH_GUIDE, z10);
        return true;
    }

    public static boolean setShowedRouteResultWeatherAndDownloadGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_WEATHER_AND_DOWNLOAD_GUIDE, z10);
        return true;
    }

    public static void setShowedTruckProPlateGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.TRUCK_PRO_PLATE_GUIDE, z10);
    }

    public static void setShowedTruckProUseGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.TRUCK_PRO_USE_GUIDE, z10);
    }

    public static void setShowingDrivingTool(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b("showing_driving_tool", z10);
    }

    public static boolean setSimpleGuideMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        boolean zM38141b = c7269i0.m38141b(SettingParams.Key.SIMPLE_GUIDE_MODE, i10);
        if (zM38141b) {
            SIMPLE_GUIDE_MODE = i10;
            if (getFirstGuideModeChecked()) {
                setFirstGuideModeChecked(false);
            }
        }
        return zM38141b;
    }

    public static void setSpeedCameraSpeakEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.Navi_SpeedCamera_Speak, z10);
    }

    public static void setStraightDirectSpeakEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.Navi_StraightDirect_Speak, z10);
    }

    public static boolean setSupportBD(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.LOCATION_SUPPORT_BD, z10);
    }

    public static void setTTSCopyTime(long j10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38142b(SettingParams.Key.TTS_COPY_TIME, j10);
    }

    public static void setTTSSpeedParam(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_TTS_SPEED, i10);
    }

    public static void setTTSVocoderParam(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.NAVI_TTS_VOCODER, str);
    }

    public static void setTestEnvironment(boolean z10, String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_TEST_ENVIRONMENT, z10);
        mPreferenceHelper.m38143b(SettingParams.Key.NAVI_TEST_ENVIRONMENT_URL, str);
    }

    public static void setToolboxChargeClicked() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.RR_NEARBY_SEARCH_CHARGE_RED_POINT_SHOW, false);
    }

    public static void setToolboxChargingMoveToBack(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.ROUTE_RESULT_TOOLBOX_CHARGING_MOVE_TO_BACK, z10);
    }

    public static void setToolboxFutureTripClicked() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.RR_FUTURE_TRIP_RED_POINT_SHOW, false);
    }

    public static void setToolboxMarkList(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (i10 != arrayList.size() - 1) {
                sb2.append(arrayList.get(i10));
                sb2.append(SystemInfoUtil.COLON);
            } else {
                sb2.append(arrayList.get(i10));
            }
        }
        mPreferenceHelper.m38143b(SettingParams.Key.ROUTE_RESULT_TOOLBOX_ITEM_ARRAY, sb2.toString());
    }

    public static void setTrackLocateGuide(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.SP_TRACK_LOCATE_GUIDE, z10);
    }

    public static void setTtsAppId(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.TTS_APP_ID, str);
    }

    public static void setUgcButtonEnable(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_UGC_BUTTON_ENABLE, z10);
    }

    public static void setUseHttpsOfflineURL(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_USE_HTTPS_OFFLINE_URL, z10);
    }

    public static boolean setUseTextureViewDebugEnabled(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38144b(SettingParams.Key.NAVI_USE_TEXTUREVIEW_DEBUG, z10);
    }

    public static void setUserAccountOnline(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.SP_ACCOUNT_ONLINE, z10);
    }

    public static void setVdrLowNotificationShowDate(String str) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 != null) {
            c7269i0.m38143b(SettingParams.Key.NAVI_VDR_LOW_OPERABLE_NOTIFICATION_SHOW_DATE, str);
        }
    }

    public static boolean setVectorExpandMapVisible(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return true;
        }
        return c7269i0.m38144b(SettingParams.Key.SP_SHOW_NAVING_VECTOR_EXPAND, z10);
    }

    public static void setViaPointCount(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_VIA_POINT_COUNT, i10);
    }

    public static void setViaPreferRoutePlanEnable(boolean z10) {
        if (mPreferenceHelper == null) {
            return;
        }
        EnumC4802b.FUNC_SETTING_ROUTE_SORT.m21674b(!z10);
        mPreferenceHelper.m38144b(SettingParams.Key.NAVI_VIA_PREFER_ROUTE_PLAN, z10);
    }

    public static void setVirtualManOpen(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_SHOW_VIRTUAL_MAN, z10);
    }

    public static void setVoiceBtnNeedNewTag(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_VOICE_BTN_NEW_TAG, z10);
    }

    public static void setVoiceBtnTipsPlayed() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_VOICE_BTN_TIPS_PLAYED, true);
    }

    public static void setVoiceBtnTipsShowed() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_VOICE_BTN_TIPS_SHOWED, true);
    }

    public static void setVoiceButtonVisible(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_VOICE_BUTTON, z10);
    }

    public static void setVoiceMode(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        if (i10 == 0 || i10 == 2 || i10 == 1 || i10 == 3) {
            c7269i0.m38141b(SettingParams.Key.NAVI_VOICE_MODE, i10);
        }
    }

    public static void setVoiceModeQuite(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_VOICE_MODE_QUITE, z10);
    }

    public static void setVoiceRecommendNotificationShowCnt(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.NAVI_VOICE_RECOMMEN_SHOW_COUNT, i10);
    }

    public static void setVoiceUrlMap(Map<String, String> map) {
        if (mPreferenceHelper == null || map == null || map.size() == 0) {
            return;
        }
        mPreferenceHelper.m38143b(SettingParams.Key.TYPE_VOICE_URLS, new JSONObject(map).toString());
    }

    public static void setXDAwakened() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_XD_AWAKEND, true);
    }

    public static void setXDInstructionCount(String str, int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38141b(SettingParams.Key.XD_INSTRUCTION_PRE_SUFFIX + str, i10);
    }

    public static void setZoomButtonVisible(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAV_ZOOM_BUTTON, z10);
    }

    public static void setsNaviRealHistoryITS(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.NAVI_REAL_HISTORY_ITS, z10);
    }

    public static boolean showToolboxChargeRedPoint() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.RR_NEARBY_SEARCH_CHARGE_RED_POINT_SHOW, true);
    }

    public static boolean showToolboxFutureTripRedPoint() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.RR_FUTURE_TRIP_RED_POINT_SHOW, true);
    }

    public static boolean supportBD() {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return false;
        }
        return c7269i0.m38137a(SettingParams.Key.LOCATION_SUPPORT_BD, false);
    }

    public static void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38138b(onSharedPreferenceChangeListener);
    }

    public static void updateUgcReportedCount(int i10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 != null) {
            c7269i0.m38141b(SettingParams.Key.UGC_REPORTED_COUNT, i10);
        }
    }

    public static void useOldSetting(boolean z10) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38144b(SettingParams.Key.USE_OLD_SETTING, z10);
    }

    public static void userSetCarIconOffsetForNavi(int i10, int i11) {
        C7269i0 c7269i0 = mPreferenceHelper;
        if (c7269i0 == null) {
            return;
        }
        c7269i0.m38143b(SettingParams.Key.PROFESSIONAL_NAV_CAR_ICON_OFFSET_USER_SET, i10 + SystemInfoUtil.COLON + i11);
    }

    public static int getIsShowMapSwitch() {
        return getIsShowMapSwitch(false);
    }
}
