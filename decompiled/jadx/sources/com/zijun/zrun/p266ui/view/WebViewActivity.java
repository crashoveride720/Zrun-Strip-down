package com.zijun.zrun.p266ui.view;

import android.graphics.Bitmap;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.Toolbar;
import bm.AbstractC1755i4;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class WebViewActivity extends AbstractActivityC12349a<AbstractC1755i4> {

    /* JADX INFO: renamed from: h */
    public WebView f73053h;

    /* JADX INFO: renamed from: i */
    public String f73054i = "";

    /* JADX INFO: renamed from: j */
    public String f73055j = "";

    /* JADX INFO: renamed from: com.zijun.zrun.ui.view.WebViewActivity$a */
    public static final class C12874a extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (webView == null) {
                return true;
            }
            webView.loadUrl(String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null));
            return true;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.view.WebViewActivity$b */
    public static final class C12875b extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
        }
    }

    /* JADX INFO: renamed from: K */
    private final void m69700K(String str) {
        WebView webView = this.f73053h;
        if (webView == null) {
            C15526s.m79949m("webView");
            webView = null;
        }
        webView.loadUrl(str);
    }

    /* JADX INFO: renamed from: O */
    private final void m69701O() {
        WebView webView = this.f73053h;
        WebView webView2 = null;
        if (webView == null) {
            C15526s.m79949m("webView");
            webView = null;
        }
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(-1);
        settings.setMixedContentMode(2);
        WebView webView3 = this.f73053h;
        if (webView3 == null) {
            C15526s.m79949m("webView");
            webView3 = null;
        }
        webView3.setWebViewClient(new C12874a());
        WebView webView4 = this.f73053h;
        if (webView4 == null) {
            C15526s.m79949m("webView");
        } else {
            webView2 = webView4;
        }
        webView2.setWebChromeClient(new C12875b());
    }

    /* JADX INFO: renamed from: M */
    public final void m69702M(String str) {
        str.getClass();
        this.f73055j = str;
    }

    /* JADX INFO: renamed from: N */
    public final void m69703N(String str) {
        str.getClass();
        this.f73054i = str;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_web;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String str = this.f73055j;
        Toolbar toolbar = getMBind().f8122A.f8961D;
        toolbar.getClass();
        m66921J(str, toolbar);
        WebView webView = getMBind().f8123B;
        webView.getClass();
        this.f73053h = webView;
        m69701O();
        m69700K(this.f73054i);
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    public void onBackPressed() {
        WebView webView = this.f73053h;
        WebView webView2 = null;
        if (webView == null) {
            C15526s.m79949m("webView");
            webView = null;
        }
        if (!webView.canGoBack()) {
            super.onBackPressed();
            return;
        }
        WebView webView3 = this.f73053h;
        if (webView3 == null) {
            C15526s.m79949m("webView");
        } else {
            webView2 = webView3;
        }
        webView2.goBack();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WebView webView = this.f73053h;
        if (webView == null) {
            C15526s.m79949m("webView");
            webView = null;
        }
        webView.destroy();
        super.onDestroy();
    }
}
