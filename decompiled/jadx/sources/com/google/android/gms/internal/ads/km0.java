package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes4.dex */
public final class km0 extends ContextWrapper {
    /* JADX INFO: renamed from: a */
    public static Context m51863a(Context context) {
        if (context instanceof km0) {
            return ((km0) context).getBaseContext();
        }
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }
}
