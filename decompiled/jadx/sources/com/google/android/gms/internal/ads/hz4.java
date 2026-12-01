package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: loaded from: classes4.dex */
public final class hz4 {

    /* JADX INFO: renamed from: a */
    public kz4 f49546a = null;

    /* JADX INFO: renamed from: b */
    public b65 f49547b = null;

    public /* synthetic */ hz4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final hz4 m50502a(kz4 kz4Var) {
        this.f49546a = kz4Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final hz4 m50503b(b65 b65Var) {
        this.f49547b = b65Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final iz4 m50504c() throws GeneralSecurityException {
        kz4 kz4Var = this.f49546a;
        if (kz4Var == null) {
            C3558d.m15416a("Cannot build without a ecdsa public key");
            return null;
        }
        b65 b65Var = this.f49547b;
        if (b65Var == null) {
            C3558d.m15416a("Cannot build without a private value");
            return null;
        }
        BigInteger bigIntegerM46848b = b65Var.m46848b(eh4.m48731a());
        ECPoint eCPointM52081e = kz4Var.m52081e();
        cz4 cz4VarM50118d = kz4Var.m52082f().m50118d();
        BigInteger order = cz4VarM50118d.m47993a().getOrder();
        if (bigIntegerM46848b.signum() <= 0 || bigIntegerM46848b.compareTo(order) >= 0) {
            C3558d.m15416a("Invalid private value");
            return null;
        }
        if (pp4.m54356d(bigIntegerM46848b, cz4VarM50118d.m47993a()).equals(eCPointM52081e)) {
            return new iz4(this.f49546a, this.f49547b, null);
        }
        C3558d.m15416a("Invalid private value");
        return null;
    }
}
