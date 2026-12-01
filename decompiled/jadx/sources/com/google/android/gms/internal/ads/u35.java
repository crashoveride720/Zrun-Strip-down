package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class u35 implements gi4 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f57763a = new byte[0];

    /* JADX INFO: renamed from: b */
    public static final byte[] f57764b = {0};

    public u35(RSAPrivateCrtKey rSAPrivateCrtKey, o15 o15Var, o15 o15Var2, int i10, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zo4.m58761a(2)) {
            C3558d.m15416a("Cannot use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        y55.m58136c(rSAPrivateCrtKey.getModulus().bitLength());
        y55.m58137d(rSAPrivateCrtKey.getPublicExponent());
        v35.m56837c(o15Var);
        v35.m56838d(o15Var, o15Var2, i10);
    }

    /* JADX INFO: renamed from: b */
    public static gi4 m56415b(s15 s15Var) throws GeneralSecurityException {
        Provider providerM56836b = v35.m56836b();
        if (providerM56836b == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", providerM56836b);
        q15 q15VarM55409e = s15Var.m55409e();
        return new u35((RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(s15Var.m55410f().m56407e(), q15VarM55409e.m54520d(), s15Var.m55413i().m46848b(eh4.m48731a()), s15Var.m55411g().m46848b(eh4.m48731a()), s15Var.m55412h().m46848b(eh4.m48731a()), s15Var.m55414j().m46848b(eh4.m48731a()), s15Var.m55415k().m46848b(eh4.m48731a()), s15Var.m55416l().m46848b(eh4.m48731a()))), q15VarM55409e.m54522f(), q15VarM55409e.m54523g(), q15VarM55409e.m54524h(), s15Var.m55410f().mo48508c().m46049c(), q15VarM55409e.m54521e().equals(p15.f54174d) ? f57764b : f57763a, providerM56836b);
    }

    @Override // com.google.android.gms.internal.ads.gi4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47576a(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
