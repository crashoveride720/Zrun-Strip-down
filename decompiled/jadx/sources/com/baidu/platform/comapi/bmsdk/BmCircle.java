package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Circle;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;
import com.baidu.platform.comapi.bmsdk.style.C7596a;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BmCircle extends BmDrawItem {

    /* JADX INFO: renamed from: i */
    private Circle f36570i;

    public BmCircle() {
        super(11, nativeCreate());
    }

    private static native boolean nativeAddHoleGeoElement(long j10, long j11);

    private static native boolean nativeClearGeoElements(long j10);

    private static native boolean nativeClearGradientColors(long j10);

    private static native long nativeCreate();

    private static native boolean nativeDelGradientColors(long j10, int i10);

    private static native boolean nativeSetBloomAlpha(long j10, float f10);

    private static native boolean nativeSetBloomBlurTimes(long j10, int i10);

    private static native boolean nativeSetBloomGradientASpeed(long j10, float f10);

    private static native boolean nativeSetBloomWidth(long j10, float f10);

    private static native boolean nativeSetCenter(long j10, double d10, double d11, double d12);

    private static native boolean nativeSetGradientColorWeight(long j10, float f10);

    private static native boolean nativeSetGradientColors(long j10, int i10, int[] iArr, int i11);

    private static native boolean nativeSetGradientRadiusWeight(long j10, float f10);

    private static native boolean nativeSetIsGradientCircle(long j10, boolean z10);

    private static native boolean nativeSetLineBloomDirection(long j10, int i10);

    private static native boolean nativeSetLineBloomMode(long j10, int i10);

    private static native boolean nativeSetLineStyle(long j10, long j11);

    private static native boolean nativeSetPixelRadius(long j10, int i10);

    private static native boolean nativeSetRadius(long j10, double d10);

    private static native boolean nativeSetSurfaceStyle(long j10, long j11);

    private static native boolean nativeSetTrackBy(long j10, int i10);

    /* JADX INFO: renamed from: a */
    public boolean m40426a(int i10, List<Integer> list) {
        int[] iArr;
        int i11 = 0;
        if (list == null || list.size() <= 0) {
            iArr = null;
        } else {
            iArr = new int[list.size()];
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                iArr[i11] = C7596a.m40571a(it.next().intValue());
                i11++;
            }
        }
        return nativeSetGradientColors(this.nativeInstance, i10, iArr, i11);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40429b(float f10) {
        return nativeSetBloomAlpha(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40432c(boolean z10) {
        return nativeSetIsGradientCircle(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: d */
    public boolean m40433d() {
        return nativeClearGradientColors(this.nativeInstance);
    }

    /* JADX INFO: renamed from: e */
    public boolean m40436e(float f10) {
        return nativeSetGradientColorWeight(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m40438f(float f10) {
        return nativeSetGradientRadiusWeight(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m40440g(int i10) {
        return nativeSetLineBloomMode(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40430c() {
        return nativeClearGeoElements(this.nativeInstance);
    }

    /* JADX INFO: renamed from: d */
    public boolean m40434d(float f10) {
        return nativeSetBloomWidth(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: e */
    public Circle m40435e() {
        return this.f36570i;
    }

    /* JADX INFO: renamed from: f */
    public boolean m40439f(int i10) {
        return nativeSetLineBloomDirection(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40431c(float f10) {
        return nativeSetBloomGradientASpeed(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m40437e(int i10) {
        return nativeSetBloomBlurTimes(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40428a(C7591b c7591b) {
        if (c7591b == null) {
            return false;
        }
        return nativeSetCenter(this.nativeInstance, c7591b.f36627a, c7591b.f36628b, 0.0d);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40425a(double d10) {
        return nativeSetRadius(this.nativeInstance, d10);
    }

    /* JADX INFO: renamed from: a */
    public void m40423a(BmLineStyle bmLineStyle) {
        long j10 = this.nativeInstance;
        if (bmLineStyle != null) {
            nativeSetLineStyle(j10, bmLineStyle.nativeInstance);
        } else {
            nativeSetLineStyle(j10, 0L);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40424a(BmSurfaceStyle bmSurfaceStyle) {
        long j10 = this.nativeInstance;
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceStyle(j10, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceStyle(j10, 0L);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40422a(Circle circle) {
        this.f36570i = circle;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40427a(BmGeoElement bmGeoElement) {
        return nativeAddHoleGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }
}
