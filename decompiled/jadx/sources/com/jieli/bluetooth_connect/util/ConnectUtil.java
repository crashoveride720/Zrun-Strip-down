package com.jieli.bluetooth_connect.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import com.baidu.p057b.C3582i;
import com.hjq.permissions.Permission;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Locale;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes4.dex */
public class ConnectUtil {
    public static final boolean isSupportAndroid12 = true;

    @SuppressLint({"StaticFieldLeak"})
    private static WeakReference<Context> sContextWeak;

    public static void checkAllNotNull(Object... objArr) {
        for (Object obj : objArr) {
            obj.getClass();
        }
    }

    public static <T> T checkNotNull(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        C3582i.m15514a(str);
        return null;
    }

    public static String formatInt(int i10) {
        return formatString("%d(0x%X)", Integer.valueOf(i10), Integer.valueOf(i10));
    }

    public static String formatString(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    public static Context getContext() {
        WeakReference<Context> weakReference = sContextWeak;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static long getCurrentTime() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public static boolean isHasConnectPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return isHasPermission(context, Permission.BLUETOOTH_CONNECT);
        }
        return true;
    }

    public static boolean isHasLocationPermission(Context context) {
        return Build.VERSION.SDK_INT >= 31 || isHasPermission(context, Permission.ACCESS_COARSE_LOCATION) || isHasPermission(context, Permission.ACCESS_FINE_LOCATION);
    }

    public static boolean isHasPermission(Context context, String str) {
        return context != null && C14715a.m76420a(context, str) == 0;
    }

    public static boolean isHasScanPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return isHasPermission(context, Permission.BLUETOOTH_SCAN);
        }
        return true;
    }

    public static boolean isHasStoragePermission(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28) {
            return isHasPermission(context, Permission.READ_EXTERNAL_STORAGE) && isHasPermission(context, Permission.WRITE_EXTERNAL_STORAGE);
        }
        if (i10 >= 33) {
            return isHasPermission(context, Permission.READ_MEDIA_IMAGES) || isHasPermission(context, Permission.READ_MEDIA_AUDIO) || isHasPermission(context, Permission.READ_MEDIA_VIDEO) || isHasPermission(context, Permission.READ_EXTERNAL_STORAGE);
        }
        return isHasPermission(context, Permission.READ_EXTERNAL_STORAGE);
    }

    public static void setContext(Context context) {
        sContextWeak = new WeakReference<>(context);
    }

    public static <T> T checkNotNull(T t10) {
        t10.getClass();
        return t10;
    }
}
