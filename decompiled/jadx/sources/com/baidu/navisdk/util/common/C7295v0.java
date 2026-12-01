package com.baidu.navisdk.util.common;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.v0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7295v0 extends C7282p {

    /* JADX INFO: renamed from: f */
    private static C7295v0 f34844f;

    private C7295v0(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: d */
    public static C7295v0 m38318d() {
        if (f34844f == null) {
            synchronized (C7295v0.class) {
                try {
                    if (f34844f == null) {
                        f34844f = new C7295v0("VMsgHandlerThread");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f34844f;
    }
}
