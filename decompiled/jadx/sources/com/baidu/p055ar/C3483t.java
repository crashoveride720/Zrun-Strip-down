package com.baidu.p055ar;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.t */
/* JADX INFO: loaded from: classes.dex */
class C3483t {
    private static final String TAG = "t";

    /* JADX INFO: renamed from: eQ */
    private IHttpRequest f16132eQ;

    /* JADX INFO: renamed from: eR */
    private ICallbackWith<String> f16133eR;

    /* JADX INFO: renamed from: a */
    private JSONObject m15156a(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            C3277ks.m14528k(jSONObject);
            C3277ks.m14527b(context, jSONObject);
            C3277ks.m14523a(context, jSONObject);
            jSONObject.put("device_platform", "");
            jSONObject.put("os_version", Build.VERSION.SDK_INT);
            jSONObject.put("device_type", Build.BRAND);
            jSONObject.put("device_id", C3277ks.m14529v(context));
            jSONObject.put("app_version", C3265kg.getVersionCode());
            jSONObject.put("manufacture", Build.MANUFACTURER);
            jSONObject.put(HttpConstants.HTTP_HARDWARE, Build.HARDWARE);
            jSONObject.put(HttpConstants.HTTP_BOARD, Build.BOARD);
            jSONObject.put("classification_id", str);
            C3264kf.m14459c(TAG, "params: " + jSONObject.toString());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: d */
    private boolean m15158d(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && jSONObject.has("common") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("common")) != null && jSONObjectOptJSONObject.has("cpu_score")) {
            Object objOpt = jSONObjectOptJSONObject.opt("cpu_score");
            if (objOpt instanceof String) {
                return Integer.parseInt((String) objOpt) > 0;
            }
            if ((objOpt instanceof Number) && Integer.parseInt(objOpt.toString()) > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public C3400o m15159w(String str) {
        if (TextUtils.isEmpty(str)) {
            if (this.f16133eR != null) {
                m15160x("response is empty");
            }
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("err_num", -1);
            if (iOptInt == 0 && jSONObject.has("data")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("classification")) {
                    C3400o c3400o = new C3400o();
                    c3400o.f15899eH = jSONObjectOptJSONObject.getJSONObject("classification");
                    c3400o.f15898eG = jSONObjectOptJSONObject.optString("classification_id", "default");
                    if (m15158d(c3400o.f15899eH) || this.f16133eR == null) {
                        return c3400o;
                    }
                    String str2 = TAG;
                    C3264kf.m14458b(str2, str);
                    m15160x("config format is error. see Logcat filter: " + str2);
                    return c3400o;
                }
            } else if (this.f16133eR != null) {
                m15160x("err_num: " + iOptInt + " " + (jSONObject.has("err_msg") ? jSONObject.getString("err_msg") : ""));
            }
        } catch (JSONException e10) {
            if (this.f16133eR != null) {
                m15160x(e10.getMessage());
            }
            e10.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    private void m15160x(String str) {
        this.f16133eR.run("fetch ability scheme config fail. " + str);
    }

    /* JADX INFO: renamed from: c */
    public void m15162c(ICallbackWith<String> iCallbackWith) {
        this.f16133eR = iCallbackWith;
    }

    public void cancel() {
        this.f16133eR = null;
        IHttpRequest iHttpRequest = this.f16132eQ;
        if (iHttpRequest != null) {
            iHttpRequest.cancel();
            this.f16132eQ = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15161a(Context context, String str, final ICallbackWith<C3400o> iCallbackWith) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest == null) {
            return;
        }
        iHttpRequestNewRequest.setMethod("POST").setUrl(C3281kw.m14546ht()).setBody(m15156a(context, str));
        iHttpRequestNewRequest.enqueue(new InterfaceC3120fa() { // from class: com.baidu.ar.t.1
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                if (!iHttpResponse.isSuccess() || iCallbackWith == null) {
                    return;
                }
                try {
                    String content = iHttpResponse.getContent();
                    C3264kf.m14459c(C3483t.TAG, "response: " + content);
                    C3400o c3400oM15159w = C3483t.this.m15159w(content);
                    if (c3400oM15159w != null) {
                        iCallbackWith.run(c3400oM15159w);
                    }
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                C3264kf.m14459c(C3483t.TAG, "" + httpException.getMessage());
            }
        });
        this.f16132eQ = iHttpRequestNewRequest;
    }
}
