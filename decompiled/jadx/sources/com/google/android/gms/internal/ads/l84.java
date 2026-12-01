package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class l84 extends o84 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ s84 f51888e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l84(s84 s84Var) {
        super(s84Var, null);
        Objects.requireNonNull(s84Var);
        this.f51888e = s84Var;
    }

    @Override // com.google.android.gms.internal.ads.o84
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo51710a(int i10) {
        return new q84(this.f51888e, i10);
    }
}
