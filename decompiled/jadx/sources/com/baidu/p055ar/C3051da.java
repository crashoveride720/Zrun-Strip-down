package com.baidu.p055ar;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.callback.IError;
import com.baidu.p055ar.content.ARResourceInfo;
import com.baidu.p055ar.content.IARCaseInfo;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.da */
/* JADX INFO: loaded from: classes.dex */
public class C3051da extends AbstractC3166gr<String, List<IARCaseInfo>> {

    /* JADX INFO: renamed from: eQ */
    private IHttpRequest f14585eQ;

    /* JADX INFO: renamed from: of */
    private WeakReference<Context> f14586of;

    public C3051da(Context context) {
        this.f14586of = new WeakReference<>(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public List<IARCaseInfo> m13406Y(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int iOptInt = jSONObject.optInt("errorNum", -1);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                if (iOptInt == 0 && jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        ARResourceInfo aRResourceInfoM13409e = m13409e(jSONArrayOptJSONArray.optJSONObject(i10));
                        if (aRResourceInfoM13409e != null) {
                            arrayList.add(aRResourceInfoM13409e);
                        }
                    }
                }
            } catch (JSONException e10) {
                C3264kf.m14458b(getClass().getName(), "parse err: " + e10.getMessage());
                return arrayList;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private JSONObject m13408c(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            C3277ks.m14528k(jSONObject);
            C3277ks.m14527b(context, jSONObject);
            C3277ks.m14524a(context, jSONObject, str, "");
            C3277ks.m14523a(context, jSONObject);
            return jSONObject;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: e */
    private ARResourceInfo m13409e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("ar_key");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        ARResourceInfo aRResourceInfo = new ARResourceInfo();
        aRResourceInfo.arKey = strOptString;
        aRResourceInfo.arType = jSONObject.optInt("ar_type");
        aRResourceInfo.thumbnailUrl = jSONObject.optString("image_url");
        aRResourceInfo.versionCode = jSONObject.optString("version_code");
        return aRResourceInfo;
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo13373a(String str, final ICallbackWith<List<IARCaseInfo>> iCallbackWith, final IError iError) {
        Context context = this.f14586of.get();
        if (context == null) {
            return;
        }
        String strM14539hm = C3281kw.m14539hm();
        JSONObject jSONObjectM13408c = m13408c(context, str);
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        this.f14585eQ = iHttpRequestNewRequest;
        if (iHttpRequestNewRequest == null) {
            return;
        }
        iHttpRequestNewRequest.setUrl(strM14539hm).setMethod("POST").setBody(jSONObjectM13408c).enqueue(new InterfaceC3120fa() { // from class: com.baidu.ar.da.1
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                String message;
                int i10;
                IError iError2;
                if (iHttpResponse.isSuccess()) {
                    try {
                        String content = iHttpResponse.getContent();
                        if (iCallbackWith != null) {
                            iCallbackWith.run(C3051da.this.m13406Y(content));
                        }
                    } catch (IOException e10) {
                        e10.printStackTrace();
                        message = e10.getMessage();
                        i10 = 101;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        message = e11.getMessage();
                        i10 = 103;
                    }
                }
                i10 = 0;
                message = null;
                if (TextUtils.isEmpty(message) || (iError2 = iError) == null) {
                    return;
                }
                iError2.onError(i10, message, null);
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                IError iError2 = iError;
                if (iError2 != null) {
                    iError2.onError(httpException.getCode(), httpException.getMessage(), httpException);
                }
            }
        });
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: cK */
    public void mo13374cK() {
        IHttpRequest iHttpRequest = this.f14585eQ;
        if (iHttpRequest != null) {
            iHttpRequest.cancel();
            this.f14585eQ = null;
        }
    }
}
