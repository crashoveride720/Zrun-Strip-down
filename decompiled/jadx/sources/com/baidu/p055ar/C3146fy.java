package com.baidu.p055ar;

import com.baidu.p055ar.arplay.representation.Vector3f;
import com.baidu.p055ar.marker.IMakerAxisCallback;
import com.baidu.p055ar.marker.IMarker;
import com.baidu.p055ar.marker.IMarkerLocationTimeCallBack;
import com.baidu.p055ar.marker.IMarkerStateListener;
import com.baidu.p055ar.marker.MarkerFrameInfo;
import com.baidu.p055ar.marker.OnCoordinateBoundListener;
import com.baidu.p055ar.marker.OnEulerAngleCallback;
import com.baidu.p055ar.marker.OnTrackerSessionCallback;
import com.baidu.p055ar.marker.PositioningModuleAddListener;
import com.baidu.p055ar.marker.TrackerType;
import com.baidu.p055ar.marker.model.LocationMarkerData;
import com.baidu.p055ar.marker.model.Segments;
import com.baidu.p055ar.marker.model.TranslationPrior;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.fy */
/* JADX INFO: loaded from: classes.dex */
public class C3146fy extends AbstractC3090e implements IMarker {

    /* JADX INFO: renamed from: cP */
    private OnEulerAngleCallback f14934cP;

    /* JADX INFO: renamed from: df */
    private OnCoordinateBoundListener f14935df;

    /* JADX INFO: renamed from: ds */
    private PositioningModuleAddListener f14936ds;
    private IMarkerLocationTimeCallBack iMarkerLocationTimeCallBack;
    private InterfaceC3145fx iMarkerPositionCallback;
    private IMarkerStateListener iMarkerStateListener;
    private OnTrackerSessionCallback mOnTrackerSessionCallback;

    /* JADX INFO: renamed from: tO */
    private WeakReference<IMarker> f14937tO;

    /* JADX INFO: renamed from: tP */
    private IMakerAxisCallback f14938tP;

    /* JADX INFO: renamed from: tQ */
    private InterfaceC3147fz f14939tQ;

    /* JADX INFO: renamed from: tR */
    private int f14940tR;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.p055ar.AbstractC3090e
    /* JADX INFO: renamed from: a */
    public void mo13331a(AbstractC3049d abstractC3049d) {
        WeakReference<IMarker> weakReference;
        if (abstractC3049d instanceof IMarker) {
            WeakReference<IMarker> weakReference2 = new WeakReference<>((IMarker) abstractC3049d);
            this.f14937tO = weakReference2;
            if (this.iMarkerStateListener != null) {
                weakReference2.get().setMarkerStateListener(this.iMarkerStateListener);
            }
            if (this.mOnTrackerSessionCallback != null) {
                this.f14937tO.get().setTrackerSessionCallback(this.mOnTrackerSessionCallback);
            }
            if (this.f14938tP != null) {
                this.f14937tO.get().setAxisCallback(this.f14938tP);
            }
            if (this.iMarkerLocationTimeCallBack != null) {
                this.f14937tO.get().setLocationTimeCallBack(this.iMarkerLocationTimeCallBack);
            }
            if (this.f14934cP != null) {
                this.f14937tO.get().setEulerAngleCallback(this.f14934cP);
            }
            if (this.f14936ds != null) {
                int i10 = this.f14940tR;
                if (i10 == 1) {
                    this.f14937tO.get().runAREngineWithNavigation(this.f14936ds);
                } else if (i10 == 2) {
                    this.f14937tO.get().runVpasWithNavigation(this.f14936ds);
                } else if (i10 == 3) {
                    this.f14937tO.get().runImuWithNavigation(this.f14936ds);
                } else if (i10 == 4) {
                    this.f14937tO.get().runPedometerWithNavigation(this.f14936ds);
                }
            }
            if (this.f14939tQ != null) {
                this.f14937tO.get().setMarkerARSetupCallback(this.f14939tQ);
            }
            if (this.iMarkerPositionCallback != null) {
                this.f14937tO.get().setPositionCallback(this.iMarkerPositionCallback);
            }
            if (this.f14935df == null || (weakReference = this.f14937tO) == null || weakReference.get() == null) {
                return;
            }
            this.f14937tO.get().setCoordinateBoundListener(this.f14935df);
        }
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public boolean bindingCoordinate() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        return this.f14937tO.get().bindingCoordinate();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void choiceOneCoordinate(LocationMarkerData locationMarkerData) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().choiceOneCoordinate(locationMarkerData);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void clearNavigationRoute() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().clearNavigationRoute();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void clearRoute() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().clearRoute();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public float[] convertLatLngFromPosition(float f10, float f11) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        return (weakReference == null || weakReference.get() == null) ? new float[2] : this.f14937tO.get().convertLatLngFromPosition(f10, f11);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public float[] convertPositionFromLatlng(float[] fArr) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        return (weakReference == null || weakReference.get() == null) ? new float[2] : this.f14937tO.get().convertPositionFromLatlng(fArr);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void createSession() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().createSession();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public float[] getGeolocationByTransform() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        return (weakReference == null || weakReference.get() == null) ? new float[2] : this.f14937tO.get().getGeolocationByTransform();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void hideFinalPoint() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().hideFinalPoint();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void hideNavigationContent() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().hideNavigationContent();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void initMarkerByTrackerType(TrackerType trackerType) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().initMarkerByTrackerType(trackerType);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public float[] location2ScreenPoint(float[] fArr) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        return (weakReference == null || weakReference.get() == null) ? new float[0] : this.f14937tO.get().location2ScreenPoint(fArr);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void openDataMock() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().openDataMock();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void openDataRecorde() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().openDataRecorde();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postARRoute(List<Vector3f> list) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().postARRoute(list);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postArrow(String str, int i10, double[] dArr, double[] dArr2, double[] dArr3, float f10, float f11) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().postArrow(str, i10, dArr, dArr2, dArr3, f10, f11);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postFinalArrow(String str, double[] dArr) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().postFinalArrow(str, dArr);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postLiftDown(double[] dArr, float f10) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().postLiftDown(dArr, f10);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postLiftUp(double[] dArr, float f10) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().postLiftUp(dArr, f10);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postNavigationRoute(List<Segments> list) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().postNavigationRoute(list);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postRoute(List<double[]> list) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().postRoute(list);
    }

