package com.jieli.jl_bt_ota.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import com.baidu.p057b.C3582i;
import com.hjq.permissions.Permission;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import com.jieli.jl_bt_ota.model.base.BaseError;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Locale;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes4.dex */
public class CommonUtil {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    private static WeakReference<Context> f64775a = null;
    public static final boolean isSupportAndroid12 = true;

    /* JADX INFO: renamed from: a */
    private static void m62315a() {
        WeakReference<Context> weakReference = f64775a;
        if (weakReference != null) {
            weakReference.clear();
            System.gc();
        }
    }

    public static <T> void callbackError(String str, String str2, IActionCallback<T> iActionCallback, BaseError baseError) {
        if (baseError == null) {
            return;
        }
        JL_Log.m62342w(str, str2, baseError.toString());
        if (iActionCallback != null) {
            iActionCallback.onError(baseError);
        }
    }

    public static void checkAllNotNull(Object... objArr) {
        for (Object obj : objArr) {
            obj.getClass();
        }
    }

    public static boolean checkHasConnectPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return checkHasPermission(context, Permission.BLUETOOTH_CONNECT);
        }
        return true;
    }

    public static boolean checkHasLocationPermission(Context context) {
        return Build.VERSION.SDK_INT >= 31 || checkHasPermission(context, Permission.ACCESS_FINE_LOCATION) || checkHasPermission(context, Permission.ACCESS_COARSE_LOCATION);
    }

    public static boolean checkHasPermission(Context context, String str) {
        return context != null && C14715a.m76420a(context, str) == 0;
    }

    public static boolean checkHasScanPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return checkHasPermission(context, Permission.BLUETOOTH_SCAN);
        }
        return true;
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

    public static long getCurrentTime() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public static Context getMainContext() {
        WeakReference<Context> weakReference = f64775a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static void setMainContext(Context context) {
        f64775a = new WeakReference<>((Context) checkNotNull(context));
    }

    public static <T> T checkNotNull(T t10) {
        t10.getClass();
        return t10;
    }
}
