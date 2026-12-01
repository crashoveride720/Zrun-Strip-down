package com.baidu.tts;

import com.baidu.mapapi.SDKInitializer;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.baidu.tts.j2 */
/* JADX INFO: loaded from: classes3.dex */
public class C8045j2 {

    /* JADX INFO: renamed from: a */
    public int f38914a;

    /* JADX INFO: renamed from: b */
    public int f38915b;

    /* JADX INFO: renamed from: c */
    public String f38916c;

    /* JADX INFO: renamed from: d */
    public int f38917d;

    /* JADX INFO: renamed from: e */
    public String f38918e;

    /* JADX INFO: renamed from: f */
    public long f38919f;

    /* JADX INFO: renamed from: g */
    public long f38920g;

    /* JADX INFO: renamed from: h */
    public JSONArray f38921h;

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m42964a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("index", Integer.valueOf(this.f38915b));
        String str = this.f38918e;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("sn", str);
        linkedHashMap.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(this.f38917d));
        linkedHashMap.put("sub_error_code", Integer.valueOf(this.f38914a));
        linkedHashMap.put("error_des", this.f38916c);
        linkedHashMap.put("time_online", Long.valueOf(this.f38919f));
        linkedHashMap.put("time_offline", Long.valueOf(this.f38920g));
        Object obj = this.f38921h;
        if (obj == null) {
            obj = "{}";
        }
        linkedHashMap.put("speak_caton", obj);
        return linkedHashMap;
    }
}
