package com.baidu.platform.comjni.bikenavi;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class JNIGuidanceControl {
    public native byte[] GetProtobufResult(long j10, int i10);

    public native int SearchRoutePlan(long j10, String str);

    public native int calcRoute(long j10, int i10, int i11, int i12, int i13, byte[] bArr, int i14, String str);

    public native int calcRouteForRouteBook(long j10, int i10, int i11, byte[] bArr);

    public native boolean cancelCalcRoute(long j10);

    public native boolean changePDRStrategyConfig(long j10, Bundle bundle);

    public native void changeWalkDirectionStrategyConfig(long j10, Bundle bundle);

    public native boolean checkPointNearbyRoute(long j10, double d10, double d11, int i10);

    public native void clearMapRender(long j10);

    public native void enterFreeStatus(long j10);

    public native void exchangeKeyForCarNavi(long j10, String str, String str2);

    public native boolean getAllNaviNodes(long j10, Bundle bundle);

    public native boolean getCarPoint(long j10, int[] iArr, int[] iArr2);

    public native boolean getCarPointMC(long j10, int[] iArr, int[] iArr2);

    public native void getConnectedPois(long j10, Bundle bundle);

    public native float getCurCorrectDirection(long j10);

    public native byte[] getCurPanoImage(long j10);

    public native boolean getCurPanoramaRoute(long j10, int i10, int i11, int i12, int i13, Bundle bundle);

    public native boolean getCurViaPoiPanoImage(long j10, Bundle bundle);

    public native void getFacePoiInfo(long j10, Bundle bundle);

    public native boolean getFirstParagraph(long j10, Bundle bundle);

    public native boolean getGPSMatchResult(long j10, Bundle bundle);

    public native boolean getGuideParagraph(long j10, int i10, int i11, Bundle bundle);

    public native void getIndoorAllPoi(long j10, Bundle bundle);

    public native void getLastLocationRouteInfo(long j10, Bundle bundle);

    public native boolean getLeftNaviRouteBound(long j10, Bundle bundle);

    public native Bundle[] getLightInfos(long j10);

    public native boolean getMapGraphItems(long j10, Bundle bundle);

    public native void getMatchRouteInfo(long j10, Bundle bundle);

    public native int getNavId(long j10);

    public native boolean getNaviRouteBoundWithNoMargin(long j10, Bundle bundle);

    public native boolean getNormalWalkSignDes(long j10, Bundle bundle, Bundle bundle2);

    public native boolean getPDRUsingStatusInTurningCorner(long j10);

    public native boolean getParagraphBound(long j10, int i10, Bundle bundle);

    public native void getPois(long j10, Bundle bundle);

    public native int getRealTimeInfo(long j10, Bundle bundle);

    public native byte[] getRouteDataBuffer(long j10);

    public native boolean getRouteIDInfo(long j10, Bundle bundle);

    public native boolean getRouteInfoItemPano(long j10, int i10, Bundle bundle);

    public native boolean getRouteResult(long j10, int i10, Bundle bundle);

    public native Bundle[] getRouteSegments(long j10);

    public native boolean getSimpleMapInfo(long j10, Bundle bundle);

    public native boolean getTrafficFacilities(long j10, Bundle bundle);

    public native boolean getTravelData(long j10, Bundle bundle);

    public native String getUploadParamBundle(long j10);

    public native boolean getViaNaviNodes(long j10, Bundle bundle);

    public native String getWalkCountData(long j10);

    public native void handleSingleTap(long j10, double d10, double d11, int i10);

    public native boolean isBrowseStatus(long j10);

    public native boolean isEngineIndoorNaviDefine(long j10);

    public native void leaveFreeStatus(long j10);

    public native void needShowPoiPanoImage(long j10, boolean z10);

    public native void pauseReRouteCalcRoute(long j10);

    public native boolean pauseRouteGuide(long j10);

    public native boolean playSound(long j10, String str);

    public native boolean prepareRouteGuide(long j10);

    public native void registerGetLaunchSystemTime(long j10);

    public native boolean removeRoute(long j10);

    public native void resumeReRouteCalcRoute(long j10);

    public native boolean resumeRouteGuide(long j10);

    public native boolean setARRouteResID(long j10, int i10, int i11);

    public native void setAvageSpeed(long j10, float f10);

    public native boolean setBrowseStatus(long j10, boolean z10);

    public native void setGPSDriftModeStatus(long j10, boolean z10);

    public native boolean setGpsTrackFile(long j10, String str);

    public native boolean setGuidanceSpeed(long j10, int i10);

    public native void setGuideTextMaxWordCnt(long j10, int i10);

    public native void setInitalGPS(long j10, double[] dArr, double[] dArr2, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, String[] strArr, String[] strArr2, int[] iArr, int[] iArr2);

    public native boolean setLocateMode(long j10, int i10);

    public native void setMaterialConfigJson(long j10, String str);

    public native boolean setNaviMode(long j10, int i10);

    public native boolean setNaviNodes(long j10, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4);

    public native boolean setNaviScene(long j10, int i10);

    public native void setNaviSettings(long j10, Bundle bundle);

    public native boolean setNaviType(long j10, int i10);

    public native boolean setNetStatistics(long j10, String str);

    public native boolean setOperateStatus(long j10, int i10);

    public native boolean setOriNaviOverlooking(long j10, int i10);

    public native void setPDRModeStatus(long j10, boolean z10);

    public native void setPDRTurningCornerModeStatus(long j10, boolean z10);

    public native void setParagraphFocus(long j10, int i10);

    public native void setPhoneConfig(long j10, Bundle bundle);

    public native boolean setRotateMode(long j10, int i10);

    public native boolean setShowLight(long j10, boolean z10);

    public native void setTrackRecordValid(long j10, boolean z10);

    public native boolean setUserMapScale(long j10, int i10);

    public native void setVdJsonString(long j10, String str);

    public native boolean setVehiclePos(long j10, int i10, int i11, int i12, String str, String str2);

    public native boolean setViewAllStatus(long j10, boolean z10);

    public native void setYawByHMMStatus(long j10, boolean z10);

    public native void setYawConfigJson(long j10, String str);

    public native void showArLayerInVPS(long j10, boolean z10);

    public native void showFloor(long j10, String str, String str2);

    public native void showNPCModel(long j10, boolean z10);

    public native boolean startRouteGuide(long j10);

    public native boolean startWalkRecord(long j10, String str);

    public native boolean stopRouteGuide(long j10);

    public native boolean stopWalkRecord(long j10);

    public native void supportIndoorNavi(long j10, boolean z10);

    public native boolean triggerGPSDataChange(long j10, double d10, double d11, float f10, float f11, float f12, float f13, String str, String str2, int i10, int i11, int i12, int i13, int i14, float f14);

    public native boolean triggerNetStatusChange(long j10, int i10);

    public native boolean triggerPDRDataChange(long j10, double d10, double d11, float f10, float f11, float f12, float f13, String str, String str2, int i10, int i11, int i12, int i13, int i14, float f14);

    public native void triggerSensorVerification(long j10, boolean z10);

    public native void updateConfig(long j10, boolean z10);

    public native void updateSensor(long j10, double d10, double d11, double d12, double d13, double d14, double d15);

    public native int uploadOperationIntegral(long j10, long j11, int i10, String str, Bundle bundle);
}
