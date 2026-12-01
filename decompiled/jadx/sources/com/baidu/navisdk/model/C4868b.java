package com.baidu.navisdk.model;

/* JADX INFO: renamed from: com.baidu.navisdk.model.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4868b {

    /* JADX INFO: renamed from: b */
    private static volatile C4868b f23036b;

    /* JADX INFO: renamed from: a */
    public int f23037a = 0;

    /* JADX INFO: renamed from: b */
    public static C4868b m22026b() {
        if (f23036b == null) {
            synchronized (C4868b.class) {
                try {
                    if (f23036b == null) {
                        f23036b = new C4868b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f23036b;
    }

    /* JADX INFO: renamed from: a */
    public int m22027a() {
        return this.f23037a;
    }
}
