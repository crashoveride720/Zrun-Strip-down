package com.baidu.p055ar;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.bean.ARCaseBundleInfo;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.callback.IError;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.jg */
/* JADX INFO: loaded from: classes.dex */
class C3238jg extends AbstractC3166gr<String, String> {

    /* JADX INFO: renamed from: eQ */
    private IHttpRequest f15341eQ;

    /* JADX INFO: renamed from: of */
    private WeakReference<Context> f15342of;

    /* JADX INFO: renamed from: zW */
    private ARCaseBundleInfo f15343zW;

    /* JADX INFO: renamed from: zY */
    private C3234jc f15344zY;

    public C3238jg(Context context, ARCaseBundleInfo aRCaseBundleInfo, C3234jc c3234jc) {
        this.f15342of = new WeakReference<>(context);
        this.f15343zW = aRCaseBundleInfo;
        this.f15344zY = c3234jc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bO */
    public String m14248bO(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.getInt("errorNum") != 0) {
            throw new Exception(jSONObject.optString("errorMsg", "query res failed"));
        }
        String string = jSONObject.getString("data");
        if (TextUtils.isEmpty(string)) {
            throw new Exception("query res failed");
        }
        return string;
    }

    /* JADX INFO: renamed from: c */
    private JSONObject m14249c(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            C3277ks.m14528k(jSONObject);
            C3277ks.m14527b(context, jSONObject);
            return jSONObject;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return jSONObject;
        }
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo13373a(String str, final ICallbackWith<String> iCallbackWith, final IError iError) {
        ARCaseBundleInfo aRCaseBundleInfo;
        Context context = this.f15342of.get();
        if (context == null || (aRCaseBundleInfo = this.f15343zW) == null) {
            return;
        }
        String str2 = aRCaseBundleInfo.arKey;
        C3239jh c3239jhM14237bN = this.f15344zY.m14237bN(str);
        if (c3239jhM14237bN == null) {
            iError.onError(1, "资源不存在", null);
            return;
        }
        if (TextUtils.isEmpty(c3239jhM14237bN.f15349Ai)) {
            iError.onError(1, "资源id不存在", null);
            return;
        }
        if ("local".equals(c3239jhM14237bN.f15349Ai)) {
            iCallbackWith.run("local");
            return;
        }
        if (TextUtils.isEmpty(c3239jhM14237bN.f15350Aj)) {
            iError.onError(1, "编码不正确", null);
            return;
        }
        StatisticApi.onEvent(StatisticConstants.LOAD_START_QUERY);
        String strM14545hs = C3281kw.m14545hs();
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        this.f15341eQ = iHttpRequestNewRequest;
        iHttpRequestNewRequest.setUrl(strM14545hs).setMethod("POST").addQueryField("id", c3239jhM14237bN.f15349Ai).setBody(m14249c(context, str2)).enqueue(new InterfaceC3120fa() { // from class: com.baidu.ar.jg.1
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                String message;
                int i10;
                if (iHttpResponse.isSuccess()) {
                    try {
                        String strM14248bO = C3238jg.this.m14248bO(iHttpResponse.getContent());
                        ICallbackWith iCallbackWith2 = iCallbackWith;
                        if (iCallbackWith2 != null) {
                            iCallbackWith2.run(strM14248bO);
                        }
                    } catch (JSONException e10) {
                        e = e10;
                        e.printStackTrace();
                        message = e.getMessage();
                        i10 = 3;
                    } catch (Exception e11) {
                        e = e11;
                        e.printStackTrace();
                        message = e.getMessage();
                        i10 = 1;
                    }
                }
                i10 = 0;
                e = null;
                message = null;
                if (TextUtils.isEmpty(message)) {
                    return;
                }
                StatisticApi.onEvent(StatisticConstants.LOAD_QUERY_FAILURE);
                IError iError2 = iError;
                if (iError2 != null) {
                    iError2.onError(i10, message, e);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                StatisticApi.onEvent(StatisticConstants.LOAD_QUERY_FAILURE);
                IError iError2 = iError;
                if (iError2 != null) {
                    iError2.onError(1, httpException.getMessage(), httpException);
                }
            }
        });
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: cK */
    public void mo13374cK() {
        IHttpRequest iHttpRequest = this.f15341eQ;
        if (iHttpRequest != null) {
            iHttpRequest.cancel();
            this.f15341eQ = null;
        }
    }
}
