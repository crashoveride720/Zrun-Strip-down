package com.baidu.navisdk.jni.nativeif;

import android.graphics.Rect;
import android.os.Bundle;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.baidu.navisdk.p159ui.routeguide.model.RGLineItem;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class JNIGuidanceControl {
    public static final int NET_STATUS_NO_NET = 1;
    public static final int NET_STATUS_WIFI = 2;
    public static final int NET_STATUS_WWAN = 3;
    private static final String TAG = "JNIGuidanceControl";
    private static volatile JNIGuidanceControl mJNIGuidance;

    public interface CommuteVoiceMode {
        public static final int ELE_EYE_DISABLE = 2;
        public static final int ELE_EYE_ENABLE = 0;
        public static final int TURN_DISABLE = 1;
        public static final int TURN_ENABLE = 0;
        public static final int VOICE_DISABLE = 4;
        public static final int VOICE_ENABLE = 0;
    }

    public interface CoordinateType {
        public static final int GCJ = 2;
        public static final int INVALID = 0;
        public static final int WGS84 = 1;
    }

    public interface GroundMode {
        public static final int Mode_BackGround = 1;
        public static final int Mode_ForeGround = 2;
        public static final int Mode_Invalid = 0;
    }

    public interface NEPreinstallControlType {
        public static final int Hw_Viaduct = 0;
    }

    public interface RouteChooseShowStatus {
        public static final int Appear = 1;
        public static final int AppearCancel = 2;
        public static final int Cancel = 4;
        public static final int Confirm = 3;
        public static final int Conflict = 5;
        public static final int Invalid = -1;
        public static final int NoAppear = 0;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RouteDataPriorityDisplayEnum {
        public static final int AUTO = 0;
        public static final int LIGHT = 2;
        public static final int MOSS = 1;
    }

    public interface RoutePlanActivityMode {
        public static final int ACTIVITY_MODE_INVALID = 0;
        public static final int ACTIVITY_MODE_WINTER_OLYMPICS = 1;
    }

    public interface TTSSource {
        public static final int CAR = 0;
        public static final int CYCLE_NAVI = 3;
        public static final int MOSS = 8;
        public static final int MOTOR = 6;
        public static final int RUN_NAVI = 5;
        public static final int SCENIC_SPOT = 4;
        public static final int TRUCK = 7;
        public static final int UN_KNOWN = -1;
        public static final int WALK_NAVI = 2;

        /* JADX INFO: renamed from: XD */
        public static final int f22764XD = 1;
    }

    public interface VDRSwitchType {
        public static final int Abtest = 2;
        public static final int Cloud = 1;
        public static final int Invalid = 0;
        public static final int ParkingArea = 3;
    }

    public interface VdrRetEnum {
        public static final int INVALID = 0;
        public static final int NoNewPOS = 2;
        public static final int SUCCESS = 1;
    }

    private JNIGuidanceInterface getGuidanceInterface() {
        return DefaultJniNavControl.sInstance.getGuidanceInterface();
    }

    public static JNIGuidanceControl getInstance() {
        if (mJNIGuidance == null) {
            synchronized (JNIGuidanceControl.class) {
                try {
                    if (mJNIGuidance == null) {
                        mJNIGuidance = new JNIGuidanceControl();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mJNIGuidance;
    }

    public boolean activeTriggerRoadConditionUpdate(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.activeTriggerRoadConditionUpdate(i10);
    }

    public boolean addPushRemind() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.addPushRemind();
    }

    public int calcOtherRoute(int i10, int i11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.calcOtherRoute(i10, i11);
    }

    public int calcOtherRouteNew(String str, int i10, int i11, int i12, int i13, String str2, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.calcOtherRouteNew(str, i10, i11, i12, i13, str2, bundle);
    }

    public int calcRoute(int i10, int i11, int i12, int i13, int i14, boolean z10, String str, int i15, int i16, boolean z11, String str2, String str3, String str4, int i17, int i18, String str5, float f10, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.calcRoute(i10, i11, i12, i13, i14, z10, str, i15, i16, z11, str2, str3, str4, i17, i18, str5, f10, bundle);
    }

    public String calcRouteUrlForWisdomTravel(RoutePlanNode routePlanNode, ArrayList<RoutePlanNode> arrayList, String str, String str2, int i10, long j10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.calcRouteUrlForWisdomTravel(routePlanNode, arrayList, str, str2, i10, j10);
    }

    public int calcRouteWithPB(int i10, int i11, int i12, Bundle bundle, int i13, int i14) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.calcRouteWithPB(i10, i11, i12, bundle, i13, i14);
    }

    public boolean calcSpecPoiRouteInfo(ArrayList<RoutePlanNode> arrayList, int i10, int i11, int i12, int i13, String str, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.calcSpecPoiRouteInfo(arrayList, i10, i11, i12, i13, str, bundle);
    }

    public boolean cancelCalcRoute(int i10, boolean z10, int i11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.cancelCalcRoute(i10, z10, i11);
    }

    @Deprecated
    public int cancelFormOtherRoute() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.cancelFormOtherRoute();
    }

    public boolean checkUgcEvent(String str, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.checkUgcEvent(str, bundle);
    }

    public boolean clearFutureRoute() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.clearFutureRoute();
    }

    public boolean clearRouteBuffer() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.clearRouteBuffer();
    }

    public boolean convertServicePbToCarsPb(RoutePlanNode routePlanNode, ArrayList<RoutePlanNode> arrayList, Bundle bundle, Bundle bundle2) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.convertServicePbToCarsPb(routePlanNode, arrayList, bundle, bundle2);
    }

    public void enableExpandmapDownload(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.enableExpandmapDownload(z10);
    }

    public void enableRoadCondition(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.enableRoadCondition(z10);
    }

    public boolean footMarkSuc() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.footMarkSuc();
    }

    public int getACEABTag() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getACEABTag();
    }

    public boolean getActivityMode(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getActivityMode(i10);
    }

    public boolean getAssistRemainDist(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getAssistRemainDist(bundle);
    }

    public boolean getAttentionResult(int i10, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getAttentionResult(i10, bundle);
    }

    public boolean getAvoidInfo(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getAvoidInfo(i10);
    }

    public String getAvoidTips(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getAvoidTips(i10);
    }

    public boolean getCarInfoForAnimation(double[] dArr) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getCarInfoForAnimation(dArr);
    }

    public boolean getCarPoint(int[] iArr, int[] iArr2) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getCarPoint(iArr, iArr2);
    }

    public float getCarProgress() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1.0f;
        }
        return guidanceInterface.getCarProgress();
    }

    public double getCarRotateAngle() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0.0d;
        }
        return guidanceInterface.getCarRotateAngle();
    }

    public boolean getChargeStationBubbles(int i10, ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getChargeStationBubbles(i10, arrayList);
    }

    public boolean getChargeStationById(int i10, String str, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getChargeStationById(i10, str, bundle);
    }

    public int getChargeStationCount(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getChargeStationCount(i10);
    }

    public List<Bundle> getCityPavementUgc() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getCityPavementUgc();
    }

    public boolean getCommuteNotifyInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getCommuteNotifyInfo(bundle);
    }

    public boolean getCommuteRouteTabDynamicData(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getCommuteRouteTabDynamicData(bundle);
    }

    public boolean getConcernRoadData(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getConcernRoadData(bundle);
    }

    public float getCurAdjustedGPSSpeed() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1.0f;
        }
        return guidanceInterface.getCurAdjustedGPSSpeed();
    }

    public String getCurRoadConditionText() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getCurRoadConditionText();
    }

    public boolean getCurRoadName(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getCurRoadName(bundle);
    }

    public long getCurRoutePlanInstanceID() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0L;
        }
        return guidanceInterface.getCurRoutePlanInstanceID();
    }

    public boolean getCurrentRouteDriveData(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getCurrentRouteDriveData(bundle);
    }

    public long getCurrentRouteDrvieDistance() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1L;
        }
        return guidanceInterface.getCurrentRouteDrvieDistance();
    }

    public int getCurrentRouteGPCnt() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.getCurrentRouteGPCnt();
    }

    public boolean getDataMiningPoiArray(ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getDataMiningPoiArray(arrayList);
    }

    public String getDataStrategyArgs() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getDataStrategyArgs();
    }

    public List<Bundle> getDemonstrationAreaInfo() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getDemonstrationAreaInfo();
    }

    public boolean getDestRecommendPoi(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getDestRecommendPoi(bundle);
    }

    public boolean getDestStreetViewInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getDestStreetViewInfo(bundle);
    }

    public boolean getDestsRemained(int[] iArr) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getDestsRemained(iArr);
    }

    public boolean getDirectBoardInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getDirectBoardInfo(bundle);
    }

    public String getDistanceInCarPage(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getDistanceInCarPage(i10);
    }

    public boolean getDriveInfo(int i10, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getDriveInfo(i10, bundle);
    }

    public String getETAInCarPage(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getETAInCarPage(i10);
    }

    public boolean getEndPageReportResult(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getEndPageReportResult(bundle);
    }

    public boolean getExitDirectionBoardInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getExitDirectionBoardInfo(bundle);
    }

    public boolean getExitFastway(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getExitFastway(bundle);
    }

    public boolean getFirstRouteGuideInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getFirstRouteGuideInfo(bundle);
    }

    public boolean getGuideEndReportResult(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getGuideEndReportResult(bundle);
    }

    public boolean getHUDData(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getHUDData(bundle);
    }

    public int getHUDSDKCameraInfo(ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getHUDSDKCameraInfo(arrayList);
    }

    public int getHUDSDKRouteInfo(ArrayList<Bundle> arrayList, ArrayList<Bundle> arrayList2, ArrayList<Bundle> arrayList3) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getHUDSDKRouteInfo(arrayList, arrayList2, arrayList3);
    }

    public boolean getHdLaneDataInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getHdLaneDataInfo(bundle);
    }

    public boolean getHdMapData(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getHdMapData(bundle);
    }

    public byte[] getHighPrecisionDataArray() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getHighPrecisionDataArray();
    }

    public boolean getHighWayInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getHighWayInfo(bundle);
    }

    public boolean getInHighWay(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getInHighWay(bundle);
    }

    public boolean getIndoorCrossFloorYawInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getIndoorCrossFloorYawInfo(bundle);
    }

    public boolean getIsCrossRoadGreenWave() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getIsCrossRoadGreenWave();
    }

    public boolean getLLMParamData(boolean z10, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        boolean lLMParamData = guidanceInterface.getLLMParamData(z10, bundle);
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "getLLMParamData is " + bundle);
        }
        return lLMParamData;
    }

    public RGLineItem[] getLaneInfo(RGLaneInfoModel rGLaneInfoModel) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getLaneInfo(rGLaneInfoModel);
    }

    public String getLastGuideBroadcast() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getLastGuideBroadcast();
    }

    public List<Bundle> getLeftRoadEventForYaw() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getLeftRoadEventForYaw();
    }

    public boolean getLocalRouteInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getLocalRouteInfo(bundle);
    }

    public int getLocateMode() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getLocateMode();
    }

    public String getMPAbTestData() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getABTestData();
    }

    public boolean getMapVehiclePos(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getMapVehiclePos(bundle);
    }

    public int getMatchResultForVDR(Bundle bundle, boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getMatchResultForVDR(bundle, z10);
    }

    public boolean getNaviResultFeedbackData(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getNaviResultFeedbackData(bundle);
    }

    public boolean getNaviRouteBound(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getNaviRouteBound(bundle);
    }

    public boolean getNeSdeLineChargeStationInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getNeSdeLineChargeStationInfo(bundle);
    }

    public boolean getNeTransRouteInfo(int i10, ArrayList<Bundle> arrayList, Bundle bundle, int i11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getNeTransRouteInfo(i10, arrayList, bundle, i11);
    }

    public String getNearestGPVoice() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getNearestGPVoice();
    }

    public int getNewEnergyType() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getNewEnergyType();
    }

    public String getNextTurnPoint() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getNextTurnPoint();
    }

    public boolean getNotificationYBarMsg(Bundle bundle, ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getNotificationYBarMsg(bundle, arrayList);
    }

    public int getOffsetRouteIndex(int i10, boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.getOffsetRouteIndex(i10, z10);
    }

    public boolean getPassportInfo(ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getPassportInfo(arrayList);
    }

    public byte[] getRasterExpandMapImage(String str, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getRasterExpandMapImage(str, i10);
    }

    public boolean getRasterExpandMapInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getRasterExpandMapInfo(bundle);
    }

    public boolean getRawPBStream(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getRawPBStream(bundle);
    }

    public boolean getRcPredictionYellowAndPanel(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getRcPredictionYellowAndPanel(bundle);
    }

    public boolean getRemainRouteInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getRemainRouteInfo(bundle);
    }

    public List<Bundle> getRoadCondition() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getRoadCondition();
    }

    public boolean getRoadConditionAndJamInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getRoadConditionAndJamInfo(bundle);
    }

    public boolean getRoadConditionText4LightGuide(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getRoadConditionText4LightGuide(bundle);
    }

    public String getRoadEventText() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getRoadEventText();
    }

    public boolean getRouteAoiBid(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getRouteAoiBid(bundle);
    }

    public void getRouteBoundRect(ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.getRouteBoundRect(arrayList);
    }

    public int getRouteCnt() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getRouteCnt();
    }

    public ArrayList<Bundle> getRouteGuideInfo(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getRouteGuideInfo(i10);
    }

    public int getRouteInfo(int i10, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getRouteInfo(i10, bundle);
    }

    public ArrayList<Bundle> getRouteInfoForWisdomTravel(Bundle bundle, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getRouteInfoForWisdomTravel(bundle, i10);
    }

    public boolean getRouteInfoInUniform(int i10, int i11, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getRouteInfoInUniform(i10, i11, bundle);
    }

    public int getRouteLabelType(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getRouteLabelType(i10);
    }

    public boolean getRouteLinkData(ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getRouteLinkData(arrayList);
    }

    public int getRouteNodeIsPassList(ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.getRouteNodeIsPassList(arrayList);
    }

    public long getRoutePlanNetWorkTime(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0L;
        }
        return guidanceInterface.getRoutePlanNetWorkTime(bundle);
    }

    public int getRoutePlanNodeList(ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.getRoutePlanNodeList(arrayList);
    }

    public int getRoutePlanResultKeyWordList(ArrayList<Bundle> arrayList, ArrayList<Bundle> arrayList2, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getRoutePlanResultKeyWordList(arrayList, arrayList2, bundle);
    }

    public boolean getRoutePlanResultMapProtoBuf(Bundle bundle, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getRoutePlanResultMapProtoBuf(bundle, i10);
    }

    public String getRoutePlanSessionIDAndMrsl(String str, String str2) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getRoutePlanSessionIDAndMrsl(str, str2);
    }

    public int getRoutePlanSubResult(ArrayList<Bundle> arrayList, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.getRoutePlanSubResult(arrayList, bundle);
    }

    public int getRouteSessionIDAndMrsl(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getRouteSessionIDAndMrsl(bundle);
    }

    public boolean getRouteTollMode(int i10, int i11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getRouteTollMode(i10, i11);
    }

    public int getSelectRouteIdx() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.getSelectRouteIdx();
    }

    public boolean getShapePointsByLink(int i10, int i11, int i12, ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getShapePointsByLink(i10, i11, i12, arrayList);
    }

    public int getShowPreferenceTap() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.getShowPreferenceTap();
    }

    public boolean getSimpleMapInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getSimpleMapInfo(bundle);
    }

    public boolean getSmartHighwayData(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getSmartHighwayData(bundle);
    }

    public boolean getStartPos(int[] iArr, int[] iArr2) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getStartPos(iArr, iArr2);
    }

    public boolean getSubscribeListData(ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getSubscribeListData(arrayList);
    }

    public String getTRURlParam() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getTRURlParam();
    }

    public ArrayList<Bundle> getTruckRouteUgcInfo() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getTruckRouteUgcInfo();
    }

    public String getTruckSDKYawStamp() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getTruckSDKYawStamp();
    }

    public String getTunnelDataForVdr(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getTunnelDataForVdr(i10);
    }

    public boolean getUgcDynamicVerifyConfig(Bundle bundle, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getUgcDynamicVerifyConfig(bundle, i10);
    }

    public boolean getUgcInfoById(long j10, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getUgcInfoById(j10, bundle);
    }

    public boolean getUgcTollInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getUgcTollInfo(bundle).booleanValue();
    }

    public int getVDRSwitchStatus(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.getVDRSwitchStatus(i10);
    }

    public int getValidRouteCnt() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.getValidRouteCnt();
    }

    public boolean getVectorExpandMapInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getVectorExpandMapInfo(bundle);
    }

    public boolean getVehicleInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getVehicleInfo(bundle);
    }

    public int getViaCnt() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getViaCnt();
    }

    public boolean getViaListRemainInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getViaListRemainInfo(bundle);
    }

    public boolean getViaPoint(int i10, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.getViaPoint(i10, bundle);
    }

    public int getVoiceModeBitCount() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.getVoiceModeBitCount();
    }

    public long getVoiceModeValue(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0L;
        }
        return guidanceInterface.getVoiceModeValue(i10);
    }

    public String getXDRoadInfo() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.getXDRoadInfo();
    }

    public boolean isBrowseStatus() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.isBrowseStatus();
    }

    public boolean isBuildRouteReady(boolean z10, String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.isBuildRouteReady(z10, str);
    }

    public boolean isCurDriveRouteOnline() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.isCurDriveRouteOnline();
    }

    public boolean isCurScreenDark() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.isCurScreenDark();
    }

    public boolean isDestHitWanDa(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.isDestHitWanDa(z10);
    }

    public boolean isExistLocalRPData(GeoPoint geoPoint, ArrayList<GeoPoint> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.isExistLocalRPData(geoPoint, arrayList);
    }

    public boolean isMapLoggerOpen() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.isMapLoggerOpen();
    }

    public String isRouteGuideCloud() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.isRouteGuideCloud();
    }

    public boolean judgeRouteInfoAllReady(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.judgeRouteInfoAllReady(i10);
    }

    public boolean lightCalcRoute(int i10, int i11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.lightCalcRoute(i10, i11);
    }

    public boolean loadUrlAddrConfigParams(String str, String str2) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.loadUrlAddrConfigParams(str, str2);
    }

    public boolean makeParkingSpeak(String str, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.makeParkingSpeak(str, i10);
    }

    public boolean manualPlaySound() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.manualPlaySound();
    }

    public boolean meetingPreloadRoute(RoutePlanNode routePlanNode, ArrayList<RoutePlanNode> arrayList, int i10, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.meetingPreloadRoute(routePlanNode, arrayList, i10, bundle);
    }

    public int naviSwitchingCalcRoute(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0;
        }
        return guidanceInterface.naviSwitchingCalcRoute(i10);
    }

    public void notifyDuerDisappear() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.notifyDuerDisappear();
    }

    public boolean onlineChangeRoute(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.onlineChangeRoute(i10);
    }

    public boolean pauseRouteGuide() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.pauseRouteGuide();
    }

    public boolean refreshRoute(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.refreshRoute(i10);
    }

    public boolean removeRoute(int i10, int i11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.removeRoute(i10, i11);
    }

    public int requestExtTabData(int i10, Bundle bundle, Bundle bundle2) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.requestExtTabData(i10, bundle, bundle2);
    }

    public int requestExtTabType(int i10, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.requestExtTabType(i10, bundle);
    }

    public void resetAllUrlAddrConfigParams() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.resetAllUrlAddrConfigParams();
    }

    public boolean resetUrlAddrConfigParams(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.resetUrlAddrConfigParams(str);
    }

    public boolean resumeRouteGuide() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.resumeRouteGuide();
    }

    public boolean selectRoute(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.selectRoute(i10);
    }

    public int selectRouteWithMd5(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.selectRouteWithMd5(str);
    }

    public int selectRouteWithMrsl(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return -1;
        }
        return guidanceInterface.selectRouteWithMrsl(str);
    }

    public boolean setAcceleration(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setAcceleration(bundle);
    }

    public boolean setActivityMode(int i10, boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setActivityMode(i10, z10);
    }

    @Deprecated
    public boolean setAvoidRouteMapStatus(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setAvoidRouteMapStatus(i10);
    }

    public boolean setBeiDouStatus(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setBeiDouStatus(z10);
    }

    public boolean setBrowseStatus(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setBrowseStatus(z10);
    }

    public void setCalcRouteNetMode(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setCalcRouteNetMode(i10);
    }

    public void setClientInfo(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setClientInfo(str);
    }

    public void setCloudControlCommand(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setCloudControlCommand(str);
    }

    public boolean setCommonRoadHDLaneBoardEnabled(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setCommonRoadHDLaneBoardEnabled(z10);
    }

    public boolean setCommonRoadHDLaneMapMode(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setCommonRoadHDLaneMapMode(z10);
    }

    public void setCommuteVoiceMode(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setCommuteVoiceMode(i10);
    }

    public boolean setCruiseSetting(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setCruiseSetting(bundle);
    }

    public boolean setCsShowFlag(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setCsShowFlag(i10);
    }

    public boolean setDestsPosNav(ArrayList<RoutePlanNode> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setDestsPosNav(arrayList);
    }

    public boolean setDestsPosNavComeFrom(ArrayList<RoutePlanNode> arrayList, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setDestsPosNavComeFrom(arrayList, i10);
    }

    public void setElecCameraSpeak(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setElecCameraSpeak(z10);
    }

    public boolean setEngTTSActive(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setEngTTSActive(z10);
    }

    public void setExitCarLaneGuide(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setExitCarLaneGuide(i10);
    }

    public boolean setExpandMapHideType(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setExpandMapHideType(i10);
    }

    public boolean setExpandMapStatics(boolean z10, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setExpandMapStatics(z10, i10);
    }

    public void setFullViewState(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setFullViewState(z10);
    }

    public boolean setFuncConfigParams(boolean z10, int[] iArr, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setFuncConfigParams(z10, iArr, i10);
    }

    public boolean setGetPointsFrequency(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setGetPointsFrequency(i10);
    }

    public boolean setGpsTrackFile(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setGpsTrackFile(str);
    }

    public boolean setGravity(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setGravity(bundle);
    }

    public boolean setGroundMode(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setGroundMode(i10);
    }

    public void setGuideEndType(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setGuideEndType(i10);
    }

    public boolean setHUDRouteGuideType(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setHUDRouteGuideType(i10);
    }

    public boolean setHdLaneMapMode(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setHdLaneMapMode(z10);
    }

    public boolean setHdLaneMapScreenMode(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setHdLaneMapScreenMode(i10);
    }

    public void setInCarLaneGuide(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setInCarLaneGuide(i10);
    }

    public boolean setIndoorParkStatus(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setIndoorParkStatus(i10);
    }

    public boolean setInfoInUniform(int i10, int i11, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setInfoInUniform(i10, i11, bundle);
    }

    public void setIsChangeBackground(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setIsChangeBackground(i10);
    }

    public boolean setIsMMPlus(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setIsMMPlus(z10);
    }

    public boolean setIsSendNaviDelayMsg(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setIsSendNaviDelayMsg(z10);
    }

    public boolean setJMode(boolean z10, boolean z11, int i10, String str) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setJMode --> openJ = " + z10 + " supportJ = " + z11 + " style = " + i10 + " call = " + str);
        }
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setJMode(z10, z11, i10, str);
    }

    public boolean setLightMossPreferMode(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setLightMossPreferMode(i10);
    }

    public boolean setLocalRouteCarInfo(String str, String str2, int i10, int i11, String str3, int i12) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setLocalRouteCarInfo(str, str2, i10, i11, str3, i12);
    }

    public boolean setLocalRouteCarInfoFromBundle(int i10, int i11, Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setLocalRouteCarInfoFromBundle(i10, i11, bundle);
    }

    public boolean setLocateMode(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setLocateMode(i10);
    }

    public boolean setMagnetism(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setMagnetism(bundle);
    }

    public void setMapLoggerOpen(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setMapLoggerOpen(z10);
    }

    public boolean setMultiRoutePlanUserSetting(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setMultiRoutePlanUserSetting(iArr, iArr2, iArr3, iArr4);
    }

    public boolean setNaviCalcResultSpeak(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setNaviCalcResultSpeak(i10);
    }

    public boolean setNaviMode(int i10, int i11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setNaviMode(i10, i11);
    }

    public boolean setNaviPageStatus(int i10, int i11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setNaviPageStatus(i10, i11);
    }

    public void setOtherCameraSpeak(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setOtherCameraSpeak(z10);
    }

    public void setOverspeedSpeak(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setOverspeedSpeak(z10);
    }

    public boolean setPreinstallControl(int i10, boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setPreinstallControl(i10, z10);
    }

    public boolean setRasterExpandMapInfoStatus(int i10, int i11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setRasterExpandMapInfoStatus(i10, i11);
    }

    public boolean setRcPredictionRatio(float f10, boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setRcPredictionRatio(f10, z10);
    }

    public boolean setRefreshedCarInfo(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setRefreshedCarInfo(bundle);
    }

    public void setRoadConditionSpeak(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setRoadConditionSpeak(z10);
    }

    public boolean setRotateMode(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setRotateMode(i10);
    }

    public boolean setRouteAnimation(int i10, boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setRouteAnimation(i10, z10);
    }

    public void setRouteDemoSpeed(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setRouteDemoSpeed(i10);
    }

    public boolean setRoutePlanStatistcsUrl(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setRoutePlanStatistcsUrl(str);
    }

    public boolean setRoutePlanTokenParam(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setRoutePlanTokenParam(str);
    }

    @Deprecated
    public boolean setRoutePlanUserSetting(int i10, int i11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setRoutePlanUserSetting(i10, i11);
    }

    public void setRouteSpec(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setRouteSpec(z10);
    }

    public void setSaftyDriveSpeak(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setSaftyDriveSpeak(z10);
    }

    public boolean setSdkDestPosNav(ArrayList<RoutePlanNode> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setSdkDestPosNav(arrayList);
    }

    public void setServiceSubscribedInfo(String str, boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setServiceSubscribedInfo(str, z10);
    }

    public boolean setShowRouteChoose(int i10, int i11, int i12) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setShowRouteChoose(i10, i11, i12);
    }

    public boolean setSpecVoiceTaskId(String str, boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setSpecVoiceTaskId(str, z10);
    }

    public boolean setSpecVoiceTaskIdWithSampleRate(String str, boolean z10, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setSpecVoiceTaskIdWithSampleRate(str, z10, i10);
    }

    public void setSpeedCameraSpeak(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setSpeedCameraSpeak(z10);
    }

    public void setStartPosLocInfo(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setStartPosLocInfo(str);
    }

    public int setStartPosNav(RoutePlanNode routePlanNode) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 16;
        }
        return guidanceInterface.setStartPosNav(routePlanNode);
    }

    public int setStartPosNavComeFrom(RoutePlanNode routePlanNode, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 16;
        }
        return guidanceInterface.setStartPosNavComeFrom(routePlanNode, i10);
    }

    public boolean setStartVDRFailed() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setStartVDRFailed();
    }

    public void setStraightDirectSpeak(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setStraightDirectSpeak(z10);
    }

    public void setStraightSpeak(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setStraightSpeak(z10);
    }

    public void setSupportHighPrecision(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setSupportHighPrecision(str);
    }

    public boolean setTTSPlayEnd() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setTTSPlayEnd();
    }

    public boolean setTracfficLightSwitch(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setTracfficLightSwitch(bundle);
    }

    public boolean setTrackData(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setTrackData(bundle);
    }

    public boolean setTripMode(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setTripMode(i10);
    }

    public boolean setUncalMagnetism(Bundle bundle) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setUncalMagnetism(bundle);
    }

    public boolean setUserCarNaviStatus(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setUserCarNaviStatus(z10);
    }

    public boolean setUserChooseRouteBit(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setUserChooseRouteBit(i10);
    }

    public boolean setUserMapScale(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setUserMapScale(i10);
    }

    public boolean setViewSegmentStatus(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setViewSegmentStatus(z10);
    }

    public void setVoiceInteractionNum() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setVoiceInteractionNum();
    }

    public void setVoiceMode(int i10, long j10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setVoiceMode(i10, j10);
    }

    public void setVoicePlayResult(boolean z10, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setVoicePlayResult(z10, i10);
    }

    public boolean setYBarTypeAndPriorityArray(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.setYBarTypeAndPriorityArray(i10, iArr, iArr2, iArr3);
    }

    public void sethudenabled(boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.setHUDEnabled(z10);
    }

    public boolean startAttentionRoute() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.startAttentionRoute();
    }

    public boolean startDrivingCar() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.startDrivingCar();
    }

    public boolean startRcPrediction() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.startRcPrediction();
    }

    public boolean startRouteCruise() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.startRouteCruise();
    }

    public boolean startRouteGuide(boolean z10, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.startRouteGuide(z10, i10);
    }

    public boolean stopAttentionRoute() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.stopAttentionRoute();
    }

    public boolean stopDrivingCar() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.stopDrivingCar();
    }

    public boolean stopRcPrediction() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.stopRcPrediction();
    }

    public boolean stopRouteCruise() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.stopRouteCruise();
    }

    public boolean stopRouteGuide() {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.stopRouteGuide();
    }

    public boolean switch2AlternativeRoute(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.switch2AlternativeRoute(i10);
    }

    public void switchNaviTabByInstanceId(long j10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.switchNaviTabByInstanceId(j10);
    }

    public boolean switchingToAvoidRoute(Boolean bool, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.switchingToAvoidRoute(bool, i10);
    }

    public boolean triggerDataMiningPoiReq(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerDataMiningPoiReq(str);
    }

    public boolean triggerFastRouteStatus(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerFastRouteStatus(i10);
    }

    public boolean triggerGPSDataChange(int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j10, int i14, int i15, String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerGPSDataChange(i10, i11, f10, f11, f12, f13, i12, i13, j10, i14, i15, str);
    }

    public boolean triggerGPSDataChangeGCJ(int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerGPSDataChangeGCJ(i10, i11, f10, f11, f12, f13, i12, i13, j10);
    }

    public boolean triggerGPSStarInfoChange(int i10, int i11, ArrayList<Bundle> arrayList) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerGPSStarInfoChange(i10, i11, arrayList);
    }

    public void triggerGPSStatus(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.triggerGPSStatus(i10);
    }

    public boolean triggerNetStatusChange(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerNetStatusChange(i10);
    }

    public boolean triggerPressureChange(float f10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerPressureChange(f10);
    }

    public boolean triggerRecordSensorData(float f10, float f11, float f12, int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerRecordSensorData(f10, f11, f12, i10);
    }

    public boolean triggerSensorAngle(double d10, double d11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerSensorAngle(d10, d11);
    }

    public boolean triggerStartLocationData(int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j10, String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerStartLocationData(i10, i11, f10, f11, f12, f13, i12, i13, j10, str);
    }

    public boolean triggerStartLocationDataGCJ(int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j10, String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerStartLocationDataGCJ(i10, i11, f10, f11, f12, f13, i12, i13, j10, str);
    }

    public boolean triggerStartSensorData(float f10, float f11, float f12) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerStartSensorData(f10, f11, f12);
    }

    public boolean triggerVDRDataChangeWithJson(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerVDRDataChangeWithJson(str);
    }

    public boolean triggerVmsrResult(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.triggerVmsrResult(i10);
    }

    public long uidCodecDecode(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return 0L;
        }
        return guidanceInterface.uidCodecDecode(str);
    }

    public String uidCodecEncode(long j10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return null;
        }
        return guidanceInterface.uidCodecEncode(j10);
    }

    public boolean updateCloudTrafficInfo(int i10, String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.updateCloudTrafficInfo(i10, str);
    }

    public void updateNmea(String str) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.updateNmea(str);
    }

    public void updateSensor(double d10, double d11, double d12, double d13, double d14, double d15) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.updateSensor(d10, d11, d12, d13, d14, d15);
    }

    public boolean updateSpecVoiceText(String str, boolean z10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.updateSpecVoiceText(str, z10);
    }

    public void zoomToFullView(int i10) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return;
        }
        guidanceInterface.zoomToFullView(i10);
    }

    public boolean zoomToFullViewFromCurrent(Rect rect, boolean z10, int i10, int i11) {
        JNIGuidanceInterface guidanceInterface = getGuidanceInterface();
        if (guidanceInterface == null) {
            return false;
        }
        return guidanceInterface.zoomToFullViewFromCurrent(rect, z10, i10, i11);
    }
}
