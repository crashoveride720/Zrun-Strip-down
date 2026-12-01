package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ec0 extends WebViewClient {
    /* JADX INFO: renamed from: a */
    public abstract WebViewClient mo48649a();

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.doUpdateVisitedHistory(webView, str, z10);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onFormResubmission(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onReceivedError(webView, i10, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return false;
        }
        return webViewClientMo48649a.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i10, SafeBrowsingResponse safeBrowsingResponse) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onSafeBrowsingHit(webView, webResourceRequest, i10, safeBrowsingResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f10, float f11) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onScaleChanged(webView, f10, f11);
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onTooManyRedirects(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onUnhandledKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return null;
        }
        return webViewClientMo48649a.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return false;
        }
        return webViewClientMo48649a.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return false;
        }
        return webViewClientMo48649a.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return;
        }
        webViewClientMo48649a.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return null;
        }
        return webViewClientMo48649a.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        WebViewClient webViewClientMo48649a = mo48649a();
        if (webViewClientMo48649a == null) {
            return false;
        }
        return webViewClientMo48649a.shouldOverrideUrlLoading(webView, str);
    }
}
