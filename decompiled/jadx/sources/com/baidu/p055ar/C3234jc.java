package com.baidu.p055ar;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.jc */
/* JADX INFO: loaded from: classes.dex */
class C3234jc {

    /* JADX INFO: renamed from: zS */
    private String f15321zS;

    /* JADX INFO: renamed from: zT */
    private Map<String, C3239jh> f15322zT;

    public C3234jc(String str) {
        this.f15321zS = str;
    }

    /* JADX INFO: renamed from: gh */
    private Map<String, C3239jh> m14236gh() {
        Map<String, C3239jh> map = this.f15322zT;
        if (map != null) {
            return map;
        }
        this.f15322zT = new HashMap();
        File file = new File(this.f15321zS.concat(File.separator).concat("res_config.json"));
        if (file.exists()) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(C3271km.m14487h(file)).optJSONArray("res");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                        if (jSONObjectOptJSONObject != null) {
                            C3239jh c3239jh = new C3239jh();
                            c3239jh.f15348Ah = jSONObjectOptJSONObject.getString("resPath");
                            c3239jh.f15349Ai = jSONObjectOptJSONObject.optString("resId");
                            c3239jh.f15350Aj = jSONObjectOptJSONObject.optString("encoding");
                            c3239jh.f15351Ak = jSONObjectOptJSONObject.optString("md5");
                            this.f15322zT.put(c3239jh.f15348Ah, c3239jh);
                        }
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return this.f15322zT;
    }

    /* JADX INFO: renamed from: bN */
    public C3239jh m14237bN(String str) {
        Map<String, C3239jh> mapM14236gh = m14236gh();
        if (mapM14236gh.containsKey(str)) {
            return mapM14236gh.get(str);
        }
        return null;
    }
}
