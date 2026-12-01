package fk;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: fk.c */
/* JADX INFO: loaded from: classes5.dex */
public class C13734c {

    /* JADX INFO: renamed from: a */
    public static Integer f76587a;

    /* JADX INFO: renamed from: a */
    public static int m73133a() {
        String str = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || !str.contains("Flyme")) {
            return 0;
        }
        return m73140h(str.replaceAll("Flyme", "").replaceAll("OS", "").replaceAll(" ", "").substring(0, 1));
    }

    /* JADX INFO: renamed from: b */
    public static int m73134b() {
        Integer num = f76587a;
        if (num != null) {
            return num.intValue();
        }
        if (m73139g()) {
            Integer num2 = 1;
            f76587a = num2;
            return num2.intValue();
        }
        if (m73138f()) {
            Integer num3 = 2;
            f76587a = num3;
            return num3.intValue();
        }
        if (m73137e()) {
            Integer num4 = 3;
            f76587a = num4;
            return num4.intValue();
        }
        Integer num5 = 4;
        f76587a = num5;
        return num5.intValue();
    }

    /* JADX INFO: renamed from: c */
    public static int m73135c() throws Throwable {
        String strM73136d = m73136d("ro.miui.ui.version.code");
        if (!TextUtils.isEmpty(strM73136d)) {
            try {
                return Integer.parseInt(strM73136d);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static String m73136d(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return line;
            } catch (IOException unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m73137e() {
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m73138f() {
        return m73133a() >= 4;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m73139g() throws Throwable {
        String strM73136d = m73136d("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(strM73136d)) {
            return false;
        }
        try {
            return Integer.parseInt(strM73136d) >= 4;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m73140h(String str) {
        if (Pattern.compile("^[-\\+]?[\\d]+$").matcher(str).matches()) {
            return Integer.valueOf(str).intValue();
        }
        return 0;
    }
}
