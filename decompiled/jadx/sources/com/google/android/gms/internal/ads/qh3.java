package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class qh3 {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    public static final qh3 f54993b = new qh3();

    /* JADX INFO: renamed from: a */
    public Context f54994a;

    /* JADX INFO: renamed from: a */
    public static qh3 m54701a() {
        return f54993b;
    }

    /* JADX INFO: renamed from: b */
    public final Context m54702b() {
        return this.f54994a;
    }

    /* JADX INFO: renamed from: c */
    public final void m54703c(Context context) {
        this.f54994a = context != null ? context.getApplicationContext() : null;
    }
}
