package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class y25 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f60065a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.x25
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return y25.m58091b((qz4) yh4Var);
        }
    }, qz4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f60066b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.s25
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return y25.m58094e(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f60067c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.t25
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return y25.m58092c((yz4) gh4Var, mi4Var);
        }
    }, yz4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f60068d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.u25
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return y25.m58095f(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.Ed25519PublicKey");

    /* JADX INFO: renamed from: e */
    public static final dq4 f60069e = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.v25
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return y25.m58093d((rz4) gh4Var, mi4Var);
        }
    }, rz4.class);

    /* JADX INFO: renamed from: f */
    public static final aq4 f60070f = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.w25
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return y25.m58096g(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");

    /* JADX INFO: renamed from: a */
    public static void m58090a(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f60065a);
        br4Var.m47233e(f60066b);
        br4Var.m47230b(f60067c);
        br4Var.m47231c(f60068d);
        br4Var.m47230b(f60069e);
        br4Var.m47231c(f60070f);
    }

    /* JADX INFO: renamed from: b */
    public static ei4 m58091b(qz4 qz4Var) throws GeneralSecurityException {
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", m58097h(qz4Var.m54900c()), mw4.m53165h0().mo51686d());
    }

    /* JADX INFO: renamed from: c */
    public static ci4 m58092c(yz4 yz4Var, mi4 mi4Var) throws GeneralSecurityException {
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", m58099j(yz4Var).mo51686d(), ai4.f42781e, m58097h(yz4Var.m58446f().m54900c()), yz4Var.mo46287b());
    }

    /* JADX INFO: renamed from: d */
    public static ci4 m58093d(rz4 rz4Var, mi4 mi4Var) throws GeneralSecurityException {
        nw4 nw4VarM54029j0 = ow4.m54029j0();
        nw4VarM54029j0.m53637B(m58099j(rz4Var.m55354f()));
        byte[] bArrM47660c = rz4Var.m55355g().m47660c(mi4Var);
        nw4VarM54029j0.m53636A(c85.m47680F(bArrM47660c, 0, bArrM47660c.length));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", ((ow4) nw4VarM54029j0.m48133v()).mo51686d(), ai4.f42780d, m58097h(rz4Var.m55353e().m54900c()), rz4Var.m55354f().mo46287b());
    }

    /* JADX INFO: renamed from: e */
    public static qz4 m58094e(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            C16412h0.m82600a("Wrong type URL in call to Ed25519ProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            if (mw4.m53164g0(ei4Var.m48741d(), t85.m56047b()).m53167f0() == 0) {
                return qz4.m54899b(m58098i(ei4Var.m48739b()));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing Ed25519Parameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static yz4 m58095f(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.Ed25519PublicKey")) {
            C16412h0.m82600a("Wrong type URL in call to Ed25519ProtoSerialization.parsePublicKey: ".concat(String.valueOf(ci4Var.m47805b())));
            return null;
        }
        try {
            qw4 qw4VarM54871h0 = qw4.m54871h0(ci4Var.m47806c(), t85.m56047b());
            if (qw4VarM54871h0.m54875f0() == 0) {
                return yz4.m58444d(m58098i(ci4Var.m47808e()), a65.m46047a(qw4VarM54871h0.m54876g0().m47695e()), ci4Var.m47809f());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (ca5 unused) {
            C3558d.m15416a("Parsing Ed25519PublicKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static rz4 m58096g(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            C16412h0.m82600a("Wrong type URL in call to Ed25519ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(ci4Var.m47805b())));
            return null;
        }
        try {
            ow4 ow4VarM54028i0 = ow4.m54028i0(ci4Var.m47806c(), t85.m56047b());
            if (ow4VarM54028i0.m54031f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            qw4 qw4VarM54033h0 = ow4VarM54028i0.m54033h0();
            if (qw4VarM54033h0.m54875f0() == 0) {
                return rz4.m55352d(yz4.m58444d(m58098i(ci4Var.m47808e()), a65.m46047a(qw4VarM54033h0.m54876g0().m47695e()), ci4Var.m47809f()), c65.m47658a(ow4VarM54028i0.m54032g0().m47695e(), mi4Var));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (ca5 unused) {
            C3558d.m15416a("Parsing Ed25519PrivateKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static bi4 m58097h(pz4 pz4Var) throws GeneralSecurityException {
        if (pz4Var.equals(pz4.f54719e)) {
            return bi4.f44493e;
        }
        if (pz4Var.equals(pz4.f54716b)) {
            return bi4.f44491c;
        }
        if (pz4Var.equals(pz4.f54717c)) {
            return bi4.f44494f;
        }
        if (pz4Var.equals(pz4.f54718d)) {
            return bi4.f44492d;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(pz4Var.toString()));
    }

    /* JADX INFO: renamed from: i */
    public static pz4 m58098i(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44493e) {
            return pz4.f54719e;
        }
        if (bi4Var == bi4.f44491c) {
            return pz4.f54716b;
        }
        if (bi4Var == bi4.f44494f) {
            return pz4.f54717c;
        }
        if (bi4Var == bi4.f44492d) {
            return pz4.f54718d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }

    /* JADX INFO: renamed from: j */
    public static qw4 m58099j(yz4 yz4Var) {
        pw4 pw4VarM54872i0 = qw4.m54872i0();
        byte[] bArrM46049c = yz4Var.m58445e().m46049c();
        pw4VarM54872i0.m54457A(c85.m47680F(bArrM46049c, 0, bArrM46049c.length));
        return (qw4) pw4VarM54872i0.m48133v();
    }
}
