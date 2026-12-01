package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import com.jieli.jl_filebrowse.FileBrowseManager;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class m15 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f52368a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.k15
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return l35.m52142b((g15) gh4Var);
        }
    }, g15.class, gi4.class);

    /* JADX INFO: renamed from: b */
    public static final qr4 f52369b = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.l15
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return s55.m55505b((i15) gh4Var);
        }
    }, i15.class, hi4.class);

    /* JADX INFO: renamed from: c */
    public static final zh4 f52370c;

    /* JADX INFO: renamed from: d */
    public static final hh4 f52371d;

    /* JADX INFO: renamed from: e */
    public static final wp4 f52372e;

    /* JADX INFO: renamed from: f */
    public static final int f52373f;

    static {
        int i10 = fy4.zza;
        f52370c = fq4.m49420c("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", gi4.class, l95.m52176T(fy4.class));
        int i11 = hy4.zza;
        f52371d = fq4.m49421d("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", hi4.class, 5, l95.m52176T(hy4.class));
        f52372e = new wp4() { // from class: com.google.android.gms.internal.ads.j15
            @Override // com.google.android.gms.internal.ads.wp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) throws GeneralSecurityException {
                e15 e15Var = (e15) yh4Var;
                KeyPairGenerator keyPairGenerator = (KeyPairGenerator) z45.f60799f.m58517b("RSA");
                keyPairGenerator.initialize(new RSAKeyGenParameterSpec(e15Var.m48485c(), new BigInteger(1, e15Var.m48486d().toByteArray())));
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
                h15 h15Var = new h15(null);
                h15Var.m50146a(e15Var);
                h15Var.m50147b(rSAPublicKey.getModulus());
                h15Var.m50148c(num);
                i15 i15VarM50149d = h15Var.m50149d();
                f15 f15Var = new f15(null);
                f15Var.m49024a(i15VarM50149d);
                f15Var.m49025b(b65.m46847a(rSAPrivateCrtKey.getPrimeP(), eh4.m48731a()), b65.m46847a(rSAPrivateCrtKey.getPrimeQ(), eh4.m48731a()));
                f15Var.m49026c(b65.m46847a(rSAPrivateCrtKey.getPrivateExponent(), eh4.m48731a()));
                f15Var.m49027d(b65.m46847a(rSAPrivateCrtKey.getPrimeExponentP(), eh4.m48731a()), b65.m46847a(rSAPrivateCrtKey.getPrimeExponentQ(), eh4.m48731a()));
                f15Var.m49028e(b65.m46847a(rSAPrivateCrtKey.getCrtCoefficient(), eh4.m48731a()));
                return f15Var.m49029f();
            }
        };
        f52373f = 2;
    }

    /* JADX INFO: renamed from: a */
    public static void m52571a(boolean z10) throws GeneralSecurityException {
        int i10 = f52373f;
        if (!zo4.m58761a(i10)) {
            C3558d.m15416a("Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        ir4 ir4Var = k35.f51115a;
        k35.m51615g(br4.m47229a());
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4", v05.f58283h);
        BigInteger bigInteger = e15.f46685e;
        b15 b15Var = new b15(null);
        b15Var.m46797d(c15.f45045b);
        b15Var.m46794a(FileBrowseManager.f64829y);
        BigInteger bigInteger2 = e15.f46685e;
        b15Var.m46795b(bigInteger2);
        d15 d15Var = d15.f45679e;
        b15Var.m46796c(d15Var);
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", b15Var.m46798e());
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", v05.f58284i);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4", v05.f58285j);
        b15 b15Var2 = new b15(null);
        b15Var2.m46797d(c15.f45047d);
        b15Var2.m46794a(4096);
        b15Var2.m46795b(bigInteger2);
        b15Var2.m46796c(d15Var);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", b15Var2.m46798e());
        wq4VarM57531a.m57534d(map);
        xq4.m57946a().m57947b(f52368a);
        xq4.m57946a().m57947b(f52369b);
        rq4.m55280a().m55282b(f52372e, e15.class);
        xp4.m57925a().m57930f(f52370c, i10, true);
        xp4.m57925a().m57930f(f52371d, i10, false);
    }
}
