package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class v30 implements v60 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SharedPreferences f58308a;

    public v30(z30 z30Var, SharedPreferences sharedPreferences) {
        this.f58308a = sharedPreferences;
        Objects.requireNonNull(z30Var);
    }

    @Override // com.google.android.gms.internal.ads.v60
    /* JADX INFO: renamed from: a */
    public final String mo56831a(String str, String str2) {
        return this.f58308a.getString(str, str2);
    }

    @Override // com.google.android.gms.internal.ads.v60
    /* JADX INFO: renamed from: b */
    public final Long mo56832b(String str, long j10) {
        try {
            return Long.valueOf(this.f58308a.getLong(str, j10));
        } catch (ClassCastException unused) {
            return Long.valueOf(this.f58308a.getInt(str, (int) j10));
        }
    }

    @Override // com.google.android.gms.internal.ads.v60
    /* JADX INFO: renamed from: c */
    public final Double mo56833c(String str, double d10) {
        try {
            return Double.valueOf(this.f58308a.getFloat(str, (float) d10));
        } catch (ClassCastException unused) {
            return Double.valueOf(this.f58308a.getString(str, String.valueOf(d10)));
        }
    }

    @Override // com.google.android.gms.internal.ads.v60
    /* JADX INFO: renamed from: d */
    public final Boolean mo56834d(String str, boolean z10) {
        try {
            return Boolean.valueOf(this.f58308a.getBoolean(str, z10));
        } catch (ClassCastException unused) {
            return Boolean.valueOf(this.f58308a.getString(str, String.valueOf(z10)));
        }
    }
}
