package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.baidu.p055ar.util.SystemInfoUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class sh3 {

    /* JADX INFO: renamed from: a */
    public static final sh3 f56448a = new sh3();

    /* JADX INFO: renamed from: a */
    public static final sh3 m55669a() {
        return f56448a;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m55670l(WebView webView, String str) {
        if (webView != null && !TextUtils.isEmpty(str)) {
            try {
                try {
                    webView.evaluateJavascript(str, null);
                    return true;
                } catch (IllegalStateException unused) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 12);
                    sb2.append("javascript: ");
                    sb2.append(str);
                    webView.loadUrl(sb2.toString());
                    return true;
                }
            } catch (Exception e10) {
                e10.getMessage();
                vf3.f58454a.getClass();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m55671b(WebView webView, String str, JSONObject jSONObject) {
        m55680k(webView, "init", jSONObject, str);
    }

    /* JADX INFO: renamed from: c */
    public final void m55672c(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m55680k(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    /* JADX INFO: renamed from: d */
    public final void m55673d(WebView webView, String str) {
        m55680k(webView, "finishSession", str);
    }

    /* JADX INFO: renamed from: e */
    public final void m55674e(WebView webView, String str, String str2) {
        m55680k(webView, "setNativeViewHierarchy", str2, str);
    }

    /* JADX INFO: renamed from: f */
    public final void m55675f(WebView webView, String str, String str2) {
        m55680k(webView, "setState", str2, str);
    }

    /* JADX INFO: renamed from: g */
    public final void m55676g(WebView webView, String str, String str2) {
        m55680k(webView, "setDeviceLockState", str2);
    }

    /* JADX INFO: renamed from: h */
    public final void m55677h(WebView webView, String str, float f10) {
        m55680k(webView, "setDeviceVolume", Float.valueOf(f10), str);
    }

    /* JADX INFO: renamed from: i */
    public final void m55678i(WebView webView, JSONObject jSONObject) {
        m55680k(webView, "setLastActivity", jSONObject);
    }

    /* JADX INFO: renamed from: j */
    public final void m55679j(WebView webView, JSONObject jSONObject) {
        m55680k(webView, "setSupportedAttestations", jSONObject);
    }

    /* JADX INFO: renamed from: k */
    public final void m55680k(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            vf3.f58454a.getClass();
            return;
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("if(window.omidBridge!==undefined){omidBridge.");
        sb2.append(str);
        sb2.append("(");
        for (Object obj : objArr) {
            if (obj == null) {
                sb2.append("null");
            } else if (obj instanceof String) {
                String string = obj.toString();
                if (string.startsWith("{")) {
                    sb2.append(string);
                } else {
                    sb2.append('\"');
                    sb2.append(string);
                    sb2.append('\"');
                }
            } else {
                sb2.append(obj);
            }
            sb2.append(SystemInfoUtil.COMMA);
        }
        sb2.setLength(sb2.length() - 1);
        sb2.append(")}");
        String string2 = sb2.toString();
        Handler handler = webView.getHandler();
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        if (Looper.myLooper() == handler.getLooper()) {
            m55670l(webView, string2);
        } else {
            handler.post(new rh3(this, webView, string2));
        }
    }
}
