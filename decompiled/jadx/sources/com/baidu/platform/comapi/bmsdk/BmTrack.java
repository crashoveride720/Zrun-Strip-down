package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Track;

/* JADX INFO: loaded from: classes3.dex */
public class BmTrack extends BmDrawItem {

    /* JADX INFO: renamed from: i */
    private Track f36607i;

    public BmTrack() {
        super(25, nativeCreate());
    }

    private static native boolean nativeAddGeoElement(long j10, long j11);

    private static native boolean nativeClearGeoElements(long j10);

    private static native long nativeCreate();

    private static native boolean nativeSetTrackMove(long j10, boolean z10);

    /* JADX INFO: renamed from: a */
    public boolean m40539a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }

    /* JADX INFO: renamed from: c */
    public boolean m40540c(boolean z10) {
        return nativeSetTrackMove(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: a */
    public void m40538a(Track track) {
        this.f36607i = track;
    }
}
