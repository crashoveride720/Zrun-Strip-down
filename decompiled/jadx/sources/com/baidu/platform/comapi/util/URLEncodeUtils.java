package com.baidu.platform.comapi.util;

import com.baidu.platform.comjni.JNIBaseApi;

/* JADX INFO: loaded from: classes3.dex */
public final class URLEncodeUtils extends JNIBaseApi {
    public static String generateSign(int i10, String str) {
        if (i10 == 1) {
            return nativeMD5Sign(str);
        }
        if (i10 == 2) {
            return nativeWebSign(str);
        }
        return i10 == 3 ? nativeOperSign(str) : "";
    }

    public static String getMD5String(String str) {
        return MD5.getMD5String(str);
    }

    public static String getUrlParamsSign(String str) {
        return nativeGetUrlParamsSign(str);
    }

    private static native String nativeGetUrlParamsSign(String str);

    private static native String nativeMD5Sign(String str);

    private static native String nativeOperSign(String str);

    private static native String nativeUrlEncode(String str);

    private static native String nativeWebSign(String str);

    public static String urlEncode(String str) {
        return nativeUrlEncode(str);
    }
}
