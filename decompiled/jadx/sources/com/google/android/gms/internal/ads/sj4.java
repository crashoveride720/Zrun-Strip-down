package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class sj4 {

    /* JADX INFO: renamed from: a */
    public ak4 f56479a = null;

    /* JADX INFO: renamed from: b */
    public c65 f56480b = null;

    /* JADX INFO: renamed from: c */
    public Integer f56481c = null;

    public /* synthetic */ sj4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final sj4 m55729a(ak4 ak4Var) {
        this.f56479a = ak4Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final sj4 m55730b(c65 c65Var) {
        this.f56480b = c65Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final sj4 m55731c(Integer num) {
        this.f56481c = num;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final tj4 m55732d() throws GeneralSecurityException {
        c65 c65Var;
        a65 a65VarM47904b;
        ak4 ak4Var = this.f56479a;
        if (ak4Var == null || (c65Var = this.f56480b) == null) {
            C3558d.m15416a("Cannot build without parameters and/or key material");
            return null;
        }
        if (ak4Var.m46319c() != c65Var.m47661d()) {
            C3558d.m15416a("Key size mismatch");
            return null;
        }
        if (ak4Var.mo46318a() && this.f56481c == null) {
            C3558d.m15416a("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.f56479a.mo46318a() && this.f56481c != null) {
            C3558d.m15416a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.f56479a.m46320d() == zj4.f61116d) {
            a65VarM47904b = cr4.f45469a;
        } else if (this.f56479a.m46320d() == zj4.f61115c) {
            a65VarM47904b = cr4.m47903a(this.f56481c.intValue());
        } else {
            if (this.f56479a.m46320d() != zj4.f61114b) {
                C18248r0.m88772a("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(this.f56479a.m46320d())));
                return null;
            }
            a65VarM47904b = cr4.m47904b(this.f56481c.intValue());
        }
        return new tj4(this.f56479a, this.f56480b, a65VarM47904b, this.f56481c, null);
    }
}
