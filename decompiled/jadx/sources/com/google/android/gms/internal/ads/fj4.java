package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes4.dex */
public final class fj4 {

    /* JADX INFO: renamed from: a */
    public Integer f47611a = null;

    /* JADX INFO: renamed from: b */
    public Integer f47612b = null;

    /* JADX INFO: renamed from: c */
    public Integer f47613c = null;

    /* JADX INFO: renamed from: d */
    public Integer f47614d = null;

    /* JADX INFO: renamed from: e */
    public hj4 f47615e = null;

    /* JADX INFO: renamed from: f */
    public ij4 f47616f = ij4.f49939d;

    public /* synthetic */ fj4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final fj4 m49292a(int i10) throws GeneralSecurityException {
        if (i10 != 16 && i10 != 24 && i10 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
        }
        this.f47611a = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final fj4 m49293b(int i10) throws GeneralSecurityException {
        if (i10 < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i10)));
        }
        this.f47612b = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final fj4 m49294c(int i10) throws GeneralSecurityException {
        if (i10 < 12 || i10 > 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i10)));
        }
        this.f47613c = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final fj4 m49295d(int i10) throws GeneralSecurityException {
        if (i10 < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i10)));
        }
        this.f47614d = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final fj4 m49296e(ij4 ij4Var) {
        this.f47616f = ij4Var;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final fj4 m49297f(hj4 hj4Var) {
        this.f47615e = hj4Var;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final jj4 m49298g() throws GeneralSecurityException {
        if (this.f47611a == null) {
            C3558d.m15416a("AES key size is not set");
            return null;
        }
        if (this.f47612b == null) {
            C3558d.m15416a("HMAC key size is not set");
            return null;
        }
        if (this.f47613c == null) {
            C3558d.m15416a("iv size is not set");
            return null;
        }
        Integer num = this.f47614d;
        if (num == null) {
            C3558d.m15416a("tag size is not set");
            return null;
        }
        if (this.f47615e == null) {
            C3558d.m15416a("hash type is not set");
            return null;
        }
        if (this.f47616f == null) {
            C3558d.m15416a("variant is not set");
            return null;
        }
        int iIntValue = num.intValue();
        hj4 hj4Var = this.f47615e;
        if (hj4Var == hj4.f49310b) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (hj4Var == hj4.f49311c) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (hj4Var == hj4.f49312d) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (hj4Var == hj4.f49313e) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (hj4Var != hj4.f49314f) {
                C3558d.m15416a("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new jj4(this.f47611a.intValue(), this.f47612b.intValue(), this.f47613c.intValue(), this.f47614d.intValue(), this.f47616f, this.f47615e, null);
    }
}
