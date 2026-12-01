package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class yt4 implements qs4 {
    public yt4(hs4 hs4Var) {
    }

    /* JADX INFO: renamed from: a */
    public static qs4 m58365a(hs4 hs4Var) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Cannot use AES-CMAC in FIPS-mode.");
            return null;
        }
        Provider providerM48309a = dp4.m48309a();
        if (providerM48309a != null) {
            try {
                return xt4.m57975a(hs4Var, providerM48309a);
            } catch (GeneralSecurityException unused) {
            }
        }
        return new yt4(hs4Var);
    }
}
