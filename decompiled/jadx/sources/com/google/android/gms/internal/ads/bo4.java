package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class bo4 implements zg4 {

    /* JADX INFO: renamed from: a */
    public final zg4 f44614a;

    /* JADX INFO: renamed from: b */
    public final byte[] f44615b;

    public bo4(zg4 zg4Var, byte[] bArr) {
        this.f44614a = zg4Var;
        int length = bArr.length;
        if (length == 0 || length == 5) {
            this.f44615b = bArr;
        } else {
            C16412h0.m82600a("identifier has an invalid length");
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static zg4 m47180b(hq4 hq4Var) throws GeneralSecurityException {
        ci4 ci4VarM50419c = hq4Var.m50419c(eh4.m48731a());
        return new bo4((zg4) xp4.m57925a().m57927c(ci4VarM50419c.m47805b(), zg4.class).mo49423b(ci4VarM50419c.m47806c()), xr4.m57959a(ci4VarM50419c.m47808e(), hq4Var.mo46287b()).m46049c());
    }

    /* JADX INFO: renamed from: c */
    public static zg4 m47181c(zg4 zg4Var, a65 a65Var) {
        return new bo4(zg4Var, a65Var.m46049c());
    }

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f44615b;
        if (bArr3.length == 0) {
            return this.f44614a.mo47182a(bArr, bArr2);
        }
        if (fs4.m49441c(bArr3, bArr)) {
            return this.f44614a.mo47182a(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
        }
        C3558d.m15416a("wrong prefix");
        return null;
    }
}
