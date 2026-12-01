package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p061a.C3554l;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes4.dex */
public final class b15 {

    /* JADX INFO: renamed from: e */
    public static final BigInteger f43310e;

    /* JADX INFO: renamed from: f */
    public static final BigInteger f43311f;

    /* JADX INFO: renamed from: a */
    public Integer f43312a = null;

    /* JADX INFO: renamed from: b */
    public BigInteger f43313b = e15.f46685e;

    /* JADX INFO: renamed from: c */
    public c15 f43314c = null;

    /* JADX INFO: renamed from: d */
    public d15 f43315d = d15.f45679e;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        f43310e = bigIntegerValueOf;
        f43311f = bigIntegerValueOf.pow(256);
    }

    public /* synthetic */ b15(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final b15 m46794a(int i10) {
        this.f43312a = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final b15 m46795b(BigInteger bigInteger) {
        this.f43313b = bigInteger;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final b15 m46796c(d15 d15Var) {
        this.f43315d = d15Var;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final b15 m46797d(c15 c15Var) {
        this.f43314c = c15Var;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final e15 m46798e() throws GeneralSecurityException {
        Integer num = this.f43312a;
        if (num == null) {
            C3558d.m15416a("key size is not set");
            return null;
        }
        if (this.f43313b == null) {
            C3558d.m15416a("publicExponent is not set");
            return null;
        }
        if (this.f43314c == null) {
            C3558d.m15416a("hash type is not set");
            return null;
        }
        if (this.f43315d == null) {
            C3558d.m15416a("variant is not set");
            return null;
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", this.f43312a));
        }
        BigInteger bigInteger = this.f43313b;
        int iCompareTo = bigInteger.compareTo(e15.f46685e);
        if (iCompareTo != 0) {
            if (iCompareTo < 0) {
                C3554l.m15398a("Public exponent must be at least 65537.");
                return null;
            }
            if (bigInteger.mod(f43310e).equals(BigInteger.ZERO)) {
                C3554l.m15398a("Invalid public exponent");
                return null;
            }
            if (bigInteger.compareTo(f43311f) > 0) {
                C3554l.m15398a("Public exponent cannot be larger than 2^256.");
                return null;
            }
        }
        return new e15(this.f43312a.intValue(), this.f43313b, this.f43315d, this.f43314c, null);
    }
}
