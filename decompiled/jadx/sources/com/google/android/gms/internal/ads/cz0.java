package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class cz0 implements sh5 {
    public cz0(ny0 ny0Var) {
    }

    /* JADX INFO: renamed from: a */
    public static cz0 m47989a(ny0 ny0Var) {
        return new cz0(ny0Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage("com.android.vending");
        intent.setData(Uri.parse("https://play.google.com/d"));
        return intent;
    }
}
