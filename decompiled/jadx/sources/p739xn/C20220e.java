package p739xn;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import p354go.C14073b;

/* JADX INFO: renamed from: xn.e */
/* JADX INFO: loaded from: classes5.dex */
public class C20220e {
    /* JADX INFO: renamed from: a */
    public static void m95598a(Throwable th2, Throwable th3) throws IllegalAccessException, InvocationTargetException {
        th2.getClass();
        th3.getClass();
        if (th2 != th3) {
            C14073b.f77661a.mo74039a(th2, th3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m95599b(Throwable th2) {
        th2.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }
}
