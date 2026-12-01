package com.google.android.gms.internal.ads;

import java.util.Objects;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class xe0 implements sq0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ve0 f59698a;

    public xe0(af0 af0Var, ve0 ve0Var) {
        this.f59698a = ve0Var;
        Objects.requireNonNull(af0Var);
    }

    @Override // com.google.android.gms.internal.ads.sq0
    /* JADX INFO: renamed from: k */
    public final void mo52275k() {
        C21183m1.m98902k("Rejecting reference for JS Engine.");
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43665S8)).booleanValue();
        ve0 ve0Var = this.f59698a;
        if (zBooleanValue) {
            ve0Var.m57937d(new IllegalStateException("Unable to create JS engine reference."), "SdkJavascriptFactory.createNewReference.FailureCallback");
        } else {
            ve0Var.m57936c();
        }
    }
}
