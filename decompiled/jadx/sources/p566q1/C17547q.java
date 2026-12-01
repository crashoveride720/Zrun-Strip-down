package p566q1;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: q1.q */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C17547q {

    /* JADX INFO: renamed from: a */
    public static long f89358a;

    /* JADX INFO: renamed from: b */
    public static Method f89359b;

    /* JADX INFO: renamed from: c */
    public static Method f89360c;

    /* JADX INFO: renamed from: d */
    public static Method f89361d;

    /* JADX INFO: renamed from: e */
    public static Method f89362e;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f89358a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f89359b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f89360c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f89361d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f89362e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e10) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85597a(String str) {
        Trace.beginSection(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m85598b() {
        Trace.endSection();
    }
}
