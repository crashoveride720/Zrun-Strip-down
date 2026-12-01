package com.baidu.mapapi.common;

import android.content.Context;
import com.baidu.mapsdkplatform.comapi.util.C4118e;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class EnvironmentUtilities {

    /* JADX INFO: renamed from: a */
    static String f18030a;

    /* JADX INFO: renamed from: b */
    static String f18031b;

    /* JADX INFO: renamed from: c */
    static String f18032c;

    /* JADX INFO: renamed from: d */
    static int f18033d;

    /* JADX INFO: renamed from: e */
    static int f18034e;

    /* JADX INFO: renamed from: f */
    static int f18035f;

    /* JADX INFO: renamed from: g */
    static int f18036g;

    /* JADX INFO: renamed from: h */
    private static C4118e f18037h;

    public static String getAppCachePath() {
        return f18031b;
    }

    public static String getAppSDCardPath() {
        String str = f18030a + "/BaiduMapSDKNew";
        if (str.length() != 0) {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return str;
    }

    public static String getAppSecondCachePath() {
        return f18032c;
    }

    public static int getDomTmpStgMax() {
        return f18034e;
    }

    public static int getItsTmpStgMax() {
        return f18035f;
    }

    public static int getMapTmpStgMax() {
        return f18033d;
    }

    public static String getSDCardPath() {
        return f18030a;
    }

    public static int getSsgTmpStgMax() {
        return f18036g;
    }

    public static void initAppDirectory(Context context) {
        if (f18037h == null) {
            C4118e c4118eM17873b = C4118e.m17873b();
            f18037h = c4118eM17873b;
            c4118eM17873b.m17877b(context);
        }
        String str = f18030a;
        if (str != null && str.length() > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f18030a);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append("BaiduMapSDKNew");
            sb2.append(str2);
            sb2.append("cache");
            f18031b = sb2.toString();
        } else if (f18037h.m17874a() != null) {
            f18030a = f18037h.m17874a().m17871c();
            f18031b = f18037h.m17874a().m17870b();
        }
        if (f18037h.m17874a() != null) {
            f18032c = f18037h.m17874a().m17872d();
        }
        f18033d = 52428800;
        f18034e = 52428800;
        f18035f = BmLocated.ALIGN_LEFT_TOP;
        f18036g = 52428800;
    }

    public static void setSDCardPath(String str) {
        f18030a = str;
    }
}
