package ae;

import android.util.Log;
import com.google.android.gms.internal.ads.w64;

/* JADX INFO: renamed from: ae.o */
/* JADX INFO: loaded from: classes3.dex */
public class C0195o {

    /* JADX INFO: renamed from: a */
    public static final w64 f791a = w64.m57264c(4000);

    /* JADX INFO: renamed from: a */
    public static void m902a(String str) {
        if (m911j(3)) {
            if (str.length() <= 4000) {
                Log.d("Ads", str);
                return;
            }
            boolean z10 = true;
            for (String str2 : f791a.m57267f(str)) {
                if (z10) {
                    Log.d("Ads", str2);
                } else {
                    Log.d("Ads-cont", str2);
                }
                z10 = false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m903b(String str, Throwable th2) {
        if (m911j(3)) {
            Log.d("Ads", str, th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m904c(String str) {
        if (m911j(6)) {
            if (str == null || str.length() <= 4000) {
                Log.e("Ads", str);
                return;
            }
            boolean z10 = true;
            for (String str2 : f791a.m57267f(str)) {
                if (z10) {
                    Log.e("Ads", str2);
                } else {
                    Log.e("Ads-cont", str2);
                }
                z10 = false;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m905d(String str, Throwable th2) {
        if (m911j(6)) {
            Log.e("Ads", str, th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m906e(String str) {
        if (m911j(4)) {
            if (str == null || str.length() <= 4000) {
                Log.i("Ads", str);
                return;
            }
            boolean z10 = true;
            for (String str2 : f791a.m57267f(str)) {
                if (z10) {
                    Log.i("Ads", str2);
                } else {
                    Log.i("Ads-cont", str2);
                }
                z10 = false;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m907f(String str) {
        if (m911j(5)) {
            if (str == null || str.length() <= 4000) {
                Log.w("Ads", str);
                return;
            }
            boolean z10 = true;
            for (String str2 : f791a.m57267f(str)) {
                if (z10) {
                    Log.w("Ads", str2);
                } else {
                    Log.w("Ads-cont", str2);
                }
                z10 = false;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m908g(String str, Throwable th2) {
        if (m911j(5)) {
            Log.w("Ads", str, th2);
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m909h(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length < 4) {
            return str;
        }
        int lineNumber = stackTrace[3].getLineNumber();
        StringBuilder sb2 = new StringBuilder(str.length() + 2 + String.valueOf(lineNumber).length());
        sb2.append(str);
        sb2.append(" @");
        sb2.append(lineNumber);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    public static void m910i(String str, Throwable th2) {
        if (m911j(5)) {
            if (th2 != null) {
                m908g(m909h(str), th2);
            } else {
                m907f(m909h(str));
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m911j(int i10) {
        return i10 >= 5 || Log.isLoggable("Ads", i10);
    }
}
