package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class k35 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f51115a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.j35
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return k35.m51609a((e15) yh4Var);
        }
    }, e15.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f51116b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.e35
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return k35.m51612d(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f51117c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.f35
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return k35.m51610b((i15) gh4Var, mi4Var);
        }
    }, i15.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f51118d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.g35
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return k35.m51613e(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey");

    /* JADX INFO: renamed from: e */
    public static final dq4 f51119e = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.h35
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return k35.m51611c((g15) gh4Var, mi4Var);
        }
    }, g15.class);

    /* JADX INFO: renamed from: f */
    public static final aq4 f51120f = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.i35
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return k35.m51614f(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");

    /* JADX INFO: renamed from: g */
    public static final rp4 f51121g;

    static {
        qp4 qp4VarM55220a = rp4.m55220a();
        qp4VarM55220a.m54784a(rw4.SHA256, c15.f45045b);
        qp4VarM55220a.m54784a(rw4.SHA384, c15.f45046c);
        qp4VarM55220a.m54784a(rw4.SHA512, c15.f45047d);
        f51121g = qp4VarM55220a.m54785b();
    }

    /* JADX INFO: renamed from: a */
    public static ei4 m51609a(e15 e15Var) throws GeneralSecurityException {
        bi4 bi4VarM51616h = m51616h(e15Var.m48487e());
        ay4 ay4VarM47393j0 = by4.m47393j0();
        ay4VarM47393j0.m46699A(m51618j(e15Var));
        ay4VarM47393j0.m46700B(e15Var.m48485c());
        byte[] bArrM47881a = cp4.m47881a(e15Var.m48486d());
        c85 c85Var = c85.f45180b;
        ay4VarM47393j0.m46701C(c85.m47680F(bArrM47881a, 0, bArrM47881a.length));
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", bi4VarM51616h, ((by4) ay4VarM47393j0.m48133v()).mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m51610b(i15 i15Var, mi4 mi4Var) throws GeneralSecurityException {
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", m51619k(i15Var).mo51686d(), ai4.f42781e, m51616h(i15Var.m50565f().m48487e()), i15Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static ci4 m51611c(g15 g15Var, mi4 mi4Var) throws GeneralSecurityException {
        ey4 ey4VarM49499o0 = fy4.m49499o0();
        ey4VarM49499o0.m48978A(0);
        ey4VarM49499o0.m48979B(m51619k(g15Var.m49545f()));
        byte[] bArrM47881a = cp4.m47881a(g15Var.m49548i().m46848b(mi4Var));
        c85 c85Var = c85.f45180b;
        ey4VarM49499o0.m48980C(c85.m47680F(bArrM47881a, 0, bArrM47881a.length));
        byte[] bArrM47881a2 = cp4.m47881a(g15Var.m49546g().m46848b(mi4Var));
        ey4VarM49499o0.m48981D(c85.m47680F(bArrM47881a2, 0, bArrM47881a2.length));
        byte[] bArrM47881a3 = cp4.m47881a(g15Var.m49547h().m46848b(mi4Var));
        ey4VarM49499o0.m48982E(c85.m47680F(bArrM47881a3, 0, bArrM47881a3.length));
        byte[] bArrM47881a4 = cp4.m47881a(g15Var.m49549j().m46848b(mi4Var));
        ey4VarM49499o0.m48983F(c85.m47680F(bArrM47881a4, 0, bArrM47881a4.length));
        byte[] bArrM47881a5 = cp4.m47881a(g15Var.m49550k().m46848b(mi4Var));
        ey4VarM49499o0.m48984G(c85.m47680F(bArrM47881a5, 0, bArrM47881a5.length));
        byte[] bArrM47881a6 = cp4.m47881a(g15Var.m49551l().m46848b(mi4Var));
        ey4VarM49499o0.m48985H(c85.m47680F(bArrM47881a6, 0, bArrM47881a6.length));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", ((fy4) ey4VarM49499o0.m48133v()).mo51686d(), ai4.f42780d, m51616h(g15Var.m49544e().m48487e()), g15Var.m49545f().mo46287b());
    }

    /* JADX INFO: renamed from: d */
    public static e15 m51612d(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            C16412h0.m82600a("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            by4 by4VarM47392i0 = by4.m47392i0(ei4Var.m48741d(), t85.m56047b());
            b15 b15VarM48484b = e15.m48484b();
            b15VarM48484b.m46797d((c15) f51121g.m55222c(by4VarM47392i0.m47395f0().m48436f0()));
            b15VarM48484b.m46795b(new BigInteger(1, by4VarM47392i0.m47397h0().m47695e()));
            b15VarM48484b.m46794a(by4VarM47392i0.m47396g0());
            b15VarM48484b.m46796c(m51617i(ei4Var.m48739b()));
            return b15VarM48484b.m46798e();
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing RsaSsaPkcs1Parameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static i15 m51613e(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey")) {
            C16412h0.m82600a("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePublicKey: ".concat(String.valueOf(ci4Var.m47805b())));
            return null;
        }
        try {
            hy4 hy4VarM50483j0 = hy4.m50483j0(ci4Var.m47806c(), t85.m56047b());
            if (hy4VarM50483j0.m50487f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, hy4VarM50483j0.m50489h0().m47695e());
            int iBitLength = bigInteger.bitLength();
            b15 b15VarM48484b = e15.m48484b();
            b15VarM48484b.m46797d((c15) f51121g.m55222c(hy4VarM50483j0.m50488g0().m48436f0()));
            b15VarM48484b.m46795b(new BigInteger(1, hy4VarM50483j0.m50490i0().m47695e()));
            b15VarM48484b.m46794a(iBitLength);
            b15VarM48484b.m46796c(m51617i(ci4Var.m47808e()));
            e15 e15VarM46798e = b15VarM48484b.m46798e();
            h15 h15VarM50563d = i15.m50563d();
            h15VarM50563d.m50146a(e15VarM46798e);
            h15VarM50563d.m50147b(bigInteger);
            h15VarM50563d.m50148c(ci4Var.m47809f());
            return h15VarM50563d.m50149d();
        } catch (ca5 | IllegalArgumentException unused) {
            C3558d.m15416a("Parsing RsaSsaPkcs1PublicKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static g15 m51614f(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            C16412h0.m82600a("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(ci4Var.m47805b())));
            return null;
        }
        try {
            fy4 fy4VarM49498n0 = fy4.m49498n0(ci4Var.m47806c(), t85.m56047b());
            if (fy4VarM49498n0.m49501f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            hy4 hy4VarM49502g0 = fy4VarM49498n0.m49502g0();
            if (hy4VarM49502g0.m50487f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, hy4VarM49502g0.m50489h0().m47695e());
            int iBitLength = bigInteger.bitLength();
            BigInteger bigInteger2 = new BigInteger(1, hy4VarM49502g0.m50490i0().m47695e());
            b15 b15VarM48484b = e15.m48484b();
            b15VarM48484b.m46797d((c15) f51121g.m55222c(hy4VarM49502g0.m50488g0().m48436f0()));
            b15VarM48484b.m46795b(bigInteger2);
            b15VarM48484b.m46794a(iBitLength);
            b15VarM48484b.m46796c(m51617i(ci4Var.m47808e()));
            e15 e15VarM46798e = b15VarM48484b.m46798e();
            h15 h15VarM50563d = i15.m50563d();
            h15VarM50563d.m50146a(e15VarM46798e);
            h15VarM50563d.m50147b(bigInteger);
            h15VarM50563d.m50148c(ci4Var.m47809f());
            i15 i15VarM50149d = h15VarM50563d.m50149d();
            f15 f15VarM49543d = g15.m49543d();
            f15VarM49543d.m49024a(i15VarM50149d);
            f15VarM49543d.m49025b(m51620l(fy4VarM49498n0.m49504i0(), mi4Var), m51620l(fy4VarM49498n0.m49505j0(), mi4Var));
            f15VarM49543d.m49026c(m51620l(fy4VarM49498n0.m49503h0(), mi4Var));
            f15VarM49543d.m49027d(m51620l(fy4VarM49498n0.m49506k0(), mi4Var), m51620l(fy4VarM49498n0.m49507l0(), mi4Var));
            f15VarM49543d.m49028e(m51620l(fy4VarM49498n0.m49508m0(), mi4Var));
            return f15VarM49543d.m49029f();
        } catch (ca5 | IllegalArgumentException unused) {
            C3558d.m15416a("Parsing RsaSsaPkcs1PrivateKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m51615g(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f51115a);
        br4Var.m47233e(f51116b);
        br4Var.m47230b(f51117c);
        br4Var.m47231c(f51118d);
        br4Var.m47230b(f51119e);
        br4Var.m47231c(f51120f);
    }

    /* JADX INFO: renamed from: h */
    public static bi4 m51616h(d15 d15Var) throws GeneralSecurityException {
        if (d15Var.equals(d15.f45679e)) {
            return bi4.f44493e;
        }
        if (d15Var.equals(d15.f45676b)) {
            return bi4.f44491c;
        }
        if (d15Var.equals(d15.f45677c)) {
            return bi4.f44494f;
        }
        if (d15Var.equals(d15.f45678d)) {
            return bi4.f44492d;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(d15Var)));
    }

    /* JADX INFO: renamed from: i */
    public static d15 m51617i(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44493e) {
            return d15.f45679e;
        }
        if (bi4Var == bi4.f44491c) {
            return d15.f45676b;
        }
        if (bi4Var == bi4.f44494f) {
            return d15.f45677c;
        }
        if (bi4Var == bi4.f44492d) {
            return d15.f45678d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }

    /* JADX INFO: renamed from: j */
    public static dy4 m51618j(e15 e15Var) throws GeneralSecurityException {
        cy4 cy4VarM48433g0 = dy4.m48433g0();
        cy4VarM48433g0.m47984A((rw4) f51121g.m55221b(e15Var.m48488f()));
        return (dy4) cy4VarM48433g0.m48133v();
    }

    /* JADX INFO: renamed from: k */
    public static hy4 m51619k(i15 i15Var) throws GeneralSecurityException {
        gy4 gy4VarM50484k0 = hy4.m50484k0();
        gy4VarM50484k0.m50108A(m51618j(i15Var.m50565f()));
        byte[] bArrM47881a = cp4.m47881a(i15Var.m50564e());
        c85 c85Var = c85.f45180b;
        gy4VarM50484k0.m50109B(c85.m47680F(bArrM47881a, 0, bArrM47881a.length));
        byte[] bArrM47881a2 = cp4.m47881a(i15Var.m50565f().m48486d());
        gy4VarM50484k0.m50110C(c85.m47680F(bArrM47881a2, 0, bArrM47881a2.length));
        return (hy4) gy4VarM50484k0.m48133v();
    }

    /* JADX INFO: renamed from: l */
    public static b65 m51620l(c85 c85Var, mi4 mi4Var) {
        return b65.m46847a(new BigInteger(1, c85Var.m47695e()), mi4Var);
    }
}
