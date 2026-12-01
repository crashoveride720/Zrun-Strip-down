package com.umeng.analytics.pro;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.aq */
/* JADX INFO: loaded from: classes3.dex */
public class RunnableC11776aq implements Runnable {

    /* JADX INFO: renamed from: a */
    public static final String f66841a = "https://aspect-upush.umeng.com/occa/v1/event/report";

    /* JADX INFO: renamed from: b */
    public static final String f66842b = "https://cnlogs.umeng.com/ext_event";

    /* JADX INFO: renamed from: c */
    public static final String f66843c = "https://cnlogs.umeng.com/uapp_ekverr_logs";

    /* JADX INFO: renamed from: d */
    private String f66844d;

    /* JADX INFO: renamed from: e */
    private String f66845e;

    /* JADX INFO: renamed from: f */
    private String f66846f;

    public RunnableC11776aq(String str, JSONObject jSONObject, String str2) {
        this.f66846f = null;
        this.f66844d = str;
        this.f66845e = jSONObject.toString();
        this.f66846f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (TextUtils.isEmpty(this.f66845e)) {
                return;
            }
            C11775ap.m64597a(this.f66844d, this.f66845e.getBytes(), this.f66846f);
        } catch (Throwable unused) {
        }
    }

    public RunnableC11776aq(String str, JSONObject jSONObject) {
        this.f66846f = null;
        this.f66844d = str;
        this.f66845e = jSONObject.toString();
    }
}
