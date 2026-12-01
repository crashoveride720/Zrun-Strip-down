package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class oz4 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f54138a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.mz4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return q25.m54537b((iz4) gh4Var);
        }
    }, iz4.class, gi4.class);

    /* JADX INFO: renamed from: b */
    public static final qr4 f54139b = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.nz4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            byte[] bArr = r25.f55319g;
            return r25.m54937b((kz4) gh4Var, dp4.m48309a());
        }
    }, kz4.class, hi4.class);

    /* JADX INFO: renamed from: c */
    public static final zh4 f54140c;

    /* JADX INFO: renamed from: d */
    public static final hh4 f54141d;

    /* JADX INFO: renamed from: e */
    public static final wp4 f54142e;

    /* JADX INFO: renamed from: f */
    public static final int f54143f;

    static {
        int i10 = iw4.zza;
        f54140c = fq4.m49420c("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", gi4.class, l95.m52176T(iw4.class));
        int i11 = kw4.zza;
        f54141d = fq4.m49421d("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", hi4.class, 5, l95.m52176T(kw4.class));
        f54142e = new wp4() { // from class: com.google.android.gms.internal.ads.lz4
            @Override // com.google.android.gms.internal.ads.wp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) throws GeneralSecurityException {
                gz4 gz4Var = (gz4) yh4Var;
                if (ap4.m46402a() && !ap4.m46403b()) {
                    C3558d.m15416a("Cannot create EcdsaPrivateKey in FIPS mode without FIPS module");
                    return null;
                }
                ECParameterSpec eCParameterSpecM47993a = gz4Var.m50118d().m47993a();
                KeyPairGenerator keyPairGenerator = (KeyPairGenerator) z45.f60799f.m58517b("EC");
                keyPairGenerator.initialize(eCParameterSpecM47993a);
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenerateKeyPair.getPublic();
                ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairGenerateKeyPair.getPrivate();
                jz4 jz4Var = new jz4(null);
                jz4Var.m51553a(gz4Var);
                jz4Var.m51555c(num);
                jz4Var.m51554b(eCPublicKey.getW());
                kz4 kz4VarM51556d = jz4Var.m51556d();
                hz4 hz4Var = new hz4(null);
                hz4Var.m50502a(kz4VarM51556d);
                hz4Var.m50503b(b65.m46847a(eCPrivateKey.getS(), eh4.m48731a()));
                return hz4Var.m50504c();
            }
        };
        f54143f = 2;
    }

    /* JADX INFO: renamed from: a */
    public static void m54064a(boolean z10) throws GeneralSecurityException {
        int i10 = f54143f;
        if (!zo4.m58761a(i10)) {
            C3558d.m15416a("Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        p25.m54090g(br4.m47229a());
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        map.put("ECDSA_P256", v05.f58276a);
        map.put("ECDSA_P256_IEEE_P1363", v05.f58279d);
        bz4 bz4Var = new bz4(null);
        bz4Var.m47415c(dz4.f46290b);
        bz4Var.m47414b(cz4.f45628c);
        bz4Var.m47413a(ez4.f47248b);
        bz4Var.m47416d(fz4.f47803e);
        map.put("ECDSA_P256_RAW", bz4Var.m47417e());
        map.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", v05.f58281f);
        map.put("ECDSA_P384", v05.f58277b);
        map.put("ECDSA_P384_IEEE_P1363", v05.f58280e);
        bz4 bz4Var2 = new bz4(null);
        bz4Var2.m47415c(dz4.f46292d);
        cz4 cz4Var = cz4.f45629d;
        bz4Var2.m47414b(cz4Var);
        ez4 ez4Var = ez4.f47249c;
        bz4Var2.m47413a(ez4Var);
        fz4 fz4Var = fz4.f47800b;
        bz4Var2.m47416d(fz4Var);
        map.put("ECDSA_P384_SHA512", bz4Var2.m47417e());
        bz4 bz4Var3 = new bz4(null);
        bz4Var3.m47415c(dz4.f46291c);
        bz4Var3.m47414b(cz4Var);
        bz4Var3.m47413a(ez4Var);
        bz4Var3.m47416d(fz4Var);
        map.put("ECDSA_P384_SHA384", bz4Var3.m47417e());
        map.put("ECDSA_P521", v05.f58278c);
        map.put("ECDSA_P521_IEEE_P1363", v05.f58282g);
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        xq4.m57946a().m57947b(f54138a);
        xq4.m57946a().m57947b(f54139b);
        rq4.m55280a().m55282b(f54142e, gz4.class);
        xp4.m57925a().m57930f(f54140c, i10, true);
        xp4.m57925a().m57930f(f54141d, i10, false);
    }
}
