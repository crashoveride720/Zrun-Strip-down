package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class vt4 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f58754a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.ut4
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return vt4.m57149a((os4) yh4Var);
        }
    }, os4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f58755b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.rt4
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return vt4.m57151c(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.AesCmacKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f58756c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.st4
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return vt4.m57150b((hs4) gh4Var, mi4Var);
        }
    }, hs4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f58757d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.tt4
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return vt4.m57152d(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.AesCmacKey");

    /* JADX INFO: renamed from: a */
    public static ei4 m57149a(os4 os4Var) throws GeneralSecurityException {
        bi4 bi4VarM57154f = m57154f(os4Var.m53994f());
        wu4 wu4VarM57984i0 = xu4.m57984i0();
        wu4VarM57984i0.m57609B(m57156h(os4Var));
        wu4VarM57984i0.m57608A(os4Var.m53991c());
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.AesCmacKey", bi4VarM57154f, ((xu4) wu4VarM57984i0.m48133v()).mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m57150b(hs4 hs4Var, mi4 mi4Var) throws GeneralSecurityException {
        uu4 uu4VarM57158j0 = vu4.m57158j0();
        uu4VarM57158j0.m56721B(m57156h(hs4Var.m50434f()));
        byte[] bArrM47660c = hs4Var.m50433e().m47660c(mi4Var);
        uu4VarM57158j0.m56720A(c85.m47680F(bArrM47660c, 0, bArrM47660c.length));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.AesCmacKey", ((vu4) uu4VarM57158j0.m48133v()).mo51686d(), ai4.f42779c, m57154f(hs4Var.m50434f().m53994f()), hs4Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static os4 m57151c(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            C16412h0.m82600a("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            xu4 xu4VarM57983h0 = xu4.m57983h0(ei4Var.m48741d(), t85.m56047b());
            ms4 ms4VarM53990b = os4.m53990b();
            ms4VarM53990b.m53114a(xu4VarM57983h0.m57986f0());
            ms4VarM53990b.m53115b(xu4VarM57983h0.m57987g0().m58804f0());
            ms4VarM53990b.m53116c(m57155g(ei4Var.m48739b()));
            return ms4VarM53990b.m53117d();
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static hs4 m57152d(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            C16412h0.m82600a("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
            return null;
        }
        try {
            vu4 vu4VarM57157i0 = vu4.m57157i0(ci4Var.m47806c(), t85.m56047b());
            if (vu4VarM57157i0.m57160f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            ms4 ms4VarM53990b = os4.m53990b();
            ms4VarM53990b.m53114a(vu4VarM57157i0.m57161g0().mo46096o());
            ms4VarM53990b.m53115b(vu4VarM57157i0.m57162h0().m58804f0());
            ms4VarM53990b.m53116c(m57155g(ci4Var.m47808e()));
            os4 os4VarM53117d = ms4VarM53990b.m53117d();
            gs4 gs4VarM50432d = hs4.m50432d();
            gs4VarM50432d.m49934a(os4VarM53117d);
            gs4VarM50432d.m49935b(c65.m47658a(vu4VarM57157i0.m57161g0().m47695e(), mi4Var));
            gs4VarM50432d.m49936c(ci4Var.m47809f());
            return gs4VarM50432d.m49937d();
        } catch (ca5 | IllegalArgumentException unused) {
            C3558d.m15416a("Parsing AesCmacKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m57153e(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f58754a);
        br4Var.m47233e(f58755b);
        br4Var.m47230b(f58756c);
        br4Var.m47231c(f58757d);
    }

    /* JADX INFO: renamed from: f */
    public static bi4 m57154f(ns4 ns4Var) throws GeneralSecurityException {
        if (ns4Var.equals(ns4.f53495b)) {
            return bi4.f44491c;
        }
        if (ns4Var.equals(ns4.f53496c)) {
            return bi4.f44494f;
        }
        if (ns4Var.equals(ns4.f53498e)) {
            return bi4.f44493e;
        }
        if (ns4Var.equals(ns4.f53497d)) {
            return bi4.f44492d;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ns4Var)));
    }

    /* JADX INFO: renamed from: g */
    public static ns4 m57155g(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44491c) {
            return ns4.f53495b;
        }
        if (bi4Var == bi4.f44494f) {
            return ns4.f53496c;
        }
        if (bi4Var == bi4.f44492d) {
            return ns4.f53497d;
        }
        if (bi4Var == bi4.f44493e) {
            return ns4.f53498e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }

    /* JADX INFO: renamed from: h */
    public static zu4 m57156h(os4 os4Var) {
        yu4 yu4VarM58801g0 = zu4.m58801g0();
        yu4VarM58801g0.m58369A(os4Var.m53992d());
        return (zu4) yu4VarM58801g0.m48133v();
    }
}
