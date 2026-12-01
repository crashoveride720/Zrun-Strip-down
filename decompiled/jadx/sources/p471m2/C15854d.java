package p471m2;

import androidx.lifecycle.AbstractC1062w0;
import java.lang.reflect.InvocationTargetException;
import p430k5.C15236a;

/* JADX INFO: renamed from: m2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C15854d {

    /* JADX INFO: renamed from: a */
    public static final C15854d f84129a = new C15854d();

    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC1062w0> T m81086a(Class<T> cls) throws InvocationTargetException {
        cls.getClass();
        try {
            T tNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            tNewInstance.getClass();
            return tNewInstance;
        } catch (IllegalAccessException e10) {
            C15236a.m78871a("Cannot create an instance of ", cls, e10);
            return null;
        } catch (InstantiationException e11) {
            C15236a.m78871a("Cannot create an instance of ", cls, e11);
            return null;
        } catch (NoSuchMethodException e12) {
            C15236a.m78871a("Cannot create an instance of ", cls, e12);
            return null;
        }
    }
}
