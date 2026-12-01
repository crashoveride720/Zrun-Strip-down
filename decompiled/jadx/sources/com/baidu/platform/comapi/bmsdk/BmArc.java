package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Arc;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;

/* JADX INFO: loaded from: classes3.dex */
public class BmArc extends BmDrawItem {

    /* JADX INFO: renamed from: i */
    private Arc f36554i;

    public BmArc() {
        super(12, nativeCreate());
    }

    private static native long nativeCreate();

    private static native boolean nativeSetCenter(long j10, double d10, double d11, double d12);

    private static native boolean nativeSetClockwise(long j10, boolean z10);

    private static native boolean nativeSetEndRadian(long j10, double d10);

    private static native boolean nativeSetLineStyle(long j10, long j11);

    private static native boolean nativeSetPixelRadius(long j10, int i10);

    private static native boolean nativeSetRadius(long j10, double d10);

    private static native boolean nativeSetStartRadian(long j10, double d10);

    private static native boolean nativeSetTrackBy(long j10, int i10);

    /* JADX INFO: renamed from: a */
    public boolean m40375a(C7591b c7591b) {
        if (c7591b == null) {
            return false;
        }
        return nativeSetCenter(this.nativeInstance, c7591b.f36627a, c7591b.f36628b, 0.0d);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40376b(double d10) {
        return nativeSetRadius(this.nativeInstance, d10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40378c(double d10) {
        return nativeSetStartRadian(this.nativeInstance, d10);
    }

    /* JADX INFO: renamed from: c */
    public Arc m40377c() {
        return this.f36554i;
    }

    /* JADX INFO: renamed from: c */
    public boolean m40379c(boolean z10) {
        return nativeSetClockwise(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: a */
    public void m40372a(Arc arc) {
        this.f36554i = arc;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40374a(double d10) {
        return nativeSetEndRadian(this.nativeInstance, d10);
    }

    /* JADX INFO: renamed from: a */
    public void m40373a(BmLineStyle bmLineStyle) {
        long j10 = this.nativeInstance;
        if (bmLineStyle != null) {
            nativeSetLineStyle(j10, bmLineStyle.nativeInstance);
        } else {
            nativeSetLineStyle(j10, 0L);
        }
    }
}
