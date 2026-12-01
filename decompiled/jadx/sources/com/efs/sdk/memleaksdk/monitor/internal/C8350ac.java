package com.efs.sdk.memleaksdk.monitor.internal;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Locale;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ac */
/* JADX INFO: loaded from: classes3.dex */
public class C8350ac extends AbstractC8352ae {

    /* JADX INFO: renamed from: b */
    private float f40359b = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: c */
    private int f40360c = 0;

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8352ae
    /* JADX INFO: renamed from: b */
    public boolean mo44123b() {
        float f10 = C8355ah.f40372i.f40378e;
        if (f10 <= m44338a().getHeapThreshold() || f10 < this.f40359b - 0.05f) {
            m44126c();
        } else {
            int i10 = this.f40360c + 1;
            this.f40360c = i10;
            Locale locale = Locale.US;
            Integer numValueOf = Integer.valueOf(i10);
            Float fValueOf = Float.valueOf(f10);
            C8356ai c8356ai = C8356ai.f40384a;
            C8438g.m44645c("UMonitor.Heap", String.format(locale, "match overThresholdCount: %d, heapRatio: %f, used: %fMB, max: %fMB", numValueOf, fValueOf, Float.valueOf(c8356ai.mo44134b(C8355ah.f40372i.f40377d)), Float.valueOf(c8356ai.mo44134b(C8355ah.f40372i.f40374a))));
        }
        this.f40359b = f10;
        return this.f40360c >= m44338a().getMaxOverThresholdCount();
    }

    /* JADX INFO: renamed from: c */
    public void m44126c() {
        this.f40359b = LlmConfig.TEMPERATURE_MIN;
        this.f40360c = 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC8352ae
    /* JADX INFO: renamed from: d */
    public String mo44125d() {
        return "reason_heap_memory";
    }
}
