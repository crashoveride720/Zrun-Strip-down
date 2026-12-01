package p782ze;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: ze.r */
/* JADX INFO: loaded from: classes4.dex */
public final class C21241r {
    /* JADX INFO: renamed from: a */
    public static Object m99054a(Class cls, String str, C21240q... c21240qArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return m99055b(cls, "isIsolated", null, false, c21240qArr);
    }

    /* JADX INFO: renamed from: b */
    public static Object m99055b(Class cls, String str, Object obj, boolean z10, C21240q... c21240qArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        int length = c21240qArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        Object obj2 = null;
        if (c21240qArr.length <= 0) {
            return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
        }
        C21240q c21240q = c21240qArr[0];
        obj2.getClass();
        throw null;
    }
}
