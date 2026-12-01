package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final class u30 {
    /* JADX INFO: renamed from: a */
    public static final SharedPreferences m56412a(Context context) {
        try {
            return context.getSharedPreferences("google_adapter_flags", 0);
        } catch (IllegalStateException e10) {
            C0195o.m908g("", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final SharedPreferences m56413b(Context context) {
        try {
            return context.getSharedPreferences("google_ads_flags", 0);
        } catch (IllegalStateException e10) {
            C0195o.m908g("", e10);
            return null;
        }
    }
}
