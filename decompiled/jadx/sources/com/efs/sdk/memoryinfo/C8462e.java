package com.efs.sdk.memoryinfo;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.efs.sdk.memoryinfo.e */
/* JADX INFO: loaded from: classes3.dex */
class C8462e {

    /* JADX INFO: renamed from: B */
    final List<EfsJSONLog> f41213B = new ArrayList();

    /* JADX INFO: renamed from: C */
    volatile boolean f41214C;

    /* JADX INFO: renamed from: a */
    private final EfsReporter f41215a;

    public C8462e(final Context context, EfsReporter efsReporter) {
        this.f41215a = efsReporter;
        String uMId = UMUtils.getUMId(context);
        this.f41214C = !TextUtils.isEmpty(uMId);
        if (!this.f41214C) {
            ImprintHandler.getImprintService(context).registImprintCallback(C11807bt.f67099g, new UMImprintChangeCallback() { // from class: com.efs.sdk.memoryinfo.e.1
                @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                public final void onImprintValueChanged(String str, String str2) {
                    try {
                        if (C11807bt.f67099g.equals(str)) {
                            HashMap map = new HashMap(1);
                            map.put(UMCrash.KEY_HEADER_UMID, str2);
                            C8462e.this.f41215a.addPublicParams(map);
                            synchronized (C8462e.class) {
                                C8462e.m44730b(C8462e.this);
                            }
                            Iterator it = C8462e.this.f41213B.iterator();
                            while (it.hasNext()) {
                                C8462e.this.m44732a((EfsJSONLog) it.next());
                            }
                            String str3 = "send cache:" + C8462e.this.f41213B.size();
                            if (C8458a.DEBUG) {
                                Log.d("MemoryCollect", str3);
                            }
                            C8462e.this.f41213B.clear();
                            ImprintHandler.getImprintService(context).unregistImprintCallback(C11807bt.f67099g, this);
                        }
                    } catch (Throwable th2) {
                        C8463f.m44735a("umid ", th2);
                    }
                }
            });
            return;
        }
        HashMap map = new HashMap(1);
        map.put(UMCrash.KEY_HEADER_UMID, uMId);
        efsReporter.addPublicParams(map);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m44730b(C8462e c8462e) {
        c8462e.f41214C = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m44732a(EfsJSONLog efsJSONLog) {
        try {
            this.f41215a.send(efsJSONLog);
        } catch (Throwable th2) {
            C8463f.m44735a("send", th2);
        }
    }
}
