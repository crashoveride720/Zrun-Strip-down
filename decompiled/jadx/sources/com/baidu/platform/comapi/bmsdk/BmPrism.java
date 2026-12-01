package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Prism;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;

/* JADX INFO: loaded from: classes3.dex */
public class BmPrism extends BmDrawItem {

    /* JADX INFO: renamed from: i */
    private Prism f36601i;

    public BmPrism() {
        super(23, nativeCreate());
    }

    private static native boolean nativeAddGeoElement(long j10, long j11);

    private static native boolean nativeClearGeoElements(long j10);

    private static native long nativeCreate();

    private static native boolean nativeSetAnimateType(long j10, int i10);

    private static native boolean nativeSetBuildingID(long j10, String str);

    private static native boolean nativeSetFloorAnimateType(long j10, int i10);

    private static native boolean nativeSetFloorHeight(long j10, float f10);

    private static native boolean nativeSetHasFloor(long j10, boolean z10);

    private static native boolean nativeSetHeight(long j10, float f10);

    private static native boolean nativeSetIsAnimation(long j10, boolean z10);

    private static native boolean nativeSetIsBuilding(long j10, boolean z10);

    private static native boolean nativeSetIsRoundedCorner(long j10, boolean z10);

    private static native boolean nativeSetLastFloorHeight(long j10, float f10);

    private static native boolean nativeSetRoundedCornerRadius(long j10, float f10);

    private static native boolean nativeSetSurfaceFloorSideStyle(long j10, long j11);

    private static native boolean nativeSetSurfaceFloorTopStyle(long j10, long j11);

    private static native boolean nativeSetSurfaceSideStyle(long j10, long j11);

    private static native boolean nativeSetSurfaceTopStyle(long j10, long j11);

    /* JADX INFO: renamed from: a */
    public void m40514a(BmSurfaceStyle bmSurfaceStyle) {
        long j10 = this.nativeInstance;
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceFloorSideStyle(j10, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceFloorSideStyle(j10, 0L);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40517b(BmSurfaceStyle bmSurfaceStyle) {
        long j10 = this.nativeInstance;
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceFloorTopStyle(j10, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceFloorTopStyle(j10, 0L);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m40519c(BmSurfaceStyle bmSurfaceStyle) {
        long j10 = this.nativeInstance;
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceSideStyle(j10, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceSideStyle(j10, 0L);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m40523d(BmSurfaceStyle bmSurfaceStyle) {
        long j10 = this.nativeInstance;
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceTopStyle(j10, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceTopStyle(j10, 0L);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m40528e(boolean z10) {
        return nativeSetHasFloor(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m40529f(int i10) {
        return nativeSetFloorAnimateType(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m40527e(int i10) {
        return nativeSetAnimateType(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m40530f(boolean z10) {
        return nativeSetIsRoundedCorner(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m40526e(float f10) {
        return nativeSetRoundedCornerRadius(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40515a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }

    /* JADX INFO: renamed from: b */
    public boolean m40518b(float f10) {
        return nativeSetFloorHeight(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40520c() {
        return nativeClearGeoElements(this.nativeInstance);
    }

    /* JADX INFO: renamed from: d */
    public boolean m40524d(float f10) {
        return nativeSetLastFloorHeight(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: a */
    public void m40513a(Prism prism) {
        this.f36601i = prism;
    }

    /* JADX INFO: renamed from: c */
    public boolean m40521c(float f10) {
        return nativeSetHeight(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: d */
    public boolean m40525d(boolean z10) {
        return nativeSetIsBuilding(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40516a(String str) {
        return nativeSetBuildingID(this.nativeInstance, str);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40522c(boolean z10) {
        return nativeSetIsAnimation(this.nativeInstance, z10);
    }
}
