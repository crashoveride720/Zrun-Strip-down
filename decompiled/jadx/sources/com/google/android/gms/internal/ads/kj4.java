package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class kj4 {

    /* JADX INFO: renamed from: a */
    public rj4 f51458a = null;

    /* JADX INFO: renamed from: b */
    public c65 f51459b = null;

    /* JADX INFO: renamed from: c */
    public Integer f51460c = null;

    public /* synthetic */ kj4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final kj4 m51848a(rj4 rj4Var) {
        this.f51458a = rj4Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final kj4 m51849b(c65 c65Var) {
        this.f51459b = c65Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final kj4 m51850c(Integer num) {
        this.f51460c = num;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final lj4 m51851d() throws GeneralSecurityException {
        c65 c65Var;
        a65 a65VarM47904b;
        rj4 rj4Var = this.f51458a;
        if (rj4Var == null || (c65Var = this.f51459b) == null) {
            C3558d.m15416a("Cannot build without parameters and/or key material");
            return null;
        }
        if (rj4Var.m55133c() != c65Var.m47661d()) {
            C3558d.m15416a("Key size mismatch");
            return null;
        }
        if (rj4Var.mo46318a() && this.f51460c == null) {
            C3558d.m15416a("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.f51458a.mo46318a() && this.f51460c != null) {
            C3558d.m15416a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.f51458a.m55135e() == qj4.f55031d) {
            a65VarM47904b = cr4.f45469a;
        } else if (this.f51458a.m55135e() == qj4.f55030c) {
            a65VarM47904b = cr4.m47903a(this.f51460c.intValue());
        } else {
            if (this.f51458a.m55135e() != qj4.f55029b) {
                C18248r0.m88772a("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(this.f51458a.m55135e())));
                return null;
            }
            a65VarM47904b = cr4.m47904b(this.f51460c.intValue());
        }
        return new lj4(this.f51458a, this.f51459b, a65VarM47904b, this.f51460c, null);
    }
}
