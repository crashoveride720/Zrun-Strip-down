package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.interfaces.RSAPrivateCrtKey;

/* JADX INFO: loaded from: classes4.dex */
public final class t55 implements gi4 {
    public /* synthetic */ t55(RSAPrivateCrtKey rSAPrivateCrtKey, j55 j55Var, j55 j55Var2, int i10, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (ap4.m46402a()) {
            C3558d.m15416a("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        y55.m58135b(j55Var);
        if (!j55Var.equals(j55Var2)) {
            C3558d.m15416a("sigHash and mgf1Hash must be the same");
            throw null;
        }
        y55.m58136c(rSAPrivateCrtKey.getModulus().bitLength());
        y55.m58137d(rSAPrivateCrtKey.getPublicExponent());
    }

    @Override // com.google.android.gms.internal.ads.gi4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47576a(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
