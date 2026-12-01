package p409j8;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: j8.c */
/* JADX INFO: loaded from: classes3.dex */
public class C14781c {
    /* JADX INFO: renamed from: a */
    public static byte[] m76614a(byte[] bArr, byte[] bArr2) {
        return (byte[]) m76616c(bArr, bArr2);
    }

    /* JADX INFO: renamed from: b */
    public static int m76615b(Object obj) {
        if (obj == null) {
            return 0;
        }
        return Array.getLength(obj);
    }

    /* JADX INFO: renamed from: c */
    public static Object m76616c(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return null;
        }
        if (obj == null) {
            return m76617d(obj2);
        }
        if (obj2 == null) {
            return m76617d(obj);
        }
        int iM76615b = m76615b(obj);
        int iM76615b2 = m76615b(obj2);
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), iM76615b + iM76615b2);
        System.arraycopy(obj, 0, objNewInstance, 0, iM76615b);
        System.arraycopy(obj2, 0, objNewInstance, iM76615b, iM76615b2);
        return objNewInstance;
    }

    /* JADX INFO: renamed from: d */
    public static Object m76617d(Object obj) {
        if (obj == null) {
            return null;
        }
        return m76618e(obj, 0, m76615b(obj));
    }

    /* JADX INFO: renamed from: e */
    public static Object m76618e(Object obj, int i10, int i11) {
        if (obj == null) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iM76615b = m76615b(obj);
        if (i11 > iM76615b) {
            i11 = iM76615b;
        }
        int i12 = i11 - i10;
        Class<?> componentType = obj.getClass().getComponentType();
        if (i12 <= 0) {
            return Array.newInstance(componentType, 0);
        }
        Object objNewInstance = Array.newInstance(componentType, i12);
        System.arraycopy(obj, i10, objNewInstance, 0, i12);
        return objNewInstance;
    }
}
