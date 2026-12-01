package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class p92 implements ai1 {

    /* JADX INFO: renamed from: a */
    public final Context f54294a;

    /* JADX INFO: renamed from: b */
    public final to0 f54295b;

    public p92(Context context, to0 to0Var) {
        this.f54294a = context;
        this.f54295b = to0Var;
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: M */
    public final void mo46269M(zzcch zzcchVar) {
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: N */
    public final void mo46270N(l53 l53Var) {
        String str = l53Var.f51866b.f51171b.f45120e;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        to0 to0Var = this.f54295b;
        Context context = this.f54294a;
        to0Var.m56285d(context, l53Var.f51865a.f49108a.f56827d);
        to0Var.m56295n(context, str);
    }
}
