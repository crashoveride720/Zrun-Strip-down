package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.i5 */
/* JADX INFO: loaded from: classes3.dex */
public class C8041i5 extends C8012e4 {

    /* JADX INFO: renamed from: b */
    public int f38899b = -1;

    @Override // com.baidu.tts.C8012e4
    /* JADX INFO: renamed from: a */
    public void mo42909a(int i10, Map<String, List<String>> map, JSONObject jSONObject) {
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        int iOptInt = jSONObject.optInt("err_no");
        String strOptString = jSONObject.optString("err_msg");
        if (iOptInt == 0) {
            this.f38899b = iOptInt;
            return;
        }
        TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39341J0);
        ttsErrorM42860a.setCode(iOptInt);
        ttsErrorM42860a.setMessage(strOptString);
        ttsErrorM42860a.setThrowable(null);
    }

    @Override // com.baidu.tts.C8012e4
    /* JADX INFO: renamed from: a */
    public void mo42908a(int i10, Map<String, List<String>> map, Throwable th2, JSONObject jSONObject) {
        String string = jSONObject != null ? jSONObject.toString() : null;
        TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39339I0);
        ttsErrorM42860a.setCode(i10);
        ttsErrorM42860a.setMessage(string);
        ttsErrorM42860a.setThrowable(th2);
    }
}
