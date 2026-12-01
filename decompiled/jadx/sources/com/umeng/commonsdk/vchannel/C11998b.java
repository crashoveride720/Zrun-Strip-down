package com.umeng.commonsdk.vchannel;

import android.content.Context;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.commonsdk.vchannel.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11998b {

    /* JADX INFO: renamed from: b */
    private String f68554b;

    /* JADX INFO: renamed from: a */
    private String f68553a = "_$unknown";

    /* JADX INFO: renamed from: c */
    private long f68555c = 0;

    /* JADX INFO: renamed from: d */
    private long f68556d = 0;

    /* JADX INFO: renamed from: e */
    private String f68557e = C11997a.f68552j;

    /* JADX INFO: renamed from: f */
    private Map<String, Object> f68558f = null;

    public C11998b(Context context) {
        this.f68554b = UMGlobalContext.getInstance(context).getProcessName(context);
    }

    /* JADX INFO: renamed from: a */
    public String m65930a() {
        return this.f68553a;
    }

    /* JADX INFO: renamed from: b */
    public long m65934b() {
        return this.f68555c;
    }

    /* JADX INFO: renamed from: c */
    public Map<String, Object> m65935c() {
        return this.f68558f;
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m65936d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.f68553a);
            jSONObject.put("pn", this.f68554b);
            jSONObject.put("ds", this.f68556d);
            jSONObject.put("ts", this.f68555c);
            Map<String, Object> map = this.f68558f;
            if (map != null && map.size() > 0) {
                for (String str : this.f68558f.keySet()) {
                    jSONObject.put(str, this.f68558f.get(str));
                }
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(this.f68557e, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ekv", jSONArray2);
            return jSONObject3;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append("id:" + this.f68553a + SystemInfoUtil.COMMA);
        sb2.append("pn:" + this.f68554b + SystemInfoUtil.COMMA);
        sb2.append("ts:" + this.f68555c + SystemInfoUtil.COMMA);
        Map<String, Object> map = this.f68558f;
        if (map != null && map.size() > 0) {
            for (String str : this.f68558f.keySet()) {
                Object obj = this.f68558f.get(str);
                sb2.append(obj == null ? str + ": null," : str + ": " + obj.toString() + SystemInfoUtil.COMMA);
            }
        }
        sb2.append("ds:" + this.f68556d + "]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m65932a(String str) {
        this.f68553a = str;
    }

    /* JADX INFO: renamed from: a */
    public void m65931a(long j10) {
        this.f68555c = j10;
    }

    /* JADX INFO: renamed from: a */
    public void m65933a(Map<String, Object> map) {
        this.f68558f = map;
    }
}
