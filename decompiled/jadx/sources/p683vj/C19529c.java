package p683vj;

import androidx.fragment.app.Fragment;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: vj.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C19529c {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap<ClassLoader, ConcurrentHashMap<String, Class<?>>> f97990a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static final boolean m93711a(String str) {
        str.getClass();
        try {
            return Fragment.class.isAssignableFrom(m93712b(str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Class<?> m93712b(String str) throws ClassNotFoundException {
        str.getClass();
        ClassLoader classLoader = Fragment.class.getClassLoader();
        ConcurrentHashMap<ClassLoader, ConcurrentHashMap<String, Class<?>>> concurrentHashMap = f97990a;
        ConcurrentHashMap<String, Class<?>> concurrentHashMap2 = concurrentHashMap.get(classLoader);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap<>();
            concurrentHashMap.put(classLoader, concurrentHashMap2);
        }
        Class<?> cls = concurrentHashMap2.get(str);
        if (cls == null) {
            cls = Class.forName(str, false, classLoader);
            concurrentHashMap2.put(str, cls);
        }
        cls.getClass();
        return cls;
    }
}
