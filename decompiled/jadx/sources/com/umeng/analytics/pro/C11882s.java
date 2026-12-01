package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMRTLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.s */
/* JADX INFO: loaded from: classes3.dex */
public class C11882s {
    /* JADX INFO: renamed from: a */
    public static JSONObject m65205a(Context context, long j10, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!jSONObject.has("content")) {
                return jSONObject2;
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("content");
            if (jSONObject3.has("analytics")) {
                JSONObject jSONObject4 = jSONObject3.getJSONObject("analytics");
                if (jSONObject4.has("ekv")) {
                    jSONObject4.remove("ekv");
                }
                if (jSONObject4.has(C11869f.f67399Z)) {
                    jSONObject4.remove(C11869f.f67399Z);
                }
                if (jSONObject4.has(C11869f.f67394U)) {
                    jSONObject4.remove(C11869f.f67394U);
                }
                jSONObject3.put("analytics", jSONObject4);
            }
            jSONObject2.put("content", jSONObject3);
            if (jSONObject.has("header")) {
                jSONObject2.put("header", jSONObject.getJSONObject("header"));
            }
            if (m65204a(jSONObject2) <= j10) {
                return jSONObject2;
            }
            jSONObject2 = null;
            C11874k.m65073a(context).m65105i();
            C11874k.m65073a(context).m65104h();
            C11874k.m65073a(context).m65096b(true, false);
            C11874k.m65073a(context).m65087a();
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> u-app packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m65204a(JSONObject jSONObject) {
        return jSONObject.toString().getBytes().length;
    }

    /* JADX INFO: renamed from: a */
    public static long m65203a(JSONArray jSONArray) {
        return jSONArray.toString().getBytes().length;
    }
}
