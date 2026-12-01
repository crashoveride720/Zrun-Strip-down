package com.baidu.navisdk.util.logic;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7360b {

    /* JADX INFO: renamed from: b */
    private static C7360b f35101b;

    /* JADX INFO: renamed from: a */
    private boolean f35102a = false;

    private C7360b() {
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C7360b m38647b() {
        try {
            if (f35101b == null) {
                f35101b = new C7360b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f35101b;
    }

    /* JADX INFO: renamed from: a */
    public boolean m38648a() {
        return this.f35102a;
    }
}
