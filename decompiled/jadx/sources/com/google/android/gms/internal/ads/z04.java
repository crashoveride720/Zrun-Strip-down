package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class z04 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f60647a;

    /* JADX INFO: renamed from: b */
    public final bi5 f60648b;

    /* JADX INFO: renamed from: c */
    public final bi5 f60649c;

    public z04(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f60647a = bi5Var;
        this.f60648b = bi5Var2;
        this.f60649c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static z04 m58457a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new z04(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        File file = (File) this.f60647a.mo45900p();
        pr3 pr3Var = (pr3) this.f60648b.mo45900p();
        final a34 a34Var = (a34) this.f60649c.mo45900p();
        return pr3Var.m54368a(file, es3.m48838m0(), new x54() { // from class: com.google.android.gms.internal.ads.y04
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                a34Var.m46008d(20308, (Throwable) obj);
                return es3.m48838m0();
            }
        });
    }
}
