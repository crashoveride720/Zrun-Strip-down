package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.umeng.ccg.C11902a;
import java.util.Objects;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ra2 implements b92 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ua2 f55487a;

    public ra2(ua2 ua2Var) {
        Objects.requireNonNull(ua2Var);
        this.f55487a = ua2Var;
    }

    @Override // com.google.android.gms.internal.ads.b92
    /* JADX INFO: renamed from: a */
    public final void mo46881a(RemoteException remoteException) {
        this.f55487a.m56447c();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43952ig)).booleanValue()) {
            C19070s.m92446l().m57511l(remoteException, "Preconnect Remote");
        }
    }

    @Override // com.google.android.gms.internal.ads.b92
    /* JADX INFO: renamed from: k */
    public final void mo46882k() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43935hg)).booleanValue()) {
            i22 i22VarM51083a = this.f55487a.m56448d().m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, "ptard");
            i22VarM51083a.m50570c("ptard", "r");
            i22VarM51083a.m50571d();
        }
    }
}
