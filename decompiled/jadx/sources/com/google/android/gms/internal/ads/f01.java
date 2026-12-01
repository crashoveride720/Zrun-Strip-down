package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class f01 implements vz2 {

    /* JADX INFO: renamed from: a */
    public final b01 f47255a;

    /* JADX INFO: renamed from: b */
    public Context f47256b;

    /* JADX INFO: renamed from: c */
    public String f47257c;

    public /* synthetic */ f01(b01 b01Var, byte[] bArr) {
        this.f47255a = b01Var;
    }

    @Override // com.google.android.gms.internal.ads.vz2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ vz2 mo49006a(Context context) {
        context.getClass();
        this.f47256b = context;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.vz2
    /* JADX INFO: renamed from: k */
    public final wz2 mo49007k() {
        ai5.m46274c(this.f47256b, Context.class);
        ai5.m46274c(this.f47257c, String.class);
        return new g01(this.f47255a, this.f47256b, this.f47257c);
    }

    @Override // com.google.android.gms.internal.ads.vz2
    /* JADX INFO: renamed from: o */
    public final /* bridge */ /* synthetic */ vz2 mo49008o(String str) {
        str.getClass();
        this.f47257c = str;
        return this;
    }
}
