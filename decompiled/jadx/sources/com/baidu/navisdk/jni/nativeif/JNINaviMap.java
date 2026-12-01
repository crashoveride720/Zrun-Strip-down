package com.baidu.navisdk.jni.nativeif;

import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class JNINaviMap {
    private static final String TAG = "JNINaviMap";
    private long mAddrBaseMap;
    private long mAddrJniEngine;
    private long mAddrNaviMap;

    private native boolean nativeCheckCamera(long j10);

    private native void nativeClearLayer(long j10, int i10);

    private native long nativeCreate(String str, long j10, long j11, long j12);

    private native void nativeDestroy(long j10, long j11);

    private native void nativeDraw(long j10);

    private native void nativeFocusMGDataset(long j10, int i10, int i11, long[] jArr, int[] iArr);

    private native void nativeFocusMGDatasetBySid(long j10, int i10, int i11, String[] strArr);

    private native void nativeFullView(long j10, boolean z10);

    private native void nativeFullViewInLight(long j10);

    private native void nativeGetMapStatus(long j10, Bundle bundle, boolean z10);

    private native boolean nativeIsLayerShow(long j10, int i10);

    private boolean nativeLoaded() {
        return C5098a.m23421a();
    }

    private native void nativeOnResize(long j10, int i10, int i11);

    private native boolean nativeSet2DCarLogo(long j10, int i10);

    private native void nativeSetAnimationEnabled(long j10, boolean z10);

    private native boolean nativeSetBrowse(long j10, boolean z10);

    private native boolean nativeSetCarLogoOffset(long j10, Bundle bundle);

    private native boolean nativeSetDIYDataToMap(long j10, int i10, String str, String str2);

    private native boolean nativeSetDIYImageToMapByType(long j10, int i10, int i11, byte[] bArr, int i12, int i13, int i14);

    private native boolean nativeSetHdDataToMap(long j10, Bundle bundle);

    private native boolean nativeSetICarScreenMode(long j10, int i10);

    private native void nativeSetMGDataset(long j10, int i10, ArrayList<Bundle> arrayList);

    private native void nativeSetMapElementInfo(long j10, int i10, Bundle bundle);

    private native void nativeSetMapStatus(long j10, Bundle bundle);

    private native void nativeSetNaviMode(long j10, int i10);

    private native boolean nativeSetNightMode(long j10, boolean z10);

    private native boolean nativeSetNormalHdDataToMap(long j10, Bundle bundle);

    private native void nativeSetOverview(long j10, boolean z10);

    private native boolean nativeSetRedLineRender(long j10, boolean z10);

    private native boolean nativeSetScreenState(long j10, int i10);

    private native void nativeSetShowRect(long j10, long j11, long j12, long j13, long j14);

    private native void nativeSetUIViewBound(long j10, ArrayList<Bundle> arrayList, int i10);

    private native void nativeShowLayer(long j10, int i10, boolean z10);

    private native void nativeShowMGDataset(long j10, int i10, int i11, long[] jArr, int[] iArr);

    private native void nativeShowMGDatasetBySid(long j10, int i10, int i11, String[] strArr);

    private native void nativeUpdateLayer(long j10, int i10);

    private native void nativeZoomMGDataset(long j10, int i10, int i11, long[] jArr, int[] iArr, int i12, int i13);

    private native void nativeZoomMGDatasetBySid(long j10, int i10, int i11, String[] strArr, int[] iArr, int i12, int i13);

    public boolean checkCamera() {
        if (this.mAddrBaseMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeCheckCamera(this.mAddrBaseMap);
    }

    public void clearLayer(int i10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeClearLayer(this.mAddrNaviMap, i10);
    }

    public void create(String str, long j10, long j11) {
        if (j11 == 0) {
            return;
        }
        this.mAddrBaseMap = j11;
        this.mAddrJniEngine = j10;
        this.mAddrNaviMap = nativeCreate(str, j10, j11, 0L);
    }

    public void destroy() {
        if (this.mAddrJniEngine == 0 || this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeDestroy(this.mAddrJniEngine, this.mAddrNaviMap);
        this.mAddrNaviMap = 0L;
    }

    public void draw() {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeDraw(this.mAddrNaviMap);
    }

    public void focusMGDataset(int i10, int i11, long[] jArr, int[] iArr) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeFocusMGDataset(this.mAddrNaviMap, i10, i11, jArr, iArr);
    }

    public void focusMGDatasetBySid(int i10, int i11, String[] strArr) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeFocusMGDatasetBySid(this.mAddrNaviMap, i10, i11, strArr);
    }

    public void fullView(boolean z10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeFullView(this.mAddrNaviMap, z10);
    }

    public void fullViewInLight() {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeFullViewInLight(this.mAddrNaviMap);
    }

    public Bundle getMapStatus(boolean z10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return null;
        }
        Bundle bundle = new Bundle();
        nativeGetMapStatus(this.mAddrNaviMap, bundle, z10);
        return bundle;
    }

    public boolean isLayerShow(int i10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeIsLayerShow(this.mAddrNaviMap, i10);
    }

    public native boolean nativeSetDIYImageToMap(long j10, List<Bundle> list, int[] iArr);

    public boolean nativeSetDIYImageToMap(List<Bundle> list, int[] iArr) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeSetDIYImageToMap(this.mAddrNaviMap, list, iArr);
    }

    public boolean nativeSetDIYImageToMapByType(int i10, int i11, byte[] bArr, int i12, int i13, int i14) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeSetDIYImageToMapByType(this.mAddrNaviMap, i10, i11, bArr, i12, i13, i14);
    }

    public native boolean nativeSetDynamicLayerShowKeys(long j10, int[] iArr);

    public native boolean nativeSetLimitFrame(long j10, int i10);

    public void onResize(int i10, int i11) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeOnResize(this.mAddrNaviMap, i10, i11);
    }

    public boolean set2DCarLogo(int i10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeSet2DCarLogo(this.mAddrNaviMap, i10);
    }

    public void setAnimationEnabled(boolean z10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeSetAnimationEnabled(this.mAddrNaviMap, z10);
    }

    public boolean setBrowse(boolean z10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeSetBrowse(this.mAddrNaviMap, z10);
    }

    public boolean setCarLogoOffset(PointF pointF, Rect rect) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setCarLogoOffset: " + pointF + SystemInfoUtil.COMMA + rect);
        }
        if (this.mAddrNaviMap == 0 || !nativeLoaded() || pointF == null) {
            return false;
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
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setCarLogoOffset: " + bundle);
        }
        return nativeSetCarLogoOffset(this.mAddrNaviMap, bundle);
    }

    public boolean setDIYDataToMap(int i10, String str, String str2) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeSetDIYDataToMap(this.mAddrNaviMap, i10, str, str2);
    }

    public boolean setDynamicLayerShowKeys(int[] iArr) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeSetDynamicLayerShowKeys(this.mAddrNaviMap, iArr);
    }

    public boolean setHdDataToMap(Bundle bundle) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeSetHdDataToMap(this.mAddrNaviMap, bundle);
    }

    public boolean setICarScreenMode(int i10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeSetICarScreenMode(this.mAddrNaviMap, i10);
    }

    public boolean setLimitFrame(int i10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeSetLimitFrame(this.mAddrNaviMap, i10);
    }

    public void setMGDataset(int i10, ArrayList<Bundle> arrayList) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeSetMGDataset(this.mAddrNaviMap, i10, arrayList);
    }

    public void setMapElementInfo(int i10, Bundle bundle) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeSetMapElementInfo(this.mAddrNaviMap, i10, bundle);
    }

    public void setMapStatus(Bundle bundle) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeSetMapStatus(this.mAddrNaviMap, bundle);
    }

    public void setNaviMode(int i10) {
        if (this.mAddrNaviMap == 0 && nativeLoaded()) {
            return;
        }
        nativeSetNaviMode(this.mAddrNaviMap, i10);
    }

    public boolean setNightMode(boolean z10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeSetNightMode(this.mAddrNaviMap, z10);
    }

    public boolean setNormalHdDataToMap(Bundle bundle) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setNormalHdDataToMap: " + bundle);
        }
        return nativeSetNormalHdDataToMap(this.mAddrNaviMap, bundle);
    }

    public void setOverview(boolean z10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeSetOverview(this.mAddrNaviMap, z10);
    }

    public void setRedLineRender(boolean z10) {
        if (this.mAddrNaviMap == 0 && nativeLoaded()) {
            return;
        }
        nativeSetRedLineRender(this.mAddrNaviMap, z10);
    }

    public boolean setScreenState(int i10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return false;
        }
        return nativeSetScreenState(this.mAddrNaviMap, i10);
    }

    public void setShowRect(long j10, long j11, long j12, long j13) {
        long j14;
        long j15;
        long j16;
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("setShowRect --> left = ");
            sb2.append(j10);
            sb2.append(", top = ");
            j14 = j11;
            sb2.append(j14);
            sb2.append(", right = ");
            j15 = j12;
            sb2.append(j15);
            sb2.append(", bottom = ");
            j16 = j13;
            sb2.append(j16);
            enumC7268i.m38122e(TAG, sb2.toString());
        } else {
            j14 = j11;
            j15 = j12;
            j16 = j13;
        }
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeSetShowRect(this.mAddrNaviMap, j10, j14, j15, j16);
    }

    public void setUIViewBound(ArrayList<Bundle> arrayList, int i10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeSetUIViewBound(this.mAddrNaviMap, arrayList, i10);
    }

    public void showLayer(int i10, boolean z10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeShowLayer(this.mAddrNaviMap, i10, z10);
    }

    public void showMGDataset(int i10, int i11, long[] jArr, int[] iArr) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeShowMGDataset(this.mAddrNaviMap, i10, i11, jArr, iArr);
    }

    public void showMGDatasetBySid(int i10, int i11, String[] strArr) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeShowMGDatasetBySid(this.mAddrNaviMap, i10, i11, strArr);
    }

    public void updateLayer(int i10) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeUpdateLayer(this.mAddrNaviMap, i10);
    }

    public void zoomMGDataset(int i10, int i11, long[] jArr, int[] iArr, int i12, int i13) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeZoomMGDataset(this.mAddrNaviMap, i10, i11, jArr, iArr, i12, i13);
    }

    public void zoomMGDatasetBySid(int i10, int i11, String[] strArr, int[] iArr, int i12, int i13) {
        if (this.mAddrNaviMap == 0 || !nativeLoaded()) {
            return;
        }
        nativeZoomMGDatasetBySid(this.mAddrNaviMap, i10, i11, strArr, iArr, i12, i13);
    }

    public void focusMGDataset(int i10, int i11, long[] jArr) {
        focusMGDataset(i10, i11, jArr, null);
    }

    public void showMGDataset(int i10, int i11, long[] jArr) {
        showMGDataset(i10, i11, jArr, null);
    }
}
