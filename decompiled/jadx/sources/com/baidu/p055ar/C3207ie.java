package com.baidu.p055ar;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.ihttp.Downloader;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.HttpFactory;
import com.baidu.p055ar.ihttp.IHttpRequest;
import com.baidu.p055ar.ihttp.IHttpResponse;
import com.baidu.p055ar.ihttp.IProgressCallback;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.watchtool.tool.upgrade.OTAManager;
import com.umeng.analytics.pro.C11807bt;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.ie */
/* JADX INFO: loaded from: classes.dex */
public class C3207ie {
    private ICallbackWith<String> mErrorCallback;

    /* JADX INFO: renamed from: yk */
    private File f15192yk;

    /* JADX INFO: renamed from: yl */
    private File f15193yl;

    /* JADX INFO: renamed from: ym */
    private IHttpRequest f15194ym;

    public C3207ie(Context context, File file) {
        this.f15192yk = file;
        this.f15193yl = new File(context.getFilesDir(), "tmp");
    }

    /* JADX INFO: renamed from: b */
    private IHttpRequest m14112b(String str, final ICallback iCallback, IProgressCallback iProgressCallback) {
        if (TextUtils.isEmpty(str)) {
            m14114bx("资源不存在");
            return null;
        }
        C3271km.m14490k(this.f15192yk);
        C3271km.m14483d(this.f15193yl);
        final File file = new File(this.f15193yl, C3274kp.m14506cp(str) + OTAManager.OTA_ZIP_SUFFIX);
        if (!file.exists() || !C3282kx.m14555b(file, this.f15192yk)) {
            return new Downloader(str).downloadAsync(file.getAbsolutePath(), new ICallbackWith<Integer>() { // from class: com.baidu.ar.ie.3
                @Override // com.baidu.p055ar.callback.ICallbackWith
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void run(Integer num) throws Throwable {
                    boolean zM14555b = C3282kx.m14555b(file, C3207ie.this.f15192yk);
                    C3207ie c3207ie = C3207ie.this;
                    if (!zM14555b) {
                        c3207ie.m14114bx("zip res fail");
                        return;
                    }
                    C3271km.m14491l(c3207ie.f15192yk);
                    ICallback iCallback2 = iCallback;
                    if (iCallback2 != null) {
                        iCallback2.run();
                    }
                }
            }, new ICallbackWith<Exception>() { // from class: com.baidu.ar.ie.4
                @Override // com.baidu.p055ar.callback.ICallbackWith
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public void run(Exception exc) {
                    C3207ie.this.m14114bx(exc.getMessage());
                }
            }, iProgressCallback);
        }
        C3271km.m14491l(this.f15192yk);
        if (iCallback != null) {
            iCallback.run();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bx */
    public void m14114bx(final String str) {
        C3264kf.m14463cl("dumixres fail: " + str);
        C3280kv.runOnUiThread(new Runnable() { // from class: com.baidu.ar.ie.2
            @Override // java.lang.Runnable
            public void run() {
                if (C3207ie.this.mErrorCallback != null) {
                    C3207ie.this.mErrorCallback.run(str);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m14116a(final String[] strArr, final ICallbackWith<Map<String, String>> iCallbackWith) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        if (iHttpRequestNewRequest == null) {
            m14114bx("current dumix sdk is not support http request");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (i10 > 0) {
                sb2.append(SystemInfoUtil.COMMA);
            }
            sb2.append(strArr[i10]);
        }
        iHttpRequestNewRequest.setMethod("POST").setUrl(C3281kw.f15577Dx + "/ar-client/get_library").addFormField(HttpConstants.HTTP_ENGINE_VERSION, Integer.valueOf(C3265kg.getVersionCode())).addFormField(C11807bt.f67116x, HttpConstants.OS_TYPE_VALUE).addFormField("business", sb2.toString()).addFormField(HttpConstants.OS_CPU_ABI, Build.CPU_ABI);
        iHttpRequestNewRequest.enqueue(new InterfaceC3120fa() { // from class: com.baidu.ar.ie.1
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) {
                try {
                    ICallbackWith iCallbackWith2 = iCallbackWith;
                    if (iCallbackWith2 != null) {
                        iCallbackWith2.run(C3207ie.this.m14110a(strArr, iHttpResponse));
                    }
                } catch (Exception e10) {
                    C3207ie.this.m14114bx(e10.getMessage());
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                C3207ie.this.m14114bx(httpException.getCode() == 1 ? "网络不给力" : httpException.getMessage());
            }
        });
        this.f15194ym = iHttpRequestNewRequest;
    }

    /* JADX INFO: renamed from: fO */
    public void m14117fO() {
        IHttpRequest iHttpRequest = this.f15194ym;
        if (iHttpRequest != null) {
            iHttpRequest.cancel();
            this.f15194ym = null;
        }
    }

    public void release() {
        this.mErrorCallback = null;
        m14117fO();
    }

    public void setErrorCallback(ICallbackWith<String> iCallbackWith) {
        this.mErrorCallback = iCallbackWith;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Map<String, String> m14110a(String[] strArr, IHttpResponse iHttpResponse) throws Exception {
        JSONObject jSONObjectOptJSONObject;
        if (!iHttpResponse.isSuccess()) {
            throw new Exception(iHttpResponse.getMessage());
        }
        String content = iHttpResponse.getContent();
        if (TextUtils.isEmpty(content)) {
            throw new Exception("response is empty");
        }
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject(content);
        if (jSONObject.has("data") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
            for (String str : strArr) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str);
                map.put(str, jSONObjectOptJSONObject2 == null ? "" : jSONObjectOptJSONObject2.optString("url"));
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public void m14115a(String str, ICallback iCallback, IProgressCallback iProgressCallback) {
        IHttpRequest iHttpRequest = this.f15194ym;
        if (iHttpRequest != null) {
            iHttpRequest.cancel();
        }
        this.f15194ym = m14112b(str, iCallback, iProgressCallback);
    }
}
