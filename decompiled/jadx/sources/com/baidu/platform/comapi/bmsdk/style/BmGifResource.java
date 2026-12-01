package com.baidu.platform.comapi.bmsdk.style;

/* JADX INFO: loaded from: classes3.dex */
public class BmGifResource extends BmDrawableResource {
    private BmGifResource() {
        super(58, nativeCreate());
    }

    private static native long nativeCreate();

    private static native boolean nativeSetData(long j10, byte[] bArr, int i10, int i11, int i12);
}
