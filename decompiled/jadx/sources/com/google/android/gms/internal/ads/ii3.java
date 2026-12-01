package com.google.android.gms.internal.ads;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ii3 extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ki3 f49931a;

    public ii3(ki3 ki3Var) {
        Objects.requireNonNull(ki3Var);
        this.f49931a = ki3Var;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.f49931a.m51822q(webView, renderProcessGoneDetail);
        return true;
    }
}
