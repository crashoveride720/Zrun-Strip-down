package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class so4 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f56532a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.ro4
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return so4.m55761a((om4) yh4Var);
        }
    }, om4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f56533b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.oo4
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return so4.m55763c(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");

    /* JADX INFO: renamed from: c */
    public static final dq4 f56534c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.po4
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return so4.m55762b((hm4) gh4Var, mi4Var);
        }
    }, hm4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f56535d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.qo4
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return so4.m55764d(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");

    /* JADX INFO: renamed from: a */
    public static ei4 m55761a(om4 om4Var) throws GeneralSecurityException {
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", m55766f(om4Var.m53945c()), az4.m46738h0().mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m55762b(hm4 hm4Var, mi4 mi4Var) throws GeneralSecurityException {
        xy4 xy4VarM58434i0 = yy4.m58434i0();
        byte[] bArrM47660c = hm4Var.m50393e().m47660c(mi4Var);
        xy4VarM58434i0.m58019A(c85.m47680F(bArrM47660c, 0, bArrM47660c.length));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((yy4) xy4VarM58434i0.m48133v()).mo51686d(), ai4.f42779c, m55766f(hm4Var.m50394f().m53945c()), hm4Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static om4 m55763c(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            C16412h0.m82600a("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            if (az4.m46737g0(ei4Var.m48741d(), t85.m56047b()).m46740f0() == 0) {
                return om4.m53944b(m55767g(ei4Var.m48739b()));
            }
            C3558d.m15416a("Only version 0 parameters are accepted");
            return null;
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static hm4 m55764d(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            C16412h0.m82600a("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
            return null;
        }
        try {
            yy4 yy4VarM58433h0 = yy4.m58433h0(ci4Var.m47806c(), t85.m56047b());
            if (yy4VarM58433h0.m58436f0() == 0) {
                return hm4.m50392d(m55767g(ci4Var.m47808e()), c65.m47658a(yy4VarM58433h0.m58437g0().m47695e(), mi4Var), ci4Var.m47809f());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (ca5 unused) {
            C3558d.m15416a("Parsing XChaCha20Poly1305Key failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m55765e(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f56532a);
        br4Var.m47233e(f56533b);
        br4Var.m47230b(f56534c);
        br4Var.m47231c(f56535d);
    }

    /* JADX INFO: renamed from: f */
    public static bi4 m55766f(nm4 nm4Var) throws GeneralSecurityException {
        if (nm4Var.equals(nm4.f53422b)) {
            return bi4.f44491c;
        }
        if (nm4Var.equals(nm4.f53423c)) {
            return bi4.f44494f;
        }
        if (nm4Var.equals(nm4.f53424d)) {
            return bi4.f44493e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(nm4Var.toString()));
    }

    /* JADX INFO: renamed from: g */
    public static nm4 m55767g(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44491c) {
            return nm4.f53422b;
        }
        if (bi4Var == bi4.f44494f || bi4Var == bi4.f44492d) {
            return nm4.f53423c;
        }
        if (bi4Var == bi4.f44493e) {
            return nm4.f53424d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }
}
