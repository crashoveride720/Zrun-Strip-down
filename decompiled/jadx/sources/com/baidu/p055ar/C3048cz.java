package com.baidu.p055ar;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.callback.IError;
import com.baidu.p055ar.content.ARResourceInfo;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.cz */
/* JADX INFO: loaded from: classes.dex */
public class C3048cz extends AbstractC3166gr<String[], ARResourceInfo> {

    /* JADX INFO: renamed from: eQ */
    private IHttpRequest f14561eQ;

    /* JADX INFO: renamed from: od */
    private C3046cx f14562od;

    /* JADX INFO: renamed from: of */
    private WeakReference<Context> f14563of;

    public C3048cz(Context context, C3046cx c3046cx) {
        this.f14563of = new WeakReference<>(context);
        this.f14562od = c3046cx;
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo13373a(String[] strArr, final ICallbackWith<ARResourceInfo> iCallbackWith, final IError iError) {
        Context context = this.f14563of.get();
        if (context == null) {
            return;
        }
        String str = strArr[0];
        String str2 = strArr[1];
        String strM14538hl = C3281kw.m14538hl();
        JSONObject jSONObjectM13378a = m13378a(context, str, str2);
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        this.f14561eQ = iHttpRequestNewRequest;
        if (iHttpRequestNewRequest == null) {
            return;
        }
        StatisticApi.onEvent(StatisticConstants.FIRST_LOAD_START_QUERY);
        this.f14561eQ.setUrl(strM14538hl).setMethod("POST").setBody(jSONObjectM13378a).enqueue(new InterfaceC3120fa() { // from class: com.baidu.ar.cz.1
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                String message;
                int code;
                if (iHttpResponse.isSuccess()) {
                    try {
                        ARResourceInfo aRResourceInfoM13371X = C3042ct.m13371X(iHttpResponse.getContent());
                        ICallbackWith iCallbackWith2 = iCallbackWith;
                        if (iCallbackWith2 != null) {
                            iCallbackWith2.run(aRResourceInfoM13371X);
                        }
                    } catch (HttpException e10) {
                        e10.printStackTrace();
                        code = e10.getCode();
                        message = e10.getMessage();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        message = e11.getMessage();
                        code = 101;
                    } catch (Exception e12) {
                        e12.printStackTrace();
                        message = e12.getMessage();
                        code = 103;
                    }
                }
                code = 0;
                message = null;
                if (TextUtils.isEmpty(message)) {
                    return;
                }
                StatisticApi.onEvent(StatisticConstants.FIRST_LOAD_QUERY_FAILURE);
                IError iError2 = iError;
                if (iError2 != null) {
                    iError2.onError(code, message, null);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                StatisticApi.onEvent(StatisticConstants.FIRST_LOAD_QUERY_FAILURE);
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
        IHttpRequest iHttpRequest = this.f14561eQ;
        if (iHttpRequest != null) {
            iHttpRequest.cancel();
            this.f14561eQ = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m13378a(Context context, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            C3046cx c3046cx = this.f14562od;
            if (c3046cx == null) {
                C3277ks.m14528k(jSONObject);
            } else {
                C3277ks.m14526a(jSONObject, c3046cx.appId, c3046cx.f14559oc);
            }
            C3277ks.m14527b(context, jSONObject);
            C3277ks.m14524a(context, jSONObject, str, str2);
            C3277ks.m14523a(context, jSONObject);
            return jSONObject;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return jSONObject;
        }
    }
}
