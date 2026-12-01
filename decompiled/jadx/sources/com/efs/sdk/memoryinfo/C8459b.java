package com.efs.sdk.memoryinfo;

import android.content.Context;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;

/* JADX INFO: renamed from: com.efs.sdk.memoryinfo.b */
/* JADX INFO: loaded from: classes3.dex */
final class C8459b {

    /* JADX INFO: renamed from: a */
    final EfsReporter f41182a;

    /* JADX INFO: renamed from: b */
    boolean f41183b = false;
    final Context mContext;

    public C8459b(Context context, EfsReporter efsReporter) {
        this.mContext = context.getApplicationContext();
        this.f41182a = efsReporter;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m44727a(C8459b c8459b, C8462e c8462e, String str) {
        C8460c c8460c = new C8460c(c8459b.mContext);
        EfsJSONLog efsJSONLog = new EfsJSONLog("memperf");
        efsJSONLog.put("w_pgid", str);
        efsJSONLog.put("crver", "0.0.4.umeng");
        efsJSONLog.put("k_st", c8460c.f41198bg);
        efsJSONLog.put("w_url", c8460c.activity);
        efsJSONLog.put("wl_tpss", Long.valueOf(c8460c.f41199n));
        efsJSONLog.put("wl_jpss", Long.valueOf(c8460c.f41200o));
        efsJSONLog.put("wl_npss", Long.valueOf(c8460c.f41201p));
        efsJSONLog.put("wl_heap", Long.valueOf(c8460c.f41202q));
        efsJSONLog.put("wf_heap_used_rate", Float.valueOf(c8460c.f41203r));
        efsJSONLog.put("wl_graphics", Long.valueOf(c8460c.f41204s));
        efsJSONLog.put("wl_vmsize", Long.valueOf(c8460c.f41205t));
        synchronized (C8462e.class) {
            try {
                if (c8462e.f41214C) {
                    c8462e.m44732a(efsJSONLog);
                } else {
                    c8462e.f41213B.add(efsJSONLog);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
