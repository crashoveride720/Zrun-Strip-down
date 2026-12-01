package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class ql4 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f55044a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.pl4
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            ll4 ll4Var = (ll4) yh4Var;
            return ei4.m48738a("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ql4.m54740f(ll4Var.m52352c()), ql4.m54741g(ll4Var).mo51686d());
        }
    }, ll4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f55045b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.ml4
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return ql4.m54737c(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f55046c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.nl4
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return ql4.m54738d((gl4) gh4Var, mi4Var);
        }
    }, gl4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f55047d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.ol4
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return ql4.m54739e(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");

    /* JADX INFO: renamed from: a */
    public static void m54735a(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f55044a);
        br4Var.m47233e(f55045b);
        br4Var.m47230b(f55046c);
        br4Var.m47231c(f55047d);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ ll4 m54737c(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            C16412h0.m82600a("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            return m54742h(wx4.m57632h0(ei4Var.m48741d(), t85.m56047b()), ei4Var.m48739b());
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ci4 m54738d(gl4 gl4Var, mi4 mi4Var) {
        sx4 sx4VarM56350i0 = tx4.m56350i0();
        sx4VarM56350i0.m55918A(m54741g(gl4Var.m49775e()));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((tx4) sx4VarM56350i0.m48133v()).mo51686d(), ai4.f42782f, m54740f(gl4Var.m49775e().m52352c()), gl4Var.mo46287b());
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ gl4 m54739e(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            C16412h0.m82600a("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            tx4 tx4VarM56349h0 = tx4.m56349h0(ci4Var.m47806c(), t85.m56047b());
            if (tx4VarM56349h0.m56352f0() != 0) {
                String strValueOf = String.valueOf(tx4VarM56349h0);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 58);
                sb2.append("KmsEnvelopeAeadKeys are only accepted with version 0, got ");
                sb2.append(strValueOf);
                throw new GeneralSecurityException(sb2.toString());
            }
            wx4 wx4VarM56353g0 = tx4VarM56349h0.m56353g0();
            bi4 bi4VarM47808e = ci4Var.m47808e();
            bi4 bi4Var = bi4.f44491c;
            if (bi4VarM47808e != bi4Var && bi4VarM47808e != (bi4Var = bi4.f44493e)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4VarM47808e.toString()));
            }
            return gl4.m49774d(m54742h(wx4VarM56353g0, bi4Var), ci4Var.m47809f());
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static bi4 m54740f(kl4 kl4Var) throws GeneralSecurityException {
        if (kl4.f51475b.equals(kl4Var)) {
            return bi4.f44491c;
        }
        if (kl4.f51476c.equals(kl4Var)) {
            return bi4.f44493e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(kl4Var)));
    }

    /* JADX INFO: renamed from: g */
    public static wx4 m54741g(ll4 ll4Var) throws GeneralSecurityException {
        try {
            dx4 dx4VarM48419h0 = dx4.m48419h0(pi4.m54287a(ll4Var.m52353d(), li4.m52300a()), t85.m56047b());
            vx4 vx4VarM57633i0 = wx4.m57633i0();
            vx4VarM57633i0.m57188A(ll4Var.m52351b());
            vx4VarM57633i0.m57189B(dx4VarM48419h0);
            return (wx4) vx4VarM57633i0.m48133v();
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static ll4 m54742h(wx4 wx4Var, bi4 bi4Var) throws GeneralSecurityException {
        jl4 jl4Var;
        kl4 kl4Var;
        cx4 cx4VarM48420i0 = dx4.m48420i0();
        cx4VarM48420i0.m47977A(wx4Var.m57637g0().m48424f0());
        cx4VarM48420i0.m47978B(wx4Var.m57637g0().m48425g0());
        cx4VarM48420i0.m47979C(5);
        yh4 yh4VarM54288b = pi4.m54288b(((dx4) cx4VarM48420i0.m48133v()).m51687e(), li4.m52300a());
        if (yh4VarM54288b instanceof ak4) {
            jl4Var = jl4.f50889b;
        } else if (yh4VarM54288b instanceof qk4) {
            jl4Var = jl4.f50891d;
        } else if (yh4VarM54288b instanceof om4) {
            jl4Var = jl4.f50890c;
        } else if (yh4VarM54288b instanceof jj4) {
            jl4Var = jl4.f50892e;
        } else if (yh4VarM54288b instanceof rj4) {
            jl4Var = jl4.f50893f;
        } else {
            if (!(yh4VarM54288b instanceof kk4)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(yh4VarM54288b.toString()));
            }
            jl4Var = jl4.f50894g;
        }
        hl4 hl4Var = new hl4(null);
        if (bi4Var.equals(bi4.f44491c)) {
            kl4Var = kl4.f51475b;
        } else {
            if (!bi4Var.equals(bi4.f44493e)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
            }
            kl4Var = kl4.f51476c;
        }
        hl4Var.m50383a(kl4Var);
        hl4Var.m50384b(wx4Var.m57636f0());
        hl4Var.m50386d((wi4) yh4VarM54288b);
        hl4Var.m50385c(jl4Var);
        return hl4Var.m50387e();
    }
}
