package com.google.android.gms.internal.ads;

import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class sf0 implements sq0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qq0 f56408a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ve0 f56409b;

    public sf0(uf0 uf0Var, qq0 qq0Var, ve0 ve0Var) {
        this.f56408a = qq0Var;
        this.f56409b = ve0Var;
        Objects.requireNonNull(uf0Var);
    }

    @Override // com.google.android.gms.internal.ads.sq0
    /* JADX INFO: renamed from: k */
    public final void mo52275k() {
        C21183m1.m98902k("callJs > getEngine: Promise rejected");
        this.f56408a.m54792d(new ff0("Unable to obtain a JavascriptEngine."));
        this.f56409b.m56951g();
    }
}
