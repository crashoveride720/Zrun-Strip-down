package com.umeng.analytics.pro;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cm */
/* JADX INFO: loaded from: classes3.dex */
public class C11828cm {
    /* JADX INFO: renamed from: a */
    public static InterfaceC11827cl m64903a(Class<? extends InterfaceC11827cl> cls, int i10) {
        try {
            return (InterfaceC11827cl) cls.getMethod("findByValue", Integer.TYPE).invoke(null, Integer.valueOf(i10));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
