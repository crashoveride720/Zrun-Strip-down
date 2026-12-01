package com.baidu.platform.comapi.bmsdk;

/* JADX INFO: loaded from: classes3.dex */
public class BmFinalizerObject {
    private BmFinalizerObject() {
    }

    /* JADX INFO: renamed from: a */
    public static void m40453a(long j10) {
        if (j10 != 0) {
            nativeFinalizer(j10);
        }
    }

    private static native void nativeFinalizer(long j10);
}
