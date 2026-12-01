package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ct */
/* JADX INFO: loaded from: classes3.dex */
public class C11835ct implements Serializable {

    /* JADX INFO: renamed from: d */
    private static Map<Class<? extends InterfaceC11823ch>, Map<? extends InterfaceC11830co, C11835ct>> f67252d = new HashMap();

    /* JADX INFO: renamed from: a */
    public final String f67253a;

    /* JADX INFO: renamed from: b */
    public final byte f67254b;

    /* JADX INFO: renamed from: c */
    public final C11836cu f67255c;

    public C11835ct(String str, byte b10, C11836cu c11836cu) {
        this.f67253a = str;
        this.f67254b = b10;
        this.f67255c = c11836cu;
    }

    /* JADX INFO: renamed from: a */
    public static Map<? extends InterfaceC11830co, C11835ct> m64934a(Class<? extends InterfaceC11823ch> cls) {
        if (!f67252d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e10.getMessage());
            } catch (InstantiationException e11) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e11.getMessage());
            }
        }
        return f67252d.get(cls);
    }

    /* JADX INFO: renamed from: a */
    public static void m64935a(Class<? extends InterfaceC11823ch> cls, Map<? extends InterfaceC11830co, C11835ct> map) {
        f67252d.put(cls, map);
    }
}
