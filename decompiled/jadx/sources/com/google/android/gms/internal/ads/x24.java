package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class x24 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f59502a;

    /* JADX INFO: renamed from: b */
    public final bi5 f59503b;

    /* JADX INFO: renamed from: c */
    public final bi5 f59504c;

    public x24(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f59502a = bi5Var;
        this.f59503b = bi5Var2;
        this.f59504c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static x24 m57690a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new x24(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new w24((Context) this.f59502a.mo45900p(), (vo3) this.f59503b.mo45900p(), (ExecutorService) this.f59504c.mo45900p(), w24.f58885h);
    }
}
