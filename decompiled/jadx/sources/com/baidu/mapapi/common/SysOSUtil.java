package com.baidu.mapapi.common;

import android.text.TextUtils;
import com.baidu.mapsdkplatform.comapi.util.C4119f;

/* JADX INFO: loaded from: classes2.dex */
public class SysOSUtil {
    public static String getAuthToken() {
        return C4119f.m17878a();
    }

    public static float getDensity() {
        return C4119f.f20651y;
    }

    public static int getDensityDpi() {
        return C4119f.m17889d();
    }

    public static String getDeviceID() {
        String strM17887c = C4119f.m17887c();
        return TextUtils.isEmpty(strM17887c) ? strM17887c : strM17887c.substring(0, strM17887c.indexOf("|"));
    }

    public static String getModuleFileName() {
        return C4119f.m17891e();
    }

    public static String getNetType() {
        return C4119f.m17893f();
    }

    public static String getPhoneType() {
        return C4119f.m17898k();
    }

    public static int getScreenSizeX() {
        return C4119f.m17899l();
    }

    public static int getScreenSizeY() {
        return C4119f.m17900m();
    }

    public static void updateCuid() {
        C4119f.m17887c();
    }
}
