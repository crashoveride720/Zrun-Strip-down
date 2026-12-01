package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.model.ModelFileBags;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.s3 */
/* JADX INFO: loaded from: classes3.dex */
public class C8100s3 extends C8012e4 {

    /* JADX INFO: renamed from: b */
    public TtsError f39232b;

    /* JADX INFO: renamed from: c */
    public ModelFileBags f39233c;

    @Override // com.baidu.tts.C8012e4
    /* JADX INFO: renamed from: a */
    public void mo42909a(int i10, Map<String, List<String>> map, JSONObject jSONObject) {
        LoggerProxy.m42870d("GetModelFileInfosHttpHandler", "onSuccess response=" + jSONObject);
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        int iOptInt = jSONObject.optInt("err_no");
        String strOptString = jSONObject.optString("err_msg");
        if (iOptInt == 0 || iOptInt == -4005) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            ModelFileBags modelFileBags = new ModelFileBags();
            this.f39233c = modelFileBags;
            modelFileBags.parseJson(jSONArrayOptJSONArray);
            return;
        }
        TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39341J0);
        ttsErrorM42860a.setCode(iOptInt);
        ttsErrorM42860a.setMessage(strOptString);
        ttsErrorM42860a.setThrowable(null);
        this.f39232b = ttsErrorM42860a;
    }

    @Override // com.baidu.tts.C8012e4
    /* JADX INFO: renamed from: a */
    public void mo42908a(int i10, Map<String, List<String>> map, Throwable th2, JSONObject jSONObject) {
        LoggerProxy.m42870d("GetModelFileInfosHttpHandler", "onFailure2");
        String string = jSONObject != null ? jSONObject.toString() : null;
        TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39339I0);
        ttsErrorM42860a.setCode(i10);
        ttsErrorM42860a.setMessage(string);
        ttsErrorM42860a.setThrowable(th2);
        this.f39232b = ttsErrorM42860a;
    }
}
