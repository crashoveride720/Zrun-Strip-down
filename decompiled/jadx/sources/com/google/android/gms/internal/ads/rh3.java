package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class rh3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebView f55624a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f55625b;

    public rh3(sh3 sh3Var, WebView webView, String str) {
        this.f55624a = webView;
        this.f55625b = str;
        Objects.requireNonNull(sh3Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        sh3.m55670l(this.f55624a, this.f55625b);
    }
}
