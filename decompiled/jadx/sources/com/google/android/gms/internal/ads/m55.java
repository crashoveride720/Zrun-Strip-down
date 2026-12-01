package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class m55 implements nu4 {

    /* JADX INFO: renamed from: a */
    public final nu4 f52456a;

    /* JADX INFO: renamed from: b */
    public final nu4 f52457b;

    public /* synthetic */ m55(nu4 nu4Var, nu4 nu4Var2, byte[] bArr) {
        this.f52456a = nu4Var;
        this.f52457b = nu4Var2;
    }

    @Override // com.google.android.gms.internal.ads.nu4
    /* JADX INFO: renamed from: a */
    public final byte[] mo52654a(byte[] bArr, int i10) throws GeneralSecurityException {
        return bArr.length <= 64 ? this.f52456a.mo52654a(bArr, i10) : this.f52457b.mo52654a(bArr, i10);
    }
}
