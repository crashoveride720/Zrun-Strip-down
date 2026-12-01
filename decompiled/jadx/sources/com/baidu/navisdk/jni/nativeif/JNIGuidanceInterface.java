package com.baidu.navisdk.jni.nativeif;

import android.graphics.Rect;
import android.os.Bundle;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.baidu.navisdk.p159ui.routeguide.model.RGLineItem;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class JNIGuidanceInterface extends JniInterface {
    public JNIGuidanceInterface(long j10) {
        super(j10);
    }

    private final native boolean activeTriggerRoadConditionUpdate(long j10, int i10);

    private final native boolean addPushRemind(long j10);

    private final native int calcOtherRoute(long j10, int i10, int i11);

    private final native int calcOtherRouteNew(long j10, String str, int i10, int i11, int i12, int i13, String str2, Bundle bundle);

    private final native int calcRoute(long j10, int i10, int i11, int i12, int i13, int i14, boolean z10, String str, int i15, int i16, boolean z11, String str2, String str3, String str4, int i17, int i18, String str5, float f10, Bundle bundle);

    private final native String calcRouteUrlForWisdomTravel(long j10, RoutePlanNode routePlanNode, ArrayList<RoutePlanNode> arrayList, String str, String str2, int i10, long j11);

    private final native int calcRouteWithPB(long j10, int i10, int i11, int i12, Bundle bundle, int i13, int i14);

    private final native boolean calcSpecPoiRouteInfo(long j10, ArrayList<RoutePlanNode> arrayList, int i10, int i11, int i12, int i13, String str, Bundle bundle);

    private final native boolean cancelCalcRoute(long j10, int i10, boolean z10, int i11);

    private final native int cancelFormOtherRoute(long j10);

    private final native boolean checkUgcEvent(long j10, String str, Bundle bundle);

    private final native boolean clearCloudDataById(long j10, long j11);

    private final native boolean clearFutureRoute(long j10);

    private final native boolean clearRouteBuffer(long j10);

    private final native boolean convertServicePbToCarsPb(long j10, RoutePlanNode routePlanNode, ArrayList<RoutePlanNode> arrayList, Bundle bundle, Bundle bundle2);

    private final native void enableExpandmapDownload(long j10, boolean z10);

    private final native void enableRoadCondition(long j10, boolean z10);

    private final native boolean footMarkSuc(long j10);

    private final native String getABTestData(long j10);

    private final native int getACEABTag(long j10);

    private final native boolean getActivityMode(long j10, int i10);

    private final native boolean getAssistRemainDist(long j10, Bundle bundle);

    private final native boolean getAttentionResult(long j10, int i10, Bundle bundle);

    private final native boolean getAvoidInfo(long j10, int i10);

    private final native String getAvoidTips(long j10, int i10);

    private final native boolean getCarInfoForAnimation(long j10, double[] dArr);

    private final native boolean getCarPoint(long j10, int[] iArr, int[] iArr2);

    private final native float getCarProgress(long j10);

    private final native double getCarRotateAngle(long j10);

    private final native boolean getChargeStationBubbles(long j10, int i10, ArrayList<Bundle> arrayList);

    private final native boolean getChargeStationById(long j10, int i10, String str, Bundle bundle);

    private final native int getChargeStationCount(long j10, int i10);

    private final native List<Bundle> getCityPavementUgc(long j10);

    private final native boolean getCommuteNotifyInfo(long j10, Bundle bundle);

    private final native boolean getCommuteRouteTabDynamicData(long j10, Bundle bundle);

    private final native boolean getConcernRoadData(long j10, Bundle bundle);

    private final native float getCurAdjustedGPSSpeed(long j10);

    private final native String getCurRoadConditionText(long j10);

    private final native boolean getCurRoadName(long j10, Bundle bundle);

    private final native long getCurRoutePlanInstanceID(long j10);

    private final native boolean getCurrentRouteDriveData(long j10, Bundle bundle);

    private final native long getCurrentRouteDrvieDistance(long j10);

    private final native int getCurrentRouteGPCnt(long j10);

    private final native boolean getDataMiningPoiArray(long j10, ArrayList<Bundle> arrayList);

    private final native String getDataStrategyArgs(long j10);

    private final native List<Bundle> getDemonstrationAreaInfo(long j10);

    private final native boolean getDestRecommendPoi(long j10, Bundle bundle);

    private final native boolean getDestStreetViewInfo(long j10, Bundle bundle);

    private final native boolean getDestsRemained(long j10, int[] iArr);

    private final native boolean getDirectBoardInfo(long j10, Bundle bundle);

    private final native String getDistanceInCarPage(long j10, int i10);

    private final native boolean getDriveInfo(long j10, int i10, Bundle bundle);

    private final native String getETAInCarPage(long j10, int i10);

    private final native boolean getEndPageReportResult(long j10, Bundle bundle);

    private final native boolean getExitDirectionBoardInfo(long j10, Bundle bundle);

    private final native boolean getExitFastway(long j10, Bundle bundle);

    private final native boolean getFirstRouteGuideInfo(long j10, Bundle bundle);

    private final native boolean getGuideEndReportResult(long j10, Bundle bundle);

    private final native boolean getHUDData(long j10, Bundle bundle);

    private final native int getHUDSDKCameraInfo(long j10, ArrayList<Bundle> arrayList);

    private final native int getHUDSDKRouteInfo(long j10, ArrayList<Bundle> arrayList, ArrayList<Bundle> arrayList2, ArrayList<Bundle> arrayList3);

    private final native boolean getHdLaneDataInfo(long j10, Bundle bundle);

    private final native boolean getHdMapData(long j10, Bundle bundle);

    private final native byte[] getHighPrecisionDataArray(long j10);

    private final native boolean getHighWayInfo(long j10, Bundle bundle);

    private final native boolean getInHighWay(long j10, Bundle bundle);

    private final native boolean getIndoorCrossFloorYawInfo(long j10, Bundle bundle);

    private final native boolean getIsCrossRoadGreenWave(long j10);

    private final native boolean getLLMParamData(long j10, boolean z10, Bundle bundle);

    private final native RGLineItem[] getLaneInfo(long j10, RGLaneInfoModel rGLaneInfoModel);

    private final native String getLastGuideBroadcast(long j10);

    private final native boolean getLocalRouteInfo(long j10, Bundle bundle);

    private final native int getLocateMode(long j10);

    private final native boolean getMapVehiclePos(long j10, Bundle bundle);

    private final native int getMatchResultForVDR(long j10, Bundle bundle, boolean z10);

    private final native boolean getNaviResultFeedbackData(long j10, Bundle bundle);

    private final native boolean getNaviRouteBound(long j10, Bundle bundle);

    private final native boolean getNeSdeLineChargeStationInfo(long j10, Bundle bundle);

    private final native boolean getNeTransRouteInfo(long j10, int i10, ArrayList<Bundle> arrayList, Bundle bundle, int i11);

    private final native String getNearestGPVoice(long j10);

    private final native int getNewEnergyType(long j10);

    private final native String getNextTurnPoint(long j10);

    private final native boolean getNotificationYBarMsg(long j10, Bundle bundle, ArrayList<Bundle> arrayList);

    private final native int getOffsetRouteIndex(long j10, int i10, boolean z10);

    private final native boolean getPassportInfo(long j10, ArrayList<Bundle> arrayList);

    private final native byte[] getRasterExpandMapImage(long j10, String str, int i10);

    private final native boolean getRasterExpandMapInfo(long j10, Bundle bundle);

    private final native boolean getRawPBStream(long j10, Bundle bundle);

    private final native boolean getRcPredictionYellowAndPanel(long j10, Bundle bundle);

    private final native boolean getRemainRouteInfo(long j10, Bundle bundle);

    private final native List<Bundle> getRoadCondition(long j10);

    private final native boolean getRoadConditionAndJamInfo(long j10, Bundle bundle);

    private final native boolean getRoadConditionText4LightGuide(long j10, Bundle bundle);

    private final native String getRoadEventText(long j10);

    private final native boolean getRouteAoiBid(long j10, Bundle bundle);

    private final native void getRouteBoundRect(long j10, ArrayList<Bundle> arrayList);

    private final native int getRouteCnt(long j10);

    private final native ArrayList<Bundle> getRouteGuideInfo(long j10, int i10);

    private final native int getRouteInfo(long j10, int i10, Bundle bundle);

    private final native ArrayList<Bundle> getRouteInfoForWisdomTravel(long j10, Bundle bundle, int i10);

    private final native boolean getRouteInfoInUniform(long j10, int i10, int i11, Bundle bundle);

    private final native int getRouteLabelType(long j10, int i10);

    private final native int getRouteNodeIsPassList(long j10, ArrayList<Bundle> arrayList);

    private final native long getRoutePlanNetWorkTime(long j10, Bundle bundle);

    private final native int getRoutePlanNodeList(long j10, ArrayList<Bundle> arrayList);

    private final native int getRoutePlanResultKeyWordList(long j10, ArrayList<Bundle> arrayList, ArrayList<Bundle> arrayList2, Bundle bundle);

    private final native boolean getRoutePlanResultMapProtoBuf(long j10, Bundle bundle, int i10);

    private final native String getRoutePlanSessionIDAndMrsl(long j10, String str, String str2);

    private final native int getRoutePlanSubResult(long j10, ArrayList<Bundle> arrayList, Bundle bundle);

    private final native int getRouteSessionIDAndMrsl(long j10, Bundle bundle);

    private final native boolean getRouteTollMode(long j10, int i10, int i11);

    private final native int getSelectRouteIdx(long j10);

    private final native boolean getShapePointsByLink(long j10, int i10, int i11, int i12, ArrayList<Bundle> arrayList);

    private final native int getShowPreferenceTap(long j10);

    private final native boolean getSimpleMapInfo(long j10, Bundle bundle);

    private final native boolean getSmartHighwayData(long j10, Bundle bundle);

    private final native boolean getStartPos(long j10, int[] iArr, int[] iArr2);

    private final native boolean getSubscribeListData(long j10, ArrayList<Bundle> arrayList);

    private final native String getTRURlParam(long j10);

    private final native ArrayList<Bundle> getTruckRouteUgcInfo(long j10);

    private final native String getTruckSDKYawStamp(long j10);

    private final native String getTunnelDataForVdr(long j10, int i10);

    private final native boolean getUgcDynamicVerifyConfig(long j10, Bundle bundle, int i10);

    private final native boolean getUgcInfoById(long j10, long j11, Bundle bundle);

    private final native boolean getUgcTollInfo(long j10, Bundle bundle);

    private final native int getVDRSwitchStatus(long j10, int i10);

    private final native int getValidRouteCnt(long j10);

    private final native boolean getVectorExpandMapInfo(long j10, Bundle bundle);

    private final native boolean getVehicleInfo(long j10, Bundle bundle);

    private final native int getViaCnt(long j10);

    private final native boolean getViaListRemainInfo(long j10, Bundle bundle);

    private final native boolean getViaPoint(long j10, int i10, Bundle bundle);

    private final native int getVoiceModeBitCount(long j10);

    private final native long getVoiceModeValue(long j10, int i10);

    private final native String getXDRoadInfo(long j10);

    private final native boolean isBrowseStatus(long j10);

    private final native boolean isBuildRouteReady(long j10, boolean z10, String str);

    private final native boolean isCurDriveRouteOnline(long j10);

    private final native boolean isCurScreenDark(long j10);

    private final native boolean isDestHitWanDa(long j10, boolean z10);

    private final native boolean isExistLocalRPData(long j10, GeoPoint geoPoint, ArrayList<GeoPoint> arrayList);

    private final native boolean isMapLoggerOpen(long j10);

    private final native String isRouteGuideCloud(long j10);

    private final native boolean judgeRouteInfoAllReady(long j10, int i10);

    private final native boolean lightCalcRoute(long j10, int i10, int i11);

    private final native boolean loadUrlAddrConfigParams(long j10, String str, String str2);

    private final native boolean makeParkingSpeak(long j10, String str, int i10);

    private final native boolean manualPlaySound(long j10);

    private final native boolean meetingPreloadRoute(long j10, RoutePlanNode routePlanNode, ArrayList<RoutePlanNode> arrayList, int i10, Bundle bundle);

    private final native int naviSwitchingCalcRoute(long j10, int i10);

    private final native void notifyDuerDisappear(long j10);

    private final native boolean onlineChangeRoute(long j10, int i10);

    private final native boolean pauseRouteGuide(long j10);

    private final native boolean refreshRoute(long j10, int i10);

    private final native boolean removeRoute(long j10, int i10, int i11);

    private final native int requestExtTabData(long j10, int i10, Bundle bundle, Bundle bundle2);

    private final native int requestExtTabType(long j10, int i10, Bundle bundle);

    private final native void resetAllUrlAddrConfigParams(long j10);

    private final native boolean resetUrlAddrConfigParams(long j10, String str);

    private final native boolean resumeRouteGuide(long j10);

    private final native boolean selectRoute(long j10, int i10);

    private final native int selectRouteWithMd5(long j10, String str);

    private final native int selectRouteWithMrsl(long j10, String str);

    private final native boolean setAcceleration(long j10, Bundle bundle);

    private final native boolean setActivityMode(long j10, int i10, boolean z10);

    private final native boolean setAvoidRouteMapStatus(long j10, int i10);

    private final native boolean setBeiDouStatus(long j10, boolean z10);

    private final native boolean setBrowseStatus(long j10, boolean z10);

    private final native void setCalcRouteNetMode(long j10, int i10);

    private final native int setClientInfo(long j10, String str);

    private final native void setCloudControlCommand(long j10, String str);

    private final native boolean setCommonRoadHDLaneBoardEnabled(long j10, boolean z10);

    private final native boolean setCommonRoadHDLaneMapMode(long j10, boolean z10);

    private final native void setCommuteVoiceMode(long j10, int i10);

    private final native boolean setCruiseSetting(long j10, Bundle bundle);

    private final native boolean setCsShowFlag(long j10, int i10);

    private final native boolean setDestsPosNav(long j10, ArrayList<RoutePlanNode> arrayList);

    private final native boolean setDestsPosNavComeFrom(long j10, ArrayList<RoutePlanNode> arrayList, int i10);

    private final native void setElecCameraSpeak(long j10, boolean z10);

    private final native boolean setEngTTSActive(long j10, boolean z10);

    private final native void setExitCarLaneGuide(long j10, int i10);

    private final native boolean setExpandMapHideType(long j10, int i10);

    private final native boolean setExpandMapStatics(long j10, boolean z10, int i10);

    private final native void setFullViewState(long j10, boolean z10);

    private final native boolean setFuncConfigParams(long j10, boolean z10, int[] iArr, int i10);

    private final native boolean setGetPointsFrequency(long j10, int i10);

    private final native boolean setGpsTrackFile(long j10, String str);

    private final native boolean setGravity(long j10, Bundle bundle);

    private final native boolean setGroundMode(long j10, int i10);

    private final native void setGuideEndType(long j10, int i10);

    private final native void setHUDEnabled(long j10, boolean z10);

    private final native boolean setHUDRouteGuideType(long j10, int i10);

    private final native boolean setHdLaneMapMode(long j10, boolean z10);

    private final native boolean setHdLaneMapScreenMode(long j10, int i10);

    private final native void setInCarLaneGuide(long j10, int i10);

    private final native boolean setIndoorParkStatus(long j10, int i10);

    private final native boolean setInfoInUniform(long j10, int i10, int i11, Bundle bundle);

    private final native void setIsChangeBackground(long j10, int i10);

    private final native boolean setIsMMPlus(long j10, boolean z10);

    private final native boolean setIsSendNaviDelayMsg(long j10, boolean z10);

    private final native boolean setJMode(long j10, boolean z10, boolean z11, int i10, String str);

    private final native boolean setLightMossPreferMode(long j10, int i10);

    private final native boolean setLocalRouteCarInfo(long j10, String str, String str2, int i10, int i11, String str3, int i12);

    private final native boolean setLocalRouteCarInfoFromBundle(long j10, int i10, int i11, Bundle bundle);

    private final native boolean setLocateMode(long j10, int i10);

    private final native boolean setMagnetism(long j10, Bundle bundle);

    private final native void setMapLoggerOpen(long j10, boolean z10);

    private final native boolean setMultiRoutePlanUserSetting(long j10, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4);

    private final native boolean setNaviCalcResultSpeak(long j10, int i10);

    private final native boolean setNaviMode(long j10, int i10, int i11);

    private final native boolean setNaviPageStatus(long j10, int i10, int i11);

    private final native void setOtherCameraSpeak(long j10, boolean z10);

    private final native void setOverspeedSpeak(long j10, boolean z10);

    private final native boolean setPreinstallControl(long j10, int i10, boolean z10);

    private final native boolean setRasterExpandMapInfoStatus(long j10, int i10, int i11);

    private final native boolean setRcPredictionRatio(long j10, float f10, boolean z10);

    private final native boolean setRefreshedCarInfo(long j10, Bundle bundle);

    private final native void setRoadConditionSpeak(long j10, boolean z10);

    private final native boolean setRotateMode(long j10, int i10);

    private final native boolean setRouteAnimation(long j10, int i10, boolean z10);

    private final native void setRouteDemoSpeed(long j10, int i10);

    private final native boolean setRoutePlanStatistcsUrl(long j10, String str);

    private final native boolean setRoutePlanTokenParam(long j10, String str);

    private final native boolean setRoutePlanUserSetting(long j10, int i10, int i11);

    private final native void setRouteSpec(long j10, boolean z10);

    private final native void setSaftyDriveSpeak(long j10, boolean z10);

    private final native int setServiceSubscribedInfo(long j10, String str, boolean z10);

    private final native boolean setShowRouteChoose(long j10, int i10, int i11, int i12);

    private final native boolean setSpecVoiceTaskId(long j10, String str, boolean z10);

    private final native boolean setSpecVoiceTaskIdWithSampleRate(long j10, String str, boolean z10, int i10);

    private final native void setSpeedCameraSpeak(long j10, boolean z10);

    private final native void setStartPosLocInfo(long j10, String str);

    private final native int setStartPosNav(long j10, RoutePlanNode routePlanNode);

    private final native int setStartPosNavComeFrom(long j10, RoutePlanNode routePlanNode, int i10);

    private final native boolean setStartVDRFailed(long j10);

    private final native void setStraightDirectSpeak(long j10, boolean z10);

    private final native void setStraightSpeak(long j10, boolean z10);

    private final native int setSupportHighPrecision(long j10, String str);

    private final native boolean setTLCruiseStatus(long j10, boolean z10);

    private final native boolean setTTSPlayEnd(long j10);

    private final native boolean setTrackData(long j10, Bundle bundle);

    private final native boolean setTripMode(long j10, int i10);

    private final native boolean setUncalMagnetism(long j10, Bundle bundle);

    private final native boolean setUserCarNaviStatus(long j10, boolean z10);

    private final native boolean setUserChooseRouteBit(long j10, int i10);

    private final native boolean setUserMapScale(long j10, int i10);

    private final native boolean setViewSegmentStatus(long j10, boolean z10);

    private final native void setVoiceInteractionNum(long j10);

    private final native void setVoiceMode(long j10, int i10, long j11);

    private final native void setVoicePlayResult(long j10, boolean z10, int i10);

    private final native boolean setYBarTypeAndPriorityArray(long j10, int i10, int[] iArr, int[] iArr2, int[] iArr3);

    private final native boolean startAttentionRoute(long j10);

    private final native boolean startDrivingCar(long j10);

    private final native boolean startRcPrediction(long j10);

    private final native boolean startRouteCruise(long j10);

    private final native boolean startRouteGuide(long j10, boolean z10, int i10);

    private final native boolean stopAttentionRoute(long j10);

    private final native boolean stopDrivingCar(long j10);

    private final native boolean stopRcPrediction(long j10);

    private final native boolean stopRouteCruise(long j10);

    private final native boolean stopRouteGuide(long j10);

    private final native boolean switch2AlternativeRoute(long j10, int i10);

    private final native void switchNaviTabByInstanceId(long j10, long j11);

    private final native boolean switchingToAvoidRoute(long j10, Boolean bool, int i10);

    private final native boolean triggerDataMiningPoiReq(long j10, String str);

    private final native boolean triggerFastRouteStatus(long j10, int i10);

    private final native boolean triggerGPSDataChange(long j10, int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j11, int i14, int i15, String str);

    private final native boolean triggerGPSDataChangeGCJ(long j10, int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j11);

    private final native boolean triggerGPSStarInfoChange(long j10, int i10, int i11, ArrayList<Bundle> arrayList);

    private final native void triggerGPSStatus(long j10, int i10);

    private final native boolean triggerNetStatusChange(long j10, int i10);

    private final native boolean triggerPressureChange(long j10, float f10);

    private final native boolean triggerRecordSensorData(long j10, float f10, float f11, float f12, int i10);

    private final native boolean triggerSensorAngle(long j10, double d10, double d11);

    private final native boolean triggerStartLocationData(long j10, int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j11, String str);

    private final native boolean triggerStartLocationDataGCJ(long j10, int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j11, String str);

    private final native boolean triggerStartSensorData(long j10, float f10, float f11, float f12);

    private final native boolean triggerVDRDataChangeWithJson(long j10, String str);

    private final native boolean triggerVmsrResult(long j10, int i10);

    private final native long uidCodecDecode(long j10, String str);

    private final native String uidCodecEncode(long j10, long j11);

    private final native boolean updateCloudTrafficInfo(long j10, int i10, String str);

    private final native void updateNmea(long j10, String str);

    private final native boolean updateRouteRoadCondation(long j10, int i10);

    private final native void updateSensor(long j10, double d10, double d11, double d12, double d13, double d14, double d15);

    private final native boolean updateSpecVoiceText(long j10, String str, boolean z10);

    private final native void zoomToFullView(long j10, int i10);

    private final native boolean zoomToFullViewFromCurrent(long j10, Rect rect, boolean z10, int i10, int i11);

    public final boolean activeTriggerRoadConditionUpdate(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return activeTriggerRoadConditionUpdate(getJniEngineAddr(), i10);
    }

    public final boolean addPushRemind() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return addPushRemind(getJniEngineAddr());
    }

    public final int calcOtherRoute(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return calcOtherRoute(getJniEngineAddr(), i10, i11);
    }

    public final int calcOtherRouteNew(String str, int i10, int i11, int i12, int i13, String str2, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return calcOtherRouteNew(getJniEngineAddr(), str, i10, i11, i12, i13, str2, bundle);
    }

    public final int calcRoute(int i10, int i11, int i12, int i13, int i14, boolean z10, String str, int i15, int i16, boolean z11, String str2, String str3, String str4, int i17, int i18, String str5, float f10, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return calcRoute(getJniEngineAddr(), i10, i11, i12, i13, i14, z10, str, i15, i16, z11, str2, str3, str4, i17, i18, str5, f10, bundle);
    }

    public final String calcRouteUrlForWisdomTravel(RoutePlanNode routePlanNode, ArrayList<RoutePlanNode> arrayList, String str, String str2, int i10, long j10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return calcRouteUrlForWisdomTravel(getJniEngineAddr(), routePlanNode, arrayList, str, str2, i10, j10);
    }

    public final int calcRouteWithPB(int i10, int i11, int i12, Bundle bundle, int i13, int i14) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return calcRouteWithPB(getJniEngineAddr(), i10, i11, i12, bundle, i13, i14);
    }

    public final boolean calcSpecPoiRouteInfo(ArrayList<RoutePlanNode> arrayList, int i10, int i11, int i12, int i13, String str, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return calcSpecPoiRouteInfo(getJniEngineAddr(), arrayList, i10, i11, i12, i13, str, bundle);
    }

    public final boolean cancelCalcRoute(int i10, boolean z10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return cancelCalcRoute(getJniEngineAddr(), i10, z10, i11);
    }

    public final int cancelFormOtherRoute() {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return cancelFormOtherRoute(getJniEngineAddr());
    }

    public final boolean checkUgcEvent(String str, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return checkUgcEvent(getJniEngineAddr(), str, bundle);
    }

    public final boolean clearFutureRoute() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return clearFutureRoute(getJniEngineAddr());
    }

    public final boolean clearRouteBuffer() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return clearRouteBuffer(getJniEngineAddr());
    }

    public final boolean convertServicePbToCarsPb(RoutePlanNode routePlanNode, ArrayList<RoutePlanNode> arrayList, Bundle bundle, Bundle bundle2) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return convertServicePbToCarsPb(getJniEngineAddr(), routePlanNode, arrayList, bundle, bundle2);
    }

    public final void enableExpandmapDownload(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        enableExpandmapDownload(getJniEngineAddr(), z10);
    }

    public final void enableRoadCondition(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        enableRoadCondition(getJniEngineAddr(), z10);
    }

    public final boolean footMarkSuc() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return footMarkSuc(getJniEngineAddr());
    }

    public final String getABTestData() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getABTestData(getJniEngineAddr());
    }

    public final int getACEABTag() {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getACEABTag(getJniEngineAddr());
    }

    public final boolean getActivityMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getActivityMode(getJniEngineAddr(), i10);
    }

    public final boolean getAssistRemainDist(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getAssistRemainDist(getJniEngineAddr(), bundle);
    }

    public final boolean getAttentionResult(int i10, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getAttentionResult(getJniEngineAddr(), i10, bundle);
    }

    public final boolean getAvoidInfo(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getAvoidInfo(getJniEngineAddr(), i10);
    }

    public final String getAvoidTips(int i10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getAvoidTips(getJniEngineAddr(), i10);
    }

    public final boolean getCarInfoForAnimation(double[] dArr) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getCarInfoForAnimation(getJniEngineAddr(), dArr);
    }

    public final boolean getCarPoint(int[] iArr, int[] iArr2) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getCarPoint(getJniEngineAddr(), iArr, iArr2);
    }

    public final float getCarProgress() {
        if (getJniEngineAddr() == 0) {
            return -1.0f;
        }
        return getCarProgress(getJniEngineAddr());
    }

    public final double getCarRotateAngle() {
        if (getJniEngineAddr() == 0) {
            return 0.0d;
        }
        return getCarRotateAngle(getJniEngineAddr());
    }

    public final boolean getChargeStationBubbles(int i10, ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getChargeStationBubbles(getJniEngineAddr(), i10, arrayList);
    }

    public final boolean getChargeStationById(int i10, String str, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getChargeStationById(getJniEngineAddr(), i10, str, bundle);
    }

    public final int getChargeStationCount(int i10) {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getChargeStationCount(getJniEngineAddr(), i10);
    }

    public final List<Bundle> getCityPavementUgc() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getCityPavementUgc(getJniEngineAddr());
    }

    public final boolean getCommuteNotifyInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getCommuteNotifyInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getCommuteRouteTabDynamicData(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getCommuteRouteTabDynamicData(getJniEngineAddr(), bundle);
    }

    public final boolean getConcernRoadData(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getConcernRoadData(getJniEngineAddr(), bundle);
    }

    public final float getCurAdjustedGPSSpeed() {
        if (getJniEngineAddr() == 0) {
            return -1.0f;
        }
        return getCurAdjustedGPSSpeed(getJniEngineAddr());
    }

    public final String getCurRoadConditionText() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getCurRoadConditionText(getJniEngineAddr());
    }

    public final boolean getCurRoadName(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getCurRoadName(getJniEngineAddr(), bundle);
    }

    public final long getCurRoutePlanInstanceID() {
        if (getJniEngineAddr() == 0) {
            return 0L;
        }
        return getCurRoutePlanInstanceID(getJniEngineAddr());
    }

    public final boolean getCurrentRouteDriveData(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getCurrentRouteDriveData(getJniEngineAddr(), bundle);
    }

    public final long getCurrentRouteDrvieDistance() {
        if (getJniEngineAddr() == 0) {
            return -1L;
        }
        return getCurrentRouteDrvieDistance(getJniEngineAddr());
    }

    public final int getCurrentRouteGPCnt() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getCurrentRouteGPCnt(getJniEngineAddr());
    }

    public final boolean getDataMiningPoiArray(ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getDataMiningPoiArray(getJniEngineAddr(), arrayList);
    }

    public final String getDataStrategyArgs() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getDataStrategyArgs(getJniEngineAddr());
    }

    public final List<Bundle> getDemonstrationAreaInfo() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getDemonstrationAreaInfo(getJniEngineAddr());
    }

    public final boolean getDestRecommendPoi(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getDestRecommendPoi(getJniEngineAddr(), bundle);
    }

    public final boolean getDestStreetViewInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getDestStreetViewInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getDestsRemained(int[] iArr) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getDestsRemained(getJniEngineAddr(), iArr);
    }

    public final boolean getDirectBoardInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getDirectBoardInfo(getJniEngineAddr(), bundle);
    }

    public final String getDistanceInCarPage(int i10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getDistanceInCarPage(getJniEngineAddr(), i10);
    }

    public final boolean getDriveInfo(int i10, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getDriveInfo(getJniEngineAddr(), i10, bundle);
    }

    public final String getETAInCarPage(int i10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getETAInCarPage(getJniEngineAddr(), i10);
    }

    public final boolean getEndPageReportResult(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getEndPageReportResult(getJniEngineAddr(), bundle);
    }

    public final boolean getExitDirectionBoardInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getExitDirectionBoardInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getExitFastway(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getExitFastway(getJniEngineAddr(), bundle);
    }

    public final boolean getFirstRouteGuideInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getFirstRouteGuideInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getGuideEndReportResult(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getGuideEndReportResult(getJniEngineAddr(), bundle);
    }

    public final boolean getHUDData(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getHUDData(getJniEngineAddr(), bundle);
    }

    public final int getHUDSDKCameraInfo(ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getHUDSDKCameraInfo(getJniEngineAddr(), arrayList);
    }

    public final int getHUDSDKRouteInfo(ArrayList<Bundle> arrayList, ArrayList<Bundle> arrayList2, ArrayList<Bundle> arrayList3) {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getHUDSDKRouteInfo(getJniEngineAddr(), arrayList, arrayList2, arrayList3);
    }

    public final boolean getHdLaneDataInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getHdLaneDataInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getHdMapData(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getHdMapData(getJniEngineAddr(), bundle);
    }

    public final byte[] getHighPrecisionDataArray() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getHighPrecisionDataArray(getJniEngineAddr());
    }

    public final boolean getHighWayInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getHighWayInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getInHighWay(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getInHighWay(getJniEngineAddr(), bundle);
    }

    public final boolean getIndoorCrossFloorYawInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getIndoorCrossFloorYawInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getIsCrossRoadGreenWave() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getIsCrossRoadGreenWave(getJniEngineAddr());
    }

    public final boolean getLLMParamData(boolean z10, Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getLLMParamData(getJniEngineAddr(), z10, bundle);
    }

    public final RGLineItem[] getLaneInfo(RGLaneInfoModel rGLaneInfoModel) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getLaneInfo(getJniEngineAddr(), rGLaneInfoModel);
    }

    public final String getLastGuideBroadcast() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getLastGuideBroadcast(getJniEngineAddr());
    }

    public final List<Bundle> getLeftRoadEventForYaw() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getLeftRoadEventForYaw(getJniEngineAddr());
    }

    public final native List<Bundle> getLeftRoadEventForYaw(long j10);

    public final boolean getLocalRouteInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getLocalRouteInfo(getJniEngineAddr(), bundle);
    }

    public final int getLocateMode() {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getLocateMode(getJniEngineAddr());
    }

    public final boolean getMapVehiclePos(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getMapVehiclePos(getJniEngineAddr(), bundle);
    }

    public final int getMatchResultForVDR(Bundle bundle, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getMatchResultForVDR(getJniEngineAddr(), bundle, z10);
    }

    public final boolean getNaviResultFeedbackData(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getNaviResultFeedbackData(getJniEngineAddr(), bundle);
    }

    public final boolean getNaviRouteBound(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getNaviRouteBound(getJniEngineAddr(), bundle);
    }

    public final boolean getNeSdeLineChargeStationInfo(Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getNeSdeLineChargeStationInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getNeTransRouteInfo(int i10, ArrayList<Bundle> arrayList, Bundle bundle, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getNeTransRouteInfo(getJniEngineAddr(), i10, arrayList, bundle, i11);
    }

    public final String getNearestGPVoice() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getNearestGPVoice(getJniEngineAddr());
    }

    public final int getNewEnergyType() {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getNewEnergyType(getJniEngineAddr());
    }

    public final String getNextTurnPoint() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getNextTurnPoint(getJniEngineAddr());
    }

    public final boolean getNotificationYBarMsg(Bundle bundle, ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getNotificationYBarMsg(getJniEngineAddr(), bundle, arrayList);
    }

    public final int getOffsetRouteIndex(int i10, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getOffsetRouteIndex(getJniEngineAddr(), i10, z10);
    }

    public final boolean getPassportInfo(ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getPassportInfo(getJniEngineAddr(), arrayList);
    }

    public final byte[] getRasterExpandMapImage(String str, int i10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getRasterExpandMapImage(getJniEngineAddr(), str, i10);
    }

    public final boolean getRasterExpandMapInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getRasterExpandMapInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getRawPBStream(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getRawPBStream(getJniEngineAddr(), bundle);
    }

    public final boolean getRcPredictionYellowAndPanel(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getRcPredictionYellowAndPanel(getJniEngineAddr(), bundle);
    }

    public final boolean getRemainRouteInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getRemainRouteInfo(getJniEngineAddr(), bundle);
    }

    public final List<Bundle> getRoadCondition() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getRoadCondition(getJniEngineAddr());
    }

    public final boolean getRoadConditionAndJamInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getRoadConditionAndJamInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getRoadConditionText4LightGuide(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getRoadConditionText4LightGuide(getJniEngineAddr(), bundle);
    }

    public final String getRoadEventText() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getRoadEventText(getJniEngineAddr());
    }

    public final boolean getRouteAoiBid(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getRouteAoiBid(getJniEngineAddr(), bundle);
    }

    public final void getRouteBoundRect(ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        getRouteBoundRect(getJniEngineAddr(), arrayList);
    }

    public final int getRouteCnt() {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getRouteCnt(getJniEngineAddr());
    }

    public final ArrayList<Bundle> getRouteGuideInfo(int i10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getRouteGuideInfo(getJniEngineAddr(), i10);
    }

    public final int getRouteInfo(int i10, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getRouteInfo(getJniEngineAddr(), i10, bundle);
    }

    public final ArrayList<Bundle> getRouteInfoForWisdomTravel(Bundle bundle, int i10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getRouteInfoForWisdomTravel(getJniEngineAddr(), bundle, i10);
    }

    public final boolean getRouteInfoInUniform(int i10, int i11, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getRouteInfoInUniform(getJniEngineAddr(), i10, i11, bundle);
    }

    public final int getRouteLabelType(int i10) {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getRouteLabelType(getJniEngineAddr(), i10);
    }

    public final native boolean getRouteLinkData(long j10, ArrayList<Bundle> arrayList);

    public final boolean getRouteLinkData(ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getRouteLinkData(getJniEngineAddr(), arrayList);
    }

    public final int getRouteNodeIsPassList(ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getRouteNodeIsPassList(getJniEngineAddr(), arrayList);
    }

    public final long getRoutePlanNetWorkTime(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return 0L;
        }
        return getRoutePlanNetWorkTime(getJniEngineAddr(), bundle);
    }

    public final int getRoutePlanNodeList(ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getRoutePlanNodeList(getJniEngineAddr(), arrayList);
    }

    public final int getRoutePlanResultKeyWordList(ArrayList<Bundle> arrayList, ArrayList<Bundle> arrayList2, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getRoutePlanResultKeyWordList(getJniEngineAddr(), arrayList, arrayList2, bundle);
    }

    public final boolean getRoutePlanResultMapProtoBuf(Bundle bundle, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getRoutePlanResultMapProtoBuf(getJniEngineAddr(), bundle, i10);
    }

    public final String getRoutePlanSessionIDAndMrsl(String str, String str2) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getRoutePlanSessionIDAndMrsl(getJniEngineAddr(), str, str2);
    }

    public final int getRoutePlanSubResult(ArrayList<Bundle> arrayList, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getRoutePlanSubResult(getJniEngineAddr(), arrayList, bundle);
    }

    public final int getRouteSessionIDAndMrsl(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getRouteSessionIDAndMrsl(getJniEngineAddr(), bundle);
    }

    public final boolean getRouteTollMode(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getRouteTollMode(getJniEngineAddr(), i10, i11);
    }

    public final int getSelectRouteIdx() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getSelectRouteIdx(getJniEngineAddr());
    }

    public final boolean getShapePointsByLink(int i10, int i11, int i12, ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getShapePointsByLink(getJniEngineAddr(), i10, i11, i12, arrayList);
    }

    public final int getShowPreferenceTap() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getShowPreferenceTap(getJniEngineAddr());
    }

    public final boolean getSimpleMapInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getSimpleMapInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getSmartHighwayData(Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getSmartHighwayData(getJniEngineAddr(), bundle);
    }

    public final boolean getStartPos(int[] iArr, int[] iArr2) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getStartPos(getJniEngineAddr(), iArr, iArr2);
    }

    public final boolean getSubscribeListData(ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getSubscribeListData(getJniEngineAddr(), arrayList);
    }

    public final String getTRURlParam() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getTRURlParam(getJniEngineAddr());
    }

    public final ArrayList<Bundle> getTruckRouteUgcInfo() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getTruckRouteUgcInfo(getJniEngineAddr());
    }

    public final String getTruckSDKYawStamp() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getTruckSDKYawStamp(getJniEngineAddr());
    }

    public final String getTunnelDataForVdr(int i10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getTunnelDataForVdr(getJniEngineAddr(), i10);
    }

    public final boolean getUgcDynamicVerifyConfig(Bundle bundle, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getUgcDynamicVerifyConfig(getJniEngineAddr(), bundle, i10);
    }

    public final boolean getUgcInfoById(long j10, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getUgcInfoById(getJniEngineAddr(), j10, bundle);
    }

    public final Boolean getUgcTollInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return Boolean.valueOf(getUgcTollInfo(getJniEngineAddr(), bundle));
    }

    public final int getVDRSwitchStatus(int i10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getVDRSwitchStatus(getJniEngineAddr(), i10);
    }

    public final int getValidRouteCnt() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return getValidRouteCnt(getJniEngineAddr());
    }

    public final boolean getVectorExpandMapInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getVectorExpandMapInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getVehicleInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getVehicleInfo(getJniEngineAddr(), bundle);
    }

    public final int getViaCnt() {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getViaCnt(getJniEngineAddr());
    }

    public final boolean getViaListRemainInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getViaListRemainInfo(getJniEngineAddr(), bundle);
    }

    public final boolean getViaPoint(int i10, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getViaPoint(getJniEngineAddr(), i10, bundle);
    }

    public final int getVoiceModeBitCount() {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return getVoiceModeBitCount(getJniEngineAddr());
    }

    public final long getVoiceModeValue(int i10) {
        if (getJniEngineAddr() == 0) {
            return 0L;
        }
        return getVoiceModeValue(getJniEngineAddr(), i10);
    }

    public final String getXDRoadInfo() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return getXDRoadInfo(getJniEngineAddr());
    }

    public final boolean isBrowseStatus() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return isBrowseStatus(getJniEngineAddr());
    }

    public final boolean isBuildRouteReady(boolean z10, String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return isBuildRouteReady(getJniEngineAddr(), z10, str);
    }

    public final boolean isCurDriveRouteOnline() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return isCurDriveRouteOnline(getJniEngineAddr());
    }

    public final boolean isCurScreenDark() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return isCurScreenDark(getJniEngineAddr());
    }

    public final boolean isDestHitWanDa(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return isDestHitWanDa(getJniEngineAddr(), z10);
    }

    public final boolean isExistLocalRPData(GeoPoint geoPoint, ArrayList<GeoPoint> arrayList) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return isExistLocalRPData(getJniEngineAddr(), geoPoint, arrayList);
    }

    public final boolean isMapLoggerOpen() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return isMapLoggerOpen(getJniEngineAddr());
    }

    public final String isRouteGuideCloud() {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return isRouteGuideCloud(getJniEngineAddr());
    }

    public final boolean judgeRouteInfoAllReady(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return judgeRouteInfoAllReady(getJniEngineAddr(), i10);
    }

    public final boolean lightCalcRoute(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return lightCalcRoute(getJniEngineAddr(), i10, i11);
    }

    public final boolean loadUrlAddrConfigParams(String str, String str2) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return loadUrlAddrConfigParams(getJniEngineAddr(), str, str2);
    }

    public final boolean makeParkingSpeak(String str, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return makeParkingSpeak(getJniEngineAddr(), str, i10);
    }

    public final boolean manualPlaySound() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return manualPlaySound(getJniEngineAddr());
    }

    public final boolean meetingPreloadRoute(RoutePlanNode routePlanNode, ArrayList<RoutePlanNode> arrayList, int i10, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return meetingPreloadRoute(getJniEngineAddr(), routePlanNode, arrayList, i10, bundle);
    }

    public final int naviSwitchingCalcRoute(int i10) {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return naviSwitchingCalcRoute(getJniEngineAddr(), i10);
    }

    public final void notifyDuerDisappear() {
        if (getJniEngineAddr() == 0) {
            return;
        }
        notifyDuerDisappear(getJniEngineAddr());
    }

    public final boolean onlineChangeRoute(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return onlineChangeRoute(getJniEngineAddr(), i10);
    }

    public final boolean pauseRouteGuide() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return pauseRouteGuide(getJniEngineAddr());
    }

    public final boolean refreshRoute(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return refreshRoute(getJniEngineAddr(), i10);
    }

    public final boolean removeRoute(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return removeRoute(getJniEngineAddr(), i10, i11);
    }

    public final int requestExtTabData(int i10, Bundle bundle, Bundle bundle2) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return requestExtTabData(getJniEngineAddr(), i10, bundle, bundle2);
    }

    public final int requestExtTabType(int i10, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return requestExtTabType(getJniEngineAddr(), i10, bundle);
    }

    public final void resetAllUrlAddrConfigParams() {
        if (getJniEngineAddr() == 0) {
            return;
        }
        resetAllUrlAddrConfigParams(getJniEngineAddr());
    }

    public final boolean resetUrlAddrConfigParams(String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return resetUrlAddrConfigParams(getJniEngineAddr(), str);
    }

    public final boolean resumeRouteGuide() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return resumeRouteGuide(getJniEngineAddr());
    }

    public final boolean selectRoute(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return selectRoute(getJniEngineAddr(), i10);
    }

    public final int selectRouteWithMd5(String str) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return selectRouteWithMd5(getJniEngineAddr(), str);
    }

    public final int selectRouteWithMrsl(String str) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return selectRouteWithMrsl(getJniEngineAddr(), str);
    }

    public final boolean setAcceleration(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setAcceleration(getJniEngineAddr(), bundle);
    }

    public final boolean setActivityMode(int i10, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setActivityMode(getJniEngineAddr(), i10, z10);
    }

    public final boolean setAvoidRouteMapStatus(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setAvoidRouteMapStatus(getJniEngineAddr(), i10);
    }

    public final boolean setBeiDouStatus(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setBeiDouStatus(getJniEngineAddr(), z10);
    }

    public final boolean setBrowseStatus(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setBrowseStatus(getJniEngineAddr(), z10);
    }

    public final void setCalcRouteNetMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setCalcRouteNetMode(getJniEngineAddr(), i10);
    }

    public final void setClientInfo(String str) {
        str.getClass();
        if (getJniEngineAddr() == 0) {
            return;
        }
        setClientInfo(getJniEngineAddr(), str);
    }

    public final void setCloudControlCommand(String str) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setCloudControlCommand(getJniEngineAddr(), str);
    }

    public final boolean setCommonRoadHDLaneBoardEnabled(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setCommonRoadHDLaneBoardEnabled(getJniEngineAddr(), z10);
    }

    public final boolean setCommonRoadHDLaneMapMode(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setCommonRoadHDLaneMapMode(getJniEngineAddr(), z10);
    }

    public final void setCommuteVoiceMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setCommuteVoiceMode(getJniEngineAddr(), i10);
    }

    public final boolean setCruiseSetting(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setCruiseSetting(getJniEngineAddr(), bundle);
    }

    public final boolean setCsShowFlag(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setCsShowFlag(getJniEngineAddr(), i10);
    }

    public final boolean setDestsPosNav(ArrayList<RoutePlanNode> arrayList) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setDestsPosNav(getJniEngineAddr(), arrayList);
    }

    public final boolean setDestsPosNavComeFrom(ArrayList<RoutePlanNode> arrayList, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setDestsPosNavComeFrom(getJniEngineAddr(), arrayList, i10);
    }

    public final void setElecCameraSpeak(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setElecCameraSpeak(getJniEngineAddr(), z10);
    }

    public final boolean setEngTTSActive(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setEngTTSActive(getJniEngineAddr(), z10);
    }

    public final void setExitCarLaneGuide(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setExitCarLaneGuide(getJniEngineAddr(), i10);
    }

    public final boolean setExpandMapHideType(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setExpandMapHideType(getJniEngineAddr(), i10);
    }

    public final boolean setExpandMapStatics(boolean z10, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setExpandMapStatics(getJniEngineAddr(), z10, i10);
    }

    public final void setFullViewState(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setFullViewState(getJniEngineAddr(), z10);
    }

    public final boolean setFuncConfigParams(boolean z10, int[] iArr, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setFuncConfigParams(getJniEngineAddr(), z10, iArr, i10);
    }

    public final boolean setGetPointsFrequency(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setGetPointsFrequency(getJniEngineAddr(), i10);
    }

    public final boolean setGpsTrackFile(String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setGpsTrackFile(getJniEngineAddr(), str);
    }

    public final boolean setGravity(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setGravity(getJniEngineAddr(), bundle);
    }

    public final boolean setGroundMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setGroundMode(getJniEngineAddr(), i10);
    }

    public final void setGuideEndType(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setGuideEndType(getJniEngineAddr(), i10);
    }

    public final void setHUDEnabled(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setHUDEnabled(getJniEngineAddr(), z10);
    }

    public final boolean setHUDRouteGuideType(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setHUDRouteGuideType(getJniEngineAddr(), i10);
    }

    public final boolean setHdLaneMapMode(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setHdLaneMapMode(getJniEngineAddr(), z10);
    }

    public final boolean setHdLaneMapScreenMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setHdLaneMapScreenMode(getJniEngineAddr(), i10);
    }

    public final void setInCarLaneGuide(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setInCarLaneGuide(getJniEngineAddr(), i10);
    }

    public final boolean setIndoorParkStatus(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setIndoorParkStatus(getJniEngineAddr(), i10);
    }

    public final boolean setInfoInUniform(int i10, int i11, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setInfoInUniform(getJniEngineAddr(), i10, i11, bundle);
    }

    public final void setIsChangeBackground(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setIsChangeBackground(getJniEngineAddr(), i10);
    }

    public final boolean setIsMMPlus(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setIsMMPlus(getJniEngineAddr(), z10);
    }

    public final boolean setIsSendNaviDelayMsg(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setIsSendNaviDelayMsg(getJniEngineAddr(), z10);
    }

    public final boolean setJMode(boolean z10, boolean z11, int i10, String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setJMode(getJniEngineAddr(), z10, z11, i10, str);
    }

    public final boolean setLightMossPreferMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setLightMossPreferMode(getJniEngineAddr(), i10);
    }

    public final boolean setLocalRouteCarInfo(String str, String str2, int i10, int i11, String str3, int i12) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setLocalRouteCarInfo(getJniEngineAddr(), str, str2, i10, i11, str3, i12);
    }

    public final boolean setLocalRouteCarInfoFromBundle(int i10, int i11, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setLocalRouteCarInfoFromBundle(getJniEngineAddr(), i10, i11, bundle);
    }

    public final boolean setLocateMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setLocateMode(getJniEngineAddr(), i10);
    }

    public final boolean setMagnetism(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMagnetism(getJniEngineAddr(), bundle);
    }

    public final void setMapLoggerOpen(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setMapLoggerOpen(getJniEngineAddr(), z10);
    }

    public final boolean setMultiRoutePlanUserSetting(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMultiRoutePlanUserSetting(getJniEngineAddr(), iArr, iArr2, iArr3, iArr4);
    }

    public final boolean setNaviCalcResultSpeak(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setNaviCalcResultSpeak(getJniEngineAddr(), i10);
    }

    public final boolean setNaviMode(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setNaviMode(getJniEngineAddr(), i10, i11);
    }

    public final boolean setNaviPageStatus(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setNaviPageStatus(getJniEngineAddr(), i10, i11);
    }

    public final void setOtherCameraSpeak(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setOtherCameraSpeak(getJniEngineAddr(), z10);
    }

    public final void setOverspeedSpeak(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setOverspeedSpeak(getJniEngineAddr(), z10);
    }

    public final boolean setPreinstallControl(int i10, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setPreinstallControl(getJniEngineAddr(), i10, z10);
    }

    public final boolean setRasterExpandMapInfoStatus(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setRasterExpandMapInfoStatus(getJniEngineAddr(), i10, i11);
    }

    public final boolean setRcPredictionRatio(float f10, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setRcPredictionRatio(getJniEngineAddr(), f10, z10);
    }

    public final boolean setRefreshedCarInfo(Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setRefreshedCarInfo(getJniEngineAddr(), bundle);
    }

    public final void setRoadConditionSpeak(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setRoadConditionSpeak(getJniEngineAddr(), z10);
    }

    public final boolean setRotateMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setRotateMode(getJniEngineAddr(), i10);
    }

    public final boolean setRouteAnimation(int i10, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setRouteAnimation(getJniEngineAddr(), i10, z10);
    }

    public final void setRouteDemoSpeed(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setRouteDemoSpeed(getJniEngineAddr(), i10);
    }

    public final boolean setRoutePlanStatistcsUrl(String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setRoutePlanStatistcsUrl(getJniEngineAddr(), str);
    }

    public final boolean setRoutePlanTokenParam(String str) {
        str.getClass();
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setRoutePlanTokenParam(getJniEngineAddr(), str);
    }

    public final boolean setRoutePlanUserSetting(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setRoutePlanUserSetting(getJniEngineAddr(), i10, i11);
    }

    public final void setRouteSpec(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setRouteSpec(getJniEngineAddr(), z10);
    }

    public final void setSaftyDriveSpeak(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setSaftyDriveSpeak(getJniEngineAddr(), z10);
    }

    public final native boolean setSdkDestPosNav(long j10, ArrayList<RoutePlanNode> arrayList);

    public final boolean setSdkDestPosNav(ArrayList<RoutePlanNode> arrayList) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setSdkDestPosNav(getJniEngineAddr(), arrayList);
    }

    public final void setServiceSubscribedInfo(String str, boolean z10) {
        str.getClass();
        if (getJniEngineAddr() == 0) {
            return;
        }
        setServiceSubscribedInfo(getJniEngineAddr(), str, z10);
    }

    public final boolean setShowRouteChoose(int i10, int i11, int i12) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setShowRouteChoose(getJniEngineAddr(), i10, i11, i12);
    }

    public final boolean setSpecVoiceTaskId(String str, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setSpecVoiceTaskId(getJniEngineAddr(), str, z10);
    }

    public final boolean setSpecVoiceTaskIdWithSampleRate(String str, boolean z10, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setSpecVoiceTaskIdWithSampleRate(getJniEngineAddr(), str, z10, i10);
    }

    public final void setSpeedCameraSpeak(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setSpeedCameraSpeak(getJniEngineAddr(), z10);
    }

    public final void setStartPosLocInfo(String str) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setStartPosLocInfo(getJniEngineAddr(), str);
    }

    public final int setStartPosNav(RoutePlanNode routePlanNode) {
        if (getJniEngineAddr() == 0) {
            return 16;
        }
        return setStartPosNav(getJniEngineAddr(), routePlanNode);
    }

    public final int setStartPosNavComeFrom(RoutePlanNode routePlanNode, int i10) {
        if (getJniEngineAddr() == 0) {
            return 16;
        }
        return setStartPosNavComeFrom(getJniEngineAddr(), routePlanNode, i10);
    }

    public final boolean setStartVDRFailed() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setStartVDRFailed(getJniEngineAddr());
    }

    public final void setStraightDirectSpeak(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setStraightDirectSpeak(getJniEngineAddr(), z10);
    }

    public final void setStraightSpeak(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setStraightSpeak(getJniEngineAddr(), z10);
    }

    public final void setSupportHighPrecision(String str) {
        str.getClass();
        if (getJniEngineAddr() == 0) {
            return;
        }
        setSupportHighPrecision(getJniEngineAddr(), str);
    }

    public final boolean setTLCruiseStatus(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setTLCruiseStatus(getJniEngineAddr(), z10);
    }

    public final boolean setTTSPlayEnd() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setTTSPlayEnd(getJniEngineAddr());
    }

    public final native boolean setTracfficLightSwitch(long j10, Bundle bundle);

    public final boolean setTracfficLightSwitch(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setTracfficLightSwitch(getJniEngineAddr(), bundle);
    }

    public final boolean setTrackData(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setTrackData(getJniEngineAddr(), bundle);
    }

    public final boolean setTripMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setTripMode(getJniEngineAddr(), i10);
    }

    public final boolean setUncalMagnetism(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setUncalMagnetism(getJniEngineAddr(), bundle);
    }

    public final boolean setUserCarNaviStatus(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setUserCarNaviStatus(getJniEngineAddr(), z10);
    }

    public final boolean setUserChooseRouteBit(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setUserChooseRouteBit(getJniEngineAddr(), i10);
    }

    public final boolean setUserMapScale(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setUserMapScale(getJniEngineAddr(), i10);
    }

    public final boolean setViewSegmentStatus(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setViewSegmentStatus(getJniEngineAddr(), z10);
    }

    public final void setVoiceInteractionNum() {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setVoiceInteractionNum(getJniEngineAddr());
    }

    public final void setVoiceMode(int i10, long j10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setVoiceMode(getJniEngineAddr(), i10, j10);
    }

    public final void setVoicePlayResult(boolean z10, int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setVoicePlayResult(getJniEngineAddr(), z10, i10);
    }

    public final boolean setYBarTypeAndPriorityArray(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setYBarTypeAndPriorityArray(getJniEngineAddr(), i10, iArr, iArr2, iArr3);
    }

    public final boolean startAttentionRoute() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return startAttentionRoute(getJniEngineAddr());
    }

    public final boolean startDrivingCar() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return startDrivingCar(getJniEngineAddr());
    }

    public final boolean startRcPrediction() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return startRcPrediction(getJniEngineAddr());
    }

    public final boolean startRouteCruise() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return startRouteCruise(getJniEngineAddr());
    }

    public final boolean startRouteGuide(boolean z10, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return startRouteGuide(getJniEngineAddr(), z10, i10);
    }

    public final boolean stopAttentionRoute() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return stopAttentionRoute(getJniEngineAddr());
    }

    public final boolean stopDrivingCar() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return stopDrivingCar(getJniEngineAddr());
    }

    public final boolean stopRcPrediction() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return stopRcPrediction(getJniEngineAddr());
    }

    public final boolean stopRouteCruise() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return stopRouteCruise(getJniEngineAddr());
    }

    public final boolean stopRouteGuide() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return stopRouteGuide(getJniEngineAddr());
    }

    public final boolean switch2AlternativeRoute(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return switch2AlternativeRoute(getJniEngineAddr(), i10);
    }

    public final void switchNaviTabByInstanceId(long j10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        switchNaviTabByInstanceId(getJniEngineAddr(), j10);
    }

    public final boolean switchingToAvoidRoute(Boolean bool, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return switchingToAvoidRoute(getJniEngineAddr(), bool, i10);
    }

    public final boolean triggerDataMiningPoiReq(String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerDataMiningPoiReq(getJniEngineAddr(), str);
    }

    public final boolean triggerFastRouteStatus(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerFastRouteStatus(getJniEngineAddr(), i10);
    }

    public final boolean triggerGPSDataChange(int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j10, int i14, int i15, String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerGPSDataChange(getJniEngineAddr(), i10, i11, f10, f11, f12, f13, i12, i13, j10, i14, i15, str);
    }

    public final boolean triggerGPSDataChangeGCJ(int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerGPSDataChangeGCJ(getJniEngineAddr(), i10, i11, f10, f11, f12, f13, i12, i13, j10);
    }

    public final boolean triggerGPSStarInfoChange(int i10, int i11, ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerGPSStarInfoChange(getJniEngineAddr(), i10, i11, arrayList);
    }

    public final void triggerGPSStatus(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        triggerGPSStatus(getJniEngineAddr(), i10);
    }

    public final boolean triggerNetStatusChange(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerNetStatusChange(getJniEngineAddr(), i10);
    }

    public final boolean triggerPressureChange(float f10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerPressureChange(getJniEngineAddr(), f10);
    }

    public final boolean triggerRecordSensorData(float f10, float f11, float f12, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerRecordSensorData(getJniEngineAddr(), f10, f11, f12, i10);
    }

    public final boolean triggerSensorAngle(double d10, double d11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerSensorAngle(getJniEngineAddr(), d10, d11);
    }

    public final boolean triggerStartLocationData(int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j10, String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerStartLocationData(getJniEngineAddr(), i10, i11, f10, f11, f12, f13, i12, i13, j10, str);
    }

    public final boolean triggerStartLocationDataGCJ(int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, long j10, String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerStartLocationDataGCJ(getJniEngineAddr(), i10, i11, f10, f11, f12, f13, i12, i13, j10, str);
    }

    public final boolean triggerStartSensorData(float f10, float f11, float f12) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerStartSensorData(getJniEngineAddr(), f10, f11, f12);
    }

    public final boolean triggerVDRDataChangeWithJson(String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerVDRDataChangeWithJson(getJniEngineAddr(), str);
    }

    public final boolean triggerVmsrResult(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return triggerVmsrResult(getJniEngineAddr(), i10);
    }

    public final long uidCodecDecode(String str) {
        if (getJniEngineAddr() == 0) {
            return 0L;
        }
        return uidCodecDecode(getJniEngineAddr(), str);
    }

    public final String uidCodecEncode(long j10) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return uidCodecEncode(getJniEngineAddr(), j10);
    }

    public final boolean updateCloudTrafficInfo(int i10, String str) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return updateCloudTrafficInfo(getJniEngineAddr(), i10, str);
    }

    public final void updateNmea(String str) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        updateNmea(getJniEngineAddr(), str);
    }

    public final void updateSensor(double d10, double d11, double d12, double d13, double d14, double d15) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        updateSensor(getJniEngineAddr(), d10, d11, d12, d13, d14, d15);
    }

    public final boolean updateSpecVoiceText(String str, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return updateSpecVoiceText(getJniEngineAddr(), str, z10);
    }

    public final void zoomToFullView(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        zoomToFullView(getJniEngineAddr(), i10);
    }

    public final boolean zoomToFullViewFromCurrent(Rect rect, boolean z10, int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return zoomToFullViewFromCurrent(getJniEngineAddr(), rect, z10, i10, i11);
    }

    public final int getMatchResultForVDR(Bundle bundle) {
        return getMatchResultForVDR(bundle, false);
    }
}
