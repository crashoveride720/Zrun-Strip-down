package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class c11 implements s43 {

    /* JADX INFO: renamed from: a */
    public final b01 f45030a;

    /* JADX INFO: renamed from: b */
    public Context f45031b;

    /* JADX INFO: renamed from: c */
    public String f45032c;

    public /* synthetic */ c11(b01 b01Var, byte[] bArr) {
        this.f45030a = b01Var;
    }

    @Override // com.google.android.gms.internal.ads.s43
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ s43 mo47501a(Context context) {
        context.getClass();
        this.f45031b = context;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.s43
    /* JADX INFO: renamed from: k */
    public final t43 mo47502k() {
        ai5.m46274c(this.f45031b, Context.class);
        return new d11(this.f45030a, this.f45031b, this.f45032c);
    }

    @Override // com.google.android.gms.internal.ads.s43
    /* JADX INFO: renamed from: o */
    public final /* synthetic */ s43 mo47503o(String str) {
        this.f45032c = str;
        return this;
    }
}
