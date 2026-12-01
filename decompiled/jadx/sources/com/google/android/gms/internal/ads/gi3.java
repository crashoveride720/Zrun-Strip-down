package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public final class gi3 extends fi3 {
    @SuppressLint({"SetJavaScriptEnabled"})
    public gi3(String str, WebView webView) {
        super(str);
        if (vg3.m56966a(qh3.m54701a().m54702b()).m56967b()) {
            webView.setWebViewClient(new nj3(webView.getWebViewClient()));
        }
        if (!webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m49271c(webView);
    }
}
