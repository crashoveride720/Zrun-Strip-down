package com.baidu.p055ar.marker;

import com.baidu.p055ar.InterfaceC3145fx;
import com.baidu.p055ar.InterfaceC3147fz;
import com.baidu.p055ar.arplay.representation.Vector3f;
import com.baidu.p055ar.marker.model.LocationMarkerData;
import com.baidu.p055ar.marker.model.Segments;
import com.baidu.p055ar.marker.model.TranslationPrior;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IMarker {
    boolean bindingCoordinate();

    void choiceOneCoordinate(LocationMarkerData locationMarkerData);

    void clearNavigationRoute();

    void clearRoute();

    float[] convertLatLngFromPosition(float f10, float f11);

    float[] convertPositionFromLatlng(float[] fArr);

    void createSession();

    float[] getGeolocationByTransform();

    void hideFinalPoint();

    void hideNavigationContent();

    void initMarkerByTrackerType(TrackerType trackerType);

    float[] location2ScreenPoint(float[] fArr);

    void openDataMock();

    void openDataRecorde();

    void postARRoute(List<Vector3f> list);

    void postArrow(float f10, float f11, float f12, float f13, int i10);

    void postArrow(String str, int i10, double[] dArr, double[] dArr2, double[] dArr3, float f10, float f11);

    void postFinalArrow(String str, double[] dArr);

    void postLiftDown(double[] dArr, float f10);

    void postLiftUp(double[] dArr, float f10);

    void postNavigationRoute(List<Segments> list);

    void postRoute(List<double[]> list);

    void releaseMarker();

    void removeAllArrow();

    void removeArrowByArrowId(String str);

    void removeLiftDown();

    void removeLiftUp();

    void resetMarker();

    void resetNavigationController();

    void runAREngineWithNavigation(PositioningModuleAddListener positioningModuleAddListener);

    void runImuWithNavigation(PositioningModuleAddListener positioningModuleAddListener);

    void runPedometerWithNavigation(PositioningModuleAddListener positioningModuleAddListener);

    void runVpasWithNavigation(PositioningModuleAddListener positioningModuleAddListener);

    void setAvailableFrame(MarkerFrameInfo markerFrameInfo);

    void setAxisCallback(IMakerAxisCallback iMakerAxisCallback);

    void setCoordinateBoundListener(OnCoordinateBoundListener onCoordinateBoundListener);

    void setEulerAngleCallback(OnEulerAngleCallback onEulerAngleCallback);

    void setLocationTimeCallBack(IMarkerLocationTimeCallBack iMarkerLocationTimeCallBack);

    void setMarkerARSetupCallback(InterfaceC3147fz interfaceC3147fz);

    void setMarkerStateListener(IMarkerStateListener iMarkerStateListener);

    void setPositionCallback(InterfaceC3145fx interfaceC3145fx);

    void setTrackerSessionCallback(OnTrackerSessionCallback onTrackerSessionCallback);

    void showNavigationContent();

    void test();

    void updateHeading(float f10, float f11);

    void updateImuData(float[] fArr);

    void updateLocation(float[] fArr, int i10, boolean z10);

    void updateMeters(float f10);

    void updateMockAccelerometer(float f10, float f11, float f12);

    void updateTransformData(int i10, float[] fArr);

    void updateTranslationPrior(TranslationPrior translationPrior);
}
