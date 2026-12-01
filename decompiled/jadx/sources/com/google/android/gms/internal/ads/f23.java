package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class f23 implements x54 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ k23 f47302a;

    public f23(k23 k23Var) {
        Objects.requireNonNull(k23Var);
        this.f47302a = k23Var;
    }

    @Override // com.google.android.gms.internal.ads.x54
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object obj) {
        int i10 = C21183m1.f102850b;
        C0195o.m905d("", (y92) obj);
        C21183m1.m98902k("Failed to get a cache key, reverting to legacy flow.");
        k23 k23Var = this.f47302a;
        k23Var.m51594d(new i23(null, k23Var.m51592b(), null));
        return k23Var.m51593c();
    }
}
