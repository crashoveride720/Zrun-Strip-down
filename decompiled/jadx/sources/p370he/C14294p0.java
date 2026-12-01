package p370he;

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
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.ec0;
import com.google.android.gms.internal.ads.j60;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.tf4;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: he.p0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14294p0 extends ec0 {

    /* JADX INFO: renamed from: a */
    public final C14255b f78865a;

    /* JADX INFO: renamed from: b */
    public final Executor f78866b;

    /* JADX INFO: renamed from: c */
    public final Object f78867c = new Object();

    /* JADX INFO: renamed from: d */
    public Future f78868d;

    /* JADX INFO: renamed from: e */
    public WebViewClient f78869e;

    /* JADX INFO: renamed from: f */
    public WebView f78870f;

    public C14294p0(WebView webView, C14255b c14255b, tf4 tf4Var) {
        this.f78870f = webView;
        this.f78865a = c14255b;
        this.f78866b = tf4Var;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    /* JADX INFO: renamed from: a */
    public final WebViewClient mo48649a() {
        return this.f78869e;
    }

    /* JADX INFO: renamed from: b */
    public final void m75004b() {
        this.f78868d = kq0.f51520d.scheduleWithFixedDelay(new Runnable() { // from class: he.o0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f78861a.m75005c();
            }
        }, 0L, ((Integer) C19327a0.m93451c().m58502d(b40.f43360Ab)).intValue(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: c */
    public final void m75005c() {
        this.f78866b.execute(new Runnable() { // from class: he.n0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f78859a.m75006d();
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m75006d() {
        synchronized (this.f78867c) {
            WebView webView = this.f78870f;
            if (webView == null) {
                return;
            }
            try {
                C19070s.m92441g();
                WebViewClient webViewClient = webView.getWebViewClient();
                if (webViewClient == this) {
                    return;
                }
                if (webViewClient != null) {
                    this.f78869e = webViewClient;
                }
                webView.setWebViewClient(this);
                m75007e();
            } catch (IllegalStateException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
        if (m75008f()) {
            return;
        }
        super.doUpdateVisitedHistory(webView, str, z10);
    }

    /* JADX INFO: renamed from: e */
    public final void m75007e() {
        synchronized (this.f78867c) {
            try {
                WebView webView = this.f78870f;
                if (webView == null) {
                    return;
                }
                webView.evaluateJavascript(String.format(Locale.getDefault(), (String) C19327a0.m93451c().m58502d(b40.f43378Bb), this.f78865a.m74978b()), null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m75008f() {
        if (!((Boolean) j60.f50650a.m53280e()).booleanValue()) {
            return false;
        }
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        if (allStackTraces == null || !allStackTraces.containsKey(Thread.currentThread())) {
            return true;
        }
        boolean z10 = false;
        boolean z11 = false;
        for (StackTraceElement stackTraceElement : allStackTraces.get(Thread.currentThread())) {
            if (stackTraceElement.getClassName().contains(C14294p0.class.getName())) {
                if (z10 && z11) {
                    return true;
                }
                z10 = true;
            } else if (z10) {
                z11 = true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        if (m75008f()) {
            return;
        }
        super.onFormResubmission(webView, message, message2);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        if (m75008f()) {
            return;
        }
        super.onLoadResource(webView, str);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        if (m75008f()) {
            return;
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (m75008f()) {
            return;
        }
        m75007e();
        super.onPageFinished(webView, str);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (m75008f()) {
            return;
        }
        m75007e();
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        if (m75008f()) {
            return;
        }
        super.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        if (m75008f()) {
            return;
        }
        super.onReceivedError(webView, i10, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        if (m75008f()) {
            return;
        }
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (m75008f()) {
            return;
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        if (m75008f()) {
            return;
        }
        super.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (m75008f()) {
            return;
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (!m75008f()) {
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        synchronized (this.f78867c) {
            try {
                WebView webView2 = this.f78870f;
                if (webView2 != null) {
                    webView2.setWebViewClient(new WebViewClient());
                    this.f78870f = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Future future = this.f78868d;
        if (future == null) {
            return true;
        }
        future.cancel(false);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i10, SafeBrowsingResponse safeBrowsingResponse) {
        if (m75008f()) {
            return;
        }
        super.onSafeBrowsingHit(webView, webResourceRequest, i10, safeBrowsingResponse);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onScaleChanged(WebView webView, float f10, float f11) {
        if (m75008f()) {
            return;
        }
        super.onScaleChanged(webView, f10, f11);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onTooManyRedirects(WebView webView, Message message, Message message2) {
        if (m75008f()) {
            return;
        }
        super.onTooManyRedirects(webView, message, message2);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        if (m75008f()) {
            return;
        }
        super.onUnhandledKeyEvent(webView, keyEvent);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (m75008f()) {
            return null;
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        if (m75008f()) {
            return false;
        }
        return super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (m75008f()) {
            return false;
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (m75008f()) {
            return;
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (m75008f()) {
            return null;
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // com.google.android.gms.internal.ads.ec0, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (m75008f()) {
            return false;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
