package com.baidu.navisdk.util.logic;

import com.baidu.navisdk.util.common.C7282p;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.n */
/* JADX INFO: loaded from: classes3.dex */
public class C7372n extends C7282p {

    /* JADX INFO: renamed from: f */
    private static C7372n f35191f;

    private C7372n(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: d */
    public static C7372n m38790d() {
        if (f35191f == null) {
            synchronized (C7372n.class) {
                try {
                    if (f35191f == null) {
                        f35191f = new C7372n("BNLocationHandlerThread");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35191f;
    }
}
