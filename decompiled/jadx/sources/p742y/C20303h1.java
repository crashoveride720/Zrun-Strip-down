package p742y;

import android.util.Log;

/* JADX INFO: renamed from: y.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class C20303h1 {

    /* JADX INFO: renamed from: a */
    public static int f100144a = 3;

    /* JADX INFO: renamed from: a */
    public static void m95784a(String str, String str2) {
        String strM95794k = m95794k(str);
        if (m95790g(strM95794k, 3)) {
            Log.d(strM95794k, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m95785b(String str, String str2, Throwable th2) {
        String strM95794k = m95794k(str);
        if (m95790g(strM95794k, 3)) {
            Log.d(strM95794k, str2, th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m95786c(String str, String str2) {
        String strM95794k = m95794k(str);
        if (m95790g(strM95794k, 6)) {
            Log.e(strM95794k, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m95787d(String str, String str2, Throwable th2) {
        String strM95794k = m95794k(str);
        if (m95790g(strM95794k, 6)) {
            Log.e(strM95794k, str2, th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m95788e(String str, String str2) {
        String strM95794k = m95794k(str);
        if (m95790g(strM95794k, 4)) {
            Log.i(strM95794k, str2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m95789f(String str) {
        return m95790g(m95794k(str), 3);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m95790g(String str, int i10) {
        return f100144a <= i10 || Log.isLoggable(str, i10);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m95791h(String str) {
        return m95790g(m95794k(str), 2);
    }

    /* JADX INFO: renamed from: i */
    public static void m95792i() {
        f100144a = 3;
    }

    /* JADX INFO: renamed from: j */
    public static void m95793j(int i10) {
        f100144a = i10;
    }

    /* JADX INFO: renamed from: k */
    public static String m95794k(String str) {
        return str;
    }

    /* JADX INFO: renamed from: l */
    public static void m95795l(String str, String str2) {
        String strM95794k = m95794k(str);
        if (m95790g(strM95794k, 5)) {
            Log.w(strM95794k, str2);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m95796m(String str, String str2, Throwable th2) {
        String strM95794k = m95794k(str);
        if (m95790g(strM95794k, 5)) {
            Log.w(strM95794k, str2, th2);
        }
    }
}
