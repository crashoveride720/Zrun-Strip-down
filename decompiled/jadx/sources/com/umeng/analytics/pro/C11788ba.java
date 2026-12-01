package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.utils.C11995c;
import com.umeng.commonsdk.utils.C11996d;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ba */
/* JADX INFO: loaded from: classes3.dex */
public class C11788ba implements C11785az.a {

    /* JADX INFO: renamed from: com.umeng.analytics.pro.ba$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11788ba f66902a = new C11788ba();

        private a() {
        }
    }

    @Override // com.umeng.analytics.pro.C11785az.a
    /* JADX INFO: renamed from: a */
    public void mo64632a(Object obj, int i10) {
        JSONObject jSONObjectM64666a;
        if (i10 != 101) {
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[CkHandler]: unknown event type!");
            return;
        }
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[CkHandler]:recv CkDispatch.CHECK event!");
        Context appContext = UMGlobalContext.getAppContext();
        if (!UMConfigure.getInitStatus() || appContext == null || UMConfigure.needSendZcfgEnv(appContext) || C11995c.m65924a() || FieldManager.allow(C11996d.f68517aw) || SdkVersion.SDK_TYPE == 1 || !(obj instanceof C11789bb)) {
            return;
        }
        try {
            JSONObject jSONObjectM64665g = ((C11789bb) obj).m64665g();
            if (!jSONObjectM64665g.has("eID") || (jSONObjectM64666a = C11790bc.m64666a(appContext)) == null) {
                return;
            }
            C11790bc.m64667a(jSONObjectM64666a, jSONObjectM64665g);
            C11781av.m64614a(new RunnableC11776aq(RunnableC11776aq.f66843c, jSONObjectM64666a, "appkey"), 0L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C11788ba m64640a() {
        return a.f66902a;
    }
}
