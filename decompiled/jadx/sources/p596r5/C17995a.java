package p596r5;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.baidu.p057b.p065d.C3573d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: r5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17995a {

    /* JADX INFO: renamed from: a */
    public static long f92373a;

    /* JADX INFO: renamed from: b */
    public static Method f92374b;

    /* JADX INFO: renamed from: c */
    public static Method f92375c;

    /* JADX INFO: renamed from: a */
    public static void m87751a(String str) {
        C17996b.m87759a(m87758h(str));
    }

    /* JADX INFO: renamed from: b */
    public static void m87752b() {
        C17996b.m87760b();
    }

    /* JADX INFO: renamed from: c */
    public static void m87753c(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            C3573d.m15456a(cause);
            return;
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m87754d() {
        return Build.VERSION.SDK_INT >= 29 ? C17997c.m87761a() : m87755e();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m87755e() {
        try {
            if (f92374b == null) {
                f92373a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f92374b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f92374b.invoke(null, Long.valueOf(f92373a))).booleanValue();
        } catch (Exception e10) {
            m87753c("isTagEnabled", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m87756f(String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            C17997c.m87762b(m87758h(str), i10);
        } else {
            m87757g(m87758h(str), i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m87757g(String str, int i10) {
        try {
            if (f92375c == null) {
                f92375c = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            f92375c.invoke(null, Long.valueOf(f92373a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            m87753c("traceCounter", e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m87758h(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
