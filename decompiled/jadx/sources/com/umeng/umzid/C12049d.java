package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.umeng.umzid.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12049d {

    /* JADX INFO: renamed from: a */
    public static String[] f68771a = {"com.bly.dkplat", "com.by.chaos", "com.lbe.parallel", "com.excelliance.dualaid", "com.excelliance.multiaccounts", "com.lody.virtual", "com.qihoo.magic"};

    /* JADX INFO: renamed from: a */
    public static String m66076a(Context context) {
        try {
            String str = DeviceConfig.UNKNOW;
            Method declaredMethod = DeviceConfig.class.getDeclaredMethod("getAndroidId", Context.class);
            if (declaredMethod == null) {
                return "";
            }
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(DeviceConfig.class, context);
            return (objInvoke == null || !(objInvoke instanceof String)) ? "" : (String) objInvoke;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66081b(Context context, String str) {
        SharedPreferences sharedPreferencesM66071a;
        SharedPreferences.Editor editorEdit;
        String strM66080b = m66080b(str);
        if (context == null || strM66080b == null || TextUtils.isEmpty(strM66080b) || (sharedPreferencesM66071a = C12046a.m66071a(context)) == null || (editorEdit = sharedPreferencesM66071a.edit()) == null) {
            return;
        }
        editorEdit.putString("oaid", strM66080b).commit();
    }

    /* JADX INFO: renamed from: c */
    public static void m66083c(Context context, String str) {
        SharedPreferences sharedPreferencesM66071a;
        SharedPreferences.Editor editorEdit;
        if (context == null || TextUtils.isEmpty(str) || (sharedPreferencesM66071a = C12046a.m66071a(context)) == null || (editorEdit = sharedPreferencesM66071a.edit()) == null) {
            return;
        }
        editorEdit.putString("resetToken", str).commit();
    }

    /* JADX INFO: renamed from: d */
    public static void m66086d(Context context, String str) {
        SharedPreferences sharedPreferencesM66071a;
        SharedPreferences.Editor editorEdit;
        if (context == null || TextUtils.isEmpty(str) || (sharedPreferencesM66071a = C12046a.m66071a(context)) == null || (editorEdit = sharedPreferencesM66071a.edit()) == null) {
            return;
        }
        editorEdit.putString("uabc", str).commit();
    }

    /* JADX INFO: renamed from: e */
    public static String m66087e(Context context) {
        try {
            String str = DeviceConfig.UNKNOW;
            Method declaredMethod = DeviceConfig.class.getDeclaredMethod("getMac", Context.class);
            if (declaredMethod == null) {
                return "";
            }
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(DeviceConfig.class, context);
            return (objInvoke == null || !(objInvoke instanceof String)) ? "" : (String) objInvoke;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m66089f(Context context) {
        try {
            String str = DeviceConfig.UNKNOW;
            Method declaredMethod = DeviceConfig.class.getDeclaredMethod("getOaid", Context.class);
            if (declaredMethod == null) {
                return "";
            }
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(DeviceConfig.class, context);
            return (objInvoke == null || !(objInvoke instanceof String)) ? "" : (String) objInvoke;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m66091g(Context context) {
        try {
            String path = context.getFilesDir().getPath();
            for (String str : f68771a) {
                if (path.contains(str)) {
                    return true;
                }
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
            } catch (Throwable th3) {
                th3.printStackTrace();
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m66092h(Context context) {
        try {
            String str = UMUtils.UNKNOW;
            Method declaredMethod = UMUtils.class.getDeclaredMethod("isMainProgress", Context.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return ((Boolean) declaredMethod.invoke(UMUtils.class, context)).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m66093i(Context context) {
        NetworkInfo networkInfo;
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(17)) == null) {
                return false;
            }
            return networkInfo.isConnected();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m66094j(Context context) {
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = "-1";
            }
            return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? false : true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m66082c(Context context) {
        SharedPreferences sharedPreferencesM66071a;
        return (context == null || (sharedPreferencesM66071a = C12046a.m66071a(context)) == null) ? "" : sharedPreferencesM66071a.getString("uabc", "");
    }

    /* JADX INFO: renamed from: d */
    public static String m66085d(Context context) {
        SharedPreferences sharedPreferencesM66071a;
        if (context == null || (sharedPreferencesM66071a = C12046a.m66071a(context)) == null) {
            return null;
        }
        return sharedPreferencesM66071a.getString("aaid", null);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m66084c(String str) {
        return !TextUtils.isEmpty(str) && str.equals(m66080b(m66077a(str)));
    }

    /* JADX INFO: renamed from: b */
    public static String m66080b(String str) {
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 2);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m66079b(Context context) {
        SharedPreferences sharedPreferencesM66071a;
        if (context == null || (sharedPreferencesM66071a = C12046a.m66071a(context)) == null) {
            return "";
        }
        String string = sharedPreferencesM66071a.getString("inputDomain", "");
        return m66084c(string) ? m66077a(string) : string;
    }

    /* JADX INFO: renamed from: a */
    public static String m66077a(String str) {
        try {
            return new String(Base64.decode(str.getBytes("UTF-8"), 2));
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m66088e(Context context, String str) {
        SharedPreferences sharedPreferencesM66071a;
        SharedPreferences.Editor editorEdit;
        if (context == null || str == null || TextUtils.isEmpty(str) || (sharedPreferencesM66071a = C12046a.m66071a(context)) == null || (editorEdit = sharedPreferencesM66071a.edit()) == null) {
            return;
        }
        editorEdit.putString("aaid", str).commit();
    }

    /* JADX INFO: renamed from: f */
    public static void m66090f(Context context, String str) {
        SharedPreferences sharedPreferencesM66071a;
        SharedPreferences.Editor editorEdit;
        if (context == null || str == null || TextUtils.isEmpty(str) || (sharedPreferencesM66071a = C12046a.m66071a(context)) == null || (editorEdit = sharedPreferencesM66071a.edit()) == null) {
            return;
        }
        editorEdit.putString("zdata", str).commit();
    }

    /* JADX INFO: renamed from: a */
    public static void m66078a(Context context, String str) {
        SharedPreferences sharedPreferencesM66071a;
        SharedPreferences.Editor editorEdit;
        String strM66080b = m66080b(str);
        if (context == null || strM66080b == null || TextUtils.isEmpty(strM66080b) || (sharedPreferencesM66071a = C12046a.m66071a(context)) == null || (editorEdit = sharedPreferencesM66071a.edit()) == null) {
            return;
        }
        editorEdit.putString("mac", strM66080b).commit();
    }
}
