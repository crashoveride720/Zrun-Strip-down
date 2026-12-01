package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class x01 implements pa2 {

    /* JADX INFO: renamed from: a */
    public final b01 f59455a;

    /* JADX INFO: renamed from: b */
    public Context f59456b;

    public /* synthetic */ x01(b01 b01Var, byte[] bArr) {
        this.f59455a = b01Var;
    }

    @Override // com.google.android.gms.internal.ads.pa2
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ pa2 mo54200h(Context context) {
        this.f59456b = context;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.pa2
    /* JADX INFO: renamed from: k */
    public final qa2 mo54201k() {
        ai5.m46274c(this.f59456b, Context.class);
        return new y01(this.f59455a, this.f59456b);
    }
}
