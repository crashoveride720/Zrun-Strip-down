package com.baidu.navisdk.util.common;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.j0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7271j0 extends C7282p {

    /* JADX INFO: renamed from: f */
    private static C7271j0 f34784f;

    private C7271j0(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: d */
    public static C7271j0 m38152d() {
        if (f34784f == null) {
            synchronized (C7271j0.class) {
                try {
                    if (f34784f == null) {
                        f34784f = new C7271j0("BNRouteGuideThread");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f34784f;
    }
}
