package com.google.android.gms.common.internal;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C8692l {

    /* JADX INFO: renamed from: b */
    public static C8692l f42335b;

    /* JADX INFO: renamed from: c */
    public static final RootTelemetryConfiguration f42336c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a */
    public RootTelemetryConfiguration f42337a;

    /* JADX INFO: renamed from: b */
    public static synchronized C8692l m45803b() {
        try {
            if (f42335b == null) {
                f42335b = new C8692l();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f42335b;
    }

    /* JADX INFO: renamed from: a */
    public RootTelemetryConfiguration m45804a() {
        return this.f42337a;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m45805c(RootTelemetryConfiguration rootTelemetryConfiguration) {
        try {
            if (rootTelemetryConfiguration == null) {
                this.f42337a = f42336c;
                return;
            }
            RootTelemetryConfiguration rootTelemetryConfiguration2 = this.f42337a;
            if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.getVersion() < rootTelemetryConfiguration.getVersion()) {
                this.f42337a = rootTelemetryConfiguration;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
