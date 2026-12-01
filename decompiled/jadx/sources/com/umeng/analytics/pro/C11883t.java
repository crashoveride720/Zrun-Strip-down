package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.t */
/* JADX INFO: loaded from: classes3.dex */
public class C11883t {

    /* JADX INFO: renamed from: a */
    private static final int f67730a = 0;

    /* JADX INFO: renamed from: b */
    private static final int f67731b = 1;

    /* JADX INFO: renamed from: c */
    private static final int f67732c = 2;

    /* JADX INFO: renamed from: d */
    private static final int f67733d = 3;

    /* JADX INFO: renamed from: e */
    private final long f67734e;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.t$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C11883t f67735a = new C11883t();

        private a() {
        }
    }

    private C11883t() {
        this.f67734e = 60000L;
    }

    /* JADX INFO: renamed from: a */
    private void m65207a(JSONObject jSONObject, boolean z10) {
        if (!z10 && jSONObject.has(C11869f.f67453n)) {
            jSONObject.remove(C11869f.f67453n);
        }
        if (jSONObject.has(C11869f.f67385L)) {
            jSONObject.remove(C11869f.f67385L);
        }
        if (jSONObject.has(C11869f.f67394U)) {
            jSONObject.remove(C11869f.f67394U);
        }
        if (jSONObject.has("ekv")) {
            jSONObject.remove("ekv");
        }
        if (jSONObject.has(C11869f.f67399Z)) {
            jSONObject.remove(C11869f.f67399Z);
        }
        if (jSONObject.has(C11869f.f67385L)) {
            jSONObject.remove(C11869f.f67385L);
        }
        if (jSONObject.has("userlevel")) {
            jSONObject.remove("userlevel");
        }
    }

    /* JADX INFO: renamed from: c */
    private JSONArray m65209c() {
        JSONArray jSONArray = new JSONArray();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", C11760aa.m64512a().m64527d(UMGlobalContext.getAppContext(null)));
            jSONObject.put(C11869f.f67455p, jCurrentTimeMillis);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public void m65212b(JSONObject jSONObject, Context context) {
        int iM65210a = m65210a(context);
        if (iM65210a == 1) {
            if (jSONObject.has(C11869f.f67385L)) {
                jSONObject.remove(C11869f.f67385L);
            }
            if (jSONObject.has(C11869f.f67453n)) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray(C11869f.f67453n);
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                        if (jSONObject2.has(C11869f.f67401aA)) {
                            jSONObject2.remove(C11869f.f67401aA);
                        }
                        if (jSONObject2.has(C11869f.f67402aB)) {
                            jSONObject2.remove(C11869f.f67402aB);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            C11874k.m65073a(context).m65090a(false, true);
            return;
        }
        if (iM65210a == 2) {
            if (jSONObject.has(C11869f.f67385L)) {
                jSONObject.remove(C11869f.f67385L);
            }
            if (jSONObject.has(C11869f.f67453n)) {
                jSONObject.remove(C11869f.f67453n);
            }
            try {
                jSONObject.put(C11869f.f67453n, m65209c());
            } catch (Exception unused2) {
            }
            C11874k.m65073a(context).m65090a(false, true);
            return;
        }
        if (iM65210a == 3) {
            if (jSONObject.has(C11869f.f67385L)) {
                jSONObject.remove(C11869f.f67385L);
            }
            jSONObject.remove(C11869f.f67453n);
            C11874k.m65073a(context).m65090a(false, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public int m65210a(Context context) {
        return Integer.valueOf(UMEnvelopeBuild.imprintProperty(context, "defcon", String.valueOf(0))).intValue();
    }

    /* JADX INFO: renamed from: a */
    public static C11883t m65206a() {
        return a.f67735a;
    }

    /* JADX INFO: renamed from: a */
    public void m65211a(JSONObject jSONObject, Context context) {
        int iM65210a = m65210a(context);
        if (iM65210a == 1) {
            m65207a(jSONObject, true);
            C11874k.m65073a(context).m65096b(false, true);
        } else {
            if (iM65210a == 2) {
                jSONObject.remove(C11869f.f67453n);
                try {
                    jSONObject.put(C11869f.f67453n, m65208b());
                } catch (Exception unused) {
                }
                m65207a(jSONObject, true);
                C11874k.m65073a(context).m65096b(false, true);
                return;
            }
            if (iM65210a == 3) {
                m65207a(jSONObject, false);
                C11874k.m65073a(context).m65096b(false, true);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private JSONArray m65208b() {
        JSONArray jSONArray = new JSONArray();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", C11760aa.m64512a().m64519a(UMGlobalContext.getAppContext(null)));
            jSONObject.put(C11869f.f67455p, jCurrentTimeMillis);
            jSONObject.put(C11869f.f67456q, jCurrentTimeMillis + 60000);
            jSONObject.put("duration", 60000L);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }
}
