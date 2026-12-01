package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class d74 {

    /* JADX INFO: renamed from: a */
    public static final Object f45769a;

    static {
        Object objInvoke = null;
        try {
            objInvoke = Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (Throwable th2) {
            m48104c(th2);
        }
        f45769a = objInvoke;
        if (objInvoke != null) {
            m48103b("getStackTraceElement", Throwable.class, Integer.TYPE);
        }
        if (objInvoke == null) {
            return;
        }
        m48102a(objInvoke);
    }

    /* JADX INFO: renamed from: a */
    public static Method m48102a(Object obj) {
        try {
            Method methodM48103b = m48103b("getStackTraceDepth", Throwable.class);
            if (methodM48103b == null) {
                return null;
            }
            methodM48103b.invoke(obj, new Throwable());
            return methodM48103b;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Method m48103b(String str, Class... clsArr) {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (Throwable th2) {
            m48104c(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m48104c(Throwable th2) {
        if (th2.getClass().getName().equals("java.lang.ThreadDeath")) {
            throw ((Error) th2);
        }
    }
}
