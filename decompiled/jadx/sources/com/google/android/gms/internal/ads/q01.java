package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class q01 implements c42 {

    /* JADX INFO: renamed from: a */
    public final b01 f54734a;

    /* JADX INFO: renamed from: b */
    public Context f54735b;

    /* JADX INFO: renamed from: c */
    public hc0 f54736c;

    public /* synthetic */ q01(b01 b01Var, byte[] bArr) {
        this.f54734a = b01Var;
    }

    @Override // com.google.android.gms.internal.ads.c42
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ c42 mo47608a(Context context) {
        context.getClass();
        this.f54735b = context;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.c42
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ c42 mo47609b(hc0 hc0Var) {
        hc0Var.getClass();
        this.f54736c = hc0Var;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.c42
    /* JADX INFO: renamed from: k */
    public final d42 mo47610k() {
        ai5.m46274c(this.f54735b, Context.class);
        ai5.m46274c(this.f54736c, hc0.class);
        return new r01(this.f54734a, this.f54735b, this.f54736c);
    }
}
