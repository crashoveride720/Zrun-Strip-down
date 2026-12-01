package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.MultiPoint;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;

/* JADX INFO: loaded from: classes3.dex */
public class BmMultiPoint extends BmDrawItem {

    /* JADX INFO: renamed from: i */
    private MultiPoint f36595i;

    /* JADX INFO: renamed from: j */
    private BmDrawableResource f36596j;

    /* JADX INFO: renamed from: k */
    private int f36597k;

    public BmMultiPoint() {
        super(24, nativeCreate());
        this.f36597k = -1;
    }

    private static native boolean nativeAddGeoElement(long j10, long j11);

    private static native boolean nativeClearGeoElements(long j10);

    private static native long nativeCreate();

    private static native boolean nativeSetAnchorX(long j10, float f10);

    private static native boolean nativeSetAnchorY(long j10, float f10);

    private static native boolean nativeSetDrawableResource(long j10, long j11);

    private static native boolean nativeSetHeight(long j10, double d10);

    private static native boolean nativeSetPosition(long j10, double d10, double d11, double d12);

    private static native boolean nativeSetWidth(long j10, double d10);

    /* JADX INFO: renamed from: a */
    public boolean m40490a(BmDrawableResource bmDrawableResource) {
        this.f36596j = bmDrawableResource;
        long j10 = this.nativeInstance;
        return bmDrawableResource != null ? nativeSetDrawableResource(j10, bmDrawableResource.getNativeInstance()) : nativeSetDrawableResource(j10, 0L);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40491b(double d10) {
        return nativeSetWidth(this.nativeInstance, d10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40493c() {
        return nativeClearGeoElements(this.nativeInstance);
    }

    /* JADX INFO: renamed from: d */
    public int m40495d() {
        return this.f36597k;
    }

    /* JADX INFO: renamed from: e */
    public void m40497e(int i10) {
        this.f36597k = i10;
    }

    /* JADX INFO: renamed from: e */
    public MultiPoint m40496e() {
        return this.f36595i;
    }

    /* JADX INFO: renamed from: b */
    public boolean m40492b(float f10) {
        return nativeSetAnchorX(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40494c(float f10) {
        return nativeSetAnchorY(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40489a(C7591b c7591b) {
        if (c7591b == null) {
            return false;
        }
        return nativeSetPosition(this.nativeInstance, c7591b.f36627a, c7591b.f36628b, 0.0d);
    }

    /* JADX INFO: renamed from: a */
    public void m40486a(MultiPoint multiPoint) {
        this.f36595i = multiPoint;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40487a(double d10) {
        return nativeSetHeight(this.nativeInstance, d10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40488a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }
}
