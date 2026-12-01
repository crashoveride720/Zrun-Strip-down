package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class ay3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f43105a;

    /* JADX INFO: renamed from: b */
    public final bi5 f43106b;

    /* JADX INFO: renamed from: c */
    public final bi5 f43107c;

    public ay3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f43105a = bi5Var;
        this.f43106b = bi5Var2;
        this.f43107c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static ay3 m46698a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new ay3(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return new fy3((File) this.f43105a.mo45900p(), (oj3) this.f43106b.mo45900p(), (a34) this.f43107c.mo45900p());
    }
}
