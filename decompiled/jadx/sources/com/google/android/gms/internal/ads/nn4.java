package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class nn4 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f53436a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.mn4
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return nn4.m53524a((kk4) yh4Var);
        }
    }, kk4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f53437b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.in4
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return nn4.m53526c(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.AesGcmSivKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f53438c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.jn4
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return nn4.m53525b((ck4) gh4Var, mi4Var);
        }
    }, ck4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f53439d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.ln4
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return nn4.m53527d(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.AesGcmSivKey");

    /* JADX INFO: renamed from: a */
    public static ei4 m53524a(kk4 kk4Var) throws GeneralSecurityException {
        bi4 bi4VarM53529f = m53529f(kk4Var.m51856d());
        xv4 xv4VarM58379i0 = yv4.m58379i0();
        xv4VarM58379i0.m57998A(kk4Var.m51855c());
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.AesGcmSivKey", bi4VarM53529f, ((yv4) xv4VarM58379i0.m48133v()).mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m53525b(ck4 ck4Var, mi4 mi4Var) throws GeneralSecurityException {
        vv4 vv4VarM57612i0 = wv4.m57612i0();
        byte[] bArrM47660c = ck4Var.m47821e().m47660c(mi4Var);
        vv4VarM57612i0.m57175A(c85.m47680F(bArrM47660c, 0, bArrM47660c.length));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((wv4) vv4VarM57612i0.m48133v()).mo51686d(), ai4.f42779c, m53529f(ck4Var.m47822f().m51856d()), ck4Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static kk4 m53526c(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            C16412h0.m82600a("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            yv4 yv4VarM58378h0 = yv4.m58378h0(ei4Var.m48741d(), t85.m56047b());
            if (yv4VarM58378h0.m58382g0() != 0) {
                C3558d.m15416a("Only version 0 parameters are accepted");
                return null;
            }
            ik4 ik4VarM51854b = kk4.m51854b();
            ik4VarM51854b.m50751a(yv4VarM58378h0.m58381f0());
            ik4VarM51854b.m50752b(m53530g(ei4Var.m48739b()));
            return ik4VarM51854b.m50753c();
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static ck4 m53527d(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            C16412h0.m82600a("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
            return null;
        }
        try {
            wv4 wv4VarM57611h0 = wv4.m57611h0(ci4Var.m47806c(), t85.m56047b());
            if (wv4VarM57611h0.m57614f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            ik4 ik4VarM51854b = kk4.m51854b();
            ik4VarM51854b.m50751a(wv4VarM57611h0.m57615g0().mo46096o());
            ik4VarM51854b.m50752b(m53530g(ci4Var.m47808e()));
            kk4 kk4VarM50753c = ik4VarM51854b.m50753c();
            bk4 bk4VarM47820d = ck4.m47820d();
            bk4VarM47820d.m47038a(kk4VarM50753c);
            bk4VarM47820d.m47039b(c65.m47658a(wv4VarM57611h0.m57615g0().m47695e(), mi4Var));
            bk4VarM47820d.m47040c(ci4Var.m47809f());
            return bk4VarM47820d.m47041d();
        } catch (ca5 unused) {
            C3558d.m15416a("Parsing AesGcmSivKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m53528e(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f53436a);
        br4Var.m47233e(f53437b);
        br4Var.m47230b(f53438c);
        br4Var.m47231c(f53439d);
    }

    /* JADX INFO: renamed from: f */
    public static bi4 m53529f(jk4 jk4Var) throws GeneralSecurityException {
        if (jk4Var.equals(jk4.f50873b)) {
            return bi4.f44491c;
        }
        if (jk4Var.equals(jk4.f50874c)) {
            return bi4.f44494f;
        }
        if (jk4Var.equals(jk4.f50875d)) {
            return bi4.f44493e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(jk4Var)));
    }

    /* JADX INFO: renamed from: g */
    public static jk4 m53530g(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44491c) {
            return jk4.f50873b;
        }
        if (bi4Var == bi4.f44494f || bi4Var == bi4.f44492d) {
            return jk4.f50874c;
        }
        if (bi4Var == bi4.f44493e) {
            return jk4.f50875d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }
}
