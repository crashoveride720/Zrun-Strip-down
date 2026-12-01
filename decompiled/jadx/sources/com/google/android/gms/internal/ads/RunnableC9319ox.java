package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ox */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9319ox implements Runnable {

    /* JADX INFO: renamed from: a */
    public final ValueCallback f54097a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9022gx f54098b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ WebView f54099c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f54100d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9394qx f54101e;

    public RunnableC9319ox(C9394qx c9394qx, final C9022gx c9022gx, final WebView webView, final boolean z10) {
        this.f54098b = c9022gx;
        this.f54099c = webView;
        this.f54100d = z10;
        Objects.requireNonNull(c9394qx);
        this.f54101e = c9394qx;
        this.f54097a = new ValueCallback() { // from class: com.google.android.gms.internal.ads.nx
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Object obj) {
                this.f53554a.f54101e.m54881d(c9022gx, webView, (String) obj, z10);
            }
        };
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView = this.f54099c;
        if (webView.getSettings().getJavaScriptEnabled()) {
            try {
                webView.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", this.f54097a);
            } catch (Throwable unused) {
                this.f54097a.onReceiveValue("");
            }
        }
    }
}
