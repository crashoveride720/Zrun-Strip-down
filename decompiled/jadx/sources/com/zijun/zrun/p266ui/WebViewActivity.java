package com.zijun.zrun.p266ui;

import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import bm.AbstractC1783k4;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.WebViewActivity;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class WebViewActivity extends AbstractActivityC12349a<AbstractC1783k4> {

    /* JADX INFO: renamed from: h */
    public WebView f69764h;

    /* JADX INFO: renamed from: i */
    public String f69765i = "";

    /* JADX INFO: renamed from: com.zijun.zrun.ui.WebViewActivity$a */
    public static final class C12372a extends WebViewClient {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.WebViewActivity$b */
    public static final class C12373b extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m67140K(WebViewActivity webViewActivity, View view) {
        WebView webView = webViewActivity.f69764h;
        if (webView == null) {
            C15526s.m79949m("webView");
            webView = null;
        }
        webView.goBack();
    }

    /* JADX INFO: renamed from: M */
    public static void m67141M(WebViewActivity webViewActivity, View view) {
        webViewActivity.finish();
    }

    /* JADX INFO: renamed from: N */
    public final void m67142N(String str) {
        WebView webView = this.f69764h;
        if (webView == null) {
            C15526s.m79949m("webView");
            webView = null;
        }
        webView.loadUrl(str);
    }

    /* JADX INFO: renamed from: O */
    public final void m67143O(String str) {
        str.getClass();
        this.f69765i = str;
    }

    /* JADX INFO: renamed from: P */
    public final void m67144P() {
        WebView webView = this.f69764h;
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
        WebView webView3 = this.f69764h;
        if (webView3 == null) {
            C15526s.m79949m("webView");
            webView3 = null;
        }
        webView3.setWebViewClient(new C12372a());
        WebView webView4 = this.f69764h;
        if (webView4 == null) {
            C15526s.m79949m("webView");
        } else {
            webView2 = webView4;
        }
        webView2.setWebChromeClient(new C12373b());
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_web_view;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Window window = getWindow();
        window.getClass();
        transparentSystemBar2(window);
        WebView webView = getMBind().f8266C;
        webView.getClass();
        this.f69764h = webView;
        m67144P();
        m67142N(this.f69765i);
        getMBind().f8264A.setOnClickListener(new View.OnClickListener() { // from class: em.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebViewActivity.m67140K(this.f75331a, view);
            }
        });
        getMBind().f8265B.setOnClickListener(new View.OnClickListener() { // from class: em.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebViewActivity.m67141M(this.f75332a, view);
            }
        });
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    public void onBackPressed() {
        WebView webView = this.f69764h;
        WebView webView2 = null;
        if (webView == null) {
            C15526s.m79949m("webView");
            webView = null;
        }
        if (!webView.canGoBack()) {
            super.onBackPressed();
            return;
        }
        WebView webView3 = this.f69764h;
        if (webView3 == null) {
            C15526s.m79949m("webView");
        } else {
            webView2 = webView3;
        }
        webView2.goBack();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WebView webView = this.f69764h;
        if (webView == null) {
            C15526s.m79949m("webView");
            webView = null;
        }
        webView.destroy();
        super.onDestroy();
    }
}
