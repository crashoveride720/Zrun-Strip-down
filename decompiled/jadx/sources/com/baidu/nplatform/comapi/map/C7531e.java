package com.baidu.nplatform.comapi.map;

import com.baidu.navisdk.util.common.C7282p;
import com.baidu.navisdk.util.logic.C7372n;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7531e extends C7282p {

    /* JADX INFO: renamed from: f */
    private static C7531e f36229f;

    public C7531e(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: d */
    public static C7531e m39951d() {
        if (f36229f == null) {
            synchronized (C7372n.class) {
                try {
                    if (f36229f == null) {
                        f36229f = new C7531e("EnlargeHandlerThread");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f36229f;
    }
}
