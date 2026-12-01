package com.umeng.analytics.vshelper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C11880q;
import com.umeng.analytics.pro.InterfaceC11819cd;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.vshelper.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11901b implements InterfaceC11819cd {

    /* JADX INFO: renamed from: a */
    private static final String f67809a = "RealTimeDebugSwitch";

    /* JADX INFO: renamed from: b */
    private static volatile int f67810b;

    /* JADX INFO: renamed from: d */
    public static boolean m65271d() {
        return f67810b > 0;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11819cd
    /* JADX INFO: renamed from: a */
    public void mo64833a(Activity activity, Bundle bundle) {
        long jLongValue;
        if (f67810b == 0) {
            Intent intent = activity.getIntent();
            if (intent == null) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> intent: " + intent);
                return;
            }
            Uri data = intent.getData();
            if (data == null) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> uri: " + data);
                return;
            }
            String scheme = data.getScheme();
            if (scheme == null || !scheme.startsWith("um.")) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> scheme: " + scheme);
                return;
            }
            String queryParameter = data.getQueryParameter("debugkey");
            String queryParameter2 = data.getQueryParameter(AnalyticsConfig.DEBUG_MODE_PERIOD);
            if (TextUtils.isEmpty(queryParameter)) {
                return;
            }
            if (TextUtils.isEmpty(queryParameter2)) {
                jLongValue = 0;
            } else {
                try {
                    jLongValue = Long.valueOf(queryParameter2).longValue();
                } catch (Throwable unused) {
                    jLongValue = 0;
                }
            }
            HashMap map = new HashMap();
            map.put("debugkey", queryParameter);
            if (jLongValue < 0) {
                if (!AnalyticsConfig.isRealTimeDebugMode()) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> Not currently in RealTimeDebug mode and doing nothing.");
                    return;
                }
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> call turnOffRealTimeDebug because sendaging < 0");
                AnalyticsConfig.turnOffRealTimeDebug();
                Context applicationContext = activity.getApplicationContext();
                UMWorkDispatch.sendEvent(applicationContext, C11880q.a.f67690G, CoreProtocol.getInstance(applicationContext), null);
                return;
            }
            if (jLongValue <= 0) {
                AnalyticsConfig.turnOnRealTimeDebug(map);
                Context applicationContext2 = activity.getApplicationContext();
                UMWorkDispatch.sendEvent(applicationContext2, C11880q.a.f67690G, CoreProtocol.getInstance(applicationContext2), null);
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> turnOnRealTimeDebug[non-persistent] dk: " + queryParameter);
                return;
            }
            AnalyticsConfig.turnOnRealTimeDebug(map);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(AnalyticsConfig.RTD_START_TIME, System.currentTimeMillis());
                if (jLongValue < 60) {
                    jLongValue = 60;
                }
                if (jLongValue > 240) {
                    jLongValue = 240;
                }
                jSONObject.put(AnalyticsConfig.RTD_PERIOD, jLongValue);
                jSONObject.put("debugkey", queryParameter);
            } catch (Throwable unused2) {
            }
            Context applicationContext3 = activity.getApplicationContext();
            UMWorkDispatch.sendEvent(applicationContext3, C11880q.a.f67689F, CoreProtocol.getInstance(applicationContext3), jSONObject);
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> turnOnRealTimeDebug[persistent] dk: " + queryParameter + "; period: " + jLongValue);
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11819cd
    /* JADX INFO: renamed from: b */
    public void mo64834b() {
    }

    @Override // com.umeng.analytics.pro.InterfaceC11819cd
    /* JADX INFO: renamed from: b */
    public void mo64835b(Activity activity) {
    }

    @Override // com.umeng.analytics.pro.InterfaceC11819cd
    /* JADX INFO: renamed from: c */
    public void mo64838c(Activity activity) {
        f67810b++;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11819cd
    /* JADX INFO: renamed from: e */
    public void mo64840e(Activity activity) {
    }

    @Override // com.umeng.analytics.pro.InterfaceC11819cd
    /* JADX INFO: renamed from: b */
    public void mo64836b(Activity activity, Bundle bundle) {
    }

    @Override // com.umeng.analytics.pro.InterfaceC11819cd
    /* JADX INFO: renamed from: c */
    public void mo64837c() {
    }

    @Override // com.umeng.analytics.pro.InterfaceC11819cd
    /* JADX INFO: renamed from: d */
    public void mo64839d(Activity activity) {
        f67810b--;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11819cd
    /* JADX INFO: renamed from: a */
    public void mo64832a(Activity activity) {
    }

    @Override // com.umeng.analytics.pro.InterfaceC11819cd
    /* JADX INFO: renamed from: a */
    public void mo64831a() {
    }
}
