package com.baidu.tts;

import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.o3 */
/* JADX INFO: loaded from: classes3.dex */
public class CallableC8077o3 implements Callable<String> {

    /* JADX INFO: renamed from: a */
    public JSONArray f39069a;

    public CallableC8077o3(JSONArray jSONArray) {
        this.f39069a = jSONArray;
    }

    @Override // java.util.concurrent.Callable
    public String call() throws Exception {
        String string;
        C7984a4 c7984a4 = new C7984a4();
        EnumC8137y2 enumC8137y2 = EnumC8137y2.MODEL_SERVER;
        String str = enumC8137y2.f39466a;
        String strM43053b = enumC8137y2.m43053b();
        String strM43052a = enumC8137y2.m43052a();
        HashMap map = new HashMap();
        map.put("Host", strM43052a);
        c7984a4.f38518f = map;
        try {
            JSONObject jSONObject = new JSONObject();
            EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
            jSONObject.put("func", "checkUpdate");
            jSONObject.put("modelsinfo", this.f39069a);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        String[] strArr = {""};
        c7984a4.m42843a(strM43053b, string, "POST", new C8071n3(this, strArr, str, strM43053b));
        return strArr[0];
    }
}
