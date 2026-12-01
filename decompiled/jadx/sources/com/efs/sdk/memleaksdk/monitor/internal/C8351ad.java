package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ad */
/* JADX INFO: loaded from: classes3.dex */
public class C8351ad extends AbstractC8352ae {

    /* JADX INFO: renamed from: b */
    private String f40361b;

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8352ae
    /* JADX INFO: renamed from: b */
    public boolean mo44123b() {
        C8355ah.a aVar = C8355ah.f40372i;
        if (aVar.f40378e > m44338a().getForceDumpJavaHeapMaxThreshold()) {
            this.f40361b = "high watermark";
            C8438g.m44646d("UMonitor.HugeMem", "match: huge memory allocated detected, high memory watermark, force dump analysis!");
            return true;
        }
        C8355ah.a aVar2 = C8355ah.f40373j;
        if (aVar2.f40374a == 0 || aVar.f40377d - aVar2.f40377d <= C8356ai.f40385b.m44132a(m44338a().getForceDumpJavaHeapDeltaThreshold())) {
            return false;
        }
        this.f40361b = "delta";
        C8438g.m44646d("UMonitor.HugeMem", "match: huge memory allocated detected, over the delta threshold!");
        return true;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8352ae
    /* JADX INFO: renamed from: d */
    public String mo44125d() {
        return "reason_huge_memory_" + this.f40361b;
    }
}
