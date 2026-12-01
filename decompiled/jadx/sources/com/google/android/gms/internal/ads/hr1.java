package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class hr1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f49435a;

    /* JADX INFO: renamed from: b */
    public final bi5 f49436b;

    public hr1(bi5 bi5Var, bi5 bi5Var2) {
        this.f49435a = bi5Var;
        this.f49436b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static hr1 m50421a(bi5 bi5Var, bi5 bi5Var2) {
        return new hr1(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new an1((Context) this.f49435a.mo45900p(), new HashSet(), ((x91) this.f49436b).m57774a());
    }
}
