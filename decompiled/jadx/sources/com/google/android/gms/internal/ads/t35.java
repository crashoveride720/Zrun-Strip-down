package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class t35 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f56776a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.s35
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return t35.m55968a((q15) yh4Var);
        }
    }, q15.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f56777b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.n35
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return t35.m55971d(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f56778c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.o35
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return t35.m55969b((u15) gh4Var, mi4Var);
        }
    }, u15.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f56779d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.p35
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return t35.m55972e(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey");

    /* JADX INFO: renamed from: e */
    public static final dq4 f56780e = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.q35
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return t35.m55970c((s15) gh4Var, mi4Var);
        }
    }, s15.class);

    /* JADX INFO: renamed from: f */
    public static final aq4 f56781f = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.r35
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return t35.m55973f(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");

    /* JADX INFO: renamed from: g */
    public static final rp4 f56782g;

    static {
        qp4 qp4VarM55220a = rp4.m55220a();
        qp4VarM55220a.m54784a(rw4.SHA256, o15.f53627b);
        qp4VarM55220a.m54784a(rw4.SHA384, o15.f53628c);
        qp4VarM55220a.m54784a(rw4.SHA512, o15.f53629d);
        f56782g = qp4VarM55220a.m54785b();
    }

    /* JADX INFO: renamed from: a */
    public static ei4 m55968a(q15 q15Var) throws GeneralSecurityException {
        bi4 bi4VarM55975h = m55975h(q15Var.m54521e());
        iy4 iy4VarM51538j0 = jy4.m51538j0();
        iy4VarM51538j0.m50978A(m55977j(q15Var));
        iy4VarM51538j0.m50979B(q15Var.m54519c());
        byte[] bArrM47881a = cp4.m47881a(q15Var.m54520d());
        c85 c85Var = c85.f45180b;
        iy4VarM51538j0.m50980C(c85.m47680F(bArrM47881a, 0, bArrM47881a.length));
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", bi4VarM55975h, ((jy4) iy4VarM51538j0.m48133v()).mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m55969b(u15 u15Var, mi4 mi4Var) throws GeneralSecurityException {
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", m55978k(u15Var).mo51686d(), ai4.f42781e, m55975h(u15Var.m56408f().m54521e()), u15Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static ci4 m55970c(s15 s15Var, mi4 mi4Var) throws GeneralSecurityException {
        my4 my4VarM53670o0 = ny4.m53670o0();
        my4VarM53670o0.m53190A(0);
        my4VarM53670o0.m53191B(m55978k(s15Var.m55410f()));
        byte[] bArrM47881a = cp4.m47881a(s15Var.m55413i().m46848b(mi4Var));
        c85 c85Var = c85.f45180b;
        my4VarM53670o0.m53192C(c85.m47680F(bArrM47881a, 0, bArrM47881a.length));
        byte[] bArrM47881a2 = cp4.m47881a(s15Var.m55411g().m46848b(mi4Var));
        my4VarM53670o0.m53193D(c85.m47680F(bArrM47881a2, 0, bArrM47881a2.length));
        byte[] bArrM47881a3 = cp4.m47881a(s15Var.m55412h().m46848b(mi4Var));
        my4VarM53670o0.m53194E(c85.m47680F(bArrM47881a3, 0, bArrM47881a3.length));
        byte[] bArrM47881a4 = cp4.m47881a(s15Var.m55414j().m46848b(mi4Var));
        my4VarM53670o0.m53195F(c85.m47680F(bArrM47881a4, 0, bArrM47881a4.length));
        byte[] bArrM47881a5 = cp4.m47881a(s15Var.m55415k().m46848b(mi4Var));
        my4VarM53670o0.m53196G(c85.m47680F(bArrM47881a5, 0, bArrM47881a5.length));
        byte[] bArrM47881a6 = cp4.m47881a(s15Var.m55416l().m46848b(mi4Var));
        my4VarM53670o0.m53197H(c85.m47680F(bArrM47881a6, 0, bArrM47881a6.length));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", ((ny4) my4VarM53670o0.m48133v()).mo51686d(), ai4.f42780d, m55975h(s15Var.m55409e().m54521e()), s15Var.m55410f().mo46287b());
    }

    /* JADX INFO: renamed from: d */
    public static q15 m55971d(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            C16412h0.m82600a("Wrong type URL in call to RsaSsaPssProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            jy4 jy4VarM51537i0 = jy4.m51537i0(ei4Var.m48741d(), t85.m56047b());
            n15 n15VarM54518b = q15.m54518b();
            rp4 rp4Var = f56782g;
            n15VarM54518b.m53242d((o15) rp4Var.m55222c(jy4VarM51537i0.m51540f0().m52546f0()));
            n15VarM54518b.m53243e((o15) rp4Var.m55222c(jy4VarM51537i0.m51540f0().m52547g0()));
            n15VarM54518b.m53240b(new BigInteger(1, jy4VarM51537i0.m51542h0().m47695e()));
            n15VarM54518b.m53239a(jy4VarM51537i0.m51541g0());
            n15VarM54518b.m53244f(jy4VarM51537i0.m51540f0().m52548h0());
            n15VarM54518b.m53241c(m55976i(ei4Var.m48739b()));
            return n15VarM54518b.m53245g();
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing RsaSsaPssParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static u15 m55972e(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey")) {
            C16412h0.m82600a("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePublicKey: ".concat(String.valueOf(ci4Var.m47805b())));
            return null;
        }
        try {
            py4 py4VarM54483j0 = py4.m54483j0(ci4Var.m47806c(), t85.m56047b());
            if (py4VarM54483j0.m54487f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, py4VarM54483j0.m54489h0().m47695e());
            int iBitLength = bigInteger.bitLength();
            n15 n15VarM54518b = q15.m54518b();
            rp4 rp4Var = f56782g;
            n15VarM54518b.m53242d((o15) rp4Var.m55222c(py4VarM54483j0.m54488g0().m52546f0()));
            n15VarM54518b.m53243e((o15) rp4Var.m55222c(py4VarM54483j0.m54488g0().m52547g0()));
            n15VarM54518b.m53240b(new BigInteger(1, py4VarM54483j0.m54490i0().m47695e()));
            n15VarM54518b.m53239a(iBitLength);
            n15VarM54518b.m53244f(py4VarM54483j0.m54488g0().m52548h0());
            n15VarM54518b.m53241c(m55976i(ci4Var.m47808e()));
            q15 q15VarM53245g = n15VarM54518b.m53245g();
            t15 t15VarM56406d = u15.m56406d();
            t15VarM56406d.m55941a(q15VarM53245g);
            t15VarM56406d.m55942b(bigInteger);
            t15VarM56406d.m55943c(ci4Var.m47809f());
            return t15VarM56406d.m55944d();
        } catch (ca5 | IllegalArgumentException unused) {
            C3558d.m15416a("Parsing RsaSsaPssPublicKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static s15 m55973f(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            C16412h0.m82600a("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePrivateKey: ".concat(String.valueOf(ci4Var.m47805b())));
            return null;
        }
        try {
            ny4 ny4VarM53669n0 = ny4.m53669n0(ci4Var.m47806c(), t85.m56047b());
            if (ny4VarM53669n0.m53672f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            py4 py4VarM53673g0 = ny4VarM53669n0.m53673g0();
            if (py4VarM53673g0.m54487f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, py4VarM53673g0.m54489h0().m47695e());
            int iBitLength = bigInteger.bitLength();
            BigInteger bigInteger2 = new BigInteger(1, py4VarM53673g0.m54490i0().m47695e());
            n15 n15VarM54518b = q15.m54518b();
            rp4 rp4Var = f56782g;
            n15VarM54518b.m53242d((o15) rp4Var.m55222c(py4VarM53673g0.m54488g0().m52546f0()));
            n15VarM54518b.m53243e((o15) rp4Var.m55222c(py4VarM53673g0.m54488g0().m52547g0()));
            n15VarM54518b.m53240b(bigInteger2);
            n15VarM54518b.m53239a(iBitLength);
            n15VarM54518b.m53244f(py4VarM53673g0.m54488g0().m52548h0());
            n15VarM54518b.m53241c(m55976i(ci4Var.m47808e()));
            q15 q15VarM53245g = n15VarM54518b.m53245g();
            t15 t15VarM56406d = u15.m56406d();
            t15VarM56406d.m55941a(q15VarM53245g);
            t15VarM56406d.m55942b(bigInteger);
            t15VarM56406d.m55943c(ci4Var.m47809f());
            u15 u15VarM55944d = t15VarM56406d.m55944d();
            r15 r15VarM55408d = s15.m55408d();
            r15VarM55408d.m54918a(u15VarM55944d);
            r15VarM55408d.m54919b(m55979l(ny4VarM53669n0.m53675i0(), mi4Var), m55979l(ny4VarM53669n0.m53676j0(), mi4Var));
            r15VarM55408d.m54920c(m55979l(ny4VarM53669n0.m53674h0(), mi4Var));
            r15VarM55408d.m54921d(m55979l(ny4VarM53669n0.m53677k0(), mi4Var), m55979l(ny4VarM53669n0.m53678l0(), mi4Var));
            r15VarM55408d.m54922e(m55979l(ny4VarM53669n0.m53679m0(), mi4Var));
            return r15VarM55408d.m54923f();
        } catch (ca5 | IllegalArgumentException unused) {
            C3558d.m15416a("Parsing RsaSsaPssPrivateKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m55974g(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f56776a);
        br4Var.m47233e(f56777b);
        br4Var.m47230b(f56778c);
        br4Var.m47231c(f56779d);
        br4Var.m47230b(f56780e);
        br4Var.m47231c(f56781f);
    }

    /* JADX INFO: renamed from: h */
    public static bi4 m55975h(p15 p15Var) throws GeneralSecurityException {
        if (p15Var.equals(p15.f54175e)) {
            return bi4.f44493e;
        }
        if (p15Var.equals(p15.f54172b)) {
            return bi4.f44491c;
        }
        if (p15Var.equals(p15.f54173c)) {
            return bi4.f44494f;
        }
        if (p15Var.equals(p15.f54174d)) {
            return bi4.f44492d;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(p15Var)));
    }

    /* JADX INFO: renamed from: i */
    public static p15 m55976i(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44493e) {
            return p15.f54175e;
        }
        if (bi4Var == bi4.f44491c) {
            return p15.f54172b;
        }
        if (bi4Var == bi4.f44494f) {
            return p15.f54173c;
        }
        if (bi4Var == bi4.f44492d) {
            return p15.f54174d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }

    /* JADX INFO: renamed from: j */
    public static ly4 m55977j(q15 q15Var) throws GeneralSecurityException {
        ky4 ky4VarM52543i0 = ly4.m52543i0();
        rp4 rp4Var = f56782g;
        ky4VarM52543i0.m52072A((rw4) rp4Var.m55221b(q15Var.m54522f()));
        ky4VarM52543i0.m52073B((rw4) rp4Var.m55221b(q15Var.m54523g()));
        ky4VarM52543i0.m52074C(q15Var.m54524h());
        return (ly4) ky4VarM52543i0.m48133v();
    }

    /* JADX INFO: renamed from: k */
    public static py4 m55978k(u15 u15Var) throws GeneralSecurityException {
        oy4 oy4VarM54484k0 = py4.m54484k0();
        oy4VarM54484k0.m54045B(m55977j(u15Var.m56408f()));
        byte[] bArrM47881a = cp4.m47881a(u15Var.m56407e());
        c85 c85Var = c85.f45180b;
        oy4VarM54484k0.m54046C(c85.m47680F(bArrM47881a, 0, bArrM47881a.length));
        byte[] bArrM47881a2 = cp4.m47881a(u15Var.m56408f().m54520d());
        oy4VarM54484k0.m54047D(c85.m47680F(bArrM47881a2, 0, bArrM47881a2.length));
        oy4VarM54484k0.m54044A(0);
        return (py4) oy4VarM54484k0.m48133v();
    }

    /* JADX INFO: renamed from: l */
    public static b65 m55979l(c85 c85Var, mi4 mi4Var) {
        return b65.m46847a(new BigInteger(1, c85Var.m47695e()), mi4Var);
    }
}
