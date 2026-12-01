package com.baidu.platform.comapi.pano;

import android.net.Uri;
import android.text.TextUtils;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11869f;
import com.umeng.ccg.C11902a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.pano.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7682a {

    /* JADX INFO: renamed from: a */
    AsyncHttpClient f37221a = new AsyncHttpClient();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.pano.a$a */
    public class a extends HttpClient.ProtoResultCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ b f37222a;

        public a(b bVar) {
            this.f37222a = bVar;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            this.f37222a.mo17184a(httpStateError);
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) {
            this.f37222a.mo17185a(C7682a.this.m40938a(str));
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.pano.a$b */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo17184a(HttpClient.HttpStateError httpStateError);

        /* JADX INFO: renamed from: a */
        void mo17185a(T t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C7683b m40938a(String str) {
        if (str == null || str.equals("")) {
            return new C7683b(PanoStateError.PANO_NOT_FOUND);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
            if (jSONObjectOptJSONObject == null) {
                return new C7683b(PanoStateError.PANO_NOT_FOUND);
            }
            if (jSONObjectOptJSONObject.optInt(C11869f.f67394U) != 0) {
                return new C7683b(PanoStateError.PANO_UID_ERROR);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("content");
            if (jSONArrayOptJSONArray == null) {
                return new C7683b(PanoStateError.PANO_NOT_FOUND);
            }
            C7683b c7683b = null;
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10).optJSONObject("poiinfo");
                if (jSONObjectOptJSONObject2 != null) {
                    c7683b = new C7683b(PanoStateError.PANO_NO_ERROR);
                    c7683b.m40944a(jSONObjectOptJSONObject2.optString("PID"));
                    c7683b.m40943a(jSONObjectOptJSONObject2.optInt("hasstreet"));
                }
            }
            return c7683b;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return new C7683b(PanoStateError.PANO_NOT_FOUND);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40941a(String str, b<C7683b> bVar) {
        Uri.Builder builder = new Uri.Builder();
        if (HttpClient.isHttpsEnable) {
            builder.scheme(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS);
        } else {
            builder.scheme(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP);
        }
        builder.encodedAuthority("api.map.baidu.com");
        builder.path("/sdkproxy/lbs_androidsdk/pano/v1/");
        m40940a(builder, "qt", "poi");
        m40940a(builder, "uid", str);
        m40940a(builder, C11902a.f67838w, "0");
        String authToken = HttpClient.getAuthToken();
        if (authToken == null) {
            bVar.mo17185a(new C7683b(PanoStateError.PANO_NO_TOKEN));
            return;
        }
        m40940a(builder, "token", authToken);
        this.f37221a.get(m40939a(builder), new a(bVar));
    }

    /* JADX INFO: renamed from: a */
    private void m40940a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* JADX INFO: renamed from: a */
    private String m40939a(Uri.Builder builder) {
        Uri.Builder builderBuildUpon = Uri.parse(builder.build().toString() + HttpClient.getPhoneInfo()).buildUpon();
        builderBuildUpon.appendQueryParameter(HttpConstants.SIGN, AppMD5.getSignMD5String(builderBuildUpon.build().getEncodedQuery()));
        return builderBuildUpon.build().toString();
    }
}
