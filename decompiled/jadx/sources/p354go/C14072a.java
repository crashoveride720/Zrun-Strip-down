package p354go;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C15526s;
import p765yn.C20796n;
import ro.AbstractC18202c;
import ro.C18201b;

/* JADX INFO: renamed from: go.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14072a {

    /* JADX INFO: renamed from: go.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f77658a = new a();

        /* JADX INFO: renamed from: b */
        public static final Method f77659b;

        /* JADX INFO: renamed from: c */
        public static final Method f77660c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            methods.getClass();
            int length = methods.length;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i10];
                if (C15526s.m79938b(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    parameterTypes.getClass();
                    if (C15526s.m79938b(C20796n.m97689e0(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i10++;
            }
            f77659b = method2;
            for (Method method3 : methods) {
                if (C15526s.m79938b(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f77660c = method;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo74039a(Throwable th2, Throwable th3) throws IllegalAccessException, InvocationTargetException {
        th2.getClass();
        th3.getClass();
        Method method = a.f77659b;
        if (method != null) {
            method.invoke(th2, th3);
        }
    }

    /* JADX INFO: renamed from: b */
    public AbstractC18202c mo74040b() {
        return new C18201b();
    }
}
