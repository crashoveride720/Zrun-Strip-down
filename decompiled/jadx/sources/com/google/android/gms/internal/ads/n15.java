package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p061a.C3554l;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes4.dex */
public final class n15 {

    /* JADX INFO: renamed from: g */
    public static final BigInteger f53082g;

    /* JADX INFO: renamed from: h */
    public static final BigInteger f53083h;

    /* JADX INFO: renamed from: a */
    public Integer f53084a = null;

    /* JADX INFO: renamed from: b */
    public BigInteger f53085b = q15.f54747g;

    /* JADX INFO: renamed from: c */
    public o15 f53086c = null;

    /* JADX INFO: renamed from: d */
    public o15 f53087d = null;

    /* JADX INFO: renamed from: e */
    public Integer f53088e = null;

    /* JADX INFO: renamed from: f */
    public p15 f53089f = p15.f54175e;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        f53082g = bigIntegerValueOf;
        f53083h = bigIntegerValueOf.pow(256);
    }

    public /* synthetic */ n15(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final n15 m53239a(int i10) {
        this.f53084a = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final n15 m53240b(BigInteger bigInteger) {
        this.f53085b = bigInteger;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final n15 m53241c(p15 p15Var) {
        this.f53089f = p15Var;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final n15 m53242d(o15 o15Var) {
        this.f53086c = o15Var;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final n15 m53243e(o15 o15Var) {
        this.f53087d = o15Var;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final n15 m53244f(int i10) throws GeneralSecurityException {
        if (i10 < 0) {
            throw new GeneralSecurityException(String.format("Invalid salt length in bytes %d; salt length must be positive", Integer.valueOf(i10)));
        }
        this.f53088e = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final q15 m53245g() throws GeneralSecurityException {
        Integer num = this.f53084a;
        if (num == null) {
            C3558d.m15416a("key size is not set");
            return null;
        }
        if (this.f53085b == null) {
            C3558d.m15416a("publicExponent is not set");
            return null;
        }
        if (this.f53086c == null) {
            C3558d.m15416a("signature hash type is not set");
            return null;
        }
        if (this.f53087d == null) {
            C3558d.m15416a("mgf1 hash type is not set");
            return null;
        }
        if (this.f53089f == null) {
            C3558d.m15416a("variant is not set");
            return null;
        }
        if (this.f53088e == null) {
            C3558d.m15416a("salt length is not set");
            return null;
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least %d bits", this.f53084a, 2048));
        }
        if (this.f53086c != this.f53087d) {
            C3558d.m15416a("MGF1 hash is different from signature hash");
            return null;
        }
        BigInteger bigInteger = this.f53085b;
        int iCompareTo = bigInteger.compareTo(q15.f54747g);
        if (iCompareTo != 0) {
            if (iCompareTo < 0) {
                C3554l.m15398a("Public exponent must be at least 65537.");
                return null;
            }
            if (bigInteger.mod(f53082g).equals(BigInteger.ZERO)) {
                C3554l.m15398a("Invalid public exponent");
                return null;
            }
            if (bigInteger.compareTo(f53083h) > 0) {
                C3554l.m15398a("Public exponent cannot be larger than 2^256.");
                return null;
            }
        }
        return new q15(this.f53084a.intValue(), this.f53085b, this.f53089f, this.f53086c, this.f53087d, this.f53088e.intValue(), null);
    }
}
