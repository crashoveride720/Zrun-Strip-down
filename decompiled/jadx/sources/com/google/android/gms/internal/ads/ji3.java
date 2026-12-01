package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ji3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final WebView f50837a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ki3 f50838b;

    public ji3(ki3 ki3Var) {
        Objects.requireNonNull(ki3Var);
        this.f50838b = ki3Var;
        this.f50837a = ki3Var.m51823r();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50837a.destroy();
    }
}
