package com.umeng.analytics.pro;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.umeng.analytics.pro.br */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class C11805br {

    /* JADX INFO: renamed from: a */
    private static final String f66986a = "ro.build.version.emui";

    /* JADX INFO: renamed from: b */
    private static final String f66987b = "hw_sc.build.platform.version";

    /* JADX INFO: renamed from: a */
    public static boolean m64696a() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return !TextUtils.isEmpty((String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.build.flyme.version", ""));
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m64697b() {
        return m64699d() && !m64702g();
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static boolean m64698c() {
        return m64699d() && m64702g();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m64699d() {
        return Build.MANUFACTURER.equalsIgnoreCase("HONOR");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m64700e() {
        String str = Build.BRAND;
        if (!str.equalsIgnoreCase("huawei") && !str.equalsIgnoreCase("honor") && !str.equalsIgnoreCase("华为")) {
            String strM64695a = m64695a(f66986a);
            String strM64695a2 = m64695a(f66987b);
            if (TextUtils.isEmpty(strM64695a) && TextUtils.isEmpty(strM64695a2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m64701f() {
        return !TextUtils.isEmpty(m64695a("ro.coolos.version"));
    }

    /* JADX INFO: renamed from: g */
    private static boolean m64702g() {
        return !TextUtils.isEmpty(m64695a(f66986a));
    }

    /* JADX INFO: renamed from: a */
    private static String m64695a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
        } catch (Throwable unused) {
            return "";
        }
    }
}
