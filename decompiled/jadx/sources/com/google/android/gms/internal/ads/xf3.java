package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.WebSettings;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class xf3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f59713a;

    public xf3(yf3 yf3Var, Context context) {
        this.f59713a = context;
        Objects.requireNonNull(yf3Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            WebSettings.getDefaultUserAgent(this.f59713a);
        } catch (Throwable unused) {
            vf3.f58454a.getClass();
        }
    }
}
