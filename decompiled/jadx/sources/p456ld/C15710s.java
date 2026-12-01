package p456ld;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: ld.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C15710s {

    /* JADX INFO: renamed from: a */
    public static int f83869a = 0;

    /* JADX INFO: renamed from: b */
    public static boolean f83870b = true;

    /* JADX INFO: renamed from: a */
    public static String m80709a(String str, Throwable th2) {
        String strM80713e = m80713e(th2);
        if (TextUtils.isEmpty(strM80713e)) {
            return str;
        }
        String strValueOf = String.valueOf(str);
        String strReplace = strM80713e.replace("\n", "\n  ");
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 4 + String.valueOf(strReplace).length());
        sb2.append(strValueOf);
        sb2.append("\n  ");
        sb2.append(strReplace);
        sb2.append('\n');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static void m80710b(String str, String str2) {
        if (f83869a == 0) {
            Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m80711c(String str, String str2) {
        if (f83869a <= 3) {
            Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m80712d(String str, String str2, Throwable th2) {
        m80711c(str, m80709a(str2, th2));
    }

    /* JADX INFO: renamed from: e */
    public static String m80713e(Throwable th2) {
        if (th2 == null) {
            return null;
        }
        if (m80716h(th2)) {
            return "UnknownHostException (no network)";
        }
        return !f83870b ? th2.getMessage() : Log.getStackTraceString(th2).trim().replace("\t", "    ");
    }

    /* JADX INFO: renamed from: f */
    public static void m80714f(String str, String str2) {
        if (f83869a <= 1) {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m80715g(String str, String str2, Throwable th2) {
        m80714f(str, m80709a(str2, th2));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m80716h(Throwable th2) {
        while (th2 != null) {
            if (th2 instanceof UnknownHostException) {
                return true;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static void m80717i(String str, String str2) {
        if (f83869a <= 2) {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m80718j(String str, String str2, Throwable th2) {
        m80717i(str, m80709a(str2, th2));
    }
}
