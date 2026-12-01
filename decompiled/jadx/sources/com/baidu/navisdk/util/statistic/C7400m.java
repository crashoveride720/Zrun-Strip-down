package com.baidu.navisdk.util.statistic;

import com.baidu.navisdk.module.statistics.InterfaceC5338b;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.m */
/* JADX INFO: loaded from: classes3.dex */
public class C7400m implements InterfaceC5338b {

    /* JADX INFO: renamed from: c */
    private static final String f35461c = "m";

    /* JADX INFO: renamed from: d */
    private static C7400m f35462d;

    /* JADX INFO: renamed from: a */
    private float f35463a;

    /* JADX INFO: renamed from: b */
    private boolean f35464b = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public float m38998a(int i10, int i11) {
        if (i11 != 0) {
            return (i10 * 100) / i11;
        }
        return 100.0f;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C7400m m39004b() {
        try {
            if (f35462d == null) {
                f35462d = new C7400m();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f35462d;
    }

    /* JADX INFO: renamed from: a */
    public void m39005a(long j10, long j11) {
    }
}
