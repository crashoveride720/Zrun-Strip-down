package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Polygon;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;

/* JADX INFO: loaded from: classes3.dex */
public class BmPolygon extends BmDrawItem {

    /* JADX INFO: renamed from: i */
    private Polygon f36600i;

    public BmPolygon() {
        super(10, nativeCreate());
    }

    private static native boolean nativeAddGeoElement(long j10, long j11);

    private static native boolean nativeAddHoleGeoElement(long j10, long j11);

    private static native boolean nativeClearGeoElements(long j10);

    private static native long nativeCreate();

    private static native boolean nativeSetBloomAlpha(long j10, float f10);

    private static native boolean nativeSetBloomBlurTimes(long j10, int i10);

    private static native boolean nativeSetBloomGradientASpeed(long j10, float f10);

    private static native boolean nativeSetBloomWidth(long j10, float f10);

    private static native boolean nativeSetDrawFullscreenMaskFlag(long j10, boolean z10);

    private static native boolean nativeSetJointType(long j10, int i10);

    private static native boolean nativeSetLineBloomDirection(long j10, int i10);

    private static native boolean nativeSetLineBloomMode(long j10, int i10);

    private static native boolean nativeSetSurfaceStyle(long j10, long j11);

    private static native boolean nativeSetThin(long j10, int i10);

    private static native boolean nativeSetThinFactor(long j10, float f10);

    /* JADX INFO: renamed from: a */
    public void m40499a(BmSurfaceStyle bmSurfaceStyle) {
        long j10 = this.nativeInstance;
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceStyle(j10, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceStyle(j10, 0L);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m40502b(BmGeoElement bmGeoElement) {
        return nativeAddHoleGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }

    /* JADX INFO: renamed from: c */
    public boolean m40503c() {
        return nativeClearGeoElements(this.nativeInstance);
    }

    /* JADX INFO: renamed from: d */
    public boolean m40506d(float f10) {
        return nativeSetBloomWidth(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m40507e(float f10) {
        return nativeSetThinFactor(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m40509f(int i10) {
        return nativeSetJointType(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m40510g(int i10) {
        return nativeSetLineBloomDirection(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: h */
    public boolean m40511h(int i10) {
        return nativeSetLineBloomMode(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: i */
    public boolean m40512i(int i10) {
        return nativeSetThin(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40504c(float f10) {
        return nativeSetBloomGradientASpeed(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: d */
    public Polygon m40505d() {
        return this.f36600i;
    }

    /* JADX INFO: renamed from: e */
    public boolean m40508e(int i10) {
        return nativeSetBloomBlurTimes(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40501b(float f10) {
        return nativeSetBloomAlpha(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40500a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }

    /* JADX INFO: renamed from: a */
    public void m40498a(Polygon polygon) {
        this.f36600i = polygon;
    }
}
