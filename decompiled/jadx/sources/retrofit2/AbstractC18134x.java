package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: renamed from: retrofit2.x */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18134x<T> {
    /* JADX INFO: renamed from: b */
    public static <T> AbstractC18134x<T> m88407b(C18133w c18133w, Method method) {
        C18131u c18131uM88373b = C18131u.m88373b(c18133w, method);
        Type genericReturnType = method.getGenericReturnType();
        if (Utils.m88281j(genericReturnType)) {
            throw Utils.m88284m(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        }
        if (genericReturnType != Void.TYPE) {
            return AbstractC18121k.m88322f(c18133w, method, c18131uM88373b);
        }
        throw Utils.m88284m(method, "Service methods cannot return void.", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo88323a(Object[] objArr);
}
