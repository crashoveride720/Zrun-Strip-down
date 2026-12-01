package com.artillery.ctc;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

/* JADX INFO: renamed from: com.artillery.ctc.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2703d {

    /* JADX INFO: renamed from: a */
    public static final String[] f12223a = {"huawei"};

    /* JADX INFO: renamed from: b */
    public static final String[] f12224b = {"vivo"};

    /* JADX INFO: renamed from: c */
    public static final String[] f12225c = {"xiaomi"};

    /* JADX INFO: renamed from: d */
    public static final String[] f12226d = {"oppo"};

    /* JADX INFO: renamed from: e */
    public static final String[] f12227e = {"leeco", "letv"};

    /* JADX INFO: renamed from: f */
    public static final String[] f12228f = {"360", "qiku"};

    /* JADX INFO: renamed from: g */
    public static final String[] f12229g = {"zte"};

    /* JADX INFO: renamed from: h */
    public static final String[] f12230h = {"oneplus"};

    /* JADX INFO: renamed from: i */
    public static final String[] f12231i = {"nubia"};

    /* JADX INFO: renamed from: j */
    public static final String[] f12232j = {"coolpad", "yulong"};

    /* JADX INFO: renamed from: k */
    public static final String[] f12233k = {"lg", "lge"};

    /* JADX INFO: renamed from: l */
    public static final String[] f12234l = {"google"};

    /* JADX INFO: renamed from: m */
    public static final String[] f12235m = {"samsung"};

    /* JADX INFO: renamed from: n */
    public static final String[] f12236n = {"meizu"};

    /* JADX INFO: renamed from: o */
    public static final String[] f12237o = {"lenovo"};

    /* JADX INFO: renamed from: p */
    public static final String[] f12238p = {"smartisan", "deltainno"};

    /* JADX INFO: renamed from: q */
    public static final String[] f12239q = {"htc"};

    /* JADX INFO: renamed from: r */
    public static final String[] f12240r = {"sony"};

    /* JADX INFO: renamed from: s */
    public static final String[] f12241s = {"gionee", "amigo"};

    /* JADX INFO: renamed from: t */
    public static final String[] f12242t = {"motorola"};

    /* JADX INFO: renamed from: u */
    public static a f12243u;

    /* JADX INFO: renamed from: com.artillery.ctc.d$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f12244a;

        /* JADX INFO: renamed from: b */
        public String f12245b;

        public String toString() {
            return "RomInfo{name=" + this.f12244a + ", version=" + this.f12245b + "}";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m11128a() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : NetworkUtil.NETWORK_CLASS_UNKNOWN;
        } catch (Throwable unused) {
            return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m11129b(String str) {
        String strM11132e = !TextUtils.isEmpty(str) ? m11132e(str) : "";
        if (TextUtils.isEmpty(strM11132e) || strM11132e.equals(NetworkUtil.NETWORK_CLASS_UNKNOWN)) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    strM11132e = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(strM11132e) ? NetworkUtil.NETWORK_CLASS_UNKNOWN : strM11132e;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m11130c(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static String m11131d() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : NetworkUtil.NETWORK_CLASS_UNKNOWN;
        } catch (Throwable unused) {
            return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m11132e(String str) throws Throwable {
        String strM11135h = m11135h(str);
        if (!TextUtils.isEmpty(strM11135h)) {
            return strM11135h;
        }
        String strM11136i = m11136i(str);
        return (TextUtils.isEmpty(strM11136i) && Build.VERSION.SDK_INT < 28) ? m11134g(str) : strM11136i;
    }

    /* JADX INFO: renamed from: f */
    public static a m11133f() {
        a aVar = f12243u;
        if (aVar != null) {
            return aVar;
        }
        f12243u = new a();
        String strM11128a = m11128a();
        String strM11131d = m11131d();
        String[] strArr = f12223a;
        if (m11130c(strM11128a, strM11131d, strArr)) {
            f12243u.f12244a = strArr[0];
            String strM11129b = m11129b("ro.build.version.emui");
            String[] strArrSplit = strM11129b.split(JNISearchConst.LAYER_ID_DIVIDER);
            if (strArrSplit.length > 1) {
                f12243u.f12245b = strArrSplit[1];
            } else {
                f12243u.f12245b = strM11129b;
            }
            return f12243u;
        }
        String[] strArr2 = f12224b;
        if (m11130c(strM11128a, strM11131d, strArr2)) {
            f12243u.f12244a = strArr2[0];
            f12243u.f12245b = m11129b("ro.vivo.os.build.display.id");
            return f12243u;
        }
        String[] strArr3 = f12225c;
        if (m11130c(strM11128a, strM11131d, strArr3)) {
            f12243u.f12244a = strArr3[0];
            f12243u.f12245b = m11129b("ro.build.version.incremental");
            return f12243u;
        }
        String[] strArr4 = f12226d;
        if (m11130c(strM11128a, strM11131d, strArr4)) {
            f12243u.f12244a = strArr4[0];
            f12243u.f12245b = m11129b("ro.build.version.opporom");
            return f12243u;
        }
        String[] strArr5 = f12227e;
        if (m11130c(strM11128a, strM11131d, strArr5)) {
            f12243u.f12244a = strArr5[0];
            f12243u.f12245b = m11129b("ro.letv.release.version");
            return f12243u;
        }
        String[] strArr6 = f12228f;
        if (m11130c(strM11128a, strM11131d, strArr6)) {
            f12243u.f12244a = strArr6[0];
            f12243u.f12245b = m11129b("ro.build.uiversion");
            return f12243u;
        }
        String[] strArr7 = f12229g;
        if (m11130c(strM11128a, strM11131d, strArr7)) {
            f12243u.f12244a = strArr7[0];
            f12243u.f12245b = m11129b("ro.build.MiFavor_version");
            return f12243u;
        }
        String[] strArr8 = f12230h;
        if (m11130c(strM11128a, strM11131d, strArr8)) {
            f12243u.f12244a = strArr8[0];
            f12243u.f12245b = m11129b("ro.rom.version");
            return f12243u;
        }
        String[] strArr9 = f12231i;
        if (m11130c(strM11128a, strM11131d, strArr9)) {
            f12243u.f12244a = strArr9[0];
            f12243u.f12245b = m11129b("ro.build.rom.id");
            return f12243u;
        }
        String[] strArr10 = f12232j;
        if (m11130c(strM11128a, strM11131d, strArr10)) {
            f12243u.f12244a = strArr10[0];
        } else {
            String[] strArr11 = f12233k;
            if (m11130c(strM11128a, strM11131d, strArr11)) {
                f12243u.f12244a = strArr11[0];
            } else {
                String[] strArr12 = f12234l;
                if (m11130c(strM11128a, strM11131d, strArr12)) {
                    f12243u.f12244a = strArr12[0];
                } else {
                    String[] strArr13 = f12235m;
                    if (m11130c(strM11128a, strM11131d, strArr13)) {
                        f12243u.f12244a = strArr13[0];
                    } else {
                        String[] strArr14 = f12236n;
                        if (m11130c(strM11128a, strM11131d, strArr14)) {
                            f12243u.f12244a = strArr14[0];
                        } else {
                            String[] strArr15 = f12237o;
                            if (m11130c(strM11128a, strM11131d, strArr15)) {
                                f12243u.f12244a = strArr15[0];
                            } else {
                                String[] strArr16 = f12238p;
                                if (m11130c(strM11128a, strM11131d, strArr16)) {
                                    f12243u.f12244a = strArr16[0];
                                } else {
                                    String[] strArr17 = f12239q;
                                    if (m11130c(strM11128a, strM11131d, strArr17)) {
                                        f12243u.f12244a = strArr17[0];
                                    } else {
                                        String[] strArr18 = f12240r;
                                        if (m11130c(strM11128a, strM11131d, strArr18)) {
                                            f12243u.f12244a = strArr18[0];
                                        } else {
                                            String[] strArr19 = f12241s;
                                            if (m11130c(strM11128a, strM11131d, strArr19)) {
                                                f12243u.f12244a = strArr19[0];
                                            } else {
                                                String[] strArr20 = f12242t;
                                                if (m11130c(strM11128a, strM11131d, strArr20)) {
                                                    f12243u.f12244a = strArr20[0];
                                                } else {
                                                    f12243u.f12244a = strM11131d;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        f12243u.f12245b = m11129b("");
        return f12243u;
    }

    /* JADX INFO: renamed from: g */
    public static String m11134g(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m11135h(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                try {
                    String line = bufferedReader2.readLine();
                    if (line != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused) {
                        }
                        return line;
                    }
                    bufferedReader2.close();
                    return "";
                } catch (IOException unused2) {
                    bufferedReader = bufferedReader2;
                    if (bufferedReader == null) {
                        return "";
                    }
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused4) {
                return "";
            }
        } catch (IOException unused5) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m11136i(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }
}
