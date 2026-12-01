package com.baidu.p055ar;

import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.iu */
/* JADX INFO: loaded from: classes.dex */
public class AsyncTaskC3225iu extends AsyncTask<String, Void, List<String>> {

    /* JADX INFO: renamed from: zo */
    private a f15288zo;

    /* JADX INFO: renamed from: com.baidu.ar.iu$a */
    public interface a {
        void onPerformanceRequestFinished(List<String> list);
    }

    public AsyncTaskC3225iu(a aVar) {
        this.f15288zo = aVar;
    }

    /* JADX INFO: renamed from: bL */
    private List<String> m14219bL(String str) {
        int length;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
            JSONObject jSONObject = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.getJSONObject("statistic_swtich") : null;
            if (jSONObject != null && (length = jSONObject.length()) > 0) {
                ArrayList arrayList = new ArrayList(length);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if ("1".equals(jSONObject.opt(next))) {
                        arrayList.add(next);
                    }
                }
                return arrayList;
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: bM */
    private String m14220bM(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: gc */
    private String m14221gc() {
        return String.format("%s=%s&%s=%s&%s=%s&%s=%s&%s=%s", HttpConstants.HTTP_OS_TYPE, HttpConstants.OS_TYPE_VALUE, HttpConstants.HTTP_ENGINE_VERSION, String.valueOf(C3265kg.getVersionCode()), "manufacture", m14220bM(Build.MANUFACTURER), HttpConstants.HTTP_BOARD, m14220bM(Build.BOARD), HttpConstants.HTTP_HARDWARE, m14220bM(Build.HARDWARE));
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<String> doInBackground(String... strArr) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest == null) {
            return null;
        }
        String strM14543hq = C3281kw.m14543hq();
        iHttpRequestNewRequest.setUrl(strM14543hq).setMethod("POST").setBody(m14221gc()).addHeader("Content-Type: application/x-www-form-urlencoded");
        try {
            IHttpResponse iHttpResponseExecute = iHttpRequestNewRequest.execute();
            if (iHttpResponseExecute.isSuccess()) {
                return m14219bL(iHttpResponseExecute.getContent());
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return null;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(List<String> list) {
        super.onPostExecute(list);
        a aVar = this.f15288zo;
        if (aVar != null) {
            aVar.onPerformanceRequestFinished(list);
        }
        this.f15288zo = null;
    }
}
