package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class bk4 {

    /* JADX INFO: renamed from: a */
    public kk4 f44509a = null;

    /* JADX INFO: renamed from: b */
    public c65 f44510b = null;

    /* JADX INFO: renamed from: c */
    public Integer f44511c = null;

    public /* synthetic */ bk4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final bk4 m47038a(kk4 kk4Var) {
        this.f44509a = kk4Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final bk4 m47039b(c65 c65Var) {
        this.f44510b = c65Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final bk4 m47040c(Integer num) {
        this.f44511c = num;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final ck4 m47041d() throws GeneralSecurityException {
        c65 c65Var;
        a65 a65VarM47904b;
        kk4 kk4Var = this.f44509a;
        if (kk4Var == null || (c65Var = this.f44510b) == null) {
            C3558d.m15416a("Cannot build without parameters and/or key material");
            return null;
        }
        if (kk4Var.m51855c() != c65Var.m47661d()) {
            C3558d.m15416a("Key size mismatch");
            return null;
        }
        if (kk4Var.mo46318a() && this.f44511c == null) {
            C3558d.m15416a("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.f44509a.mo46318a() && this.f44511c != null) {
            C3558d.m15416a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.f44509a.m51856d() == jk4.f50875d) {
            a65VarM47904b = cr4.f45469a;
        } else if (this.f44509a.m51856d() == jk4.f50874c) {
            a65VarM47904b = cr4.m47903a(this.f44511c.intValue());
        } else {
            if (this.f44509a.m51856d() != jk4.f50873b) {
                C18248r0.m88772a("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(this.f44509a.m51856d())));
                return null;
            }
            a65VarM47904b = cr4.m47904b(this.f44511c.intValue());
        }
        return new ck4(this.f44509a, this.f44510b, a65VarM47904b, this.f44511c, null);
    }
}
