package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class u34 {
    @SuppressLint({"RestrictedApi"})
    /* JADX INFO: renamed from: a */
    public static t34 m56414a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new v34(new m44(context));
    }
}
