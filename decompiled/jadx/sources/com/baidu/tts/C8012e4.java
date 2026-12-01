package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.e4 */
/* JADX INFO: loaded from: classes3.dex */
public class C8012e4 extends AbstractC8040i4 {
    /* JADX INFO: renamed from: a */
    public final JSONObject m42907a(byte[] bArr) throws JSONException {
        String str;
        if (bArr == null) {
            return null;
        }
        try {
            str = new String(bArr, DataUtil.UTF8);
            if (str.startsWith("\ufeff")) {
                str = str.substring(1);
            }
        } catch (UnsupportedEncodingException e10) {
            LoggerProxy.m42871e("JsonResponseHandler", "Encoding response into string failed" + e10.toString());
            str = null;
        }
        if (str != null) {
            return new JSONObject(str.trim());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void mo42908a(int i10, Map<String, List<String>> map, Throwable th2, JSONObject jSONObject) {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void mo42909a(int i10, Map<String, List<String>> map, JSONObject jSONObject) {
        throw null;
    }

    @Override // com.baidu.tts.AbstractC8040i4
    /* JADX INFO: renamed from: a */
    public void mo42851a(int i10, Map<String, List<String>> map, String str, byte[] bArr) {
        try {
            JSONObject jSONObjectM42907a = m42907a(bArr);
            if (jSONObjectM42907a != null) {
                mo42909a(i10, map, jSONObjectM42907a);
            } else {
                mo42908a(i10, map, new JSONException("Unexpected response type JsonResponseHandler"), (JSONObject) null);
            }
        } catch (JSONException e10) {
            mo42908a(i10, map, e10, (JSONObject) null);
            e10.printStackTrace();
        }
    }

    @Override // com.baidu.tts.AbstractC8040i4
    /* JADX INFO: renamed from: a */
    public void mo42852a(int i10, Map<String, List<String>> map, String str, byte[] bArr, Throwable th2) {
    }
}
