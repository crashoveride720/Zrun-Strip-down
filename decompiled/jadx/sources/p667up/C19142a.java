package p667up;

import android.os.Build;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;
import p430k5.C15236a;

/* JADX INFO: renamed from: up.a */
/* JADX INFO: loaded from: classes6.dex */
public class C19142a {

    /* JADX INFO: renamed from: up.a$a */
    public static class a implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        public final Object f96941a;

        public a(Object obj) {
            this.f96941a = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return C19142a.m92623d(method, this.f96941a.getClass().getClassLoader()).invoke(this.f96941a, objArr);
            } catch (InvocationTargetException e10) {
                throw e10.getTargetException();
            } catch (ReflectiveOperationException e11) {
                C15236a.m78871a("Reflection failed for method ", method, e11);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m92620a(Class<T> cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(C19142a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m92621b(Collection<String> collection, String str) {
        if (collection.contains(str)) {
            return true;
        }
        if (!m92624e()) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(":dev");
        return collection.contains(sb2.toString());
    }

    /* JADX INFO: renamed from: c */
    public static InvocationHandler m92622c(Object obj) {
        if (obj == null) {
            return null;
        }
        return new a(obj);
    }

    /* JADX INFO: renamed from: d */
    public static Method m92623d(Method method, ClassLoader classLoader) throws NoSuchMethodException, ClassNotFoundException {
        return Class.forName(method.getDeclaringClass().getName(), true, classLoader).getDeclaredMethod(method.getName(), method.getParameterTypes());
    }

    /* JADX INFO: renamed from: e */
    public static boolean m92624e() {
        String str = Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }
}
