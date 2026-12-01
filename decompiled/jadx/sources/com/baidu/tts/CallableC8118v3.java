package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.client.model.Conditions;
import com.baidu.tts.client.model.ModelBags;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.v3 */
/* JADX INFO: loaded from: classes3.dex */
public class CallableC8118v3 implements Callable<ModelBags> {

    /* JADX INFO: renamed from: a */
    public Conditions f39301a;

    public CallableC8118v3(Conditions conditions) {
        this.f39301a = conditions;
    }

    @Override // java.util.concurrent.Callable
    public ModelBags call() throws Exception {
        C7984a4 c7984a4 = new C7984a4();
        EnumC8137y2 enumC8137y2 = EnumC8137y2.MODEL_SERVER;
        String str = enumC8137y2.f39466a;
        String strM43053b = enumC8137y2.m43053b();
        String strM43052a = enumC8137y2.m43052a();
        HashMap map = new HashMap();
        map.put("Host", strM43052a);
        c7984a4.f38518f = map;
        JSONObject jSONConditions = this.f39301a.getJSONConditions();
        try {
            EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
            jSONConditions.put("iversion", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            jSONConditions.put("func", "getList");
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        String string = jSONConditions.toString();
        LoggerProxy.m42870d("GetServerModelsWork", "getlist params=" + string);
        C8083p3 c8083p3 = new C8083p3();
        c7984a4.m42843a(strM43053b, string, "POST", c8083p3);
        ModelBags modelBags = c8083p3.f39087c;
        if (c8083p3.f39086b != null) {
            C7998c4.m42861a().m42865a(str, strM43053b);
        }
        return modelBags;
    }
}
