package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p061a.C3554l;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class tu4 implements nu4 {

    /* JADX INFO: renamed from: a */
    public final Key f57399a;

    /* JADX INFO: renamed from: b */
    public final Provider f57400b;

    public tu4(byte[] bArr, Provider provider) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
            throw null;
        }
        this.f57399a = new SecretKeySpec(bArr, "AES");
        this.f57400b = provider;
    }

    /* JADX INFO: renamed from: b */
    public static nu4 m56338b(lu4 lu4Var) throws GeneralSecurityException {
        Provider providerM48309a = dp4.m48309a();
        if (providerM48309a != null) {
            Mac.getInstance("AESCMAC", providerM48309a);
            return new tu4(lu4Var.m52472d().m47660c(eh4.m48731a()), providerM48309a);
        }
        C3558d.m15416a("Conscrypt not available");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.nu4
    /* JADX INFO: renamed from: a */
    public final byte[] mo52654a(byte[] bArr, int i10) throws GeneralSecurityException {
        if (i10 > 16) {
            C3554l.m15398a("outputLength must not be larger than 16");
            return null;
        }
        Provider provider = this.f57400b;
        Key key = this.f57399a;
        Mac mac = Mac.getInstance("AESCMAC", provider);
        mac.init(key);
        byte[] bArrDoFinal = mac.doFinal(bArr);
        return i10 == bArrDoFinal.length ? bArrDoFinal : Arrays.copyOf(bArrDoFinal, i10);
    }
}
