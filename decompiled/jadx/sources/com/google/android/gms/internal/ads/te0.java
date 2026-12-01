package com.google.android.gms.internal.ads;

import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class te0 implements uq0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ve0 f56966a;

    public te0(ve0 ve0Var) {
        Objects.requireNonNull(ve0Var);
        this.f56966a = ve0Var;
    }

    @Override // com.google.android.gms.internal.ads.uq0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo51783a(Object obj) {
        C21183m1.m98902k("Releasing engine reference.");
        this.f56966a.m56952h().m46213h();
    }
}
