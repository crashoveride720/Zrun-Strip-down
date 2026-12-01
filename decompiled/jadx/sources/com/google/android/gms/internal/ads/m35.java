package com.google.android.gms.internal.ads;

import com.baidu.mapauto.auth.util.RSAUtil;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class m35 implements hi4 {

    /* JADX INFO: renamed from: f */
    public static final byte[] f52410f = new byte[0];

    /* JADX INFO: renamed from: g */
    public static final byte[] f52411g = {0};

    /* JADX INFO: renamed from: a */
    public final RSAPublicKey f52412a;

    /* JADX INFO: renamed from: b */
    public final String f52413b;

    /* JADX INFO: renamed from: c */
    public final byte[] f52414c;

    /* JADX INFO: renamed from: d */
    public final byte[] f52415d;

    /* JADX INFO: renamed from: e */
    public final Provider f52416e;

    public m35(RSAPublicKey rSAPublicKey, c15 c15Var, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zo4.m58761a(2)) {
            C3558d.m15416a("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        y55.m58136c(rSAPublicKey.getModulus().bitLength());
        y55.m58137d(rSAPublicKey.getPublicExponent());
        this.f52412a = rSAPublicKey;
        this.f52413b = m52627c(c15Var);
        this.f52414c = bArr;
        this.f52415d = bArr2;
        this.f52416e = provider;
    }

    /* JADX INFO: renamed from: b */
    public static Provider m52626b() {
        if (fs4.m49439a()) {
            fs4.m49440b().getClass();
        }
        return dp4.m48309a();
    }

    /* JADX INFO: renamed from: c */
    public static String m52627c(c15 c15Var) throws GeneralSecurityException {
        if (c15Var == c15.f45045b) {
            return RSAUtil.SIGNATURE_ALGORITHM;
        }
        if (c15Var == c15.f45046c) {
            return "SHA384withRSA";
        }
        if (c15Var == c15.f45047d) {
            return "SHA512withRSA";
        }
        C3558d.m15416a("unknown hash type");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static hi4 m52628d(i15 i15Var) throws GeneralSecurityException {
        Provider providerM52626b = m52626b();
        if (providerM52626b != null) {
            return m52629e(i15Var, providerM52626b);
        }
        throw new NoSuchProviderException("RSA-PKCS1.5 using Conscrypt is not supported.");
    }

    /* JADX INFO: renamed from: e */
    public static hi4 m52629e(i15 i15Var, Provider provider) throws GeneralSecurityException {
        return new m35((RSAPublicKey) KeyFactory.getInstance("RSA", provider).generatePublic(new RSAPublicKeySpec(i15Var.m50564e(), i15Var.m50565f().m48486d())), i15Var.m50565f().m48488f(), i15Var.mo48508c().m46049c(), i15Var.m50565f().m48487e().equals(d15.f45678d) ? f52411g : f52410f, provider);
    }

    @Override // com.google.android.gms.internal.ads.hi4
    /* JADX INFO: renamed from: a */
    public final void mo46813a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f52414c;
        if (!fs4.m49441c(bArr3, bArr)) {
            C3558d.m15416a("Invalid signature (output prefix mismatch)");
            return;
        }
        String str = this.f52413b;
        Provider provider = this.f52416e;
        RSAPublicKey rSAPublicKey = this.f52412a;
        Signature signature = Signature.getInstance(str, provider);
        signature.initVerify(rSAPublicKey);
        signature.update(bArr2);
        byte[] bArr4 = this.f52415d;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        try {
            if (signature.verify(Arrays.copyOfRange(bArr, bArr3.length, bArr.length))) {
                return;
            }
        } catch (RuntimeException unused) {
        }
        C3558d.m15416a("Invalid signature");
    }
}
