package com.baidu.platform.comapi.bmsdk.style;

/* JADX INFO: loaded from: classes3.dex */
public class BmGuessResource extends BmDrawableResource {
    public BmGuessResource(String str) {
        super(59, nativeCreate());
        nativeBuildResource(this.nativeInstance, str, false);
    }

    private static native boolean nativeBuildDefaultGradientBkImage(long j10);

    private static native boolean nativeBuildResource(long j10, String str, boolean z10);

    private static native long nativeCreate();

    private BmGuessResource() {
        super(59, nativeCreate());
    }
}
