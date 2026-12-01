package com.baidu.tts;

import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.baidu.tts.tools.CommonUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.y4 */
/* JADX INFO: loaded from: classes3.dex */
public class C8139y4 extends AbstractC7985a5 {

    /* JADX INFO: renamed from: a */
    public String f39482a;

    /* JADX INFO: renamed from: b */
    public String f39483b;

    /* JADX INFO: renamed from: c */
    public String f39484c;

    /* JADX INFO: renamed from: d */
    public EnumC8099s2 f39485d;

    /* JADX INFO: renamed from: e */
    public String f39486e;

    /* JADX INFO: renamed from: f */
    public JSONObject f39487f;

    /* JADX INFO: renamed from: g */
    public JSONArray f39488g;

    /* JADX INFO: renamed from: h */
    public JSONObject f39489h;

    /* JADX INFO: renamed from: i */
    public String f39490i;

    /* JADX INFO: renamed from: j */
    public volatile int f39491j;

    public C8139y4() {
        this.f39484c = "0";
        this.f39490i = null;
        this.f39491j = 0;
        this.f39490i = CommonUtility.generateSerialNumber();
        this.f39487f = new JSONObject();
        this.f39488g = new JSONArray();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m43059a(String str, Object obj) {
        try {
            JSONObject jSONObject = this.f39487f;
            if (jSONObject != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("online");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                        this.f39487f.put("online", jSONObjectOptJSONObject);
                        try {
                            jSONObjectOptJSONObject.put(TtsStatsUploadBag.KEY_PACKAGE_INFOS, this.f39488g);
                        } catch (JSONException e10) {
                            e10.printStackTrace();
                        }
                    }
                    jSONObjectOptJSONObject.put(str, obj);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m43062b(String str, Object obj) {
        try {
            JSONObject jSONObject = this.f39487f;
            if (jSONObject != null) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("offline");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                        this.f39487f.put("offline", jSONObjectOptJSONObject);
                    }
                    jSONObjectOptJSONObject.put(str, obj);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m43063c() {
        return this.f39490i;
    }

    public C8139y4(String str, String str2) {
        this();
        m43058a(str);
        m43061b(str2);
    }

    /* JADX INFO: renamed from: b */
    public void m43061b(String str) {
        if (str == null) {
            str = "0";
        }
        this.f39484c = str;
    }

    /* JADX INFO: renamed from: b */
    public int m43060b() {
        return this.f39491j;
    }

    /* JADX INFO: renamed from: a */
    public void m43058a(String str) {
        this.f39482a = str;
    }
}
