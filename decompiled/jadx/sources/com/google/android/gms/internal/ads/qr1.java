package com.google.android.gms.internal.ads;

import java.util.Objects;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class qr1 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f55119a = "Google";

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ as1 f55120b;

    public qr1(as1 as1Var, String str, boolean z10) {
        Objects.requireNonNull(as1Var);
        this.f55120b = as1Var;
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
        as1 as1Var = this.f55120b;
        as1Var.m46514J().m49897b0((sv0) obj);
        String str = this.f55119a;
        qq0 qq0VarM49931y = as1Var.m46514J().m49931y();
        ye2 ye2VarM46552v = as1Var.m46552v(str, true);
        if (ye2VarM46552v != null && qq0VarM49931y != null) {
            qq0VarM49931y.m54791c(ye2VarM46552v);
        } else if (qq0VarM49931y != null) {
            qq0VarM49931y.cancel(false);
        }
    }
}
