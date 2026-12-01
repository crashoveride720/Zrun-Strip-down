package p642ti;

import android.os.Build;
import android.text.TextUtils;
import dj.C13127m;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: ti.c */
/* JADX INFO: loaded from: classes2.dex */
public class C18891c {

    /* JADX INFO: renamed from: a */
    public static Integer f96018a;

    /* JADX INFO: renamed from: a */
    public static int m91838a() {
        String str = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || !str.contains("Flyme")) {
            return 0;
        }
        return C13127m.m70573f(str.replaceAll("Flyme", "").replaceAll("OS", "").replaceAll(" ", "").substring(0, 1));
    }

    /* JADX INFO: renamed from: b */
    public static int m91839b() {
        Integer num = f96018a;
        if (num != null) {
            return num.intValue();
        }
        if (m91844g()) {
            Integer num2 = 1;
            f96018a = num2;
            return num2.intValue();
        }
        if (m91843f()) {
            Integer num3 = 2;
            f96018a = num3;
            return num3.intValue();
        }
        if (m91842e()) {
            Integer num4 = 3;
            f96018a = num4;
            return num4.intValue();
        }
        Integer num5 = 4;
        f96018a = num5;
        return num5.intValue();
    }

    /* JADX INFO: renamed from: c */
    public static int m91840c() throws Throwable {
        String strM91841d = m91841d("ro.miui.ui.version.code");
        if (!TextUtils.isEmpty(strM91841d)) {
            try {
                return Integer.parseInt(strM91841d);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static String m91841d(String str) throws Throwable {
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
    public static boolean m91842e() {
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m91843f() {
        return m91838a() >= 4;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m91844g() throws Throwable {
        String strM91841d = m91841d("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(strM91841d)) {
            return false;
        }
        try {
            return Integer.parseInt(strM91841d) >= 4;
        } catch (Exception unused) {
            return false;
        }
    }
}
