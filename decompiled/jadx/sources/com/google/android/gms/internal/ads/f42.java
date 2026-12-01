package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import p658ue.BinderC19072b;

/* JADX INFO: loaded from: classes4.dex */
public final class f42 implements u32 {

    /* JADX INFO: renamed from: a */
    public final long f47321a;

    /* JADX INFO: renamed from: b */
    public final dn2 f47322b;

    public f42(long j10, Context context, y32 y32Var, ly0 ly0Var, String str) {
        this.f47321a = j10;
        c33 c33VarMo46783w = ly0Var.mo46783w();
        c33VarMo46783w.mo47569b(context);
        c33VarMo46783w.mo47568a(new zzr());
        c33VarMo46783w.mo47567F(str);
        dn2 dn2VarMo48036k = c33VarMo46783w.mo47570k().mo48036k();
        this.f47322b = dn2VarMo48036k;
        dn2VarMo48036k.mo47542n5(new e42(this, y32Var));
    }

    @Override // com.google.android.gms.internal.ads.u32
    /* JADX INFO: renamed from: a */
    public final void mo49050a(zzm zzmVar) {
        this.f47322b.mo47507E2(zzmVar);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long m49051b() {
        return this.f47321a;
    }

    @Override // com.google.android.gms.internal.ads.u32
    /* JADX INFO: renamed from: p */
    public final void mo49052p() {
        this.f47322b.mo47519R2(BinderC19072b.m92462n1(null));
    }

    @Override // com.google.android.gms.internal.ads.u32
    public final void zzc() {
        this.f47322b.mo47543p();
    }
}
