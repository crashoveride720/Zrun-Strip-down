package com.baidu.navisdk.util.statistic.datacheck;

import com.baidu.navisdk.module.statistics.InterfaceC5338b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.datacheck.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7391a {

    /* JADX INFO: renamed from: a */
    private static C7391a f35441a;

    /* JADX INFO: renamed from: b */
    private static Object f35442b = new Object();

    private C7391a() {
        new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static C7391a m38971a() {
        if (f35441a == null) {
            synchronized (f35442b) {
                try {
                    if (f35441a == null) {
                        f35441a = new C7391a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35441a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m38972a(InterfaceC5338b interfaceC5338b) {
        return false;
    }
}
