package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.umeng.analytics.pro.aw */
/* JADX INFO: loaded from: classes3.dex */
public class C11782aw {
    /* JADX INFO: renamed from: a */
    public static Class<?> m64615a(String str) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader == null) {
            contextClassLoader = C11782aw.class.getClassLoader();
        }
        try {
            try {
                return Class.forName(str, true, contextClassLoader);
            } catch (Throwable unused) {
                return Class.forName(str, true, C11782aw.class.getClassLoader());
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m64620a(Method method, Object obj, Object[] objArr) {
        if (method == null) {
            return null;
        }
        try {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            return method.invoke(obj, objArr);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m64617a(String str, String str2, Class<?>[] clsArr, Object obj, Object[] objArr) {
        Method methodM64622a = m64622a(str, str2, clsArr);
        if (methodM64622a != null) {
            return m64620a(methodM64622a, obj, objArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Field m64621a(String str, String str2) {
        Class<?> clsM64615a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (clsM64615a = m64615a(str)) == null) {
            return null;
        }
        try {
            return clsM64615a.getField(str2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m64616a(String str, String str2, Object obj) {
        return m64619a(m64621a(str, str2), obj);
    }

    /* JADX INFO: renamed from: a */
    public static Object m64619a(Field field, Object obj) {
        if (field == null) {
            return null;
        }
        try {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m64618a(String str, Class<?>[] clsArr, Object[] objArr) {
        Class<?> clsM64615a = m64615a(str);
        if (clsM64615a == null) {
            return null;
        }
        try {
            return clsM64615a.getConstructor(clsArr).newInstance(objArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Method m64622a(String str, String str2, Class<?>... clsArr) {
        Class<?> clsM64615a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (clsM64615a = m64615a(str)) == null) {
            return null;
        }
        try {
            return clsM64615a.getDeclaredMethod(str2, clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }
}
