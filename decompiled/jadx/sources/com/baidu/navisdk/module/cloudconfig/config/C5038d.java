package com.baidu.navisdk.module.cloudconfig.config;

import com.baidu.navisdk.model.datastruct.C4899e;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.config.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5038d {

    /* JADX INFO: renamed from: a */
    private HashMap<String, HashMap<String, C4899e>> f24061a;

    /* JADX INFO: renamed from: b */
    private HashMap<String, Boolean> f24062b;

    /* JADX INFO: renamed from: a */
    private final HashMap<String, HashMap<String, C4899e>> m23143a(JSONArray jSONArray) {
        String strOptString;
        HashMap<String, HashMap<String, C4899e>> map = new HashMap<>(4, 1.0f);
        HashMap<String, Boolean> map2 = new HashMap<>(4, 1.0f);
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("name")) != null && strOptString.length() != 0) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("widgets");
                if (jSONArrayOptJSONArray != null) {
                    HashMap<String, C4899e> mapM23145b = m23145b(jSONArrayOptJSONArray);
                    if (!mapM23145b.isEmpty()) {
                        strOptString.getClass();
                        map.put(strOptString, mapM23145b);
                    }
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("is_dimen_resolve_off", 0);
                strOptString.getClass();
                map2.put(strOptString, Boolean.valueOf(iOptInt == 1));
            }
        }
        m23144a(map2);
        return map;
    }

    /* JADX INFO: renamed from: b */
    private final HashMap<String, C4899e> m23145b(JSONArray jSONArray) {
        String strOptString;
        HashMap<String, C4899e> map = new HashMap<>(8, 1.0f);
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("widget_name")) != null && strOptString.length() != 0) {
                float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("port", 1.0d);
                float fOptDouble2 = (float) jSONObjectOptJSONObject.optDouble("land", 1.0d);
                strOptString.getClass();
                if (fOptDouble <= LlmConfig.TEMPERATURE_MIN) {
                    fOptDouble = 1.0f;
                }
                if (fOptDouble2 <= LlmConfig.TEMPERATURE_MIN) {
                    fOptDouble2 = 1.0f;
                }
                map.put(strOptString, new C4899e(strOptString, fOptDouble, fOptDouble2));
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m23149b(String str) {
        Boolean bool;
        try {
            str.getClass();
            HashMap<String, Boolean> map = this.f24062b;
            bool = map != null ? map.get(str) : null;
        } catch (Throwable th2) {
            throw th2;
        }
        return bool != null ? bool.booleanValue() : false;
    }

    /* JADX INFO: renamed from: b */
    private final synchronized void m23146b(HashMap<String, HashMap<String, C4899e>> map) {
        this.f24061a = map;
    }

    /* JADX INFO: renamed from: a */
    public final void m23148a(JSONObject jSONObject) {
        jSONObject.getClass();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rg_widget_zoom_factor");
        if (jSONArrayOptJSONArray != null) {
            HashMap<String, HashMap<String, C4899e>> mapM23143a = m23143a(jSONArrayOptJSONArray);
            if (mapM23143a.isEmpty()) {
                return;
            }
            m23146b(mapM23143a);
        }
    }

    /* JADX INFO: renamed from: a */
    private final synchronized void m23144a(HashMap<String, Boolean> map) {
        this.f24062b = map;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized HashMap<String, C4899e> m23147a(String str) {
        HashMap<String, C4899e> map;
        try {
            str.getClass();
            HashMap<String, HashMap<String, C4899e>> map2 = this.f24061a;
            map = null;
            HashMap<String, C4899e> map3 = map2 != null ? map2.get(str) : null;
            if (map3 != null && !map3.isEmpty()) {
                map = new HashMap<>(map3);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return map;
    }
}
