package com.baidu.platform.comjni.map.msgcenter;

import com.baidu.platform.comjni.JNIBaseApi;

/* JADX INFO: loaded from: classes3.dex */
public class NAMsgCenter extends JNIBaseApi {

    /* JADX INFO: renamed from: a */
    private long f38396a = 0;

    private native boolean nativeCancelRequest(long j10);

    private native long nativeCreate();

    private native boolean nativeFetchAccessToken(long j10);

    private native String nativeGetCenterParam(long j10, String str);

    private native boolean nativeMSGCStartup(long j10);

    private native boolean nativeRegMsgCenter(long j10, String str);

    private native int nativeRelease(long j10);

    private native boolean nativeSetCenterParam(long j10, String str);
}
