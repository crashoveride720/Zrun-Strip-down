package com.google.android.gms.internal.ads;

import java.util.Objects;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class f63 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ g63 f47377a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f47378b;

    public f63(g63 g63Var, int i10) {
        this.f47378b = i10;
        Objects.requireNonNull(g63Var);
        this.f47377a = g63Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        C19070s.m92446l().m57511l(th2, "BufferingUrlPinger.attributionReportingManager");
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        this.f47377a.m49629c((String) obj, this.f47378b, null);
    }
}
