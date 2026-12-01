package com.baidu.tts;

/* JADX INFO: renamed from: com.baidu.tts.i0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8036i0 {

    /* JADX INFO: renamed from: a */
    public static volatile C8036i0 f38874a;

    /* JADX INFO: renamed from: b */
    public static C8036i0 m42946b() {
        if (f38874a == null) {
            synchronized (C8036i0.class) {
                try {
                    if (f38874a == null) {
                        f38874a = new C8036i0();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38874a;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC8097s0 m42947a() {
        return new C8103t0();
    }
}
