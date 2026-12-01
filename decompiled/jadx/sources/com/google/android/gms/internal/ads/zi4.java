package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class zi4 {

    /* JADX INFO: renamed from: a */
    public jj4 f61099a = null;

    /* JADX INFO: renamed from: b */
    public c65 f61100b = null;

    /* JADX INFO: renamed from: c */
    public c65 f61101c = null;

    /* JADX INFO: renamed from: d */
    public Integer f61102d = null;

    public /* synthetic */ zi4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final zi4 m58705a(jj4 jj4Var) {
        this.f61099a = jj4Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final zi4 m58706b(c65 c65Var) {
        this.f61100b = c65Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final zi4 m58707c(c65 c65Var) {
        this.f61101c = c65Var;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final zi4 m58708d(Integer num) {
        this.f61102d = num;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final aj4 m58709e() throws GeneralSecurityException {
        a65 a65VarM47904b;
        jj4 jj4Var = this.f61099a;
        if (jj4Var == null) {
            C3558d.m15416a("Cannot build without parameters");
            return null;
        }
        c65 c65Var = this.f61100b;
        if (c65Var == null || this.f61101c == null) {
            C3558d.m15416a("Cannot build without key material");
            return null;
        }
        if (jj4Var.m51373c() != c65Var.m47661d()) {
            C3558d.m15416a("AES key size mismatch");
            return null;
        }
        if (jj4Var.m51374d() != this.f61101c.m47661d()) {
            C3558d.m15416a("HMAC key size mismatch");
            return null;
        }
        if (this.f61099a.mo46318a() && this.f61102d == null) {
            C3558d.m15416a("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.f61099a.mo46318a() && this.f61102d != null) {
            C3558d.m15416a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.f61099a.m51377g() == ij4.f49939d) {
            a65VarM47904b = cr4.f45469a;
        } else if (this.f61099a.m51377g() == ij4.f49938c) {
            a65VarM47904b = cr4.m47903a(this.f61102d.intValue());
        } else {
            if (this.f61099a.m51377g() != ij4.f49937b) {
                C18248r0.m88772a("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(this.f61099a.m51377g())));
                return null;
            }
            a65VarM47904b = cr4.m47904b(this.f61102d.intValue());
        }
        return new aj4(this.f61099a, this.f61100b, this.f61101c, a65VarM47904b, this.f61102d, null);
    }
}
