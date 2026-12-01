package com.jieli.component.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.C3582i;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.jieli.component.Logcat;
import com.jieli.component.bean.AppInfo;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SystemUtil {
    public static final int FLAG_MUTABLE = 33554432;
    private static final String TAG = "SystemUtil";

    private static boolean FlymeSetStatusBarLightMode(Window window, boolean z10) {
        if (window == null) {
            return false;
        }
        try {
            WindowManager.LayoutParams attributes = window.getAttributes();
            Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
            Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            int i10 = declaredField.getInt(null);
            int i11 = declaredField2.getInt(attributes);
            declaredField2.setInt(attributes, z10 ? i11 | i10 : (~i10) & i11);
            window.setAttributes(attributes);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    private static boolean MIUISetStatusBarLightMode(Window window, boolean z10) {
        boolean z11 = false;
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                int i10 = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
                Class cls3 = Integer.TYPE;
                Method method = cls.getMethod("setExtraFlags", cls3, cls3);
                if (z10) {
                    method.invoke(window, Integer.valueOf(i10), Integer.valueOf(i10));
                } else {
                    method.invoke(window, 0, Integer.valueOf(i10));
                }
                try {
                    if (z10) {
                        window.getDecorView().setSystemUiVisibility(BmLocated.HALF_RIGHT_TOP);
                        return true;
                    }
                    window.getDecorView().setSystemUiVisibility(0);
                    return true;
                } catch (Exception e10) {
                    e = e10;
                    z11 = true;
                    e.printStackTrace();
                    return z11;
                }
            } catch (Exception e11) {
                e = e11;
            }
        }
        return z11;
    }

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

    @Deprecated
    public static boolean closeAppByName(Context context, String str, boolean z10, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        for (PackageInfo packageInfo : packageManager.getInstalledPackages(8192)) {
            String string = packageInfo.applicationInfo.loadLabel(packageManager).toString();
            if (str.equals(string)) {
                return closeAppByPackage(context, packageInfo.packageName);
            }
            if (z10 && str.equalsIgnoreCase(string)) {
                return closeAppByPackage(context, packageInfo.packageName);
            }
            if (z11 && string.contains(str)) {
                return closeAppByPackage(context, packageInfo.packageName);
            }
            if (z10 && z11 && string.toUpperCase().contains(str.toUpperCase())) {
                return closeAppByPackage(context, packageInfo.packageName);
            }
        }
        return false;
    }

    @Deprecated
    public static boolean closeAppByPackage(Context context, String str) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        Logcat.m61902i(TAG, "----------closeAppByPackage:-----------" + str);
        try {
            Method declaredMethod = activityManager.getClass().getDeclaredMethod("forceStopPackage", String.class);
            if (declaredMethod.isAccessible()) {
                declaredMethod.invoke(activityManager, str);
            } else {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(activityManager, str);
                declaredMethod.setAccessible(false);
            }
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
        } catch (NoSuchMethodException e11) {
            e11.printStackTrace();
        } catch (InvocationTargetException e12) {
            e12.printStackTrace();
        }
        return false;
    }

    public static String getAppName(Context context) {
        CharSequence applicationLabel = context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
        if (!TextUtils.isEmpty(applicationLabel)) {
            return applicationLabel.toString();
        }
        C3552j.m15396a("app名称读取失败");
        return null;
    }

    public static String getDeviceBrand() {
        return Build.BRAND;
    }

    public static String getDeviceManufacturer() {
        return Build.MANUFACTURER;
    }

    public static int[] getDrawableResIdFromArray(Context context, int i10) {
        TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(i10);
        int length = typedArrayObtainTypedArray.length();
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = typedArrayObtainTypedArray.getResourceId(i11, 0);
        }
        typedArrayObtainTypedArray.recycle();
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static byte[] getFromRaw(Context context, int i10) throws Throwable {
        byte[] bArr;
        ?? r10 = 0;
        bArr = null;
        byte[] bArr2 = null;
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i10);
                try {
                    byte[] bArr3 = new byte[1048576];
                    byte[] bArr4 = new byte[1024];
                    int i11 = 0;
                    while (true) {
                        int i12 = inputStreamOpenRawResource.read(bArr4, 0, 1024);
                        if (i12 < 0) {
                            break;
                        }
                        System.arraycopy(bArr4, 0, bArr3, i11, 1024);
                        i11 += i12;
                    }
                    if (i11 > 0) {
                        bArr2 = new byte[i11];
                        System.arraycopy(bArr3, 0, bArr2, 0, i11);
                    }
                    try {
                        inputStreamOpenRawResource.close();
                        r10 = bArr2;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                        r10 = bArr2;
                    }
                } catch (Exception e11) {
                    e = e11;
                    byte[] bArr5 = bArr2;
                    inputStream = inputStreamOpenRawResource;
                    bArr = bArr5;
                    e.printStackTrace();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    r10 = bArr;
                } catch (Throwable th2) {
                    th = th2;
                    r10 = inputStreamOpenRawResource;
                    if (r10 != 0) {
                        try {
                            r10.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e14) {
            e = e14;
            bArr = null;
        }
        return r10;
    }

    public static List<AppInfo> getInstallApp(Context context, boolean z10) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        List<PackageInfo> installedPackages = packageManager.getInstalledPackages(0);
        for (int i10 = 0; i10 < installedPackages.size(); i10++) {
            PackageInfo packageInfo = installedPackages.get(i10);
            AppInfo versionCode = new AppInfo().setName(packageInfo.applicationInfo.loadLabel(packageManager).toString()).setPackageName(packageInfo.applicationInfo.packageName).setVersionName(packageInfo.versionName).setVersionCode(packageInfo.versionCode);
            int i11 = packageInfo.applicationInfo.flags;
            boolean z11 = (i11 & 1) > 0 || (i11 & 128) > 0;
            versionCode.setSystem(z11);
            Drawable drawableLoadLogo = packageInfo.applicationInfo.loadLogo(packageManager);
            if (drawableLoadLogo == null) {
                drawableLoadLogo = packageInfo.applicationInfo.loadIcon(packageManager);
            }
            versionCode.setLogo(drawableLoadLogo);
            if (!z11 || z10) {
                arrayList.add(versionCode);
            }
        }
        return arrayList;
    }

    public static String getPackageByName(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String lowerCase = str.toLowerCase();
        for (PackageInfo packageInfo : context.getPackageManager().getInstalledPackages(0)) {
            String string = context.getPackageManager().getApplicationLabel(packageInfo.applicationInfo).toString();
            if (string.equalsIgnoreCase(lowerCase) || string.toLowerCase().contains(lowerCase)) {
                return packageInfo.packageName;
            }
        }
        return "";
    }

    public static float[] getScreenResolution(Context context) {
        if (context == null) {
            return null;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return new float[]{displayMetrics.widthPixels, displayMetrics.heightPixels, displayMetrics.density};
    }

    public static String getSystemModel() {
        return Build.MODEL;
    }

    public static String getSystemVersion() {
        return Build.VERSION.RELEASE;
    }

    public static String getVersioName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return "default_version_name";
        }
    }

    public static int getVersion(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            return Build.VERSION.SDK_INT >= 28 ? (int) packageManager.getPackageInfo(context.getPackageName(), 0).getLongVersionCode() : packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    public static boolean isAppInForeground(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return false;
        }
        boolean z10 = false;
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.importance == 100) {
                for (String str : runningAppProcessInfo.pkgList) {
                    if (str.equals(context.getPackageName())) {
                        z10 = true;
                    }
                }
            }
        }
        return z10;
    }

    public static boolean isCanDrawOverlays(Context context) {
        return Settings.canDrawOverlays(context);
    }

    public static boolean isTextEmpty(CharSequence charSequence) {
        return charSequence != null && isTextEmpty(charSequence.toString());
    }

    public static void moveAppToFront(Context context) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningTasks = activityManager.getRunningTasks(100)) == null) {
            return;
        }
        for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
            if (runningTaskInfo.topActivity != null && runningTaskInfo.topActivity.getPackageName().equals(context.getPackageName())) {
                activityManager.moveTaskToFront(runningTaskInfo.id, 2);
                return;
            }
        }
    }

    public static String readContactPhoneByName(Context context, String str) {
        int columnIndex;
        String string = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext() && (columnIndex = cursorQuery.getColumnIndex(C11807bt.f67111s)) >= 0) {
                        if (cursorQuery.getString(columnIndex).toUpperCase().contains(str)) {
                            int columnIndex2 = cursorQuery.getColumnIndex("data1");
                            if (columnIndex2 < 0) {
                                break;
                            }
                            string = cursorQuery.getString(columnIndex2);
                            if (!TextUtils.isEmpty(string)) {
                                break;
                            }
                        }
                    }
                }
                return string;
            } catch (Exception e10) {
                e10.printStackTrace();
                return string;
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    public static void restartApp(Context context) {
        ((AlarmManager) context.getApplicationContext().getSystemService("alarm")).set(1, System.currentTimeMillis() + 1000, PendingIntent.getActivity(context.getApplicationContext(), 0, context.getApplicationContext().getPackageManager().getLaunchIntentForPackage(context.getApplicationContext().getPackageName()), Build.VERSION.SDK_INT >= 31 ? 1107296256 : MemoryConstants.f12967GB));
    }

    public static void setImmersiveStateBar(Window window, boolean z10) {
        if (window != null) {
            window.addFlags(201326592);
            window.getDecorView().setSystemUiVisibility(1280);
            window.clearFlags(201326592);
            window.setStatusBarColor(0);
            if (z10) {
                String str = Build.BRAND;
                if (!TextUtils.isEmpty(str)) {
                    if (str.contains("Meizu") || str.contains("meizu")) {
                        if (FlymeSetStatusBarLightMode(window, true)) {
                            return;
                        }
                    } else if ((str.contains("Xiaomi") || str.contains("xiaomi")) && MIUISetStatusBarLightMode(window, true)) {
                        return;
                    }
                }
                window.getDecorView().setSystemUiVisibility(BmLocated.HALF_RIGHT_TOP);
            }
        }
    }

    public static boolean startAppByName(Context context, String str, boolean z10, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        for (PackageInfo packageInfo : packageManager.getInstalledPackages(8192)) {
            String string = packageInfo.applicationInfo.loadLabel(packageManager).toString();
            if (str.equals(string)) {
                return startAppByPackage(context, packageInfo.packageName);
            }
            if (z10 && str.equalsIgnoreCase(string)) {
                return startAppByPackage(context, packageInfo.packageName);
            }
            if (z11 && string.contains(str)) {
                return startAppByPackage(context, packageInfo.packageName);
            }
            if (z10 && z11 && string.toUpperCase().contains(str.toUpperCase())) {
                return startAppByPackage(context, packageInfo.packageName);
            }
            Logcat.m61902i(TAG, string + SystemInfoUtil.COLON + packageInfo.packageName);
        }
        return false;
    }

    public static boolean startAppByPackage(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return false;
        }
        context.startActivity(launchIntentForPackage);
        return true;
    }

    public static <T> T checkNotNull(T t10) {
        t10.getClass();
        return t10;
    }

    public static boolean isTextEmpty(String str) {
        return str == null || str.length() == 0;
    }
}
