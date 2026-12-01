package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Locale;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.af */
/* JADX INFO: loaded from: classes3.dex */
public class C8353af extends AbstractC8352ae {
    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8352ae
    /* JADX INFO: renamed from: b */
    public boolean mo44123b() {
        C8355ah.b bVar = C8355ah.f40370g;
        float deviceMemoryThreshold = m44338a().getDeviceMemoryThreshold();
        float f10 = bVar.f40382d;
        if (f10 < deviceMemoryThreshold) {
            C8438g.m44645c("UMonitor.PSS", String.format(Locale.US, "device memory threshold: %f, rate: %f", Float.valueOf(deviceMemoryThreshold), Float.valueOf(bVar.f40382d)));
            return false;
        }
        if (f10 < 0.1f) {
            C8438g.m44645c("UMonitor.PSS", "mem info rate < 10%");
            return false;
        }
        if (f10 < 0.15f) {
            C8438g.m44643b("UMonitor.PSS", "mem info rate < 15%");
            return false;
        }
        if (f10 < 0.2f) {
            C8438g.m44643b("UMonitor.PSS", "mem info rate < 20%");
            return false;
        }
        if (f10 >= 0.3f) {
            return false;
        }
        C8438g.m44643b("UMonitor.PSS", "mem info rate < 30%");
        return false;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8352ae
    /* JADX INFO: renamed from: d */
    public String mo44125d() {
        return "reason_physical_memory";
    }
}
