package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class xt4 implements qs4 {
    public xt4(hs4 hs4Var, Provider provider) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Cannot use AES-CMAC in FIPS-mode.");
            throw null;
        }
        try {
            Mac.getInstance("AESCMAC", provider);
            hs4Var.mo48856c().m46049c();
            hs4Var.m50434f();
            new SecretKeySpec(hs4Var.m50433e().m47660c(eh4.m48731a()), "AES");
        } catch (NoSuchAlgorithmException e10) {
            throw new GeneralSecurityException("AES-CMAC not available.", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static qs4 m57975a(hs4 hs4Var, Provider provider) throws GeneralSecurityException {
        return new xt4(hs4Var, provider);
    }
}
