package com.baidu.p055ar.ihttp;

import com.baidu.p055ar.C3276kr;
import com.baidu.p055ar.InterfaceC3122fb;

/* JADX INFO: loaded from: classes.dex */
public final class HttpFactory {
    private static Object sLock = new Object();

    /* JADX INFO: renamed from: sm */
    private static volatile InterfaceC3122fb f15229sm;

    /* JADX INFO: renamed from: sn */
    private static volatile int f15230sn;

    /* JADX INFO: renamed from: dP */
    private static InterfaceC3122fb m14139dP() {
        if (f15229sm != null) {
            return f15229sm;
        }
        if (isAvailable()) {
            synchronized (sLock) {
                try {
                    if (f15229sm == null) {
                        f15229sm = (InterfaceC3122fb) C3276kr.m14520cq("com.baidu.ar.http.HttpRequestFactory");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f15229sm;
    }

    public static boolean isAvailable() {
        if (f15230sn == 1) {
            return true;
        }
        if (f15230sn == -1) {
            return false;
        }
        synchronized (sLock) {
            f15230sn = 1;
        }
        return true;
    }

    public static IHttpRequest newRequest() {
        InterfaceC3122fb interfaceC3122fbM14139dP = m14139dP();
        if (interfaceC3122fbM14139dP != null) {
            return interfaceC3122fbM14139dP.newRequest();
        }
        return null;
    }

    public static void release() {
        if (f15229sm != null) {
            f15229sm.release();
            f15229sm = null;
        }
    }
}
