package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECPrivateKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class q25 implements gi4 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f54768a = new byte[0];

    /* JADX INFO: renamed from: b */
    public static final byte[] f54769b = {0};

    public q25(ECPrivateKey eCPrivateKey, j55 j55Var, s45 s45Var, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (zo4.m58761a(2)) {
            x55.m57727a(j55Var);
        } else {
            C3558d.m15416a("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static gi4 m54537b(iz4 iz4Var) throws GeneralSecurityException {
        Provider providerM48309a = dp4.m48309a();
        return new q25((ECPrivateKey) (providerM48309a != null ? KeyFactory.getInstance("EC", providerM48309a) : (KeyFactory) z45.f60800g.m58517b("EC")).generatePrivate(new ECPrivateKeySpec(iz4Var.m51012g().m46848b(eh4.m48731a()), t45.m55985b((r45) r25.f55323k.m55221b(iz4Var.m51010e().m50118d())))), (j55) r25.f55321i.m55221b(iz4Var.m51010e().m50119e()), (s45) r25.f55322j.m55221b(iz4Var.m51010e().m50117c()), iz4Var.m51011f().mo48508c().m46049c(), iz4Var.m51010e().m50120f().equals(fz4.f47802d) ? f54769b : f54768a, providerM48309a);
    }

    @Override // com.google.android.gms.internal.ads.gi4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47576a(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
