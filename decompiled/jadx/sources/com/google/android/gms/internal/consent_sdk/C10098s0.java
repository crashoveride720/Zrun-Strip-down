package com.google.android.gms.internal.consent_sdk;

import android.util.Log;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.s0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10098s0 extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10138u0 f62051a;

    public /* synthetic */ C10098s0(C10138u0 c10138u0, C10118t0 c10118t0) {
        Objects.requireNonNull(c10138u0);
        this.f62051a = c10138u0;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        C10138u0 c10138u0 = this.f62051a;
        if (C10138u0.m59364f(c10138u0, str)) {
            c10138u0.f62130b.m58885c(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        C10138u0 c10138u0 = this.f62051a;
        if (c10138u0.f62131c) {
            return;
        }
        Log.d("UserMessagingPlatform", "Wall html loaded.");
        c10138u0.f62131c = true;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        this.f62051a.f62130b.m58886d(i10, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (webView == null) {
            return true;
        }
        String str = true != renderProcessGoneDetail.didCrash() ? "was stopped by system" : "crashed";
        Log.w("UserMessagingPlatform", "WebView render process " + str + ". Renderer priority at exit: " + renderProcessGoneDetail.rendererPriorityAtExit());
        ViewGroup viewGroup = (ViewGroup) webView.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(webView);
        }
        webView.destroy();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string = webResourceRequest.getUrl().toString();
        C10138u0 c10138u0 = this.f62051a;
        if (!C10138u0.m59364f(c10138u0, string)) {
            return false;
        }
        c10138u0.f62130b.m58885c(string);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C10138u0 c10138u0 = this.f62051a;
        if (!C10138u0.m59364f(c10138u0, str)) {
            return false;
        }
        c10138u0.f62130b.m58885c(str);
        return true;
    }
}
