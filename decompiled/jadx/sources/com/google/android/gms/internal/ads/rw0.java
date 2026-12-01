package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class rw0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yw0 f55856a;

    public rw0(yw0 yw0Var) {
        Objects.requireNonNull(yw0Var);
        this.f55856a = yw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*android.webkit.WebView*/.destroy();
    }
}
