package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class tm4 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f57080a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.sm4
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return tm4.m56183a((jj4) yh4Var);
        }
    }, jj4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f57081b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.pm4
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return tm4.m56185c(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f57082c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.qm4
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return tm4.m56184b((aj4) gh4Var, mi4Var);
        }
    }, aj4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f57083d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.rm4
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return tm4.m56186d(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");

    /* JADX INFO: renamed from: a */
    public static ei4 m56183a(jj4 jj4Var) throws GeneralSecurityException {
        bi4 bi4VarM56188f = m56188f(jj4Var.m51377g());
        cv4 cv4VarM48390i0 = dv4.m48390i0();
        gv4 gv4VarM50456h0 = hv4.m50456h0();
        iv4 iv4VarM51492g0 = jv4.m51492g0();
        iv4VarM51492g0.m50925A(jj4Var.m51376f());
        gv4VarM50456h0.m50051A((jv4) iv4VarM51492g0.m48133v());
        gv4VarM50456h0.m50052B(jj4Var.m51373c());
        cv4VarM48390i0.m47962A((hv4) gv4VarM50456h0.m48133v());
        vw4 vw4VarM57618j0 = ww4.m57618j0();
        vw4VarM57618j0.m57181A(m56191i(jj4Var));
        vw4VarM57618j0.m57182B(jj4Var.m51374d());
        cv4VarM48390i0.m47963B((ww4) vw4VarM57618j0.m48133v());
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", bi4VarM56188f, ((dv4) cv4VarM48390i0.m48133v()).mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m56184b(aj4 aj4Var, mi4 mi4Var) throws GeneralSecurityException {
        av4 av4VarM47369j0 = bv4.m47369j0();
        ev4 ev4VarM49453i0 = fv4.m49453i0();
        iv4 iv4VarM51492g0 = jv4.m51492g0();
        iv4VarM51492g0.m50925A(aj4Var.m46291g().m51376f());
        ev4VarM49453i0.m48879A((jv4) iv4VarM51492g0.m48133v());
        byte[] bArrM47660c = aj4Var.m46289e().m47660c(mi4Var);
        ev4VarM49453i0.m48880B(c85.m47680F(bArrM47660c, 0, bArrM47660c.length));
        av4VarM47369j0.m46639A((fv4) ev4VarM49453i0.m48133v());
        sw4 sw4VarM56742j0 = uw4.m56742j0();
        sw4VarM56742j0.m55893A(m56191i(aj4Var.m46291g()));
        byte[] bArrM47660c2 = aj4Var.m46290f().m47660c(mi4Var);
        sw4VarM56742j0.m55894B(c85.m47680F(bArrM47660c2, 0, bArrM47660c2.length));
        av4VarM47369j0.m46640B((uw4) sw4VarM56742j0.m48133v());
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((bv4) av4VarM47369j0.m48133v()).mo51686d(), ai4.f42779c, m56188f(aj4Var.m46291g().m51377g()), aj4Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static jj4 m56185c(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            C16412h0.m82600a("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            dv4 dv4VarM48389h0 = dv4.m48389h0(ei4Var.m48741d(), t85.m56047b());
            if (dv4VarM48389h0.m48393g0().m57623h0() != 0) {
                C3558d.m15416a("Only version 0 keys are accepted");
                return null;
            }
            fj4 fj4VarM51372b = jj4.m51372b();
            fj4VarM51372b.m49292a(dv4VarM48389h0.m48392f0().m50460g0());
            fj4VarM51372b.m49293b(dv4VarM48389h0.m48393g0().m57622g0());
            fj4VarM51372b.m49294c(dv4VarM48389h0.m48392f0().m50459f0().m51495f0());
            fj4VarM51372b.m49295d(dv4VarM48389h0.m48393g0().m57621f0().m58422g0());
            fj4VarM51372b.m49297f(m56190h(dv4VarM48389h0.m48393g0().m57621f0().m58421f0()));
            fj4VarM51372b.m49296e(m56189g(ei4Var.m48739b()));
            return fj4VarM51372b.m49298g();
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static aj4 m56186d(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            C16412h0.m82600a("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            bv4 bv4VarM47368i0 = bv4.m47368i0(ci4Var.m47806c(), t85.m56047b());
            if (bv4VarM47368i0.m47371f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (bv4VarM47368i0.m47372g0().m49456f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (bv4VarM47368i0.m47373h0().m56745f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            fj4 fj4VarM51372b = jj4.m51372b();
            fj4VarM51372b.m49292a(bv4VarM47368i0.m47372g0().m49458h0().mo46096o());
            fj4VarM51372b.m49293b(bv4VarM47368i0.m47373h0().m56747h0().mo46096o());
            fj4VarM51372b.m49294c(bv4VarM47368i0.m47372g0().m49457g0().m51495f0());
            fj4VarM51372b.m49295d(bv4VarM47368i0.m47373h0().m56746g0().m58422g0());
            fj4VarM51372b.m49297f(m56190h(bv4VarM47368i0.m47373h0().m56746g0().m58421f0()));
            fj4VarM51372b.m49296e(m56189g(ci4Var.m47808e()));
            jj4 jj4VarM49298g = fj4VarM51372b.m49298g();
            zi4 zi4VarM46285d = aj4.m46285d();
            zi4VarM46285d.m58705a(jj4VarM49298g);
            zi4VarM46285d.m58706b(c65.m47658a(bv4VarM47368i0.m47372g0().m49458h0().m47695e(), mi4Var));
            zi4VarM46285d.m58707c(c65.m47658a(bv4VarM47368i0.m47373h0().m56747h0().m47695e(), mi4Var));
            zi4VarM46285d.m58708d(ci4Var.m47809f());
            return zi4VarM46285d.m58709e();
        } catch (ca5 unused) {
            C3558d.m15416a("Parsing AesCtrHmacAeadKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m56187e(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f57080a);
        br4Var.m47233e(f57081b);
        br4Var.m47230b(f57082c);
        br4Var.m47231c(f57083d);
    }

    /* JADX INFO: renamed from: f */
    public static bi4 m56188f(ij4 ij4Var) throws GeneralSecurityException {
        if (ij4Var.equals(ij4.f49937b)) {
            return bi4.f44491c;
        }
        if (ij4Var.equals(ij4.f49938c)) {
            return bi4.f44494f;
        }
        if (ij4Var.equals(ij4.f49939d)) {
            return bi4.f44493e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ij4Var)));
    }

    /* JADX INFO: renamed from: g */
    public static ij4 m56189g(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44491c) {
            return ij4.f49937b;
        }
        if (bi4Var == bi4.f44494f || bi4Var == bi4.f44492d) {
            return ij4.f49938c;
        }
        if (bi4Var == bi4.f44493e) {
            return ij4.f49939d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }

    /* JADX INFO: renamed from: h */
    public static hj4 m56190h(rw4 rw4Var) throws GeneralSecurityException {
        int iOrdinal = rw4Var.ordinal();
        if (iOrdinal == 1) {
            return hj4.f49310b;
        }
        if (iOrdinal == 2) {
            return hj4.f49313e;
        }
        if (iOrdinal == 3) {
            return hj4.f49312d;
        }
        if (iOrdinal == 4) {
            return hj4.f49314f;
        }
        if (iOrdinal == 5) {
            return hj4.f49311c;
        }
        int iMo46754k = rw4Var.mo46754k();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iMo46754k).length() + 26);
        sb2.append("Unable to parse HashType: ");
        sb2.append(iMo46754k);
        throw new GeneralSecurityException(sb2.toString());
    }

    /* JADX INFO: renamed from: i */
    public static yw4 m56191i(jj4 jj4Var) throws GeneralSecurityException {
        rw4 rw4Var;
        xw4 xw4VarM58418h0 = yw4.m58418h0();
        xw4VarM58418h0.m58014B(jj4Var.m51375e());
        hj4 hj4VarM51378h = jj4Var.m51378h();
        if (hj4VarM51378h.equals(hj4.f49310b)) {
            rw4Var = rw4.SHA1;
        } else if (hj4VarM51378h.equals(hj4.f49311c)) {
            rw4Var = rw4.SHA224;
        } else if (hj4VarM51378h.equals(hj4.f49312d)) {
            rw4Var = rw4.SHA256;
        } else if (hj4VarM51378h.equals(hj4.f49313e)) {
            rw4Var = rw4.SHA384;
        } else {
            if (!hj4VarM51378h.equals(hj4.f49314f)) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(hj4VarM51378h)));
            }
            rw4Var = rw4.SHA512;
        }
        xw4VarM58418h0.m58013A(rw4Var);
        return (yw4) xw4VarM58418h0.m48133v();
    }
}
