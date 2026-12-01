package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class w55 implements hi4 {

    /* JADX INFO: renamed from: a */
    public static final rp4 f58933a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f58934b;

    /* JADX INFO: renamed from: c */
    public static final byte[] f58935c;

    static {
        qp4 qp4VarM55220a = rp4.m55220a();
        qp4VarM55220a.m54784a(j55.SHA256, o15.f53627b);
        qp4VarM55220a.m54784a(j55.SHA384, o15.f53628c);
        qp4VarM55220a.m54784a(j55.SHA512, o15.f53629d);
        f58933a = qp4VarM55220a.m54785b();
        f58934b = new byte[0];
        f58935c = new byte[]{0};
    }

    /* JADX INFO: renamed from: b */
    public static hi4 m57254b(u15 u15Var) throws GeneralSecurityException {
        try {
            return v35.m56839e(u15Var);
        } catch (NoSuchProviderException unused) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) ((KeyFactory) z45.f60800g.m58517b("RSA")).generatePublic(new RSAPublicKeySpec(u15Var.m56407e(), u15Var.m56408f().m54520d()));
            q15 q15VarM56408f = u15Var.m56408f();
            rp4 rp4Var = f58933a;
            return new v55(rSAPublicKey, (j55) rp4Var.m55221b(q15VarM56408f.m54522f()), (j55) rp4Var.m55221b(q15VarM56408f.m54523g()), q15VarM56408f.m54524h(), u15Var.mo48508c().m46049c(), u15Var.m56408f().m54521e().equals(p15.f54174d) ? f58935c : f58934b, null);
        }
    }
}
