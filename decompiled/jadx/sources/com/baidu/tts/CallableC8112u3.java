package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.client.model.ModelFileBags;
import com.baidu.tts.tools.JsonTool;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.u3 */
/* JADX INFO: loaded from: classes3.dex */
public class CallableC8112u3 implements Callable<ModelFileBags> {

    /* JADX INFO: renamed from: a */
    public Set<String> f39289a;

    public CallableC8112u3(Set<String> set) {
        this.f39289a = set;
    }

    @Override // java.util.concurrent.Callable
    public ModelFileBags call() throws Exception {
        String string;
        C7984a4 c7984a4 = new C7984a4();
        EnumC8137y2 enumC8137y2 = EnumC8137y2.MODEL_SERVER;
        String str = enumC8137y2.f39466a;
        String str2 = enumC8137y2.m43053b() + "https=1";
        String strM43052a = enumC8137y2.m43052a();
        HashMap map = new HashMap();
        map.put("Host", strM43052a);
        c7984a4.f38518f = map;
        try {
            JSONObject jSONObject = new JSONObject();
            EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
            jSONObject.put("func", "getURL");
            jSONObject.put("iversion", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            jSONObject.put("id", JsonTool.fromSetToJson(this.f39289a));
            LoggerProxy.m42870d("GetServerModelFileInfosWork", "geturl params=" + jSONObject.toString());
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        C8100s3 c8100s3 = new C8100s3();
        c7984a4.m42843a(str2, string, "POST", c8100s3);
        ModelFileBags modelFileBags = c8100s3.f39233c;
        if (c8100s3.f39232b != null) {
            C7998c4.m42861a().m42865a(str, str2);
        }
        return modelFileBags;
    }
}
