package com.baidu.platform.comapi.wnplatform.tts;

import com.baidu.platform.comapi.wnplatform.p209d.C7799a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.tts.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7875c {

    /* JADX INFO: renamed from: a */
    private static final String f38319a = "c";

    /* JADX INFO: renamed from: b */
    private static C7875c f38320b;

    /* JADX INFO: renamed from: c */
    private boolean f38321c = false;

    private C7875c() {
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m42410a(boolean z10) {
        C7799a.m42017b(f38319a + "setBusy:" + z10);
        this.f38321c = z10;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C7875c m42409a() {
        try {
            if (f38320b == null) {
                f38320b = new C7875c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38320b;
    }
}
