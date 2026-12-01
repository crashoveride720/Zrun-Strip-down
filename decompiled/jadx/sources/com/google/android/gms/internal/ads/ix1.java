package com.google.android.gms.internal.ads;

import java.util.Objects;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ix1 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ z43 f50114a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ c53 f50115b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ r41 f50116c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ px1 f50117d;

    public ix1(px1 px1Var, z43 z43Var, c53 c53Var, r41 r41Var) {
        this.f50114a = z43Var;
        this.f50115b = c53Var;
        this.f50116c = r41Var;
        Objects.requireNonNull(px1Var);
        this.f50117d = px1Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        sv0 sv0Var = (sv0) obj;
        z43 z43Var = this.f50114a;
        sv0Var.mo54410V0(z43Var, this.f50115b);
        tx0 tx0VarMo54418b0 = sv0Var.mo54418b0();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43685Tb)).booleanValue() && tx0VarMo54418b0 != null) {
            r41 r41Var = this.f50116c;
            px1 px1Var = this.f50117d;
            tx0VarMo54418b0.mo48927m1(r41Var, px1Var.m54471m(), px1Var.m54472n());
            tx0VarMo54418b0.mo48912Y(r41Var, px1Var.m54471m(), px1Var.m54470l());
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43880ef)).booleanValue() || tx0VarMo54418b0 == null) {
            return;
        }
        tx0VarMo54418b0.mo48925l1(z43Var);
    }
}
