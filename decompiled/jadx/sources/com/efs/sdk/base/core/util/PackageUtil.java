package com.efs.sdk.base.core.util;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class PackageUtil {
    public static String getAppVersionCode(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionCode);
        } catch (Throwable th2) {
            Log.m44038w("efs.util.pkg", "get version name error", th2);
            return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
    }

    public static String getAppVersionName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionName;
        } catch (Throwable th2) {
            Log.m44038w("efs.util.pkg", "get version name error", th2);
            return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
    }

    public static String getPackageName(Context context) {
        return context.getPackageName();
    }
}
