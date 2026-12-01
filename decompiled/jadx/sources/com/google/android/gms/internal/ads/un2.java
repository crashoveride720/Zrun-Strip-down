package com.google.android.gms.internal.ads;

import android.content.Context;
import p402j1.C14715a;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class un2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Context f58023a;

    public un2(Context context) {
        this.f58023a = context;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return jf4.m51318a(new vn2(C14715a.m76420a(this.f58023a, "com.google.android.gms.permission.AD_ID") == 0));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 2;
    }
}
