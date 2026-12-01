package com.artillery.wechat.verification;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Keep;
import com.artillery.wechat.exts.AbstractC2763b;
import com.artillery.wechat.exts.SerializationExtsKt;
import com.artillery.wechat.model.SliderChallenge;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import jo.C15099c;
import jp.C15114a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import np.AbstractC16581b;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20795m0;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class SliderVerificationActivity extends Activity {
    public static final String BRIDGE_JS = "\n            (function() {\n              if (window.WeixinJSBridge) return;\n              window.WeixinJSBridge = {\n                _callbacks: {}, _events: {}, _id: 1,\n                invoke: function(name, data, callback) {\n                  var callbackId = 'cb_' + (this._id++);\n                  if (typeof callback === 'function') this._callbacks[callbackId] = callback;\n                  if (window.WeixinJSBridgeNative && window.WeixinJSBridgeNative.postMessage) {\n                    window.WeixinJSBridgeNative.postMessage(JSON.stringify({name:name,data:data||{},callbackId:callbackId}));\n                  }\n                },\n                call: function(name, data, callback) { return this.invoke(name, data, callback); },\n                on: function(name, callback) {\n                  if (typeof callback !== 'function') return;\n                  var handlers = this._events[name] || (this._events[name] = []);\n                  handlers.push(callback);\n                },\n                _emit: function(name, data) {\n                  var handlers = this._events[name] || [];\n                  handlers.slice().forEach(function(handler) {\n                    try { handler(data || {}); } catch (_) {}\n                  });\n                },\n                _nativeCallback: function(callbackId, response) {\n                  if (this._callbacks[callbackId]) {\n                    try { this._callbacks[callbackId](response); }\n                    finally { delete this._callbacks[callbackId]; }\n                  }\n                }\n              };\n            })();\n        ";
    private static final String BRIDGE_NAME = "WeixinJSBridgeNative";
    private static final OkHttpClient CALLBACK_CLIENT;
    public static final C2866a Companion = new C2866a(null);
    private static final String EXTRA_CHALLENGE = "com.artillery.wechat.slider.CHALLENGE";
    private static WeakReference<SliderVerificationActivity> activeActivity;
    private SliderChallenge challenge;
    private boolean completed;
    private boolean manualDismissRequested;
    private ProgressBar progressBar;
    private WebView webView;

    @Keep
    public final class WeixinBridge {
        public WeixinBridge() {
        }

        /* JADX INFO: renamed from: a */
        public static void m12565a(SliderVerificationActivity sliderVerificationActivity) {
            Toast.makeText(sliderVerificationActivity, "暂不支持该服务", 0).show();
            sliderVerificationActivity.finish();
        }

        /* JADX INFO: renamed from: b */
        public static void m12566b(SliderVerificationActivity sliderVerificationActivity, JSONObject jSONObject, String str) throws JSONException {
            String strOptString = jSONObject.optString("next_step");
            strOptString.getClass();
            str.getClass();
            sliderVerificationActivity.finishVerification(strOptString, str);
        }

        /* JADX INFO: renamed from: c */
        public static void m12567c(SliderVerificationActivity sliderVerificationActivity) {
            Toast.makeText(sliderVerificationActivity, "服务异常，请重新尝试", 0).show();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:84:0x0183  */
        /* JADX WARN: Instruction removed from duplicated block: B:84:0x0183, please report this as an issue */
        @JavascriptInterface
        public final void postMessage(String str) throws JSONException {
            Object objM95611b;
            str.getClass();
            try {
                C20233o.a aVar = C20233o.f100018b;
                objM95611b = C20233o.m95611b(new JSONObject(str));
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
            }
            SliderChallenge sliderChallenge = null;
            if (C20233o.m95616g(objM95611b)) {
                objM95611b = null;
            }
            JSONObject jSONObject = (JSONObject) objM95611b;
            if (jSONObject == null) {
                return;
            }
            String strOptString = jSONObject.optString("name");
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            final String strOptString2 = jSONObject.optString("callbackId");
            JSONObject jSONObject2 = new JSONObject();
            if (strOptString != null) {
                switch (strOptString) {
                    case "mmsf0001":
                        JSONObject jSONObjectPut = jSONObject2.put("err_msg", "mmsf0001:ok");
                        SliderChallenge sliderChallenge2 = SliderVerificationActivity.this.challenge;
                        if (sliderChallenge2 == null) {
                            C15526s.m79949m("challenge");
                        } else {
                            sliderChallenge = sliderChallenge2;
                        }
                        jSONObjectPut.put("securityInfo", sliderChallenge.getUuid());
                        break;
                    case "checkJsApi":
                        JSONObject jSONObject3 = new JSONObject();
                        Object objOpt = jSONObjectOptJSONObject.opt("jsApiList");
                        if (objOpt instanceof JSONArray) {
                            JSONArray jSONArray = (JSONArray) objOpt;
                            int length = jSONArray.length();
                            for (int i10 = 0; i10 < length; i10++) {
                                String strOptString3 = jSONArray.optString(i10);
                                if (C19614g0.m93923o0(strOptString3)) {
                                    strOptString3 = null;
                                }
                                if (strOptString3 != null) {
                                    jSONObject3.put(strOptString3, true);
                                }
                            }
                        } else {
                            String string = objOpt != null ? objOpt.toString() : null;
                            if (string == null) {
                                string = "";
                            }
                            Iterator it = C19614g0.m93878O0(string, new char[]{','}, false, 0, 6, null).iterator();
                            while (it.hasNext()) {
                                String string2 = C19614g0.m93920m1((String) it.next()).toString();
                                if (C19614g0.m93923o0(string2)) {
                                    string2 = null;
                                }
                                if (string2 != null) {
                                    jSONObject3.put(string2, true);
                                }
                            }
                        }
                        jSONObject2.put("checkResult", jSONObject3).put("err_msg", "checkJsApi:ok");
                        break;
                    case "consoleLog":
                        C20221e0 c20221e0 = C20221e0.f100007a;
                        break;
                    case "closeWindowAndGoNext":
                        final SliderVerificationActivity sliderVerificationActivity = SliderVerificationActivity.this;
                        sliderVerificationActivity.runOnUiThread(new Runnable() { // from class: com.artillery.wechat.verification.j
                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                SliderVerificationActivity.WeixinBridge.m12566b(sliderVerificationActivity, jSONObjectOptJSONObject, strOptString2);
                            }
                        });
                        break;
                    case "getCCData":
                        JSONObject jSONObjectPut2 = jSONObject2.put("err_msg", "getCCData:ok");
                        SliderChallenge sliderChallenge3 = SliderVerificationActivity.this.challenge;
                        if (sliderChallenge3 == null) {
                            C15526s.m79949m("challenge");
                        } else {
                            sliderChallenge = sliderChallenge3;
                        }
                        jSONObjectPut2.put("data", sliderChallenge.getCcd());
                        break;
                    case "internelWxFaceVerify":
                        jSONObject2.put("err_msg", "internelWxFaceVerify:not_supported");
                        SliderVerificationActivity sliderVerificationActivity2 = SliderVerificationActivity.this;
                        strOptString2.getClass();
                        sliderVerificationActivity2.sendJsCallback(strOptString2, jSONObject2);
                        final SliderVerificationActivity sliderVerificationActivity3 = SliderVerificationActivity.this;
                        sliderVerificationActivity3.runOnUiThread(new Runnable() { // from class: com.artillery.wechat.verification.i
                            @Override // java.lang.Runnable
                            public final void run() {
                                SliderVerificationActivity.WeixinBridge.m12565a(sliderVerificationActivity3);
                            }
                        });
                        break;
                    case "consoleError":
                        final SliderVerificationActivity sliderVerificationActivity4 = SliderVerificationActivity.this;
                        sliderVerificationActivity4.runOnUiThread(new Runnable() { // from class: com.artillery.wechat.verification.h
                            @Override // java.lang.Runnable
                            public final void run() {
                                SliderVerificationActivity.WeixinBridge.m12567c(sliderVerificationActivity4);
                            }
                        });
                        C20221e0 c20221e1 = C20221e0.f100007a;
                        break;
                    default:
                        jSONObject2.put("err_msg", strOptString + ":ok");
                        break;
                }
                return;
            }
            jSONObject2.put("err_msg", strOptString + ":ok");
            if (jSONObject2.length() > 0) {
                SliderVerificationActivity sliderVerificationActivity5 = SliderVerificationActivity.this;
                strOptString2.getClass();
                sliderVerificationActivity5.sendJsCallback(strOptString2, jSONObject2);
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.verification.SliderVerificationActivity$b */
    public static final class C2867b implements Callback {
        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            call.getClass();
            iOException.getClass();
            AbstractC2763b.m11968a("滑块校验完成回调失败: " + iOException.getMessage(), null, 1, null);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IllegalAccessException, IOException, InvocationTargetException {
            call.getClass();
            response.getClass();
            try {
                AbstractC2763b.m11968a("滑块校验完成回调响应: HTTP " + response.code(), null, 1, null);
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(response, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(response, th2);
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.verification.SliderVerificationActivity$c */
    public static final class C2868c extends WebViewClient {
        public C2868c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            webView.getClass();
            ProgressBar progressBar = SliderVerificationActivity.this.progressBar;
            if (progressBar == null) {
                C15526s.m79949m("progressBar");
                progressBar = null;
            }
            progressBar.setVisibility(8);
            SliderVerificationActivity.this.injectBridge(webView);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            webView.getClass();
            ProgressBar progressBar = SliderVerificationActivity.this.progressBar;
            if (progressBar == null) {
                C15526s.m79949m("progressBar");
                progressBar = null;
            }
            progressBar.setVisibility(0);
            SliderVerificationActivity.this.injectBridge(webView);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            webView.getClass();
            webResourceRequest.getClass();
            String scheme = webResourceRequest.getUrl().getScheme();
            if (scheme == null) {
                scheme = "";
            }
            String lowerCase = scheme.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            return (C15526s.m79938b(lowerCase, SpeechSynthesizer.REQUEST_PROTOCOL_HTTP) || C15526s.m79938b(lowerCase, SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS)) ? false : true;
        }
    }

    static {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        CALLBACK_CLIENT = builder.connectTimeout(10L, timeUnit).readTimeout(10L, timeUnit).build();
    }

    /* JADX INFO: renamed from: a */
    public static void m12561a(SliderVerificationActivity sliderVerificationActivity) {
        sliderVerificationActivity.finish();
    }

    /* JADX INFO: renamed from: b */
    public static void m12562b(SliderVerificationActivity sliderVerificationActivity, String str) {
        WebView webView = sliderVerificationActivity.webView;
        if (webView == null) {
            C15526s.m79949m("webView");
            webView = null;
        }
        webView.evaluateJavascript(str, null);
    }

    private final void buildContentView() {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-1);
        WebView webView = new WebView(this);
        this.webView = webView;
        frameLayout.addView(webView, new FrameLayout.LayoutParams(-1, -1));
        ProgressBar progressBar = new ProgressBar(this);
        progressBar.setIndeterminate(true);
        this.progressBar = progressBar;
        frameLayout.addView(progressBar, new FrameLayout.LayoutParams(m12564dp(36), m12564dp(36), 17));
        TextView textView = new TextView(this);
        textView.setText("关闭");
        textView.setTextSize(16.0f);
        textView.setTextColor(Color.rgb(0, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 255));
        textView.setGravity(17);
        textView.setBackgroundColor(Color.argb(230, 255, 255, 255));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.artillery.wechat.verification.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SliderVerificationActivity.m12563c(this.f13570a, view);
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m12564dp(64), m12564dp(44), 8388661);
        layoutParams.topMargin = m12564dp(12);
        layoutParams.setMarginEnd(m12564dp(12));
        C20221e0 c20221e0 = C20221e0.f100007a;
        frameLayout.addView(textView, layoutParams);
        setContentView(frameLayout);
    }

    /* JADX INFO: renamed from: c */
    public static void m12563c(SliderVerificationActivity sliderVerificationActivity, View view) {
        sliderVerificationActivity.manualDismissRequested = true;
        sliderVerificationActivity.finish();
    }

    /* JADX INFO: renamed from: dp */
    private final int m12564dp(int i10) {
        return (int) (i10 * getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishVerification(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("err_msg", "closeWindowAndGoNext:ok");
        jSONObjectPut.getClass();
        sendJsCallback(str2, jSONObjectPut);
        fireCallback(str);
        this.completed = true;
        C2872d c2872d = C2872d.f13555a;
        SliderChallenge sliderChallenge = this.challenge;
        if (sliderChallenge == null) {
            C15526s.m79949m("challenge");
            sliderChallenge = null;
        }
        c2872d.m12598b(sliderChallenge.getSourceUrl());
        Toast.makeText(this, "验证成功，请在手机点击确认", 0).show();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.artillery.wechat.verification.g
            @Override // java.lang.Runnable
            public final void run() {
                SliderVerificationActivity.m12561a(this.f13571a);
            }
        }, 150L);
    }

    private final void fireCallback(String str) {
        Object objM95611b;
        SliderChallenge sliderChallenge = this.challenge;
        if (sliderChallenge == null) {
            C15526s.m79949m("challenge");
            sliderChallenge = null;
        }
        if (C19614g0.m93923o0(sliderChallenge.getCallbackUrl())) {
            return;
        }
        try {
            C20233o.a aVar = C20233o.f100018b;
            SliderChallenge sliderChallenge2 = this.challenge;
            if (sliderChallenge2 == null) {
                C15526s.m79949m("challenge");
                sliderChallenge2 = null;
            }
            CALLBACK_CLIENT.newCall(new Request.Builder().url(AbstractC2871c.m12580a(sliderChallenge2.getCallbackUrl(), str)).get().build()).enqueue(new C2867b());
            objM95611b = C20233o.m95611b(C20221e0.f100007a);
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        Throwable thM95614e = C20233o.m95614e(objM95611b);
        if (thM95614e != null) {
            AbstractC2763b.m11968a("滑块校验完成回调地址无效: " + thM95614e.getMessage(), null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void injectBridge(WebView webView) {
        webView.evaluateJavascript(BRIDGE_JS, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendJsCallback(String str, JSONObject jSONObject) {
        if (C19614g0.m93923o0(str) || this.webView == null) {
            return;
        }
        final String str2 = "window.WeixinJSBridge && window.WeixinJSBridge._nativeCallback(" + JSONObject.quote(str) + ", " + jSONObject + ");";
        runOnUiThread(new Runnable() { // from class: com.artillery.wechat.verification.e
            @Override // java.lang.Runnable
            public final void run() {
                SliderVerificationActivity.m12562b(this.f13568a, str2);
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        WebView webView = this.webView;
        if (webView == null || !webView.canGoBack()) {
            this.manualDismissRequested = true;
            super.onBackPressed();
            return;
        }
        WebView webView2 = this.webView;
        if (webView2 == null) {
            C15526s.m79949m("webView");
            webView2 = null;
        }
        webView2.goBack();
    }

    @Override // android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    public void onCreate(Bundle bundle) {
        Object objM95611b;
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra(EXTRA_CHALLENGE);
        try {
            C20233o.a aVar = C20233o.f100018b;
            if (stringExtra == null) {
                stringExtra = "";
            }
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            objM95611b = C20233o.m95611b((SliderChallenge) defaultJson.m83163a(SliderChallenge.Companion.serializer(), stringExtra));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        SliderChallenge sliderChallenge = null;
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = null;
        }
        SliderChallenge sliderChallenge2 = (SliderChallenge) objM95611b;
        if (sliderChallenge2 == null) {
            finish();
            return;
        }
        this.challenge = sliderChallenge2;
        if (C19614g0.m93923o0(sliderChallenge2.getUrl())) {
            finish();
            return;
        }
        activeActivity = new WeakReference<>(this);
        setTitle("安全验证");
        buildContentView();
        WebView.setWebContentsDebuggingEnabled(false);
        WebView webView = this.webView;
        if (webView == null) {
            C15526s.m79949m("webView");
            webView = null;
        }
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        SliderChallenge sliderChallenge3 = this.challenge;
        if (sliderChallenge3 == null) {
            C15526s.m79949m("challenge");
            sliderChallenge3 = null;
        }
        if (!C19614g0.m93923o0(sliderChallenge3.getUa())) {
            SliderChallenge sliderChallenge4 = this.challenge;
            if (sliderChallenge4 == null) {
                C15526s.m79949m("challenge");
                sliderChallenge4 = null;
            }
            settings.setUserAgentString(sliderChallenge4.getUa());
        }
        WebView webView2 = this.webView;
        if (webView2 == null) {
            C15526s.m79949m("webView");
            webView2 = null;
        }
        webView2.addJavascriptInterface(new WeixinBridge(), BRIDGE_NAME);
        WebView webView3 = this.webView;
        if (webView3 == null) {
            C15526s.m79949m("webView");
            webView3 = null;
        }
        webView3.setWebChromeClient(new WebChromeClient());
        WebView webView4 = this.webView;
        if (webView4 == null) {
            C15526s.m79949m("webView");
            webView4 = null;
        }
        webView4.setWebViewClient(new C2868c());
        WebView webView5 = this.webView;
        if (webView5 == null) {
            C15526s.m79949m("webView");
            webView5 = null;
        }
        SliderChallenge sliderChallenge5 = this.challenge;
        if (sliderChallenge5 == null) {
            C15526s.m79949m("challenge");
        } else {
            sliderChallenge = sliderChallenge5;
        }
        webView5.loadUrl(sliderChallenge.getUrl(), C20795m0.m97645k(C20238t.m95628a("X-App-From", "NoveAuth"), C20238t.m95628a("Accept-Language", "zh-CN,zh;q=0.9")));
    }

    @Override // android.app.Activity
    public void onDestroy() {
        SliderChallenge sliderChallenge;
        WebView webView = this.webView;
        if (webView != null) {
            webView.removeJavascriptInterface(BRIDGE_NAME);
            WebView webView2 = this.webView;
            if (webView2 == null) {
                C15526s.m79949m("webView");
                webView2 = null;
            }
            webView2.stopLoading();
            WebView webView3 = this.webView;
            if (webView3 == null) {
                C15526s.m79949m("webView");
                webView3 = null;
            }
            webView3.setWebChromeClient(null);
            WebView webView4 = this.webView;
            if (webView4 == null) {
                C15526s.m79949m("webView");
                webView4 = null;
            }
            webView4.setWebViewClient(new WebViewClient());
            WebView webView5 = this.webView;
            if (webView5 == null) {
                C15526s.m79949m("webView");
                webView5 = null;
            }
            webView5.destroy();
        }
        if (!this.completed && !isChangingConfigurations() && (sliderChallenge = this.challenge) != null) {
            C2872d.f13555a.m12594a(sliderChallenge.getSourceUrl(), this.manualDismissRequested);
        }
        WeakReference<SliderVerificationActivity> weakReference = activeActivity;
        if ((weakReference != null ? weakReference.get() : null) == this) {
            activeActivity = null;
        }
        super.onDestroy();
    }

    /* JADX INFO: renamed from: com.artillery.wechat.verification.SliderVerificationActivity$a */
    public static final class C2866a {
        public /* synthetic */ C2866a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m12569a(Context context, SliderChallenge sliderChallenge) {
            Object objM95611b;
            SliderVerificationActivity sliderVerificationActivity;
            context.getClass();
            sliderChallenge.getClass();
            WeakReference weakReference = SliderVerificationActivity.activeActivity;
            if (weakReference != null && (sliderVerificationActivity = (SliderVerificationActivity) weakReference.get()) != null && !sliderVerificationActivity.isFinishing()) {
                return false;
            }
            Intent intent = new Intent(context, (Class<?>) SliderVerificationActivity.class);
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            Intent intentPutExtra = intent.putExtra(SliderVerificationActivity.EXTRA_CHALLENGE, defaultJson.m83164b(C15114a.m78173t(SliderChallenge.Companion.serializer()), sliderChallenge));
            intentPutExtra.getClass();
            if (!(context instanceof Activity)) {
                intentPutExtra.addFlags(268435456);
            }
            try {
                C20233o.a aVar = C20233o.f100018b;
                context.startActivity(intentPutExtra);
                objM95611b = C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
            }
            return C20233o.m95617h(objM95611b);
        }

        public C2866a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m12568a() {
            SliderVerificationActivity sliderVerificationActivity;
            WeakReference weakReference = SliderVerificationActivity.activeActivity;
            if (weakReference != null && (sliderVerificationActivity = (SliderVerificationActivity) weakReference.get()) != null) {
                if (sliderVerificationActivity.isFinishing()) {
                    sliderVerificationActivity = null;
                }
                if (sliderVerificationActivity != null) {
                    sliderVerificationActivity.finish();
                }
            }
            SliderVerificationActivity.activeActivity = null;
        }
    }
}
