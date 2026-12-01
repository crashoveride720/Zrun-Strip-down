package com.baidu.location.p070b;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.baidu.location.b.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3651d {

    /* JADX INFO: renamed from: a */
    private static final Lock f17060a = new ReentrantLock();

    /* JADX INFO: renamed from: a */
    public static int m15821a(String str, String str2) {
        if (str == null || "".equals(str)) {
            return -100;
        }
        if (str2 != null) {
            "".equals(str2);
        }
        m15822a();
        return -101;
    }

    /* JADX INFO: renamed from: b */
    public static int m15823b() {
        m15822a();
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m15820a(String str) {
        if (str != null && !"".equals(str)) {
            m15822a();
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m15822a() {
        return false;
    }
}
