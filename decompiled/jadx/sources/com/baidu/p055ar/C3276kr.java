package com.baidu.p055ar;

import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: com.baidu.ar.kr */
/* JADX INFO: loaded from: classes.dex */
public class C3276kr {
    /* JADX INFO: renamed from: a */
    public static Object m14516a(String str, Class<?>[] clsArr, Object[] objArr) {
        try {
            return m14517a(m14518a(str, clsArr), objArr);
        } catch (Exception unused) {
            C3264kf.m14466u("ReflectionUtils", "getNewInstance(params) className = " + str + " error!!!");
            return null;
        }
    }

    /* JADX INFO: renamed from: cq */
    public static Object m14520cq(String str) {
        try {
            return Class.forName(str).newInstance();
        } catch (Exception unused) {
            C3264kf.m14466u("ReflectionUtils", "getNewInstance() className = " + str + " error!!!");
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    public static Object m14521x(String str, String str2) {
        try {
            return Class.forName(str).getDeclaredMethod(str2, null).invoke(null, null);
        } catch (Exception unused) {
            C3264kf.m14466u("ReflectionUtils", "getSingleInstance() className = " + str + " error!!!");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m14517a(Constructor<?> constructor, Object... objArr) {
        try {
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            C3264kf.m14466u("ReflectionUtils", "getNewInstance() error!!!");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Constructor<?> m14518a(String str, Class<?>... clsArr) {
        try {
            return Class.forName(str).getDeclaredConstructor(clsArr);
        } catch (Exception unused) {
            C3264kf.m14466u("ReflectionUtils", "getSingleInstance() className = " + str + " error!!!");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14519a(String str, ClassLoader classLoader) {
        try {
            return Class.forName(str, false, classLoader) != null;
        } catch (Exception unused) {
            C3264kf.m14466u("ReflectionUtils", "isClassExist() class " + str + " is not exist!!!");
        }
    }
}
