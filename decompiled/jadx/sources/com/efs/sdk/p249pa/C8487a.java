package com.efs.sdk.p249pa;

/* JADX INFO: renamed from: com.efs.sdk.pa.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8487a implements PAANRListener {

    /* JADX INFO: renamed from: a */
    private PAFactory f41341a;

    /* JADX INFO: renamed from: b */
    private PATraceListener f41342b;

    public C8487a(PAFactory pAFactory) {
        this.f41341a = pAFactory;
        this.f41342b = pAFactory.getTraceListener();
        boolean zEnableTracer = pAFactory.getConfigManager().enableTracer();
        PATraceListener pATraceListener = this.f41342b;
        if (pATraceListener != null) {
            pATraceListener.onCheck(zEnableTracer);
        }
    }

    @Override // com.efs.sdk.p249pa.PAANRListener
    public final void anrStack(String str) {
        if (str == null || str.length() <= 200) {
            return;
        }
        C8496c.m44794a(this.f41341a, "patrace", str);
        PATraceListener pATraceListener = this.f41342b;
        if (pATraceListener != null) {
            pATraceListener.onAnrTrace();
        }
    }

    @Override // com.efs.sdk.p249pa.PAANRListener
    public final void unexcept(Object obj) {
        PATraceListener pATraceListener = this.f41342b;
        if (pATraceListener != null) {
            pATraceListener.onUnexcept(obj);
        }
    }
}
