package com.umeng.analytics.pro;

import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: renamed from: com.umeng.analytics.pro.r */
/* JADX INFO: loaded from: classes3.dex */
public class C11881r implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    private Thread.UncaughtExceptionHandler f67728a;

    /* JADX INFO: renamed from: b */
    private InterfaceC11885v f67729b;

    public C11881r() {
        if (Thread.getDefaultUncaughtExceptionHandler() == this) {
            return;
        }
        this.f67728a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX INFO: renamed from: a */
    private void m65201a(Throwable th2) {
        boolean z10 = AnalyticsConfig.CATCH_EXCEPTION;
        InterfaceC11885v interfaceC11885v = this.f67729b;
        if (z10) {
            interfaceC11885v.mo64452a(th2);
        } else {
            interfaceC11885v.mo64452a(null);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        m65201a(th2);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f67728a;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == Thread.getDefaultUncaughtExceptionHandler()) {
            return;
        }
        this.f67728a.uncaughtException(thread, th2);
    }

    /* JADX INFO: renamed from: a */
    public void m65202a(InterfaceC11885v interfaceC11885v) {
        this.f67729b = interfaceC11885v;
    }
}
