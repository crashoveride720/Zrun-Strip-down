package com.baidu.tts;

import android.text.TextUtils;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.n3 */
/* JADX INFO: loaded from: classes3.dex */
public class C8071n3 extends AbstractC8040i4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String[] f39038b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f39039c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f39040d;

    public C8071n3(CallableC8077o3 callableC8077o3, String[] strArr, String str, String str2) {
        this.f39038b = strArr;
        this.f39039c = str;
        this.f39040d = str2;
    }

    @Override // com.baidu.tts.AbstractC8040i4
    /* JADX INFO: renamed from: a */
    public void mo42851a(int i10, Map<String, List<String>> map, String str, byte[] bArr) {
        String str2 = new String(bArr);
        LoggerProxy.m42870d("GetServerModelsWork", "statusCode: " + i10 + " response: " + new String(bArr));
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if ("0".equals(jSONObject.optString("err_no"))) {
                this.f39038b[0] = jSONObject.optString("info");
                C7998c4.m42861a().m42865a(this.f39039c, this.f39040d);
            }
        } catch (Exception e10) {
            LoggerProxy.m42870d("GetServerModelsWork", "parse:" + e10.toString());
        }
    }

    @Override // com.baidu.tts.AbstractC8040i4
    /* JADX INFO: renamed from: a */
    public void mo42852a(int i10, Map<String, List<String>> map, String str, byte[] bArr, Throwable th2) {
        LoggerProxy.m42870d("GetServerModelsWork", "onFileure statusCode:" + i10);
    }
}
