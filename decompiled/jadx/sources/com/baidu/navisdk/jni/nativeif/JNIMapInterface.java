package com.baidu.navisdk.jni.nativeif;

import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class JNIMapInterface extends JniInterface {
    private final int invalidValue;
    private PointF mCarLogoOffset;
    private Rect mCarLogoOffsetRegion;

    public JNIMapInterface(long j10) {
        super(j10);
        this.invalidValue = ComplexPt.TEN_THOUSAND;
    }

    private final native boolean allViewSerialAnimation(long j10);

    private final native void awakeDrawWaitEvent(long j10);

    private final native boolean checkMapViewCameraAvailable(long j10, long j11);

    private final native boolean clearLayer(long j10, int i10);

    private final native void createMiniMapControl(long j10);

    private final native void destroyMiniMapControl(long j10);

    private final native void dynamicWindowChange(long j10, int i10, int i11, int i12);

    private final native void dynamicWindowDraw(long j10, int i10);

    private final native boolean dynamicWindowInit(long j10, int i10, Bundle bundle);

    private final native void dynamicWindowShutDown(long j10, int i10);

    private final native void enterCarPlayMode(long j10, long j11);

    private final native void exitCarPlayMode(long j10);

    private final native boolean focusItem(long j10, int i10, int i11, boolean z10);

    private final native void focusMGDataset(long j10, int i10, int i11, long[] jArr, int[] iArr);

    private final native void focusMGDatasetBySid(long j10, int i10, int i11, String[] strArr);

    private final native boolean getCockpitData(long j10, Bundle bundle);

    private final native float getCruiseDefaultLevel(long j10);

    private final native float getCruiseDefaultOverLooking(long j10);

    private final native float getDpiScale(long j10, long j11);

    private final native boolean getGeoPosByScreenPos(long j10, int i10, int i11, int[] iArr, int[] iArr2);

    private final native boolean getMapStatus(long j10, Object obj, boolean z10);

    private final native float getOverLooking(long j10);

    private final native boolean getScreenPosByGeoPos(long j10, int i10, int i11, int[] iArr, int[] iArr2);

    private final native boolean getScreenShot(long j10, int i10, int i11, int i12, Object obj);

    private final native boolean getScreenShotImage(long j10, Bundle bundle);

    private final native float getZoomLevel(long j10);

    private final native float getZoomToBound(long j10, Object obj, float f10, float f11);

    private final native int glDrawMinimap(long j10);

    private final native boolean initMiniRenderEngine(long j10, int i10, int i11, int i12);

    private final boolean innerSetCarLogoOffset(PointF pointF, Rect rect) {
        if (getJniEngineAddr() == 0 || pointF == null) {
            return false;
        }
        if (rect != null) {
            int i10 = rect.left;
            int i11 = this.invalidValue;
            if (i10 != i11 && i10 > pointF.x) {
                rect.left = i11;
            }
            int i12 = rect.right;
            if (i12 != i11 && i12 < pointF.x) {
                rect.right = i11;
            }
            int i13 = rect.top;
            if (i13 != i11 && i13 < pointF.y) {
                rect.top = i11;
            }
            int i14 = rect.bottom;
            if (i14 != i11 && i14 > pointF.y) {
                rect.bottom = i11;
            }
            if (rect.left == i11) {
                rect.left = (int) pointF.x;
            }
            if (rect.right == i11) {
                rect.right = (int) pointF.x;
            }
            if (rect.top == i11) {
                rect.top = (int) pointF.y;
            }
            if (rect.bottom == i11) {
                rect.bottom = (int) pointF.y;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putFloat("xoffset", pointF.x);
        bundle.putFloat("yoffset", pointF.y);
        if (rect != null) {
            bundle.putInt("left", rect.left);
            bundle.putInt("right", rect.right);
            bundle.putInt("top", rect.top);
            bundle.putInt("bottom", rect.bottom);
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("innerSetCarLogoOffset: " + bundle);
        }
        return setCarLogoOffset(getJniEngineAddr(), bundle);
    }

    private final native boolean locate(long j10, int i10, int i11);

    private final native int mapProc(long j10, int i10, int i11, int i12, int i13, int i14, double d10, double d11, double d12, double d13);

    private final native boolean move(long j10, int i10, int i11, int i12, int i13);

    private final native boolean moveTo(long j10, int i10, int i11);

    private final native void notifyOrientation(long j10, boolean z10);

    private final native void onPause(long j10);

    private final native void onResume(long j10);

    private final native boolean preNextRouteDetail(long j10, boolean z10);

    private final native void reduceMGDataset(long j10, int i10, int i11, long[] jArr, int[] iArr);

    private final native void reduceMGDatasetBySid(long j10, int i10, int i11, String[] strArr);

    private final native void resetGLHandleWhenCreateOrDestroyContext(long j10, boolean z10);

    private final native boolean resetRouteDetailIndex(long j10, boolean z10);

    private final native boolean saveScreenToBuffer(long j10);

    private final native String scrPtToGeoPoint(long j10, int i10, int i11);

    private final native int set2DCarLogo(long j10, int i10);

    private final native boolean set3DCarLogoToMap(long j10, String str, String str2);

    private final native boolean set3DCarToMap(long j10, List<Bundle> list);

    private final native boolean setACEParkViewMode(long j10, int i10);

    private final native boolean setAnimationGlobalSwitch(long j10, boolean z10);

    private final native void setAutoLevelEnable(long j10, boolean z10);

    private final native boolean setBarrageInfo(long j10, Bundle bundle);

    private final native int setCarImageToMap(long j10, int i10, int i11, int i12, byte[] bArr, int i13);

    private final native boolean setCarLogoOffset(long j10, Bundle bundle);

    public static /* synthetic */ boolean setCarLogoOffsetXY$default(JNIMapInterface jNIMapInterface, PointF pointF, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return jNIMapInterface.setCarLogoOffsetXY(pointF, z10);
    }

    private final native boolean setCarLogoVisible(long j10, boolean z10);

    private final native void setCompassVisible(long j10, boolean z10);

    private final native boolean setDIYDataToMap(long j10, int i10, String str, String str2);

    private final native void setDpiScale(long j10, long j11, float f10);

    private final native void setDynamicEffects(long j10, boolean z10);

    private final native boolean setDynamicLayerShowKeys(long j10, int[] iArr);

    private final native void setDynamicWindowShowSize(long j10, int i10, int i11, int i12, int i13, int i14);

    private final native void setEndNodeIconVisible(long j10, boolean z10);

    private final native boolean setEndNodeNameVisible(long j10, boolean z10);

    private final native boolean setHdDataToMap(long j10, Bundle bundle);

    private final native void setHighLightRoute(long j10, int i10, int i11);

    private final native boolean setICarScreenMode(long j10, int i10);

    private final native boolean setInterruptOverviewAutoZoom(long j10, boolean z10);

    private final native void setLabelBreathing(long j10, int i10, boolean z10);

    private final native boolean setLevel(long j10, float f10);

    private final native boolean setLimitFrame(long j10, int i10);

    private final native void setMGDataset(long j10, int i10, ArrayList<Bundle> arrayList);

    private final native void setMap2DLook(long j10, boolean z10);

    private final native boolean setMapClickInfo(long j10, boolean z10);

    private final native boolean setMapForceSwitchStrategy(long j10, boolean z10);

    private final native void setMapFuncInfo(long j10, int i10, Bundle bundle);

    private final native boolean setMapFuncInfoFastRoute(long j10, boolean z10, int i10, int i11, int i12);

    private final native boolean setMapFuncInfoMapClass(long j10, int i10, Bundle bundle);

    private final native boolean setMapFuncInfoPartRouteZoom(long j10, boolean z10, int i10, int i11, int i12);

    private final native boolean setMapFuncTruckLimitInfo(long j10, int[] iArr, boolean z10);

    private final native boolean setMapFuncTruckUgcInfo(long j10, int[] iArr, boolean z10);

    private final native void setMapIndicatorMonitorMode(long j10, int i10);

    private final native boolean setMapJamClickInfo(long j10, boolean z10, int i10, int i11, String str, String str2);

    private final native boolean setMapJamClickInfoToMap(long j10, Bundle bundle);

    private final native void setMapPoiScene(long j10, boolean z10);

    private final native void setMapShowScreenRect(long j10, long j11, long j12, long j13, long j14);

    private final native boolean setMapStatus(long j10, Object obj);

    private final native boolean setMapTrafficLightClickInfo(long j10, boolean z10, String str, int i10);

    private final native boolean setMinimapWinSize(long j10, int i10, int i11);

    private final native boolean setNaviCarPos(long j10);

    private final native boolean setNaviMapMode(long j10, int i10);

    private final native boolean setNightMode(long j10, boolean z10);

    private final native void setOpenOneMapMode(long j10, boolean z10);

    private final native void setPageStateToMap(long j10, Bundle bundle);

    private final native boolean setPreFinishStatus(long j10, boolean z10);

    private final native boolean setPreRoutePlanStatus(long j10, boolean z10);

    private final native boolean setQuitMossPartZoom(long j10, boolean z10);

    private final native void setRealGraphInfo(long j10, Bundle bundle);

    private final native boolean setRedLineRender(long j10, boolean z10);

    private final native boolean setRouteDetailIndex(long j10, int i10);

    private final native boolean setRouteSearchStatus(long j10, boolean z10);

    private final native boolean setScreenShotParam(long j10, int i10, int i11, int i12, long j11, long j12, int i13);

    private final native boolean setScreenShow(long j10, Bundle bundle);

    private final native boolean setScreenState(long j10, int i10);

    private final native int setShowOneMap(long j10, boolean z10);

    private final native boolean setSimpleModeGuide(long j10, boolean z10);

    private final native void setSlightModeZoomToFullView(long j10);

    private final native boolean setSlightScreenStatus(long j10, int i10);

    private final native void setStrategyVisible(long j10, boolean z10);

    private final native boolean setTLCruiseMode(long j10, int i10);

    private final native boolean setUIViewBound(long j10, ArrayList<Bundle> arrayList, int i10);

    private final native boolean showLayer(long j10, int i10, boolean z10);

    private final native void showMGDataset(long j10, int i10, int i11, long[] jArr, int[] iArr);

    private final native void showMGDatasetBySid(long j10, int i10, int i11, String[] strArr);

    private final native void showTrafficMap(long j10, boolean z10, boolean z11);

    private final native boolean stopAllAnimation(long j10);

    private final native boolean updateLayer(long j10, int i10);

    private final native boolean zoom(long j10, float f10);

    private final native boolean zoomIn(long j10);

    private final native void zoomMGDataset(long j10, int i10, int i11, long[] jArr, int[] iArr, int i12, int i13);

    private final native void zoomMGDatasetBySid(long j10, int i10, int i11, String[] strArr, int[] iArr, int i12, int i13);

    private final native boolean zoomOut(long j10);

    private final native boolean zoomToBound(long j10, Object obj);

    private final native void zoomToFullView(long j10, Object obj);

    private final native void zoomToSlightNaviFullView(long j10, Bundle bundle, boolean z10);

    public final boolean allViewSerialAnimation() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return allViewSerialAnimation(getJniEngineAddr());
    }

    public final void awakeDrawWaitEvent() {
        if (getJniEngineAddr() == 0) {
            return;
        }
        awakeDrawWaitEvent(getJniEngineAddr());
    }

    public final boolean checkMapViewCameraAvailable(long j10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return checkMapViewCameraAvailable(getJniEngineAddr(), j10);
    }

    public final boolean clearLayer(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return clearLayer(getJniEngineAddr(), i10);
    }

    public final void createMiniMapControl() {
        if (getJniEngineAddr() == 0) {
            return;
        }
        createMiniMapControl(getJniEngineAddr());
    }

    public final void destroyMiniMapControl() {
        if (getJniEngineAddr() == 0) {
            return;
        }
        destroyMiniMapControl(getJniEngineAddr());
    }

    public final void dynamicWindowChange(int i10, int i11, int i12) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        dynamicWindowChange(getJniEngineAddr(), i10, i11, i12);
    }

    public final void dynamicWindowDraw(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        dynamicWindowDraw(getJniEngineAddr(), i10);
    }

    public final boolean dynamicWindowInit(int i10, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return dynamicWindowInit(getJniEngineAddr(), i10, bundle);
    }

    public final void dynamicWindowShutDown(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        dynamicWindowShutDown(getJniEngineAddr(), i10);
    }

    public final void enterCarPlayMode(long j10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        enterCarPlayMode(getJniEngineAddr(), j10);
    }

    public final void exitCarPlayMode() {
        if (getJniEngineAddr() == 0) {
            return;
        }
        exitCarPlayMode(getJniEngineAddr());
    }

    public final boolean focusItem(int i10, int i11, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return focusItem(getJniEngineAddr(), i10, i11, z10);
    }

    public final void focusMGDataset(int i10, int i11, long[] jArr, int[] iArr) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        focusMGDataset(getJniEngineAddr(), i10, i11, jArr, iArr);
    }

    public final void focusMGDatasetBySid(int i10, int i11, String[] strArr) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        focusMGDatasetBySid(getJniEngineAddr(), i10, i11, strArr);
    }

    public final void getCameraAndLightData(Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return;
        }
        getCockpitData(getJniEngineAddr(), bundle);
    }

    public final float getCruiseDefaultLevel() {
        if (getJniEngineAddr() == 0) {
            return 18.0f;
        }
        return getCruiseDefaultLevel(getJniEngineAddr());
    }

    public final float getCruiseDefaultOverLooking() {
        if (getJniEngineAddr() == 0) {
            return -1.0f;
        }
        return getCruiseDefaultOverLooking(getJniEngineAddr());
    }

    public final Rect getCurCarLogoOffsetRegion() {
        return this.mCarLogoOffsetRegion;
    }

    public final PointF getCurCarLogoOffsetXY() {
        return this.mCarLogoOffset;
    }

    public final float getDpiScale(long j10) {
        return getJniEngineAddr() == 0 ? LlmConfig.TEMPERATURE_MIN : getDpiScale(getJniEngineAddr(), j10);
    }

    public final boolean getGeoPosByScreenPos(int i10, int i11, int[] iArr, int[] iArr2) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getGeoPosByScreenPos(getJniEngineAddr(), i10, i11, iArr, iArr2);
    }

    public final boolean getMapStatus(Object obj, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getMapStatus(getJniEngineAddr(), obj, z10);
    }

    public final float getOverLooking() {
        if (getJniEngineAddr() == 0) {
            return -1.0f;
        }
        return getOverLooking(getJniEngineAddr());
    }

    public final boolean getScreenPosByGeoPos(int i10, int i11, int[] iArr, int[] iArr2) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getScreenPosByGeoPos(getJniEngineAddr(), i10, i11, iArr, iArr2);
    }

    public final boolean getScreenShot(int i10, int i11, int i12, Object obj) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getScreenShot(getJniEngineAddr(), i10, i11, i12, obj);
    }

    public final boolean getScreenShotImage(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return getScreenShotImage(getJniEngineAddr(), bundle);
    }

    public final float getZoomLevel() {
        if (getJniEngineAddr() == 0) {
            return 18.0f;
        }
        return getZoomLevel(getJniEngineAddr());
    }

    public final float getZoomToBound(Object obj, float f10, float f11) {
        if (getJniEngineAddr() == 0) {
            return -1.0f;
        }
        return getZoomToBound(getJniEngineAddr(), obj, f10, f11);
    }

    public final int glDrawMinimap() {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return glDrawMinimap(getJniEngineAddr());
    }

    public final boolean initMiniRenderEngine(int i10, int i11, int i12) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return initMiniRenderEngine(getJniEngineAddr(), i10, i11, i12);
    }

    public final boolean locate(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return locate(getJniEngineAddr(), i10, i11);
    }

    public final int mapProc(int i10, int i11, int i12, int i13, int i14, double d10, double d11, double d12, double d13) {
        if (getJniEngineAddr() == 0) {
            return 0;
        }
        return mapProc(getJniEngineAddr(), i10, i11, i12, i13, i14, d10, d11, d12, d13);
    }

    public final boolean move(int i10, int i11, int i12, int i13) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return move(getJniEngineAddr(), i10, i11, i12, i13);
    }

    public final boolean moveTo(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return moveTo(getJniEngineAddr(), i10, i11);
    }

    public final void notifyOrientation(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        notifyOrientation(getJniEngineAddr(), z10);
    }

    public final void onPause() {
        if (getJniEngineAddr() == 0) {
            return;
        }
        onPause(getJniEngineAddr());
    }

    public final void onResume() {
        if (getJniEngineAddr() == 0) {
            return;
        }
        onResume(getJniEngineAddr());
    }

    public final boolean preNextRouteDetail(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return preNextRouteDetail(getJniEngineAddr(), z10);
    }

    public final void reduceMGDataset(int i10, int i11, long[] jArr, int[] iArr) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        reduceMGDataset(getJniEngineAddr(), i10, i11, jArr, iArr);
    }

    public final void reduceMGDatasetBySid(int i10, int i11, String[] strArr) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        reduceMGDatasetBySid(getJniEngineAddr(), i10, i11, strArr);
    }

    public final void resetGLHandleWhenCreateOrDestroyContext(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        resetGLHandleWhenCreateOrDestroyContext(getJniEngineAddr(), z10);
    }

    public final boolean resetRouteDetailIndex(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return resetRouteDetailIndex(getJniEngineAddr(), z10);
    }

    public final boolean saveScreenToBuffer() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return saveScreenToBuffer(getJniEngineAddr());
    }

    public final String scrPtToGeoPoint(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return null;
        }
        return scrPtToGeoPoint(getJniEngineAddr(), i10, i11);
    }

    public final int set2DCarLogo(int i10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return set2DCarLogo(getJniEngineAddr(), i10);
    }

    public final boolean set3DCarLogoToMap(String str, String str2) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return set3DCarLogoToMap(getJniEngineAddr(), str, str2);
    }

    public final boolean set3DCarToMap(List<Bundle> list) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return set3DCarToMap(getJniEngineAddr(), list);
    }

    public final boolean setACEParkViewMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setACEParkViewMode(getJniEngineAddr(), i10);
    }

    public final boolean setAnimationGlobalSwitch(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setAnimationGlobalSwitch(getJniEngineAddr(), z10);
    }

    public final void setAutoLevelEnable(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setAutoLevelEnable(getJniEngineAddr(), z10);
    }

    public final boolean setBarrageInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setBarrageInfo(getJniEngineAddr(), bundle);
    }

    public final boolean setCarImageToMap(int i10, int i11, int i12, byte[] bArr, int i13) {
        return getJniEngineAddr() != 0 && setCarImageToMap(getJniEngineAddr(), i10, i11, i12, bArr, i13) == 0;
    }

    public final boolean setCarLogoOffset(PointF pointF, Rect rect) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("setCarLogoOffset: " + rect + ',' + pointF);
        }
        if (pointF == null) {
            return false;
        }
        if (this.mCarLogoOffset == null) {
            this.mCarLogoOffset = new PointF();
        }
        PointF pointF2 = this.mCarLogoOffset;
        if (pointF2 != null) {
            pointF2.set(pointF);
        }
        if (this.mCarLogoOffsetRegion == null) {
            int i10 = this.invalidValue;
            this.mCarLogoOffsetRegion = new Rect(i10, i10, i10, i10);
        }
        Rect rect2 = this.mCarLogoOffsetRegion;
        if (rect2 != null) {
            if (rect != null) {
                rect2.set(rect);
            } else {
                int i11 = this.invalidValue;
                rect2.set(i11, i11, i11, i11);
            }
        }
        return innerSetCarLogoOffset(this.mCarLogoOffset, this.mCarLogoOffsetRegion);
    }

    public final boolean setCarLogoOffsetRegion(Rect rect) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("setCarLogoOffsetRegion: " + rect);
        }
        return setCarLogoOffset(this.mCarLogoOffset, rect);
    }

    public final boolean setCarLogoOffsetXY(PointF pointF, boolean z10) {
        PointF pointF2;
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("setCarLogoOffsetXY: " + pointF + ", " + z10);
        }
        Rect rect = z10 ? this.mCarLogoOffsetRegion : null;
        if (z10 && pointF != null && rect != null && (pointF2 = this.mCarLogoOffset) != null) {
            int i10 = (int) (pointF.x - pointF2.x);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("setCarLogoOffsetXY diffX: " + i10);
            }
            if (i10 != 0) {
                int i11 = rect.left;
                int i12 = this.invalidValue;
                if (i11 != i12) {
                    rect.left = i11 + i10;
                }
                int i13 = rect.right;
                if (i13 != i12) {
                    rect.right = i13 + i10;
                }
            }
        }
        return setCarLogoOffset(pointF, rect);
    }

    public final boolean setCarLogoVisible(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setCarLogoVisible(getJniEngineAddr(), z10);
    }

    public final void setCompassVisible(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setCompassVisible(getJniEngineAddr(), z10);
    }

    public final boolean setDIYDataToMap(int i10, String str, String str2) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setDIYDataToMap(getJniEngineAddr(), i10, str, str2);
    }

    public final native boolean setDIYImageToMap(List<Bundle> list, int[] iArr);

    public final void setDpiScale(long j10, float f10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setDpiScale(getJniEngineAddr(), j10, f10);
    }

    public final void setDynamicEffects(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setDynamicEffects(getJniEngineAddr(), z10);
    }

    public final boolean setDynamicLayerShowKeys(int[] iArr) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setDynamicLayerShowKeys(getJniEngineAddr(), iArr);
    }

    public final void setDynamicWindowShowSize(int i10, int i11, int i12, int i13, int i14) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setDynamicWindowShowSize(getJniEngineAddr(), i10, i11, i12, i13, i14);
    }

    public final void setEndNodeIconVisible(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setEndNodeIconVisible(getJniEngineAddr(), z10);
    }

    public final boolean setEndNodeNameVisible(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setEndNodeNameVisible(getJniEngineAddr(), z10);
    }

    public final boolean setHdDataToMap(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setHdDataToMap(getJniEngineAddr(), bundle);
    }

    public final void setHighLightRoute(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setHighLightRoute(getJniEngineAddr(), i10, i11);
    }

    public final boolean setICarScreenMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setICarScreenMode(getJniEngineAddr(), i10);
    }

    public final boolean setInterruptOverviewAutoZoom(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setInterruptOverviewAutoZoom(getJniEngineAddr(), z10);
    }

    public final void setLabelBreathing(int i10, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setLabelBreathing(getJniEngineAddr(), i10, z10);
    }

    public final boolean setLevel(float f10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setLevel(getJniEngineAddr(), f10);
    }

    public final boolean setLimitFrame(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setLimitFrame(getJniEngineAddr(), i10);
    }

    public final void setMGDataset(int i10, ArrayList<Bundle> arrayList) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setMGDataset(getJniEngineAddr(), i10, arrayList);
    }

    public final void setMap2DLook(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setMap2DLook(getJniEngineAddr(), z10);
    }

    public final boolean setMapClickInfo(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMapClickInfo(getJniEngineAddr(), z10);
    }

    public final boolean setMapForceSwitchStrategy(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMapForceSwitchStrategy(getJniEngineAddr(), z10);
    }

    public final void setMapFuncInfo(int i10, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setMapFuncInfo(getJniEngineAddr(), i10, bundle);
    }

    public final boolean setMapFuncInfoFastRoute(boolean z10, int i10, int i11, int i12) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMapFuncInfoFastRoute(getJniEngineAddr(), z10, i10, i11, i12);
    }

    public final boolean setMapFuncInfoMapClass(int i10, Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMapFuncInfoMapClass(getJniEngineAddr(), i10, bundle);
    }

    public final native boolean setMapFuncInfoMapStrategy(int i10, Bundle bundle);

    public final boolean setMapFuncInfoPartRouteZoom(boolean z10, int i10, int i11, int i12) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMapFuncInfoPartRouteZoom(getJniEngineAddr(), z10, i10, i11, i12);
    }

    public final boolean setMapFuncTruckLimitInfo(int[] iArr, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMapFuncTruckLimitInfo(getJniEngineAddr(), iArr, z10);
    }

    public final boolean setMapFuncTruckUgcInfo(int[] iArr, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMapFuncTruckUgcInfo(getJniEngineAddr(), iArr, z10);
    }

    public final void setMapIndicatorMonitorMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setMapIndicatorMonitorMode(getJniEngineAddr(), i10);
    }

    public final boolean setMapJamClickInfo(boolean z10, int i10, int i11, String str, String str2) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMapJamClickInfo(getJniEngineAddr(), z10, i10, i11, str, str2);
    }

    public final boolean setMapJamClickInfoToMap(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMapJamClickInfoToMap(getJniEngineAddr(), bundle);
    }

    public final void setMapPoiScene(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setMapPoiScene(getJniEngineAddr(), z10);
    }

    public final void setMapShowScreenRect(long j10, long j11, long j12, long j13) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setMapShowScreenRect(getJniEngineAddr(), j10, j11, j12, j13);
    }

    public final boolean setMapStatus(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMapStatus(getJniEngineAddr(), bundle);
    }

    public final boolean setMapTrafficLightClickInfo(boolean z10, String str, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMapTrafficLightClickInfo(getJniEngineAddr(), z10, str, i10);
    }

    public final boolean setMinimapWinSize(int i10, int i11) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setMinimapWinSize(getJniEngineAddr(), i10, i11);
    }

    public final boolean setNaviCarPos() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setNaviCarPos(getJniEngineAddr());
    }

    public final boolean setNaviMapMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setNaviMapMode(getJniEngineAddr(), i10);
    }

    public final boolean setNightMode(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setNightMode(getJniEngineAddr(), z10);
    }

    public final void setOpenOneMapMode(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setOpenOneMapMode(getJniEngineAddr(), z10);
    }

    public final void setPageStateToMap(Bundle bundle) {
        bundle.getClass();
        if (getJniEngineAddr() == 0) {
            return;
        }
        setPageStateToMap(getJniEngineAddr(), bundle);
    }

    public final boolean setPreFinishStatus(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setPreFinishStatus(getJniEngineAddr(), z10);
    }

    public final boolean setPreRoutePlanStatus(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setPreRoutePlanStatus(getJniEngineAddr(), z10);
    }

    public final boolean setQuitMossPartZoom(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setQuitMossPartZoom(getJniEngineAddr(), z10);
    }

    public final void setRealGraphInfo(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setRealGraphInfo(getJniEngineAddr(), bundle);
    }

    public final boolean setRedLineRender(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setRedLineRender(getJniEngineAddr(), z10);
    }

    public final boolean setRouteDetailIndex(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setRouteDetailIndex(getJniEngineAddr(), i10);
    }

    public final boolean setRouteSearchStatus(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setRouteSearchStatus(getJniEngineAddr(), z10);
    }

    public final boolean setScreenShotParam(int i10, int i11, int i12, long j10, long j11, int i13) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setScreenShotParam(getJniEngineAddr(), i10, i11, i12, j10, j11, i13);
    }

    public final boolean setScreenShow(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setScreenShow(getJniEngineAddr(), bundle);
    }

    public final boolean setScreenState(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setScreenState(getJniEngineAddr(), i10);
    }

    public final int setShowOneMap(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return -1;
        }
        return setShowOneMap(getJniEngineAddr(), z10);
    }

    public final boolean setSimpleModeGuide(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setSimpleModeGuide(getJniEngineAddr(), z10);
    }

    public final void setSlightModeZoomToFullView() {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setSlightModeZoomToFullView(getJniEngineAddr());
    }

    public final boolean setSlightScreenStatus(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setSlightScreenStatus(getJniEngineAddr(), i10);
    }

    public final void setStrategyVisible(boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        setStrategyVisible(getJniEngineAddr(), z10);
    }

    public final boolean setTLCruiseMode(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setTLCruiseMode(getJniEngineAddr(), i10);
    }

    public final boolean setUIViewBound(ArrayList<Bundle> arrayList, int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return setUIViewBound(getJniEngineAddr(), arrayList, i10);
    }

    public final boolean showLayer(int i10, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return showLayer(getJniEngineAddr(), i10, z10);
    }

    public final void showMGDataset(int i10, int i11, long[] jArr, int[] iArr) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        showMGDataset(getJniEngineAddr(), i10, i11, jArr, iArr);
    }

    public final void showMGDatasetBySid(int i10, int i11, String[] strArr) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        showMGDatasetBySid(getJniEngineAddr(), i10, i11, strArr);
    }

    public final void showTrafficMap(boolean z10, boolean z11) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        showTrafficMap(getJniEngineAddr(), z10, z11);
    }

    public final boolean stopAllAnimation() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return stopAllAnimation(getJniEngineAddr());
    }

    public final boolean updateLayer(int i10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return updateLayer(getJniEngineAddr(), i10);
    }

    public final boolean zoom(float f10) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return zoom(getJniEngineAddr(), f10);
    }

    public final boolean zoomIn() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return zoomIn(getJniEngineAddr());
    }

    public final void zoomMGDataset(int i10, int i11, long[] jArr, int[] iArr, int i12, int i13) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        zoomMGDataset(getJniEngineAddr(), i10, i11, jArr, iArr, i12, i13);
    }

    public final void zoomMGDatasetBySid(int i10, int i11, String[] strArr, int[] iArr, int i12, int i13) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        zoomMGDatasetBySid(getJniEngineAddr(), i10, i11, strArr, iArr, i12, i13);
    }

    public final boolean zoomOut() {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return zoomOut(getJniEngineAddr());
    }

    public final boolean zoomToBound(Object obj) {
        if (getJniEngineAddr() == 0) {
            return false;
        }
        return zoomToBound(getJniEngineAddr(), obj);
    }

    public final void zoomToFullView(Bundle bundle) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        zoomToFullView(getJniEngineAddr(), bundle);
    }

    public final void zoomToSlightNaviFullView(Bundle bundle, boolean z10) {
        if (getJniEngineAddr() == 0) {
            return;
        }
        zoomToSlightNaviFullView(getJniEngineAddr(), bundle, z10);
    }
}
