package com.baidu.platform.comapi.bmsdk.cluster;

import com.baidu.platform.comapi.bmsdk.BmDrawItem;

/* JADX INFO: loaded from: classes3.dex */
public class BmClusterGroup extends BmDrawItem {
    private BmClusterGroup() {
        super(14, nativeCreate());
    }

    private static native boolean nativeAddMarker(long j10, long j11);

    private static native boolean nativeClearMarkers(long j10);

    private static native long nativeCreate();

    private static native boolean nativeRemoveMarker(long j10, long j11);

    private static native boolean nativeSetClusterTemplate(long j10, long j11);
}
