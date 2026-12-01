package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class fl4 {

    /* JADX INFO: renamed from: a */
    public static final ir4 f47649a = ir4.m50829c(new hr4() { // from class: com.google.android.gms.internal.ads.el4
        @Override // com.google.android.gms.internal.ads.hr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ei4 mo48369a(yh4 yh4Var) {
            return fl4.m49369b((al4) yh4Var);
        }
    }, al4.class);

    /* JADX INFO: renamed from: b */
    public static final fr4 f47650b = fr4.m49431c(new er4() { // from class: com.google.android.gms.internal.ads.bl4
        @Override // com.google.android.gms.internal.ads.er4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ yh4 mo46583a(ei4 ei4Var) {
            return fl4.m49370c(ei4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.KmsAeadKey");

    /* JADX INFO: renamed from: c */
    public static final dq4 f47651c = dq4.m48314c(new cq4() { // from class: com.google.android.gms.internal.ads.cl4
        @Override // com.google.android.gms.internal.ads.cq4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ci4 mo47365a(gh4 gh4Var, mi4 mi4Var) {
            return fl4.m49371d((yk4) gh4Var, mi4Var);
        }
    }, yk4.class);

    /* JADX INFO: renamed from: d */
    public static final aq4 f47652d = aq4.m46423c(new zp4() { // from class: com.google.android.gms.internal.ads.dl4
        @Override // com.google.android.gms.internal.ads.zp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47949a(ci4 ci4Var, mi4 mi4Var) {
            return fl4.m49372e(ci4Var, mi4Var);
        }
    }, "type.googleapis.com/google.crypto.tink.KmsAeadKey");

    /* JADX INFO: renamed from: a */
    public static void m49368a(br4 br4Var) throws GeneralSecurityException {
        br4Var.m47232d(f47649a);
        br4Var.m47233e(f47650b);
        br4Var.m47230b(f47651c);
        br4Var.m47231c(f47652d);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ei4 m49369b(al4 al4Var) throws GeneralSecurityException {
        bi4 bi4VarM49373f = m49373f(al4Var.m46341d());
        qx4 qx4VarM55336h0 = rx4.m55336h0();
        qx4VarM55336h0.m54884A(al4Var.m46340c());
        return ei4.m48738a("type.googleapis.com/google.crypto.tink.KmsAeadKey", bi4VarM49373f, ((rx4) qx4VarM55336h0.m48133v()).mo51686d());
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ al4 m49370c(ei4 ei4Var) throws GeneralSecurityException {
        if (!ei4Var.m48740c().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            C16412h0.m82600a("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(ei4Var.m48740c())));
            return null;
        }
        try {
            return al4.m46339b(rx4.m55335g0(ei4Var.m48741d(), t85.m56047b()).m55339f0(), m49374g(ei4Var.m48739b()));
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ci4 m49371d(yk4 yk4Var, mi4 mi4Var) {
        ox4 ox4VarM54474i0 = px4.m54474i0();
        qx4 qx4VarM55336h0 = rx4.m55336h0();
        qx4VarM55336h0.m54884A(yk4Var.m58271e().m46340c());
        ox4VarM54474i0.m54040A((rx4) qx4VarM55336h0.m48133v());
        return ci4.m47804a("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((px4) ox4VarM54474i0.m48133v()).mo51686d(), ai4.f42782f, m49373f(yk4Var.m58271e().m46341d()), yk4Var.mo46287b());
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ yk4 m49372e(ci4 ci4Var, mi4 mi4Var) throws GeneralSecurityException {
        if (!ci4Var.m47805b().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            C16412h0.m82600a("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            px4 px4VarM54473h0 = px4.m54473h0(ci4Var.m47806c(), t85.m56047b());
            if (px4VarM54473h0.m54476f0() == 0) {
                return yk4.m58270d(al4.m46339b(px4VarM54473h0.m54477g0().m55339f0(), m49374g(ci4Var.m47808e())), ci4Var.m47809f());
            }
            String strValueOf = String.valueOf(px4VarM54473h0);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
            sb2.append("KmsAeadKey are only accepted with version 0, got ");
            sb2.append(strValueOf);
            throw new GeneralSecurityException(sb2.toString());
        } catch (ca5 e10) {
            throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static bi4 m49373f(zk4 zk4Var) throws GeneralSecurityException {
        if (zk4Var.equals(zk4.f61125b)) {
            return bi4.f44491c;
        }
        if (zk4Var.equals(zk4.f61126c)) {
            return bi4.f44493e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zk4Var.toString()));
    }

    /* JADX INFO: renamed from: g */
    public static zk4 m49374g(bi4 bi4Var) throws GeneralSecurityException {
        if (bi4Var == bi4.f44491c) {
            return zk4.f61125b;
        }
        if (bi4Var == bi4.f44493e) {
            return zk4.f61126c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(bi4Var.toString()));
    }
}
