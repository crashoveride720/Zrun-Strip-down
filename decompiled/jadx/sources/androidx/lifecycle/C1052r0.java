package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import p278d8.C13026c;
import p430k5.C15236a;
import p765yn.C20796n;
import p765yn.C20802q;
import p765yn.C20803r;

/* JADX INFO: renamed from: androidx.lifecycle.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1052r0 {

    /* JADX INFO: renamed from: a */
    public static final List<Class<?>> f4582a = C20803r.m97728o(Application.class, C1038k0.class);

    /* JADX INFO: renamed from: b */
    public static final List<Class<?>> f4583b = C20802q.m97718e(C1038k0.class);

    /* JADX INFO: renamed from: c */
    public static final <T> Constructor<T> m5349c(Class<T> cls, List<? extends Class<?>> list) {
        cls.getClass();
        list.getClass();
        Object[] constructors = cls.getConstructors();
        constructors.getClass();
        for (Object obj : constructors) {
            Constructor<T> constructor = (Constructor<T>) obj;
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List listM97695k0 = C20796n.m97695k0(parameterTypes);
            if (C15526s.m79938b(list, listM97695k0)) {
                return constructor;
            }
            if (list.size() == listM97695k0.size() && listM97695k0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final <T extends AbstractC1062w0> T m5350d(Class<T> cls, Constructor<T> constructor, Object... objArr) {
        cls.getClass();
        constructor.getClass();
        objArr.getClass();
        try {
            return constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e10) {
            C15236a.m78871a("Failed to access ", cls, e10);
            return null;
        } catch (InstantiationException e11) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e11);
        } catch (InvocationTargetException e12) {
            C13026c.m70180a("An exception happened in constructor of " + cls, e12.getCause());
            return null;
        }
    }
}
