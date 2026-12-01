package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.commonsdk.config.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11920b implements InterfaceC11924f {

    /* JADX INFO: renamed from: a */
    private static Map<String, Boolean> f67933a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static Object f67934b = new Object();

    /* JADX INFO: renamed from: com.umeng.commonsdk.config.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11920b f67935a = new C11920b();

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65364a(String str) {
        if (!C11922d.m65370a(str)) {
            return false;
        }
        synchronized (f67934b) {
            try {
                if (!f67933a.containsKey(str)) {
                    return true;
                }
                return f67933a.get(str).booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C11920b m65365b() {
        return a.f67935a;
    }

    private C11920b() {
    }

    /* JADX INFO: renamed from: a */
    public void m65366a() {
        synchronized (f67934b) {
            f67933a.clear();
        }
    }

    @Override // com.umeng.commonsdk.config.InterfaceC11924f
    /* JADX INFO: renamed from: a */
    public void mo65367a(String str, Boolean bool) {
        if (C11922d.m65370a(str)) {
            synchronized (f67934b) {
                try {
                    Map<String, Boolean> map = f67933a;
                    if (map != null) {
                        map.put(str, bool);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