    @Override // com.baidu.p055ar.AbstractC3090e
    public void release() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.clear();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void releaseMarker() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().releaseMarker();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void removeAllArrow() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().removeAllArrow();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void removeArrowByArrowId(String str) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().removeArrowByArrowId(str);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void removeLiftDown() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().removeLiftDown();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void removeLiftUp() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().removeLiftUp();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void resetMarker() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().resetMarker();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void resetNavigationController() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().resetNavigationController();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void runAREngineWithNavigation(PositioningModuleAddListener positioningModuleAddListener) {
        this.f14940tR = 1;
        this.f14936ds = positioningModuleAddListener;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().runAREngineWithNavigation(positioningModuleAddListener);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void runImuWithNavigation(PositioningModuleAddListener positioningModuleAddListener) {
        this.f14940tR = 3;
        this.f14936ds = positioningModuleAddListener;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().runImuWithNavigation(positioningModuleAddListener);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void runPedometerWithNavigation(PositioningModuleAddListener positioningModuleAddListener) {
        this.f14940tR = 4;
        this.f14936ds = positioningModuleAddListener;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().runPedometerWithNavigation(positioningModuleAddListener);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void runVpasWithNavigation(PositioningModuleAddListener positioningModuleAddListener) {
        this.f14936ds = positioningModuleAddListener;
        this.f14940tR = 2;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().runVpasWithNavigation(positioningModuleAddListener);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setAvailableFrame(MarkerFrameInfo markerFrameInfo) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().setAvailableFrame(markerFrameInfo);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setAxisCallback(IMakerAxisCallback iMakerAxisCallback) {
        this.f14938tP = iMakerAxisCallback;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().setAxisCallback(iMakerAxisCallback);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setCoordinateBoundListener(OnCoordinateBoundListener onCoordinateBoundListener) {
        this.f14935df = onCoordinateBoundListener;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().setCoordinateBoundListener(onCoordinateBoundListener);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setEulerAngleCallback(OnEulerAngleCallback onEulerAngleCallback) {
        this.f14934cP = onEulerAngleCallback;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().setEulerAngleCallback(onEulerAngleCallback);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setLocationTimeCallBack(IMarkerLocationTimeCallBack iMarkerLocationTimeCallBack) {
        this.iMarkerLocationTimeCallBack = iMarkerLocationTimeCallBack;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().setLocationTimeCallBack(this.iMarkerLocationTimeCallBack);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setMarkerARSetupCallback(InterfaceC3147fz interfaceC3147fz) {
        this.f14939tQ = interfaceC3147fz;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().setMarkerARSetupCallback(interfaceC3147fz);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setMarkerStateListener(IMarkerStateListener iMarkerStateListener) {
        this.iMarkerStateListener = iMarkerStateListener;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().setMarkerStateListener(iMarkerStateListener);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setPositionCallback(InterfaceC3145fx interfaceC3145fx) {
        this.iMarkerPositionCallback = interfaceC3145fx;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().setPositionCallback(interfaceC3145fx);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void setTrackerSessionCallback(OnTrackerSessionCallback onTrackerSessionCallback) {
        this.mOnTrackerSessionCallback = onTrackerSessionCallback;
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().setTrackerSessionCallback(onTrackerSessionCallback);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void showNavigationContent() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().showNavigationContent();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void test() {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().test();
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateHeading(float f10, float f11) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().updateHeading(f10, f11);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateImuData(float[] fArr) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().updateImuData(fArr);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateLocation(float[] fArr, int i10, boolean z10) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().updateLocation(fArr, i10, z10);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateMeters(float f10) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().updateMeters(f10);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateMockAccelerometer(float f10, float f11, float f12) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().updateMockAccelerometer(f10, f11, f12);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateTransformData(int i10, float[] fArr) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().updateTransformData(i10, fArr);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void updateTranslationPrior(TranslationPrior translationPrior) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().updateTranslationPrior(translationPrior);
    }

    @Override // com.baidu.p055ar.marker.IMarker
    public void postArrow(float f10, float f11, float f12, float f13, int i10) {
        WeakReference<IMarker> weakReference = this.f14937tO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14937tO.get().postArrow(f10, f11, f12, f13, i10);
    }
}
