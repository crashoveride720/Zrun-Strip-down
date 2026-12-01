package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class s55 implements hi4 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f56251a = new byte[0];

    /* JADX INFO: renamed from: b */
    public static final byte[] f56252b = {0};

    /* JADX INFO: renamed from: c */
    public static final rp4 f56253c;

    static {
        qp4 qp4VarM55220a = rp4.m55220a();
        qp4VarM55220a.m54784a(j55.SHA256, c15.f45045b);
        qp4VarM55220a.m54784a(j55.SHA384, c15.f45046c);
        qp4VarM55220a.m54784a(j55.SHA512, c15.f45047d);
        f56253c = qp4VarM55220a.m54785b();
    }

    /* JADX INFO: renamed from: b */
    public static hi4 m55505b(i15 i15Var) throws GeneralSecurityException {
        try {
            return m35.m52628d(i15Var);
        } catch (NoSuchProviderException unused) {
            return new r55((RSAPublicKey) ((KeyFactory) z45.f60800g.m58517b("RSA")).generatePublic(new RSAPublicKeySpec(i15Var.m50564e(), i15Var.m50565f().m48486d())), (j55) f56253c.m55221b(i15Var.m50565f().m48488f()), i15Var.mo48508c().m46049c(), i15Var.m50565f().m48487e().equals(d15.f45678d) ? f56252b : f56251a, null);
        }
    }
}
