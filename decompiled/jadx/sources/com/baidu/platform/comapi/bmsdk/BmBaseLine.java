package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Polyline;

/* JADX INFO: loaded from: classes3.dex */
public class BmBaseLine extends BmDrawItem {

    /* JADX INFO: renamed from: i */
    private Polyline f36555i;

    private BmBaseLine() {
        super(7, 0L);
    }

    private static native boolean nativeAddGeoElement(long j10, long j11);

    private static native boolean nativeClearGeoElements(long j10);

    private static native boolean nativeSetBloomAlpha(long j10, float f10);

    private static native boolean nativeSetBloomBlurTimes(long j10, int i10);

    private static native boolean nativeSetBloomGradientASpeed(long j10, float f10);

    private static native boolean nativeSetBloomWidth(long j10, float f10);

    private static native boolean nativeSetCollisionBehavior(long j10, int i10);

    private static native boolean nativeSetCollisionTagId(long j10, int i10);

    private static native boolean nativeSetEndCapType(long j10, int i10);

    private static native boolean nativeSetGeoElement(long j10, long j11);

    private static native boolean nativeSetHighPrecision(long j10, boolean z10);

    private static native boolean nativeSetJointType(long j10, int i10);

    private static native boolean nativeSetLineBloomDirection(long j10, int i10);

    private static native boolean nativeSetLineBloomMode(long j10, int i10);

    private static native boolean nativeSetLineDirectionCrossType(long j10, int i10);

    private static native boolean nativeSetSmooth(long j10, int i10);

    private static native boolean nativeSetSmoothFactor(long j10, float f10);

    private static native boolean nativeSetStartCapType(long j10, int i10);

    private static native boolean nativeSetThin(long j10, int i10);

    private static native boolean nativeSetThinFactor(long j10, float f10);

    /* JADX INFO: renamed from: a */
    public boolean m40381a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }

    /* JADX INFO: renamed from: b */
    public boolean m40382b(float f10) {
        return nativeSetBloomAlpha(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40384c(float f10) {
        return nativeSetBloomGradientASpeed(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: d */
    public boolean m40386d(float f10) {
        return nativeSetBloomWidth(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m40387e(float f10) {
        return nativeSetSmoothFactor(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m40389f(float f10) {
        return nativeSetThinFactor(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m40391g(int i10) {
        return nativeSetJointType(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: h */
    public boolean m40392h(int i10) {
        return nativeSetLineBloomDirection(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: i */
    public boolean m40393i(int i10) {
        return nativeSetLineBloomMode(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: j */
    public boolean m40394j(int i10) {
        return nativeSetLineDirectionCrossType(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: k */
    public boolean m40395k(int i10) {
        return nativeSetSmooth(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: l */
    public boolean m40396l(int i10) {
        return nativeSetStartCapType(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: m */
    public boolean m40397m(int i10) {
        return nativeSetThin(this.nativeInstance, i10);
    }

    public BmBaseLine(int i10, long j10) {
        super(i10, j10);
    }

    /* JADX INFO: renamed from: c */
    public Polyline m40383c() {
        return this.f36555i;
    }

    /* JADX INFO: renamed from: e */
    public boolean m40388e(int i10) {
        return nativeSetBloomBlurTimes(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m40390f(int i10) {
        return nativeSetEndCapType(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40385c(boolean z10) {
        return nativeSetHighPrecision(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: a */
    public void m40380a(Polyline polyline) {
        this.f36555i = polyline;
    }
}
