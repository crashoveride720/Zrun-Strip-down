package com.google.android.gms.internal.ads;

import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class rf0 implements uq0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ve0 f55583a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f55584b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ qq0 f55585c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ uf0 f55586d;

    public rf0(uf0 uf0Var, ve0 ve0Var, Object obj, qq0 qq0Var) {
        this.f55583a = ve0Var;
        this.f55584b = obj;
        this.f55585c = qq0Var;
        Objects.requireNonNull(uf0Var);
        this.f55586d = uf0Var;
    }

    @Override // com.google.android.gms.internal.ads.uq0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo51783a(Object obj) {
        C21183m1.m98902k("callJs > getEngine: Promise fulfilled");
        Object obj2 = this.f55584b;
        qq0 qq0Var = this.f55585c;
        this.f55586d.m56578c(this.f55583a, (cf0) obj, obj2, qq0Var);
    }
}
