package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class x41 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f59521a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ e51 f59522b;

    public x41(e51 e51Var, String str) {
        this.f59521a = str;
        Objects.requireNonNull(e51Var);
        this.f59522b = e51Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        e51 e51Var = this.f59522b;
        e51Var.m48543O().m49627a(e51Var.m48542N().m51268a(e51Var.m48539K(), e51Var.m48541M(), false, this.f59521a, null, e51Var.m48536E(), e51Var.m48545S(), e51Var.m48546T()), null);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        String str = this.f59521a;
        String str2 = (String) obj;
        e51 e51Var = this.f59522b;
        e51Var.m48543O().m49627a(e51Var.m48542N().m51268a(e51Var.m48539K(), e51Var.m48541M(), false, str, str2, e51Var.m48536E(), e51Var.m48545S(), e51Var.m48546T()), e51Var.m48544Q());
    }
}
