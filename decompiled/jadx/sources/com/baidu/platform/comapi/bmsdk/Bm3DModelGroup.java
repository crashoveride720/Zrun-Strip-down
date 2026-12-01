package com.baidu.platform.comapi.bmsdk;

/* JADX INFO: loaded from: classes3.dex */
public class Bm3DModelGroup extends BmDrawItem {
    private Bm3DModelGroup() {
        super(21, nativeCreate());
    }

    private static native boolean nativeAddNode3D(long j10, double[] dArr, int i10);

    private static native boolean nativeClear3DNode(long j10);

    private static native long nativeCreate();

    private static native boolean nativeLoad(long j10, String str, int i10);

    private static native boolean nativeSetLightBreathLevel(long j10, int i10, int i11);

    private static native boolean nativeSetLightEnable(long j10, int i10);

    private static native boolean nativeSetScaleByLevel(long j10, boolean z10);
}
