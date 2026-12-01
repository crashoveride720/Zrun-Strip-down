package com.baidu.platform.comapi.wnplatform.p212f;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.f.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7806a {

    /* JADX INFO: renamed from: a */
    private static C7806a f38071a;

    /* JADX INFO: renamed from: b */
    private String f38072b;

    /* JADX INFO: renamed from: c */
    private String f38073c;

    private C7806a() {
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C7806a m42048b() {
        try {
            if (f38071a == null) {
                f38071a = new C7806a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38071a;
    }

    /* JADX INFO: renamed from: a */
    public String m42049a() {
        return this.f38073c;
    }

    /* JADX INFO: renamed from: c */
    public String m42050c() {
        return this.f38072b;
    }
}
