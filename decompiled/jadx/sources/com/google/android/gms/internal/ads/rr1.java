package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class rr1 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f55764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ as1 f55765b;

    public rr1(as1 as1Var, View view) {
        this.f55764a = view;
        Objects.requireNonNull(as1Var);
        this.f55765b = as1Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43442F6)).booleanValue()) {
            C19070s.m92446l().m57512m(th2, "omid native display exp");
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        this.f55765b.m46513I(this.f55764a, (ye2) obj);
    }
}
