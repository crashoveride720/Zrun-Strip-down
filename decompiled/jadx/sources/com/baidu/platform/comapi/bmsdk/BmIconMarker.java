package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Marker;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;

/* JADX INFO: loaded from: classes3.dex */
public class BmIconMarker extends BmBaseMarker {

    /* JADX INFO: renamed from: w */
    private int f36588w;

    /* JADX INFO: renamed from: x */
    private BmDrawableResource f36589x;

    /* JADX INFO: renamed from: y */
    private Marker f36590y;

    public BmIconMarker() {
        super(4, nativeCreate());
        this.f36588w = 0;
    }

    private static native long nativeCreate();

    private static native boolean nativeSetAnimationType(long j10, int i10);

    private static native boolean nativeSetBmpResId(long j10, int i10);

    private static native boolean nativeSetColor(long j10, int i10);

    private static native boolean nativeSetDrawableResource(long j10, long j11);

    /* JADX INFO: renamed from: a */
    public boolean m40471a(BmDrawableResource bmDrawableResource) {
        this.f36589x = bmDrawableResource;
        this.f36588w = 0;
        long j10 = this.nativeInstance;
        return bmDrawableResource != null ? nativeSetDrawableResource(j10, bmDrawableResource.getNativeInstance()) : nativeSetDrawableResource(j10, 0L);
    }

    /* JADX INFO: renamed from: d */
    public BmDrawableResource m40472d() {
        return this.f36589x;
    }

    /* JADX INFO: renamed from: e */
    public Marker m40473e() {
        return this.f36590y;
    }

    /* JADX INFO: renamed from: o */
    public boolean m40474o(int i10) {
        return nativeSetAnimationType(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: a */
    public void m40470a(Marker marker) {
        this.f36590y = marker;
    }
}
