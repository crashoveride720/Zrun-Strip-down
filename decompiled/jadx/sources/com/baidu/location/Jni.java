package com.baidu.location;

import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: loaded from: classes2.dex */
public class Jni {

    /* JADX INFO: renamed from: a */
    private static int f16625a = 0;

    /* JADX INFO: renamed from: b */
    private static int f16626b = 1;

    /* JADX INFO: renamed from: c */
    private static int f16627c = 2;

    /* JADX INFO: renamed from: d */
    private static int f16628d = 11;

    /* JADX INFO: renamed from: e */
    private static int f16629e = 12;

    /* JADX INFO: renamed from: f */
    private static int f16630f = 13;

    /* JADX INFO: renamed from: g */
    private static int f16631g = 14;

    /* JADX INFO: renamed from: h */
    private static int f16632h = 15;

    /* JADX INFO: renamed from: i */
    private static int f16633i = 1024;

    /* JADX INFO: renamed from: j */
    private static boolean f16634j = false;

    static {
        try {
            System.loadLibrary("locSDK8b");
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            f16634j = true;
        }
    }

    /* JADX INFO: renamed from: a */
    private static native String m15675a(byte[] bArr, int i10);

    /* JADX INFO: renamed from: b */
    private static native String m15676b(double d10, double d11, int i10, int i11);

    /* JADX INFO: renamed from: c */
    private static native String m15677c(byte[] bArr, int i10);

    public static double[] coorEncrypt(double d10, double d11, String str) {
        int i10;
        double[] dArr = {0.0d, 0.0d};
        if (f16634j) {
            return dArr;
        }
        if (str.equals("bd09")) {
            i10 = f16625a;
        } else if (str.equals("bd09ll")) {
            i10 = f16626b;
        } else if (str.equals("gcj02")) {
            i10 = f16627c;
        } else if (str.equals(BDLocation.BDLOCATION_WGS84_TO_GCJ02)) {
            i10 = f16628d;
        } else if (str.equals(BDLocation.BDLOCATION_BD09_TO_GCJ02)) {
            i10 = f16629e;
        } else if (str.equals(BDLocation.BDLOCATION_BD09LL_TO_GCJ02)) {
            i10 = f16630f;
        } else {
            i10 = str.equals("wgs842mc") ? f16632h : -1;
        }
        if (str.equals("gcj2wgs")) {
            i10 = 16;
        }
        try {
            String[] strArrSplit = m15676b(d10, d11, i10, 132456).split(SystemInfoUtil.COLON);
            dArr[0] = Double.parseDouble(strArrSplit[0]);
            dArr[1] = Double.parseDouble(strArrSplit[1]);
            return dArr;
        } catch (Throwable unused) {
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            return dArr;
        }
    }

    /* JADX INFO: renamed from: ee */
    private static native String m15678ee(String str, int i10);

    public static String en1(String str) {
        if (f16634j) {
            return "err!";
        }
        if (str == null) {
            return "null";
        }
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[f16633i];
        int length = bytes.length;
        if (length > 740) {
            length = 740;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            byte b10 = bytes[i11];
            if (b10 != 0) {
                bArr[i10] = b10;
                i10++;
            }
        }
        try {
            return m15675a(bArr, 132456);
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            return "err!";
        }
    }

    public static String encode(String str) {
        if (f16634j) {
            return "err!";
        }
        return en1(str) + "|tp=3";
    }

    public static String encode2(String str) {
        if (f16634j) {
            return "err!";
        }
        if (str == null) {
            return "null";
        }
        try {
            return m15677c(str.getBytes(), 132456);
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            return "err!";
        }
    }

    public static Long encode3(String str) {
        String str2;
        if (f16634j) {
            return null;
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            return Long.valueOf(murmur(str2));
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private static native String encodeNotLimit(String str, int i10);

    public static String encodeOfflineLocationUpdateRequest(String str) {
        String str2;
        String strEncodeNotLimit = "err!";
        if (f16634j) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            strEncodeNotLimit = encodeNotLimit(str2, 132456);
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
        }
        return strEncodeNotLimit + "|tp=3";
    }

    public static String encodeTp4(String str) {
        String str2;
        String strM15678ee = "err!";
        if (f16634j) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            strM15678ee = m15678ee(str2, 132456);
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
        }
        return strM15678ee + "|tp=4";
    }

    public static String encodeTp4NoTag(String str) {
        String str2;
        if (f16634j) {
            return "err!";
        }
        try {
            str2 = new String(str.getBytes(), "UTF-8");
        } catch (Exception unused) {
            str2 = "";
        }
        try {
            return m15678ee(str2, 132456);
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            return "err!";
        }
    }

    public static double getGpsSwiftRadius(float f10, double d10, double d11) {
        if (f16634j) {
            return 0.0d;
        }
        try {
            return gsr(f10, d10, d11);
        } catch (UnsatisfiedLinkError unused) {
            return 0.0d;
        }
    }

    public static String getldkaiv() {
        if (f16634j) {
            return null;
        }
        try {
            return ldkaiv();
        } catch (UnsatisfiedLinkError e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private static native double gsr(float f10, double d10, double d11);

    private static native String ldkaiv();

    private static native long murmur(String str);
}
