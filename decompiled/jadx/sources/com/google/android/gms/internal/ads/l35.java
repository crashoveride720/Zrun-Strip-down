package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3119f0;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class l35 implements gi4 {

    /* JADX INFO: renamed from: g */
    public static final byte[] f51805g = new byte[0];

    /* JADX INFO: renamed from: h */
    public static final byte[] f51806h = {0};

    /* JADX INFO: renamed from: i */
    public static final byte[] f51807i = {1, 2, 3};

    /* JADX INFO: renamed from: a */
    public final RSAPrivateCrtKey f51808a;

    /* JADX INFO: renamed from: b */
    public final String f51809b;

    /* JADX INFO: renamed from: c */
    public final byte[] f51810c;

    /* JADX INFO: renamed from: d */
    public final byte[] f51811d;

    /* JADX INFO: renamed from: e */
    public final hi4 f51812e;

    /* JADX INFO: renamed from: f */
    public Provider f51813f;

    public l35(RSAPrivateCrtKey rSAPrivateCrtKey, c15 c15Var, byte[] bArr, byte[] bArr2, hi4 hi4Var, Provider provider) throws GeneralSecurityException {
        if (!zo4.m58761a(2)) {
            C3558d.m15416a("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        if (c15Var != c15.f45045b && c15Var != c15.f45046c && c15Var != c15.f45047d) {
            throw new GeneralSecurityException("Unsupported hash: ".concat(String.valueOf(c15Var)));
        }
        y55.m58136c(rSAPrivateCrtKey.getModulus().bitLength());
        y55.m58137d(rSAPrivateCrtKey.getPublicExponent());
        this.f51808a = rSAPrivateCrtKey;
        this.f51809b = m35.m52627c(c15Var);
        this.f51810c = bArr;
        this.f51811d = bArr2;
        this.f51812e = hi4Var;
        this.f51813f = provider;
    }

    /* JADX INFO: renamed from: b */
    public static gi4 m52142b(g15 g15Var) throws GeneralSecurityException {
        Provider providerM52626b = m35.m52626b();
        l35 l35Var = new l35((RSAPrivateCrtKey) (providerM52626b != null ? KeyFactory.getInstance("RSA", providerM52626b) : (KeyFactory) z45.f60800g.m58517b("RSA")).generatePrivate(new RSAPrivateCrtKeySpec(g15Var.m49545f().m50564e(), g15Var.m49544e().m48486d(), g15Var.m49548i().m46848b(eh4.m48731a()), g15Var.m49546g().m46848b(eh4.m48731a()), g15Var.m49547h().m46848b(eh4.m48731a()), g15Var.m49549j().m46848b(eh4.m48731a()), g15Var.m49550k().m46848b(eh4.m48731a()), g15Var.m49551l().m46848b(eh4.m48731a()))), g15Var.m49544e().m48488f(), g15Var.m49545f().mo48508c().m46049c(), g15Var.m49544e().m48487e().equals(d15.f45678d) ? f51806h : f51805g, providerM52626b != null ? m35.m52629e(g15Var.m49545f(), providerM52626b) : s55.m55505b(g15Var.m49545f()), providerM52626b);
        l35Var.mo47576a(f51807i);
        return l35Var;
    }

    @Override // com.google.android.gms.internal.ads.gi4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47576a(byte[] bArr) throws GeneralSecurityException {
        Provider provider = this.f51813f;
        String str = this.f51809b;
        Signature signature = provider != null ? Signature.getInstance(str, provider) : (Signature) z45.f60797d.m58517b(str);
        signature.initSign(this.f51808a);
        signature.update(bArr);
        byte[] bArr2 = this.f51811d;
        if (bArr2.length > 0) {
            signature.update(bArr2);
        }
        byte[] bArrSign = signature.sign();
        byte[] bArr3 = this.f51810c;
        if (bArr3.length > 0) {
            bArrSign = l45.m52143a(bArr3, bArrSign);
        }
        try {
            this.f51812e.mo46813a(bArrSign, bArr);
            return bArrSign;
        } catch (GeneralSecurityException e10) {
            C3119f0.m13693a("RSA signature computation error", e10);
            return null;
        }
    }
}
