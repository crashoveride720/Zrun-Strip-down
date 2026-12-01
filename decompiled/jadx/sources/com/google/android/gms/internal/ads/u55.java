package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class u55 implements gi4 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f57782a = new byte[0];

    /* JADX INFO: renamed from: b */
    public static final byte[] f57783b = {0};

    /* JADX INFO: renamed from: b */
    public static gi4 m56422b(s15 s15Var) throws GeneralSecurityException {
        try {
            return u35.m56415b(s15Var);
        } catch (NoSuchProviderException unused) {
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) ((KeyFactory) z45.f60800g.m58517b("RSA")).generatePrivate(new RSAPrivateCrtKeySpec(s15Var.m55410f().m56407e(), s15Var.m55409e().m54520d(), s15Var.m55413i().m46848b(eh4.m48731a()), s15Var.m55411g().m46848b(eh4.m48731a()), s15Var.m55412h().m46848b(eh4.m48731a()), s15Var.m55414j().m46848b(eh4.m48731a()), s15Var.m55415k().m46848b(eh4.m48731a()), s15Var.m55416l().m46848b(eh4.m48731a())));
            q15 q15VarM55409e = s15Var.m55409e();
            rp4 rp4Var = w55.f58933a;
            return new t55(rSAPrivateCrtKey, (j55) rp4Var.m55221b(q15VarM55409e.m54522f()), (j55) rp4Var.m55221b(q15VarM55409e.m54523g()), q15VarM55409e.m54524h(), s15Var.m55410f().mo48508c().m46049c(), s15Var.m55409e().m54521e().equals(p15.f54174d) ? f57783b : f57782a, null);
        }
    }
}
