package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class tn4 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f57097a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.sn4
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return tn4.m56206a((qk4) yh4Var);
        }
    }, qk4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f57098b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.pn4
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return tn4.m56208c(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");

    /* JADX INFO: renamed from: c */
    public static final dq4 f57099c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.qn4
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return tn4.m56207b((lk4) gh4Var, mi4Var);
        }
    }, lk4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f57100d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.rn4
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return tn4.m56209d(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");

    /* JADX INFO: renamed from: a */
    public static ei4 m56206a(qk4 qk4Var) throws GeneralSecurityException {
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", m56211f(qk4Var.m54727c()), cw4.m47970g0().mo51686d());
    }

    /* JADX INFO: renamed from: b */
    public static ci4 m56207b(lk4 lk4Var, mi4 mi4Var) throws GeneralSecurityException {
        zv4 zv4VarM46659i0 = aw4.m46659i0();
        byte[] bArrM47660c = lk4Var.m52343e().m47660c(mi4Var);
        zv4VarM46659i0.m58815A(c85.m47680F(bArrM47660c, 0, bArrM47660c.length));
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((aw4) zv4VarM46659i0.m48133v()).mo51686d(), ai4.f42779c, m56211f(lk4Var.m52344f().m54727c()), lk4Var.mo46287b());
    }

    /* JADX INFO: renamed from: c */
    public static qk4 m56208c(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            C16412h0.m82600a("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            cw4.m47969f0(ei4Var.m48741d(), t85.m56047b());
            return qk4.m54726b(m56212g(ei4Var.m48739b()));
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static lk4 m56209d(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            C16412h0.m82600a("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
            return null;
        }
        try {
            aw4 aw4VarM46658h0 = aw4.m46658h0(ci4Var.m47806c(), t85.m56047b());
            if (aw4VarM46658h0.m46661f0() == 0) {
                return lk4.m52342d(m56212g(ci4Var.m47808e()), c65.m47658a(aw4VarM46658h0.m46662g0().m47695e(), mi4Var), ci4Var.m47809f());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (ca5 unused) {
            C3558d.m15416a("Parsing ChaCha20Poly1305Key failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m56210e(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f57097a);
        br4Var.m47233e(f57098b);
        br4Var.m47230b(f57099c);
        br4Var.m47231c(f57100d);
    }

    /* JADX INFO: renamed from: f */
    public static bi4 m56211f(pk4 pk4Var) throws GeneralSecurityException {
        if (pk4Var.equals(pk4.f54546b)) {
            return bi4.f44491c;
        }
        if (pk4Var.equals(pk4.f54547c)) {
            return bi4.f44494f;
        }
        if (pk4Var.equals(pk4.f54548d)) {
            return bi4.f44493e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(pk4Var.toString()));
    }

    /* JADX INFO: renamed from: g */
    public static pk4 m56212g(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44491c) {
            return pk4.f54546b;
        }
        if (bi4Var == bi4.f44494f || bi4Var == bi4.f44492d) {
            return pk4.f54547c;
        }
        if (bi4Var == bi4.f44493e) {
            return pk4.f54548d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }
}
