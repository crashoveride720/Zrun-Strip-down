package p447l1;

import android.graphics.Typeface;
import com.baidu.p057b.p065d.C3573d;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: l1.n */
/* JADX INFO: loaded from: classes.dex */
public class C15619n extends C15618m {
    @Override // p447l1.C15618m
    /* JADX INFO: renamed from: i */
    public Typeface mo80182i(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f83561g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f83567m.invoke(null, objNewInstance, "sans-serif", -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }

    @Override // p447l1.C15618m
    /* JADX INFO: renamed from: t */
    public Method mo80192t(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance(cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, String.class, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
