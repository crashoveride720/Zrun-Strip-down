package com.baidu.platform.comjni.map.dataengine;

import android.os.Bundle;
import com.baidu.platform.comjni.NativeComponent;

/* JADX INFO: loaded from: classes3.dex */
public class NADataEngine extends NativeComponent {
    private native void nativeCancelThumbImageRequest(long j10);

    private native long nativeCreate();

    private native String nativeGetCurrentStreetId(long j10);

    private native String nativeGetCurrentStreetInfo(long j10, Bundle bundle);

    private native boolean nativeGetHotMapCityInfo(long j10, Bundle bundle);

    private native boolean nativeGetStreetCityInfo(long j10, Bundle bundle);

    private native boolean nativeQueryThumbImage(long j10, String str);

    private native int nativeRelease(long j10);

    private native void nativeSetStreetPOIUID(long j10, String str);

    private native boolean nativeStreetSwitchByUID(long j10, String str, String str2);

    private native boolean nativeStreetSwitchToID(long j10, String str, int i10);

    private native boolean nativeStreetSwitchToIDFromReGeo(long j10, String str, String str2, long j11, long j12);

    private native boolean nativeStreetSwitchToIID(long j10, String str, String str2, boolean z10);

    @Override // com.baidu.platform.comjni.NativeComponent
    public long create() {
        this.mNativePointer = nativeCreate();
        return this.mNativePointer;
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public int dispose() {
        if (this.mNativePointer == 0) {
            return 0;
        }
        int iNativeRelease = nativeRelease(this.mNativePointer);
        this.mNativePointer = 0L;
        return iNativeRelease;
    }
}
