package com.baidu.tts;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.tts.e2 */
/* JADX INFO: loaded from: classes3.dex */
public class C8010e2 {

    /* JADX INFO: renamed from: d */
    public static volatile C8010e2 f38753d;

    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap<String, C8003d2> f38754a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    public ConcurrentHashMap<String, C7996c2> f38755b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    public ConcurrentHashMap<String, C7989b2> f38756c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static C8010e2 m42900a() {
        if (f38753d == null) {
            synchronized (C8010e2.class) {
                try {
                    if (f38753d == null) {
                        f38753d = new C8010e2();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38753d;
    }

    /* JADX INFO: renamed from: b */
    public C7996c2 m42902b(String str) {
        try {
            C7996c2 c7996c2 = new C7996c2(str);
            C7996c2 c7996c2PutIfAbsent = this.f38755b.putIfAbsent(str, c7996c2);
            return c7996c2PutIfAbsent == null ? c7996c2 : c7996c2PutIfAbsent;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public C7989b2 m42901a(String str) {
        try {
            C7989b2 c7989b2 = new C7989b2(str);
            C7989b2 c7989b2PutIfAbsent = this.f38756c.putIfAbsent(str, c7989b2);
            return c7989b2PutIfAbsent == null ? c7989b2 : c7989b2PutIfAbsent;
        } catch (Exception unused) {
            return null;
        }
    }
}
