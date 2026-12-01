package com.baidu.mapsdkplatform.comjni.tools;

/* JADX INFO: loaded from: classes2.dex */
public class JNITools {
    public static native boolean CoordinateEncryptEx(float f10, float f11, String str, Object obj);

    public static native boolean CoordinateEncryptMc(float f10, float f11, Object obj);

    public static native void GetDistanceByMC(Object obj);

    public static native String GetToken();

    public static native boolean TransGeoStr2ComplexPt(Object obj);

    public static native boolean TransGeoStr2Pt(Object obj);

    public static native void TransNodeStr2Pt(Object obj);

    public static native double[] baiduToGcj(double d10, double d11);

    public static native byte[] decryptPNKD(byte[] bArr);

    public static native double[] gcjToBaidu(double d10, double d11);

    public static native String getAESSaltKey(String str);

    public static native String getAESViKey(String str);

    public static native String getProjectionPt(String str);

    public static native int initClass(Object obj, int i10);

    public static native void openLogEnable(boolean z10, int i10);

    public static native double[] wgsToBaidu(double d10, double d11);
}
