package com.google.android.gms.internal.ads;

import p657ud.C19070s;
import p781zd.C21207u0;

/* JADX INFO: loaded from: classes4.dex */
public final class ha0 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ sv0 f49177a;

    public ha0(sv0 sv0Var) {
        this.f49177a = sv0Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        C19070s.m92446l().m57511l(th2, "DefaultGmsgHandlers.attributionReportingManager");
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        String str = (String) obj;
        sv0 sv0Var = this.f49177a;
        new C21207u0(sv0Var.getContext(), sv0Var.mo50860f().afmaVersion, str, null, sv0Var.mo51491A() != null ? sv0Var.mo51491A().f60788x0 : null).mo54002b();
    }
}
