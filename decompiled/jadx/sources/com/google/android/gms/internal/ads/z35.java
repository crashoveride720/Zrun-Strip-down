package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class z35 implements hi4 {

    /* JADX INFO: renamed from: a */
    public final mr4 f60690a;

    public z35(mr4 mr4Var, lq4 lq4Var) {
        this.f60690a = mr4Var;
    }

    @Override // com.google.android.gms.internal.ads.hi4
    /* JADX INFO: renamed from: a */
    public final void mo46813a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator it = this.f60690a.m53086a(bArr).iterator();
        while (it.hasNext()) {
            try {
                ((a45) it.next()).f42573a.mo46813a(bArr, bArr2);
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        C3558d.m15416a("invalid signature");
    }
}
