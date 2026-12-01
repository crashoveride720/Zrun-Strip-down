package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.GroundOverlay;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;

/* JADX INFO: loaded from: classes3.dex */
public class BmGround extends BmDrawItem {

    /* JADX INFO: renamed from: i */
    private BmDrawableResource f36586i;

    /* JADX INFO: renamed from: j */
    private GroundOverlay f36587j;

    public BmGround() {
        super(22, nativeCreate());
    }

    private static native long nativeCreate();

    private static native boolean nativeSetAnchorX(long j10, float f10);

    private static native boolean nativeSetAnchorY(long j10, float f10);

    private static native boolean nativeSetDrawableResource(long j10, long j11);

    private static native boolean nativeSetHeight(long j10, double d10);

    private static native boolean nativeSetPosition(long j10, double d10, double d11, double d12);

    private static native boolean nativeSetWidth(long j10, double d10);

    /* JADX INFO: renamed from: a */
    public boolean m40465a(BmDrawableResource bmDrawableResource) {
        this.f36586i = bmDrawableResource;
        long j10 = this.nativeInstance;
        return bmDrawableResource != null ? nativeSetDrawableResource(j10, bmDrawableResource.getNativeInstance()) : nativeSetDrawableResource(j10, 0L);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40466b(double d10) {
        return nativeSetWidth(this.nativeInstance, d10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40469c(float f10) {
        return nativeSetAnchorY(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40467b(float f10) {
        return nativeSetAnchorX(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: c */
    public GroundOverlay m40468c() {
        return this.f36587j;
    }

    /* JADX INFO: renamed from: a */
    public void m40462a(GroundOverlay groundOverlay) {
        this.f36587j = groundOverlay;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40463a(double d10) {
        return nativeSetHeight(this.nativeInstance, d10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40464a(C7591b c7591b) {
        if (c7591b == null) {
            return false;
        }
        return nativeSetPosition(this.nativeInstance, c7591b.f36627a, c7591b.f36628b, 0.0d);
    }
}
