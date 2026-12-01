package com.baidu.navisdk.framework.vmsr;

import com.baidu.navisdk.util.common.C7282p;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.p */
/* JADX INFO: loaded from: classes2.dex */
public class C4796p extends C7282p {

    /* JADX INFO: renamed from: f */
    private static C4796p f22667f;

    private C4796p(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: d */
    public static C4796p m21649d() {
        if (f22667f == null) {
            synchronized (C4796p.class) {
                try {
                    if (f22667f == null) {
                        f22667f = new C4796p("BNSensorHandlerThread");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f22667f;
    }
}
