package com.umeng.analytics;

import android.content.Context;
import com.umeng.analytics.pro.C11880q;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMSenderStateNotify;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class CoreProtocol implements UMLogDataProtocol, UMSenderStateNotify {

    /* JADX INFO: renamed from: a */
    private static Context f66703a;

    /* JADX INFO: renamed from: com.umeng.analytics.CoreProtocol$a */
    public static class C11746a {

        /* JADX INFO: renamed from: a */
        private static final CoreProtocol f66704a = new CoreProtocol();

        private C11746a() {
        }
    }

    public static CoreProtocol getInstance(Context context) {
        if (f66703a == null && context != null) {
            f66703a = context.getApplicationContext();
        }
        return C11746a.f66704a;
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    public void onConnectionAvailable() {
        C11880q.m65141a(f66703a).m65174a();
    }

    @Override // com.umeng.commonsdk.framework.UMSenderStateNotify
    public void onSenderIdle() {
        C11880q.m65141a(f66703a).m65181b();
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
        C11880q.m65141a(f66703a).m65175a(obj);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j10) {
        return C11880q.m65141a(f66703a).m65173a(j10);
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void workEvent(Object obj, int i10) {
        C11880q.m65141a(f66703a).m65176a(obj, i10);
    }

    private CoreProtocol() {
    }
}
