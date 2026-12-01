package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes4.dex */
public final class zs4 {

    /* JADX INFO: renamed from: a */
    public Integer f61273a = null;

    /* JADX INFO: renamed from: b */
    public Integer f61274b = null;

    /* JADX INFO: renamed from: c */
    public at4 f61275c = null;

    /* JADX INFO: renamed from: d */
    public bt4 f61276d = bt4.f44725e;

    public /* synthetic */ zs4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final zs4 m58792a(int i10) throws GeneralSecurityException {
        this.f61273a = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final zs4 m58793b(int i10) throws GeneralSecurityException {
        this.f61274b = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final zs4 m58794c(bt4 bt4Var) {
        this.f61276d = bt4Var;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final zs4 m58795d(at4 at4Var) {
        this.f61275c = at4Var;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final ct4 m58796e() throws GeneralSecurityException {
        Integer num = this.f61273a;
        if (num == null) {
            C3558d.m15416a("key size is not set");
            return null;
        }
        if (this.f61274b == null) {
            C3558d.m15416a("tag size is not set");
            return null;
        }
        if (this.f61275c == null) {
            C3558d.m15416a("hash type is not set");
            return null;
        }
        if (this.f61276d == null) {
            C3558d.m15416a("variant is not set");
            return null;
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.f61273a));
        }
        Integer num2 = this.f61274b;
        int iIntValue = num2.intValue();
        at4 at4Var = this.f61275c;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (at4Var == at4.f43017b) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (at4Var == at4.f43018c) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (at4Var == at4.f43019d) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (at4Var == at4.f43020e) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (at4Var != at4.f43021f) {
                C3558d.m15416a("unknown hash type; must be SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new ct4(this.f61273a.intValue(), this.f61274b.intValue(), this.f61276d, this.f61275c, null);
    }
}
