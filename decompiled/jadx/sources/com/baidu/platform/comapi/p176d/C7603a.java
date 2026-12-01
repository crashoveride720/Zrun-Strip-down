package com.baidu.platform.comapi.p176d;

import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.platform.comapi.logstatistics.LogStatistics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.d.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7603a {

    /* JADX INFO: renamed from: a */
    private static JSONObject f36696a;

    /* JADX INFO: renamed from: b */
    public static C7603a f36697b;

    /* JADX INFO: renamed from: c */
    private LogStatistics f36698c = null;

    /* JADX INFO: renamed from: b */
    private void m40653b() {
        f36696a = null;
        f36696a = new JSONObject();
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m40654a(String str) {
        boolean zM40670a;
        try {
            if (this.f36698c == null) {
                this.f36698c = LogStatistics.getInstance();
            }
            if (this.f36698c != null) {
                JSONObject jSONObject = f36696a;
                zM40670a = (jSONObject == null || jSONObject.length() <= 0) ? this.f36698c.m40670a(FeatureCodes.BASIC_FILTER, 1, str, (String) null) : this.f36698c.m40670a(FeatureCodes.BASIC_FILTER, 1, str, f36696a.toString());
                m40653b();
            } else {
                zM40670a = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return zM40670a;
    }

    /* JADX INFO: renamed from: a */
    public static C7603a m40652a() {
        if (f36697b == null) {
            f36697b = new C7603a();
        }
        if (f36696a == null) {
            f36696a = new JSONObject();
        }
        return f36697b;
    }
}
