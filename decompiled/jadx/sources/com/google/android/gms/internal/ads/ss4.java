package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class ss4 {

    /* JADX INFO: renamed from: a */
    public ct4 f56571a = null;

    /* JADX INFO: renamed from: b */
    public c65 f56572b = null;

    /* JADX INFO: renamed from: c */
    public Integer f56573c = null;

    public /* synthetic */ ss4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final ss4 m55813a(ct4 ct4Var) {
        this.f56571a = ct4Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final ss4 m55814b(c65 c65Var) {
        this.f56572b = c65Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final ss4 m55815c(Integer num) {
        this.f56573c = num;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final ts4 m55816d() throws GeneralSecurityException {
        c65 c65Var;
        a65 a65VarM47903a;
        ct4 ct4Var = this.f56571a;
        if (ct4Var == null || (c65Var = this.f56572b) == null) {
            C3558d.m15416a("Cannot build without parameters and/or key material");
            return null;
        }
        if (ct4Var.m47936c() != c65Var.m47661d()) {
            C3558d.m15416a("Key size mismatch");
            return null;
        }
        if (ct4Var.mo46318a() && this.f56573c == null) {
            C3558d.m15416a("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.f56571a.mo46318a() && this.f56573c != null) {
            C3558d.m15416a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.f56571a.m47939f() == bt4.f44725e) {
            a65VarM47903a = cr4.f45469a;
        } else if (this.f56571a.m47939f() == bt4.f44724d || this.f56571a.m47939f() == bt4.f44723c) {
            a65VarM47903a = cr4.m47903a(this.f56573c.intValue());
        } else {
            if (this.f56571a.m47939f() != bt4.f44722b) {
                C18248r0.m88772a("Unknown HmacParameters.Variant: ".concat(String.valueOf(this.f56571a.m47939f())));
                return null;
            }
            a65VarM47903a = cr4.m47904b(this.f56573c.intValue());
        }
        return new ts4(this.f56571a, this.f56572b, a65VarM47903a, this.f56573c, null);
    }
}
