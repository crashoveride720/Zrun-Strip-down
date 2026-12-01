package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class gs4 {

    /* JADX INFO: renamed from: a */
    public os4 f48551a = null;

    /* JADX INFO: renamed from: b */
    public c65 f48552b = null;

    /* JADX INFO: renamed from: c */
    public Integer f48553c = null;

    public /* synthetic */ gs4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final gs4 m49934a(os4 os4Var) {
        this.f48551a = os4Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final gs4 m49935b(c65 c65Var) throws GeneralSecurityException {
        this.f48552b = c65Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final gs4 m49936c(Integer num) {
        this.f48553c = num;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final hs4 m49937d() throws GeneralSecurityException {
        c65 c65Var;
        a65 a65VarM47903a;
        os4 os4Var = this.f48551a;
        if (os4Var == null || (c65Var = this.f48552b) == null) {
            C3558d.m15416a("Cannot build without parameters and/or key material");
            return null;
        }
        if (os4Var.m53991c() != c65Var.m47661d()) {
            C3558d.m15416a("Key size mismatch");
            return null;
        }
        if (os4Var.mo46318a() && this.f48553c == null) {
            C3558d.m15416a("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.f48551a.mo46318a() && this.f48553c != null) {
            C3558d.m15416a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.f48551a.m53994f() == ns4.f53498e) {
            a65VarM47903a = cr4.f45469a;
        } else if (this.f48551a.m53994f() == ns4.f53497d || this.f48551a.m53994f() == ns4.f53496c) {
            a65VarM47903a = cr4.m47903a(this.f48553c.intValue());
        } else {
            if (this.f48551a.m53994f() != ns4.f53495b) {
                C18248r0.m88772a("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(this.f48551a.m53994f())));
                return null;
            }
            a65VarM47903a = cr4.m47904b(this.f48553c.intValue());
        }
        return new hs4(this.f48551a, this.f48552b, a65VarM47903a, this.f48553c, null);
    }
}
