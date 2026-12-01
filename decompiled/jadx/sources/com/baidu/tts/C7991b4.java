package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.CommonUtility;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.b4 */
/* JADX INFO: loaded from: classes3.dex */
public class C7991b4 extends AbstractC8040i4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f38549b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String[] f38550c;

    public C7991b4(C7998c4 c7998c4, String str, String[] strArr) {
        this.f38549b = str;
        this.f38550c = strArr;
    }

    @Override // com.baidu.tts.AbstractC8040i4
    /* JADX INFO: renamed from: a */
    public void mo42851a(int i10, Map<String, List<String>> map, String str, byte[] bArr) {
        String string;
        String str2 = "";
        try {
            String str3 = new String(bArr);
            LoggerProxy.m42870d("HttpDNS", "response: ".concat(str3));
            JSONObject jSONObject = new JSONObject(str3);
            try {
                string = jSONObject.getJSONObject("data").getJSONObject(this.f38549b).getJSONArray("ip").getString(0);
            } catch (Exception e10) {
                LoggerProxy.m42870d("HttpDNS", "JSONException " + e10.toString());
                string = "";
            }
            try {
                JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONObject(this.f38549b).getJSONArray("ipv6");
                String string2 = jSONArray.length() >= 1 ? jSONArray.getString(0) : "";
                try {
                    if (string2.isEmpty()) {
                        string2 = jSONObject.getJSONObject("ext-info").getJSONObject("ipv6-group").getJSONObject(this.f38549b).getJSONArray("ipv6").getString(0);
                    }
                    if (string2.isEmpty()) {
                        str2 = string2;
                    } else {
                        boolean zPing6 = CommonUtility.ping6(string2);
                        LoggerProxy.m42870d("HttpDNS", "ipv6 isConnect:" + zPing6);
                        if (zPing6) {
                            str2 = "[" + string2 + "]";
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                    str2 = string2;
                    LoggerProxy.m42870d("HttpDNS", "JSONException " + e.toString());
                }
            } catch (Exception e12) {
                e = e12;
            }
            LoggerProxy.m42870d("HttpDNS", "ipv6: " + str2 + " ipv4: " + string);
            boolean zIsEmpty = str2.isEmpty();
            String[] strArr = this.f38550c;
            if (zIsEmpty) {
                strArr[0] = string;
            } else {
                strArr[0] = str2;
            }
        } catch (JSONException e13) {
            LoggerProxy.m42870d("HttpDNS", "JSONException " + e13.toString());
        }
    }

    @Override // com.baidu.tts.AbstractC8040i4
    /* JADX INFO: renamed from: a */
    public void mo42852a(int i10, Map<String, List<String>> map, String str, byte[] bArr, Throwable th2) {
        LoggerProxy.m42870d("HttpDNS", "onFailure statusCode: " + i10 + " responseBody: null");
    }
}
