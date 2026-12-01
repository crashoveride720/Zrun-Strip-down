package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(26)
public final class kx0 extends jx0 {
    public kx0(sv0 sv0Var, C9396qz c9396qz, boolean z10, ce2 ce2Var) {
        super(sv0Var, c9396qz, z10, ce2Var);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.f47161a.mo54406S0(renderProcessGoneDetail.didCrash(), renderProcessGoneDetail.rendererPriorityAtExit());
    }
}
