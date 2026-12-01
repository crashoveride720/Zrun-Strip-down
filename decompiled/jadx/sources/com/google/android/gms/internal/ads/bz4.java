package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class bz4 {

    /* JADX INFO: renamed from: a */
    public ez4 f44822a = null;

    /* JADX INFO: renamed from: b */
    public cz4 f44823b = null;

    /* JADX INFO: renamed from: c */
    public dz4 f44824c = null;

    /* JADX INFO: renamed from: d */
    public fz4 f44825d = fz4.f47803e;

    public /* synthetic */ bz4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final bz4 m47413a(ez4 ez4Var) {
        this.f44822a = ez4Var;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final bz4 m47414b(cz4 cz4Var) {
        this.f44823b = cz4Var;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final bz4 m47415c(dz4 dz4Var) {
        this.f44824c = dz4Var;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final bz4 m47416d(fz4 fz4Var) {
        this.f44825d = fz4Var;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final gz4 m47417e() throws GeneralSecurityException {
        ez4 ez4Var = this.f44822a;
        if (ez4Var == null) {
            C3558d.m15416a("signature encoding is not set");
            return null;
        }
        cz4 cz4Var = this.f44823b;
        if (cz4Var == null) {
            C3558d.m15416a("EC curve type is not set");
            return null;
        }
        dz4 dz4Var = this.f44824c;
        if (dz4Var == null) {
            C3558d.m15416a("hash type is not set");
            return null;
        }
        fz4 fz4Var = this.f44825d;
        if (fz4Var == null) {
            C3558d.m15416a("variant is not set");
            return null;
        }
        if (cz4Var == cz4.f45628c && dz4Var != dz4.f46290b) {
            C3558d.m15416a("NIST_P256 requires SHA256");
            return null;
        }
        if (cz4Var == cz4.f45629d && dz4Var != dz4.f46291c && dz4Var != dz4.f46292d) {
            C3558d.m15416a("NIST_P384 requires SHA384 or SHA512");
            return null;
        }
        if (cz4Var != cz4.f45630e || dz4Var == dz4.f46292d) {
            return new gz4(ez4Var, cz4Var, dz4Var, fz4Var, null);
        }
        C3558d.m15416a("NIST_P521 requires SHA512");
        return null;
    }
}
