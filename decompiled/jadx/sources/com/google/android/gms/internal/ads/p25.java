package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class p25 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f54190a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.o25
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return p25.m54084a((gz4) yh4Var);
        }
    }, gz4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f54191b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.j25
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return p25.m54087d(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f54192c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.k25
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return p25.m54085b((kz4) gh4Var, mi4Var);
        }
    }, kz4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f54193d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.l25
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return p25.m54088e(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.EcdsaPublicKey");

    /* JADX INFO: renamed from: e */
    public static final dq4 f54194e = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.m25
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return p25.m54086c((iz4) gh4Var, mi4Var);
        }
    }, iz4.class);

    /* JADX INFO: renamed from: f */
    public static final aq4 f54195f = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.n25
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return p25.m54089f(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");

    /* JADX INFO: renamed from: a */
    public static ei4 m54084a(gz4 gz4Var) throws GeneralSecurityException {
        bi4 bi4VarM54091h = m54091h(gz4Var.m50120f());
        dw4 dw4VarM48943h0 = ew4.m48943h0();
        dw4VarM48943h0.m48413A(m54095l(gz4Var));
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", bi4VarM54091h, ((ew4) dw4VarM48943h0.m48133v()).mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m54085b(kz4 kz4Var, mi4 mi4Var) throws GeneralSecurityException {
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", m54096m(kz4Var).mo51686d(), ai4.f42781e, m54091h(kz4Var.m52082f().m50120f()), kz4Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static ci4 m54086c(iz4 iz4Var, mi4 mi4Var) throws GeneralSecurityException {
        int iM54094k = m54094k(iz4Var.m51010e().m50118d());
        hw4 hw4VarM50928j0 = iw4.m50928j0();
        hw4VarM50928j0.m50466A(m54096m(iz4Var.m51011f()));
        byte[] bArrM47882b = cp4.m47882b(iz4Var.m51012g().m46848b(mi4Var), iM54094k);
        c85 c85Var = c85.f45180b;
        hw4VarM50928j0.m50467B(c85.m47680F(bArrM47882b, 0, bArrM47882b.length));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", ((iw4) hw4VarM50928j0.m48133v()).mo51686d(), ai4.f42780d, m54091h(iz4Var.m51010e().m50120f()), iz4Var.m51011f().mo46287b());
    }

    /* JADX INFO: renamed from: d */
    public static gz4 m54087d(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            C16412h0.m82600a("Wrong type URL in call to EcdsaProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            ew4 ew4VarM48942g0 = ew4.m48942g0(ei4Var.m48741d(), t85.m56047b());
            bz4 bz4VarM50116b = gz4.m50116b();
            bz4VarM50116b.m47415c(m54092i(ew4VarM48942g0.m48945f0().m50058f0()));
            bz4VarM50116b.m47413a(m54098o(ew4VarM48942g0.m48945f0().m50061l0()));
            bz4VarM50116b.m47414b(m54097n(ew4VarM48942g0.m48945f0().m50060k0()));
            bz4VarM50116b.m47416d(m54093j(ei4Var.m48739b()));
            return bz4VarM50116b.m47417e();
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing EcdsaParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static kz4 m54088e(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.EcdsaPublicKey")) {
            C16412h0.m82600a("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: ".concat(String.valueOf(ci4Var.m47805b())));
            return null;
        }
        try {
            kw4 kw4VarM52056j0 = kw4.m52056j0(ci4Var.m47806c(), t85.m56047b());
            if (kw4VarM52056j0.m52060f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            bz4 bz4VarM50116b = gz4.m50116b();
            bz4VarM50116b.m47415c(m54092i(kw4VarM52056j0.m52061g0().m50058f0()));
            bz4VarM50116b.m47413a(m54098o(kw4VarM52056j0.m52061g0().m50061l0()));
            bz4VarM50116b.m47414b(m54097n(kw4VarM52056j0.m52061g0().m50060k0()));
            bz4VarM50116b.m47416d(m54093j(ci4Var.m47808e()));
            gz4 gz4VarM47417e = bz4VarM50116b.m47417e();
            jz4 jz4VarM52080d = kz4.m52080d();
            jz4VarM52080d.m51553a(gz4VarM47417e);
            jz4VarM52080d.m51554b(new ECPoint(new BigInteger(1, kw4VarM52056j0.m52062h0().m47695e()), new BigInteger(1, kw4VarM52056j0.m52063i0().m47695e())));
            jz4VarM52080d.m51555c(ci4Var.m47809f());
            return jz4VarM52080d.m51556d();
        } catch (ca5 | IllegalArgumentException unused) {
            C3558d.m15416a("Parsing EcdsaPublicKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static iz4 m54089f(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            C16412h0.m82600a("Wrong type URL in call to EcdsaProtoSerialization.parsePrivateKey: ".concat(String.valueOf(ci4Var.m47805b())));
            return null;
        }
        try {
            iw4 iw4VarM50927i0 = iw4.m50927i0(ci4Var.m47806c(), t85.m56047b());
            if (iw4VarM50927i0.m50930f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            kw4 kw4VarM50931g0 = iw4VarM50927i0.m50931g0();
            if (kw4VarM50931g0.m52060f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            bz4 bz4VarM50116b = gz4.m50116b();
            bz4VarM50116b.m47415c(m54092i(kw4VarM50931g0.m52061g0().m50058f0()));
            bz4VarM50116b.m47413a(m54098o(kw4VarM50931g0.m52061g0().m50061l0()));
            bz4VarM50116b.m47414b(m54097n(kw4VarM50931g0.m52061g0().m50060k0()));
            bz4VarM50116b.m47416d(m54093j(ci4Var.m47808e()));
            gz4 gz4VarM47417e = bz4VarM50116b.m47417e();
            jz4 jz4VarM52080d = kz4.m52080d();
            jz4VarM52080d.m51553a(gz4VarM47417e);
            jz4VarM52080d.m51554b(new ECPoint(new BigInteger(1, kw4VarM50931g0.m52062h0().m47695e()), new BigInteger(1, kw4VarM50931g0.m52063i0().m47695e())));
            jz4VarM52080d.m51555c(ci4Var.m47809f());
            kz4 kz4VarM51556d = jz4VarM52080d.m51556d();
            hz4 hz4VarM51009d = iz4.m51009d();
            hz4VarM51009d.m50502a(kz4VarM51556d);
            hz4VarM51009d.m50503b(b65.m46847a(new BigInteger(1, iw4VarM50927i0.m50932h0().m47695e()), mi4Var));
            return hz4VarM51009d.m50504c();
        } catch (ca5 | IllegalArgumentException unused) {
            C3558d.m15416a("Parsing EcdsaPrivateKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m54090g(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f54190a);
        br4Var.m47233e(f54191b);
        br4Var.m47230b(f54192c);
        br4Var.m47231c(f54193d);
        br4Var.m47230b(f54194e);
        br4Var.m47231c(f54195f);
    }

    /* JADX INFO: renamed from: h */
    public static bi4 m54091h(fz4 fz4Var) throws GeneralSecurityException {
        if (fz4Var.equals(fz4.f47800b)) {
            return bi4.f44491c;
        }
        if (fz4Var.equals(fz4.f47801c)) {
            return bi4.f44494f;
        }
        if (fz4Var.equals(fz4.f47803e)) {
            return bi4.f44493e;
        }
        if (fz4Var.equals(fz4.f47802d)) {
            return bi4.f44492d;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(fz4Var.toString()));
    }

    /* JADX INFO: renamed from: i */
    public static dz4 m54092i(rw4 rw4Var) throws GeneralSecurityException {
        int iOrdinal = rw4Var.ordinal();
        if (iOrdinal == 2) {
            return dz4.f46291c;
        }
        if (iOrdinal == 3) {
            return dz4.f46290b;
        }
        if (iOrdinal == 4) {
            return dz4.f46292d;
        }
        int iMo46754k = rw4Var.mo46754k();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iMo46754k).length() + 26);
        sb2.append("Unable to parse HashType: ");
        sb2.append(iMo46754k);
        throw new GeneralSecurityException(sb2.toString());
    }

    /* JADX INFO: renamed from: j */
    public static fz4 m54093j(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var.equals(bi4.f44491c)) {
            return fz4.f47800b;
        }
        if (bi4Var.equals(bi4.f44494f)) {
            return fz4.f47801c;
        }
        if (bi4Var.equals(bi4.f44492d)) {
            return fz4.f47802d;
        }
        if (bi4Var.equals(bi4.f44493e)) {
            return fz4.f47803e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }

    /* JADX INFO: renamed from: k */
    public static int m54094k(cz4 cz4Var) throws GeneralSecurityException {
        if (cz4Var.equals(cz4.f45628c)) {
            return 33;
        }
        if (cz4Var.equals(cz4.f45629d)) {
            return 49;
        }
        if (cz4Var.equals(cz4.f45630e)) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType ".concat(cz4Var.toString()));
    }

    /* JADX INFO: renamed from: l */
    public static gw4 m54095l(gz4 gz4Var) throws GeneralSecurityException {
        rw4 rw4Var;
        int i10;
        fw4 fw4VarM50055g0 = gw4.m50055g0();
        dz4 dz4VarM50119e = gz4Var.m50119e();
        if (dz4VarM50119e.equals(dz4.f46290b)) {
            rw4Var = rw4.SHA256;
        } else if (dz4VarM50119e.equals(dz4.f46291c)) {
            rw4Var = rw4.SHA384;
        } else {
            if (!dz4VarM50119e.equals(dz4.f46292d)) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(dz4VarM50119e.toString()));
            }
            rw4Var = rw4.SHA512;
        }
        fw4VarM50055g0.m49472A(rw4Var);
        cz4 cz4VarM50118d = gz4Var.m50118d();
        int i11 = 4;
        if (cz4VarM50118d.equals(cz4.f45628c)) {
            i10 = 4;
        } else if (cz4VarM50118d.equals(cz4.f45629d)) {
            i10 = 5;
        } else {
            if (!cz4VarM50118d.equals(cz4.f45630e)) {
                throw new GeneralSecurityException("Unable to serialize CurveType ".concat(cz4VarM50118d.toString()));
            }
            i10 = 6;
        }
        fw4VarM50055g0.m49473B(i10);
        ez4 ez4VarM50117c = gz4Var.m50117c();
        if (ez4VarM50117c.equals(ez4.f47248b)) {
            i11 = 3;
        } else if (!ez4VarM50117c.equals(ez4.f47249c)) {
            throw new GeneralSecurityException("Unable to serialize SignatureEncoding ".concat(ez4VarM50117c.toString()));
        }
        fw4VarM50055g0.m49474C(i11);
        return (gw4) fw4VarM50055g0.m48133v();
    }

    /* JADX INFO: renamed from: m */
    public static kw4 m54096m(kz4 kz4Var) throws GeneralSecurityException {
        int iM54094k = m54094k(kz4Var.m52082f().m50118d());
        ECPoint eCPointM52081e = kz4Var.m52081e();
        jw4 jw4VarM52057k0 = kw4.m52057k0();
        jw4VarM52057k0.m51507A(m54095l(kz4Var.m52082f()));
        byte[] bArrM47882b = cp4.m47882b(eCPointM52081e.getAffineX(), iM54094k);
        c85 c85Var = c85.f45180b;
        jw4VarM52057k0.m51508B(c85.m47680F(bArrM47882b, 0, bArrM47882b.length));
        byte[] bArrM47882b2 = cp4.m47882b(eCPointM52081e.getAffineY(), iM54094k);
        jw4VarM52057k0.m51509C(c85.m47680F(bArrM47882b2, 0, bArrM47882b2.length));
        return (kw4) jw4VarM52057k0.m48133v();
    }

    /* JADX INFO: renamed from: n */
    public static cz4 m54097n(int i10) throws GeneralSecurityException {
        int iM57777a = i10 - 2;
        if (iM57777a == 2) {
            return cz4.f45628c;
        }
        if (iM57777a == 3) {
            return cz4.f45629d;
        }
        if (iM57777a == 4) {
            return cz4.f45630e;
        }
        if (i10 == 1) {
            iM57777a = x95.m57777a();
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iM57777a).length() + 35);
        sb2.append("Unable to parse EllipticCurveType: ");
        sb2.append(iM57777a);
        throw new GeneralSecurityException(sb2.toString());
    }

    /* JADX INFO: renamed from: o */
    public static ez4 m54098o(int i10) throws GeneralSecurityException {
        int iM57777a = i10 - 2;
        if (iM57777a == 1) {
            return ez4.f47248b;
        }
        if (iM57777a == 2) {
            return ez4.f47249c;
        }
        if (i10 == 1) {
            iM57777a = x95.m57777a();
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iM57777a).length() + 40);
        sb2.append("Unable to parse EcdsaSignatureEncoding: ");
        sb2.append(iM57777a);
        throw new GeneralSecurityException(sb2.toString());
    }
}
