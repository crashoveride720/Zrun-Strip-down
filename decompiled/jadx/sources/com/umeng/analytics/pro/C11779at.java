package com.umeng.analytics.pro;

import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.AnalyticsConstants;

/* JADX INFO: renamed from: com.umeng.analytics.pro.at */
/* JADX INFO: loaded from: classes3.dex */
public class C11779at {

    /* JADX INFO: renamed from: a */
    private static String f66851a = "";

    /* JADX INFO: renamed from: b */
    private static String f66852b = "";

    /* JADX INFO: renamed from: c */
    private static final String f66853c = "hw_sc.build.platform.version";

    /* JADX INFO: renamed from: d */
    private static final String f66854d = "ro.build.version.emui";

    /* JADX INFO: renamed from: e */
    private static final String f66855e = "ro.build.version.magic";

    /* JADX INFO: renamed from: f */
    private static final String f66856f = "ro.miui.ui.version.name";

    /* JADX INFO: renamed from: g */
    private static final String f66857g = "ro.build.version.opporom";

    /* JADX INFO: renamed from: h */
    private static final String f66858h = "ro.vivo.os.name";

    /* JADX INFO: renamed from: i */
    private static final String f66859i = "ro.vivo.os.version";

    /* JADX INFO: renamed from: j */
    private static final String f66860j = "ro.build.version.oplusrom";

    /* JADX INFO: renamed from: k */
    private static final String f66861k = "ro.rom.version";

    /* JADX INFO: renamed from: a */
    private static boolean m64607a() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m64608b(String str) {
        if (TextUtils.isEmpty(f66851a)) {
            m64611e(str);
        }
        return f66852b;
    }

    /* JADX INFO: renamed from: c */
    public static String m64609c(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll(" ", "").toUpperCase();
    }

    /* JADX INFO: renamed from: d */
    private static String m64610d(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (r5.equals("XIAOMI") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c4, code lost:
    
        if (r5.equals("REALME") != false) goto L46;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m64611e(String str) {
        try {
            String strM64609c = m64609c(str);
            switch (strM64609c.hashCode()) {
                case -1881642058:
                    break;
                case -1706170181:
                    break;
                case -602397472:
                    if (strM64609c.equals("ONEPLUS")) {
                        f66851a = "HydrogenOS";
                        String strM64610d = m64610d(f66861k);
                        if (TextUtils.isEmpty(strM64610d)) {
                            f66851a = "ColorOS";
                            strM64610d = m64610d(f66860j);
                        }
                        f66852b = strM64610d;
                    }
                    f66851a = AnalyticsConstants.SDK_TYPE;
                    f66852b = Build.VERSION.RELEASE;
                    break;
                case 2432928:
                    if (strM64609c.equals("OPPO")) {
                        f66851a = "ColorOS";
                        f66852b = m64610d(f66857g);
                    }
                    f66851a = AnalyticsConstants.SDK_TYPE;
                    f66852b = Build.VERSION.RELEASE;
                    break;
                case 2634924:
                    if (strM64609c.equals("VIVO")) {
                        f66851a = "Funtouch";
                        f66852b = m64610d(f66859i);
                    }
                    f66851a = AnalyticsConstants.SDK_TYPE;
                    f66852b = Build.VERSION.RELEASE;
                    break;
                case 68924490:
                    if (strM64609c.equals("HONOR")) {
                        if (!TextUtils.isEmpty(m64610d(f66855e))) {
                            f66851a = "MagicUI";
                            f66852b = m64610d(f66855e);
                        } else {
                            f66851a = "EMUI";
                            f66852b = m64610d(f66854d);
                        }
                    }
                    f66851a = AnalyticsConstants.SDK_TYPE;
                    f66852b = Build.VERSION.RELEASE;
                    break;
                case 77852109:
                    if (strM64609c.equals("REDMI")) {
                        f66851a = "MIUI";
                        f66852b = m64610d(f66856f);
                    }
                    f66851a = AnalyticsConstants.SDK_TYPE;
                    f66852b = Build.VERSION.RELEASE;
                    break;
                case 2141820391:
                    if (strM64609c.equals("HUAWEI")) {
                        if (!m64607a()) {
                            f66851a = "EMUI";
                            f66852b = m64610d(f66854d);
                        } else {
                            f66852b = m64610d(f66853c);
                            f66851a = "HarmonyOS";
                        }
                    }
                    f66851a = AnalyticsConstants.SDK_TYPE;
                    f66852b = Build.VERSION.RELEASE;
                    break;
                default:
                    f66851a = AnalyticsConstants.SDK_TYPE;
                    f66852b = Build.VERSION.RELEASE;
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m64606a(String str) {
        if (TextUtils.isEmpty(f66851a)) {
            m64611e(str);
        }
        return f66851a;
    }
}
