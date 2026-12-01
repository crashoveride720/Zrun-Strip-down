package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cc */
/* JADX INFO: loaded from: classes3.dex */
public class C11818cc implements InterfaceC11817cb {

    /* JADX INFO: renamed from: a */
    private static final String f67220a = "cache_domain";

    /* JADX INFO: renamed from: b */
    private static volatile String f67221b = "";

    /* JADX INFO: renamed from: com.umeng.analytics.pro.cc$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C11818cc f67222a = new C11818cc();

        private a() {
        }
    }

    private C11818cc() {
        m64828d();
    }

    /* JADX INFO: renamed from: b */
    public static C11818cc m64827b() {
        return a.f67222a;
    }

    /* JADX INFO: renamed from: d */
    private void m64828d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext());
        if (sharedPreferences != null) {
            f67221b = sharedPreferences.getString(f67220a, "");
        }
    }

    /* JADX INFO: renamed from: e */
    private void m64829e() {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext());
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(f67220a, f67221b).commit();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11817cb
    /* JADX INFO: renamed from: a */
    public void mo64825a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(JNISearchConst.JNI_SHOP_OPEN_TIME_COLOR) && jSONObject.getInt(JNISearchConst.JNI_SHOP_OPEN_TIME_COLOR) == 0 && jSONObject.has("Answer")) {
                String strOptString = jSONObject.optString("Answer");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                String strOptString2 = jSONObject.has("ip") ? jSONObject.optString("ip") : "";
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> domain下发结果：" + strOptString);
                if (!TextUtils.isEmpty(strOptString2)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> 对应domain下发请求ip：" + strOptString2);
                }
                f67221b = strOptString;
                m64829e();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public String m64830c() {
        return f67221b;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11817cb
    /* JADX INFO: renamed from: a */
    public void mo64826a(Throwable th2) {
    }

    @Override // com.umeng.analytics.pro.InterfaceC11817cb
    /* JADX INFO: renamed from: a */
    public void mo64824a() {
    }
}
