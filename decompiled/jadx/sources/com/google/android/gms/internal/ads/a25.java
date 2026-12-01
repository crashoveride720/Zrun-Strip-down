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
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a25 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f42500a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.w15
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return u55.m56422b((s15) gh4Var);
        }
    }, s15.class, gi4.class);

    /* JADX INFO: renamed from: b */
    public static final qr4 f42501b = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.x15
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return w55.m57254b((u15) gh4Var);
        }
    }, u15.class, hi4.class);

    /* JADX INFO: renamed from: c */
    public static final zh4 f42502c;

    /* JADX INFO: renamed from: d */
    public static final hh4 f42503d;

    /* JADX INFO: renamed from: e */
    public static final wp4 f42504e;

    /* JADX INFO: renamed from: f */
    public static final int f42505f;

    static {
        int i10 = ny4.zza;
        f42502c = fq4.m49420c("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", gi4.class, l95.m52176T(ny4.class));
        int i11 = py4.zza;
        f42503d = fq4.m49421d("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", hi4.class, 5, l95.m52176T(py4.class));
        f42504e = new wp4() { // from class: com.google.android.gms.internal.ads.v15
            @Override // com.google.android.gms.internal.ads.wp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) throws GeneralSecurityException {
                q15 q15Var = (q15) yh4Var;
                KeyPairGenerator keyPairGenerator = (KeyPairGenerator) z45.f60799f.m58517b("RSA");
                keyPairGenerator.initialize(new RSAKeyGenParameterSpec(q15Var.m54519c(), new BigInteger(1, q15Var.m54520d().toByteArray())));
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
                t15 t15Var = new t15(null);
                t15Var.m55941a(q15Var);
                t15Var.m55942b(rSAPublicKey.getModulus());
                t15Var.m55943c(num);
                u15 u15VarM55944d = t15Var.m55944d();
                r15 r15Var = new r15(null);
                r15Var.m54918a(u15VarM55944d);
                r15Var.m54919b(b65.m46847a(rSAPrivateCrtKey.getPrimeP(), eh4.m48731a()), b65.m46847a(rSAPrivateCrtKey.getPrimeQ(), eh4.m48731a()));
                r15Var.m54920c(b65.m46847a(rSAPrivateCrtKey.getPrivateExponent(), eh4.m48731a()));
                r15Var.m54921d(b65.m46847a(rSAPrivateCrtKey.getPrimeExponentP(), eh4.m48731a()), b65.m46847a(rSAPrivateCrtKey.getPrimeExponentQ(), eh4.m48731a()));
                r15Var.m54922e(b65.m46847a(rSAPrivateCrtKey.getCrtCoefficient(), eh4.m48731a()));
                return r15Var.m54923f();
            }
        };
        f42505f = 2;
    }

    /* JADX INFO: renamed from: a */
    public static void m45927a(boolean z10) throws GeneralSecurityException {
        int i10 = f42505f;
        if (!zo4.m58761a(i10)) {
            C3558d.m15416a("Can not use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        ir4 ir4Var = t35.f56776a;
        t35.m55974g(br4.m47229a());
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        BigInteger bigInteger = q15.f54747g;
        n15 n15Var = new n15(null);
        o15 o15Var = o15.f53627b;
        n15Var.m53242d(o15Var);
        n15Var.m53243e(o15Var);
        n15Var.m53244f(32);
        n15Var.m53239a(FileBrowseManager.f64829y);
        BigInteger bigInteger2 = q15.f54747g;
        n15Var.m53240b(bigInteger2);
        p15 p15Var = p15.f54172b;
        n15Var.m53241c(p15Var);
        map.put("RSA_SSA_PSS_3072_SHA256_F4", n15Var.m53245g());
        n15 n15Var2 = new n15(null);
        n15Var2.m53242d(o15Var);
        n15Var2.m53243e(o15Var);
        n15Var2.m53244f(32);
        n15Var2.m53239a(FileBrowseManager.f64829y);
        n15Var2.m53240b(bigInteger2);
        p15 p15Var2 = p15.f54175e;
        n15Var2.m53241c(p15Var2);
        map.put("RSA_SSA_PSS_3072_SHA256_F4_RAW", n15Var2.m53245g());
        map.put("RSA_SSA_PSS_3072_SHA256_SHA256_32_F4", v05.f58286k);
        n15 n15Var3 = new n15(null);
        o15 o15Var2 = o15.f53629d;
        n15Var3.m53242d(o15Var2);
        n15Var3.m53243e(o15Var2);
        n15Var3.m53244f(64);
        n15Var3.m53239a(4096);
        n15Var3.m53240b(bigInteger2);
        n15Var3.m53241c(p15Var);
        map.put("RSA_SSA_PSS_4096_SHA512_F4", n15Var3.m53245g());
        n15 n15Var4 = new n15(null);
        n15Var4.m53242d(o15Var2);
        n15Var4.m53243e(o15Var2);
        n15Var4.m53244f(64);
        n15Var4.m53239a(4096);
        n15Var4.m53240b(bigInteger2);
        n15Var4.m53241c(p15Var2);
        map.put("RSA_SSA_PSS_4096_SHA512_F4_RAW", n15Var4.m53245g());
        map.put("RSA_SSA_PSS_4096_SHA512_SHA512_64_F4", v05.f58287l);
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        xq4.m57946a().m57947b(f42500a);
        xq4.m57946a().m57947b(f42501b);
        rq4.m55280a().m55282b(f42504e, q15.class);
        xp4.m57925a().m57930f(f42502c, i10, true);
        xp4.m57925a().m57930f(f42503d, i10, false);
    }
}
