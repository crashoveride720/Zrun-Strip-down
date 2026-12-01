package com.blankj.utilcode.util;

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

/* JADX INFO: renamed from: com.blankj.utilcode.util.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C8195g {

    /* JADX INFO: renamed from: a */
    public static final String[] f39693a = {"huawei"};

    /* JADX INFO: renamed from: b */
    public static final String[] f39694b = {"vivo"};

    /* JADX INFO: renamed from: c */
    public static final String[] f39695c = {"xiaomi"};

    /* JADX INFO: renamed from: d */
    public static final String[] f39696d = {"oppo"};

    /* JADX INFO: renamed from: e */
    public static final String[] f39697e = {"leeco", "letv"};

    /* JADX INFO: renamed from: f */
    public static final String[] f39698f = {"360", "qiku"};

    /* JADX INFO: renamed from: g */
    public static final String[] f39699g = {"zte"};

    /* JADX INFO: renamed from: h */
    public static final String[] f39700h = {"oneplus"};

    /* JADX INFO: renamed from: i */
    public static final String[] f39701i = {"nubia"};

    /* JADX INFO: renamed from: j */
    public static final String[] f39702j = {"coolpad", "yulong"};

    /* JADX INFO: renamed from: k */
    public static final String[] f39703k = {"lg", "lge"};

    /* JADX INFO: renamed from: l */
    public static final String[] f39704l = {"google"};

    /* JADX INFO: renamed from: m */
    public static final String[] f39705m = {"samsung"};

    /* JADX INFO: renamed from: n */
    public static final String[] f39706n = {"meizu"};

    /* JADX INFO: renamed from: o */
    public static final String[] f39707o = {"lenovo"};

    /* JADX INFO: renamed from: p */
    public static final String[] f39708p = {"smartisan", "deltainno"};

    /* JADX INFO: renamed from: q */
    public static final String[] f39709q = {"htc"};

    /* JADX INFO: renamed from: r */
    public static final String[] f39710r = {"sony"};

    /* JADX INFO: renamed from: s */
    public static final String[] f39711s = {"gionee", "amigo"};

    /* JADX INFO: renamed from: t */
    public static final String[] f39712t = {"motorola"};

    /* JADX INFO: renamed from: u */
    public static a f39713u = null;

    /* JADX INFO: renamed from: com.blankj.utilcode.util.g$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f39714a;

        /* JADX INFO: renamed from: b */
        public String f39715b;

        public String toString() {
            return "RomInfo{name=" + this.f39714a + ", version=" + this.f39715b + "}";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m43458a() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : NetworkUtil.NETWORK_CLASS_UNKNOWN;
        } catch (Throwable unused) {
            return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m43459b() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : NetworkUtil.NETWORK_CLASS_UNKNOWN;
        } catch (Throwable unused) {
            return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: c */
    public static a m43460c() {
        a aVar = f39713u;
        if (aVar != null) {
            return aVar;
        }
        f39713u = new a();
        String strM43458a = m43458a();
        String strM43459b = m43459b();
        String[] strArr = f39693a;
        if (m43466i(strM43458a, strM43459b, strArr)) {
            f39713u.f39714a = strArr[0];
            String strM43461d = m43461d("ro.build.version.emui");
            String[] strArrSplit = strM43461d.split(JNISearchConst.LAYER_ID_DIVIDER);
            if (strArrSplit.length > 1) {
                f39713u.f39715b = strArrSplit[1];
            } else {
                f39713u.f39715b = strM43461d;
            }
            return f39713u;
        }
        String[] strArr2 = f39694b;
        if (m43466i(strM43458a, strM43459b, strArr2)) {
            f39713u.f39714a = strArr2[0];
            f39713u.f39715b = m43461d("ro.vivo.os.build.display.id");
            return f39713u;
        }
        String[] strArr3 = f39695c;
        if (m43466i(strM43458a, strM43459b, strArr3)) {
            f39713u.f39714a = strArr3[0];
            f39713u.f39715b = m43461d("ro.build.version.incremental");
            return f39713u;
        }
        String[] strArr4 = f39696d;
        if (m43466i(strM43458a, strM43459b, strArr4)) {
            f39713u.f39714a = strArr4[0];
            f39713u.f39715b = m43461d("ro.build.version.opporom");
            return f39713u;
        }
        String[] strArr5 = f39697e;
        if (m43466i(strM43458a, strM43459b, strArr5)) {
            f39713u.f39714a = strArr5[0];
            f39713u.f39715b = m43461d("ro.letv.release.version");
            return f39713u;
        }
        String[] strArr6 = f39698f;
        if (m43466i(strM43458a, strM43459b, strArr6)) {
            f39713u.f39714a = strArr6[0];
            f39713u.f39715b = m43461d("ro.build.uiversion");
            return f39713u;
        }
        String[] strArr7 = f39699g;
        if (m43466i(strM43458a, strM43459b, strArr7)) {
            f39713u.f39714a = strArr7[0];
            f39713u.f39715b = m43461d("ro.build.MiFavor_version");
            return f39713u;
        }
        String[] strArr8 = f39700h;
        if (m43466i(strM43458a, strM43459b, strArr8)) {
            f39713u.f39714a = strArr8[0];
            f39713u.f39715b = m43461d("ro.rom.version");
            return f39713u;
        }
        String[] strArr9 = f39701i;
        if (m43466i(strM43458a, strM43459b, strArr9)) {
            f39713u.f39714a = strArr9[0];
            f39713u.f39715b = m43461d("ro.build.rom.id");
            return f39713u;
        }
        String[] strArr10 = f39702j;
        if (m43466i(strM43458a, strM43459b, strArr10)) {
            f39713u.f39714a = strArr10[0];
        } else {
            String[] strArr11 = f39703k;
            if (m43466i(strM43458a, strM43459b, strArr11)) {
                f39713u.f39714a = strArr11[0];
            } else {
                String[] strArr12 = f39704l;
                if (m43466i(strM43458a, strM43459b, strArr12)) {
                    f39713u.f39714a = strArr12[0];
                } else {
                    String[] strArr13 = f39705m;
                    if (m43466i(strM43458a, strM43459b, strArr13)) {
                        f39713u.f39714a = strArr13[0];
                    } else {
                        String[] strArr14 = f39706n;
                        if (m43466i(strM43458a, strM43459b, strArr14)) {
                            f39713u.f39714a = strArr14[0];
                        } else {
                            String[] strArr15 = f39707o;
                            if (m43466i(strM43458a, strM43459b, strArr15)) {
                                f39713u.f39714a = strArr15[0];
                            } else {
                                String[] strArr16 = f39708p;
                                if (m43466i(strM43458a, strM43459b, strArr16)) {
                                    f39713u.f39714a = strArr16[0];
                                } else {
                                    String[] strArr17 = f39709q;
                                    if (m43466i(strM43458a, strM43459b, strArr17)) {
                                        f39713u.f39714a = strArr17[0];
                                    } else {
                                        String[] strArr18 = f39710r;
                                        if (m43466i(strM43458a, strM43459b, strArr18)) {
                                            f39713u.f39714a = strArr18[0];
                                        } else {
                                            String[] strArr19 = f39711s;
                                            if (m43466i(strM43458a, strM43459b, strArr19)) {
                                                f39713u.f39714a = strArr19[0];
                                            } else {
                                                String[] strArr20 = f39712t;
                                                if (m43466i(strM43458a, strM43459b, strArr20)) {
                                                    f39713u.f39714a = strArr20[0];
                                                } else {
                                                    f39713u.f39714a = strM43459b;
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
        f39713u.f39715b = m43461d("");
        return f39713u;
    }

    /* JADX INFO: renamed from: d */
    public static String m43461d(String str) {
        String strM43462e = !TextUtils.isEmpty(str) ? m43462e(str) : "";
        if (TextUtils.isEmpty(strM43462e) || strM43462e.equals(NetworkUtil.NETWORK_CLASS_UNKNOWN)) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    strM43462e = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(strM43462e) ? NetworkUtil.NETWORK_CLASS_UNKNOWN : strM43462e;
    }

    /* JADX INFO: renamed from: e */
    public static String m43462e(String str) throws Throwable {
        String strM43464g = m43464g(str);
        if (!TextUtils.isEmpty(strM43464g)) {
            return strM43464g;
        }
        String strM43465h = m43465h(str);
        return (TextUtils.isEmpty(strM43465h) && Build.VERSION.SDK_INT < 28) ? m43463f(str) : strM43465h;
    }

    /* JADX INFO: renamed from: f */
    public static String m43463f(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m43464g(String str) throws Throwable {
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

    /* JADX INFO: renamed from: h */
    public static String m43465h(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m43466i(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }
}
