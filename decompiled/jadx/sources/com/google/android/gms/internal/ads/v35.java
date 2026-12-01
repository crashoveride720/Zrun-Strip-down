package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class v35 implements hi4 {

    /* JADX INFO: renamed from: g */
    public static final byte[] f58312g = new byte[0];

    /* JADX INFO: renamed from: h */
    public static final byte[] f58313h = {0};

    /* JADX INFO: renamed from: a */
    public final RSAPublicKey f58314a;

    /* JADX INFO: renamed from: b */
    public final String f58315b;

    /* JADX INFO: renamed from: c */
    public final PSSParameterSpec f58316c;

    /* JADX INFO: renamed from: d */
    public final byte[] f58317d;

    /* JADX INFO: renamed from: e */
    public final byte[] f58318e;

    /* JADX INFO: renamed from: f */
    public final Provider f58319f;

    public v35(RSAPublicKey rSAPublicKey, o15 o15Var, o15 o15Var2, int i10, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zo4.m58761a(2)) {
            C3558d.m15416a("Cannot use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        if (!o15Var.equals(o15Var2)) {
            C3558d.m15416a("sigHash and mgf1Hash must be the same");
            throw null;
        }
        y55.m58136c(rSAPublicKey.getModulus().bitLength());
        y55.m58137d(rSAPublicKey.getPublicExponent());
        this.f58314a = rSAPublicKey;
        this.f58315b = m56837c(o15Var);
        this.f58316c = m56838d(o15Var, o15Var2, i10);
        this.f58317d = bArr;
        this.f58318e = bArr2;
        this.f58319f = provider;
    }

    /* JADX INFO: renamed from: b */
    public static Provider m56836b() {
        if (fs4.m49439a()) {
            fs4.m49440b().getClass();
        }
        return dp4.m48309a();
    }

    /* JADX INFO: renamed from: c */
    public static String m56837c(o15 o15Var) {
        if (o15Var == o15.f53627b) {
            return "SHA256withRSA/PSS";
        }
        if (o15Var == o15.f53628c) {
            return "SHA384withRSA/PSS";
        }
        if (o15Var == o15.f53629d) {
            return "SHA512withRSA/PSS";
        }
        C16412h0.m82600a("Unsupported hash: ".concat(String.valueOf(o15Var)));
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static PSSParameterSpec m56838d(o15 o15Var, o15 o15Var2, int i10) {
        String str;
        MGF1ParameterSpec mGF1ParameterSpec;
        o15 o15Var3 = o15.f53627b;
        if (o15Var == o15Var3) {
            str = "SHA-256";
        } else if (o15Var == o15.f53628c) {
            str = McElieceCCA2KeyGenParameterSpec.SHA384;
        } else {
            if (o15Var != o15.f53629d) {
                C16412h0.m82600a("Unsupported MD hash: ".concat(String.valueOf(o15Var)));
                return null;
            }
            str = "SHA-512";
        }
        if (o15Var2 == o15Var3) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
        } else if (o15Var2 == o15.f53628c) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA384;
        } else {
            if (o15Var2 != o15.f53629d) {
                C16412h0.m82600a("Unsupported MGF1 hash: ".concat(String.valueOf(o15Var2)));
                return null;
            }
            mGF1ParameterSpec = MGF1ParameterSpec.SHA512;
        }
        return new PSSParameterSpec(str, "MGF1", mGF1ParameterSpec, i10, 1);
    }

    /* JADX INFO: renamed from: e */
    public static hi4 m56839e(u15 u15Var) throws GeneralSecurityException {
        Provider providerM56836b = m56836b();
        if (providerM56836b == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA", providerM56836b).generatePublic(new RSAPublicKeySpec(u15Var.m56407e(), u15Var.m56408f().m54520d()));
        q15 q15VarM56408f = u15Var.m56408f();
        return new v35(rSAPublicKey, q15VarM56408f.m54522f(), q15VarM56408f.m54523g(), q15VarM56408f.m54524h(), u15Var.mo48508c().m46049c(), u15Var.m56408f().m54521e().equals(p15.f54174d) ? f58313h : f58312g, providerM56836b);
    }

    @Override // com.google.android.gms.internal.ads.hi4
    /* JADX INFO: renamed from: a */
    public final void mo46813a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f58317d;
        if (!fs4.m49441c(bArr3, bArr)) {
            C3558d.m15416a("Invalid signature (output prefix mismatch)");
            return;
        }
        String str = this.f58315b;
        Provider provider = this.f58319f;
        RSAPublicKey rSAPublicKey = this.f58314a;
        Signature signature = Signature.getInstance(str, provider);
        signature.initVerify(rSAPublicKey);
        signature.setParameter(this.f58316c);
        signature.update(bArr2);
        byte[] bArr4 = this.f58318e;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        int length = bArr.length;
        int length2 = bArr3.length;
        if (signature.verify(bArr, length2, length - length2)) {
            return;
        }
        C3558d.m15416a("signature verification failed");
    }
}
