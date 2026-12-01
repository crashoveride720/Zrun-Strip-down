package com.baidu.tts;

import com.baidu.tts.client.model.ModelBags;
import com.baidu.tts.jni.EmbeddedSynthesizerEngine;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.t3 */
/* JADX INFO: loaded from: classes3.dex */
public class CallableC8106t3 implements Callable<ModelBags> {
    @Override // java.util.concurrent.Callable
    public ModelBags call() throws Exception {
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
            JSONObject jSONObject = new JSONObject(EmbeddedSynthesizerEngine.bdTTSGetEngineParam());
            EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
            jSONObject.put("func", "getDefaultList");
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        C8083p3 c8083p3 = new C8083p3();
        c7984a4.m42843a(strM43053b, string, "POST", c8083p3);
        ModelBags modelBags = c8083p3.f39087c;
        if (c8083p3.f39086b != null) {
            C7998c4.m42861a().m42865a(str, strM43053b);
        }
        return modelBags;
    }
}
