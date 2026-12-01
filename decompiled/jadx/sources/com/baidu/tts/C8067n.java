package com.baidu.tts;

import android.text.TextUtils;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.n */
/* JADX INFO: loaded from: classes3.dex */
public class C8067n extends AbstractC8040i4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8073o.a f39027b;

    public C8067n(C8073o c8073o, C8073o.a aVar) {
        this.f39027b = aVar;
    }

    @Override // com.baidu.tts.AbstractC8040i4
    /* JADX INFO: renamed from: a */
    public void mo42851a(int i10, Map<String, List<String>> map, String str, byte[] bArr) {
        String str2 = new String(bArr);
        LoggerProxy.m42870d("OnlineAuth", "body=" + str2 + "--code=" + i10);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has("access_token")) {
                this.f39027b.f39050b = jSONObject.getString("access_token");
            } else {
                this.f39027b.m43004a(C7997c3.m42859a().m42860a(EnumC8131x2.f39371d));
            }
            if (jSONObject.has("expires_in")) {
                this.f39027b.f39051c = System.nanoTime() + (Math.min(jSONObject.getInt("expires_in"), 86400L) * 1000000000);
            }
        } catch (JSONException e10) {
            LoggerProxy.m42870d("OnlineAuth", "parse:" + e10.toString());
        } catch (Exception e11) {
            LoggerProxy.m42870d("OnlineAuth", "parse:" + e11.toString());
        }
    }

    @Override // com.baidu.tts.AbstractC8040i4
    /* JADX INFO: renamed from: a */
    public void mo42852a(int i10, Map<String, List<String>> map, String str, byte[] bArr, Throwable th2) {
        this.f39027b.m43004a(C7997c3.m42859a().m42860a(EnumC8131x2.f39371d));
    }
}
