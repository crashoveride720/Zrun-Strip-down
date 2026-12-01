package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class k44 extends h34 {

    /* JADX INFO: renamed from: a */
    public final r44 f51151a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ m44 f51152b;

    public k44(m44 m44Var, r44 r44Var) {
        Objects.requireNonNull(m44Var);
        this.f51152b = m44Var;
        this.f51151a = r44Var;
    }

    @Override // com.google.android.gms.internal.ads.i34
    /* JADX INFO: renamed from: y5 */
    public final void mo50580y5(Bundle bundle) {
        int i10 = bundle.getInt("statusCode", 8150);
        String string = bundle.getString("sessionToken");
        int i11 = bundle.getInt("uiMode", 0);
        p44 p44VarM54588e = q44.m54588e();
        p44VarM54588e.mo53260a(i10);
        if (string != null) {
            p44VarM54588e.mo53261b(string);
        }
        p44VarM54588e.mo53262c(i11);
        if (bundle.containsKey("userInteracted")) {
            p44VarM54588e.mo53263d(Boolean.valueOf(bundle.getBoolean("userInteracted")));
        }
        this.f51151a.mo54962a(p44VarM54588e.mo53264e());
        if (i10 == 8157) {
            this.f51152b.m52646d();
        }
    }
}
