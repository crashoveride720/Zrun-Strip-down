package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class d14 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45673a;

    /* JADX INFO: renamed from: b */
    public final bi5 f45674b;

    /* JADX INFO: renamed from: c */
    public final bi5 f45675c;

    public d14(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f45673a = bi5Var;
        this.f45674b = bi5Var2;
        this.f45675c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static d14 m48011a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new d14(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        File file = (File) this.f45673a.mo45900p();
        pr3 pr3Var = (pr3) this.f45674b.mo45900p();
        final a34 a34Var = (a34) this.f45675c.mo45900p();
        return pr3Var.m54369b(file, new byte[0], new x54() { // from class: com.google.android.gms.internal.ads.w04
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                a34Var.m46008d(20310, (Throwable) obj);
                return new byte[0];
            }
        });
    }
}
