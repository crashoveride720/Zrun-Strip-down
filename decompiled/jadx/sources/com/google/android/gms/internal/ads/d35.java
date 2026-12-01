package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d35 implements hi4 {

    /* JADX INFO: renamed from: a */
    public final hi4 f45699a;

    /* JADX INFO: renamed from: b */
    public final byte[] f45700b;

    /* JADX INFO: renamed from: c */
    public final byte[] f45701c;

    public d35(hi4 hi4Var, byte[] bArr, byte[] bArr2) {
        this.f45699a = hi4Var;
        this.f45700b = bArr;
        this.f45701c = bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static hi4 m48040b(hq4 hq4Var) throws GeneralSecurityException {
        ci4 ci4VarM50419c = hq4Var.m50419c(eh4.m48731a());
        return new d35((hi4) xp4.m57925a().m57927c(ci4VarM50419c.m47805b(), hi4.class).mo49423b(ci4VarM50419c.m47806c()), m48041c(ci4VarM50419c), m48042d(ci4VarM50419c));
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m48041c(ci4 ci4Var) throws GeneralSecurityException {
        return xr4.m57959a(ci4Var.m47808e(), ci4Var.m47809f()).m46049c();
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m48042d(ci4 ci4Var) {
        return ci4Var.m47808e().equals(bi4.f44492d) ? new byte[]{0} : new byte[0];
    }

    @Override // com.google.android.gms.internal.ads.hi4
    /* JADX INFO: renamed from: a */
    public final void mo46813a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f45700b;
        int length = bArr3.length;
        if (length == 0 && this.f45701c.length == 0) {
            this.f45699a.mo46813a(bArr, bArr2);
            return;
        }
        if (!fs4.m49441c(bArr3, bArr)) {
            C3558d.m15416a("Invalid signature (output prefix mismatch)");
            return;
        }
        byte[] bArr4 = this.f45701c;
        if (bArr4.length != 0) {
            bArr2 = l45.m52143a(bArr2, bArr4);
        }
        this.f45699a.mo46813a(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
    }
}
