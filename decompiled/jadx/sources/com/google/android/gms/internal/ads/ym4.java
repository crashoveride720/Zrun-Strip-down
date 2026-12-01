package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class ym4 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f60353a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.xm4
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return ym4.m58284a((rj4) yh4Var);
        }
    }, rj4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f60354b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.um4
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return ym4.m58286c(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.AesEaxKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f60355c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.vm4
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return ym4.m58285b((lj4) gh4Var, mi4Var);
        }
    }, lj4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f60356d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.wm4
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return ym4.m58287d(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.AesEaxKey");

    /* JADX INFO: renamed from: a */
    public static ei4 m58284a(rj4 rj4Var) throws GeneralSecurityException {
        bi4 bi4VarM58289f = m58289f(rj4Var.m55135e());
        mv4 mv4VarM53627i0 = nv4.m53627i0();
        mv4VarM53627i0.m53155A(m58291h(rj4Var));
        mv4VarM53627i0.m53156B(rj4Var.m55133c());
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.AesEaxKey", bi4VarM58289f, ((nv4) mv4VarM53627i0.m48133v()).mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m58285b(lj4 lj4Var, mi4 mi4Var) throws GeneralSecurityException {
        kv4 kv4VarM52477j0 = lv4.m52477j0();
        kv4VarM52477j0.m52052A(m58291h(lj4Var.m52320f()));
        byte[] bArrM47660c = lj4Var.m52319e().m47660c(mi4Var);
        kv4VarM52477j0.m52053B(c85.m47680F(bArrM47660c, 0, bArrM47660c.length));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.AesEaxKey", ((lv4) kv4VarM52477j0.m48133v()).mo51686d(), ai4.f42779c, m58289f(lj4Var.m52320f().m55135e()), lj4Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static rj4 m58286c(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            C16412h0.m82600a("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            nv4 nv4VarM53626h0 = nv4.m53626h0(ei4Var.m48741d(), t85.m56047b());
            pj4 pj4VarM55132b = rj4.m55132b();
            pj4VarM55132b.m54289a(nv4VarM53626h0.m53630g0());
            pj4VarM55132b.m54290b(nv4VarM53626h0.m53629f0().m54397f0());
            pj4VarM55132b.m54291c(16);
            pj4VarM55132b.m54292d(m58290g(ei4Var.m48739b()));
            return pj4VarM55132b.m54293e();
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static lj4 m58287d(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            C16412h0.m82600a("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
            return null;
        }
        try {
            lv4 lv4VarM52476i0 = lv4.m52476i0(ci4Var.m47806c(), t85.m56047b());
            if (lv4VarM52476i0.m52479f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            pj4 pj4VarM55132b = rj4.m55132b();
            pj4VarM55132b.m54289a(lv4VarM52476i0.m52481h0().mo46096o());
            pj4VarM55132b.m54290b(lv4VarM52476i0.m52480g0().m54397f0());
            pj4VarM55132b.m54291c(16);
            pj4VarM55132b.m54292d(m58290g(ci4Var.m47808e()));
            rj4 rj4VarM54293e = pj4VarM55132b.m54293e();
            kj4 kj4VarM52318d = lj4.m52318d();
            kj4VarM52318d.m51848a(rj4VarM54293e);
            kj4VarM52318d.m51849b(c65.m47658a(lv4VarM52476i0.m52481h0().m47695e(), mi4Var));
            kj4VarM52318d.m51850c(ci4Var.m47809f());
            return kj4VarM52318d.m51851d();
        } catch (ca5 unused) {
            C3558d.m15416a("Parsing AesEaxKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m58288e(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f60353a);
        br4Var.m47233e(f60354b);
        br4Var.m47230b(f60355c);
        br4Var.m47231c(f60356d);
    }

    /* JADX INFO: renamed from: f */
    public static bi4 m58289f(qj4 qj4Var) throws GeneralSecurityException {
        if (qj4Var.equals(qj4.f55029b)) {
            return bi4.f44491c;
        }
        if (qj4Var.equals(qj4.f55030c)) {
            return bi4.f44494f;
        }
        if (qj4Var.equals(qj4.f55031d)) {
            return bi4.f44493e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(qj4Var)));
    }

    /* JADX INFO: renamed from: g */
    public static qj4 m58290g(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44491c) {
            return qj4.f55029b;
        }
        if (bi4Var == bi4.f44494f || bi4Var == bi4.f44492d) {
            return qj4.f55030c;
        }
        if (bi4Var == bi4.f44493e) {
            return qj4.f55031d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }

    /* JADX INFO: renamed from: h */
    public static pv4 m58291h(rj4 rj4Var) throws GeneralSecurityException {
        ov4 ov4VarM54394g0 = pv4.m54394g0();
        ov4VarM54394g0.m54027A(rj4Var.m55134d());
        return (pv4) ov4VarM54394g0.m48133v();
    }
}
