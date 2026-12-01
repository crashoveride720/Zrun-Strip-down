package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class a35 implements tw4 {

    /* JADX INFO: renamed from: a */
    public final Context f42564a;

    /* JADX INFO: renamed from: b */
    public final tw4 f42565b;

    public a35(Context context) {
        c55 c55Var = new c55();
        this.f42564a = context.getApplicationContext();
        this.f42565b = c55Var;
    }

    @Override // com.google.android.gms.internal.ads.tw4
    /* JADX INFO: renamed from: k */
    public final /* bridge */ /* synthetic */ ux4 mo46011k() {
        return new b45(this.f42564a, this.f42565b.mo46011k());
    }
}
