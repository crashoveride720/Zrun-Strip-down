package com.baidu.p055ar;

import java.io.File;

/* JADX INFO: renamed from: com.baidu.ar.hy */
/* JADX INFO: loaded from: classes.dex */
public class C3200hy {
    private static final String TAG = "hy";

    /* JADX INFO: renamed from: bu */
    public static void m14079bu(String str) {
        File parentFile = new File(str).getParentFile();
        if (parentFile.exists()) {
            return;
        }
        parentFile.mkdirs();
    }

    /* JADX INFO: renamed from: bv */
    public static boolean m14080bv(String str) {
        return new File(str).delete();
    }
}
