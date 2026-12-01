package androidx.fragment.app;

import p743y0.C20374l;

/* JADX INFO: renamed from: androidx.fragment.app.z */
/* JADX INFO: loaded from: classes.dex */
public class C1011z {

    /* JADX INFO: renamed from: a */
    public static final C20374l<ClassLoader, C20374l<String, Class<?>>> f4429a = new C20374l<>();

    /* JADX INFO: renamed from: b */
    public static boolean m5188b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(m5189c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Class<?> m5189c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        C20374l<ClassLoader, C20374l<String, Class<?>>> c20374l = f4429a;
        C20374l<String, Class<?>> c20374l2 = c20374l.get(classLoader);
        if (c20374l2 == null) {
            c20374l2 = new C20374l<>();
            c20374l.put(classLoader, c20374l2);
        }
        Class<?> cls = c20374l2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c20374l2.put(str, cls2);
        return cls2;
    }

    /* JADX INFO: renamed from: d */
    public static Class<? extends Fragment> m5190d(ClassLoader classLoader, String str) {
        try {
            return m5189c(classLoader, str);
        } catch (ClassCastException e10) {
            C0993q.m5112a(str, ": make sure class is a valid subclass of Fragment", e10);
            return null;
        } catch (ClassNotFoundException e11) {
            C0993q.m5112a(str, ": make sure class name exists", e11);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public Fragment mo4914a(ClassLoader classLoader, String str) {
        throw null;
    }
}
