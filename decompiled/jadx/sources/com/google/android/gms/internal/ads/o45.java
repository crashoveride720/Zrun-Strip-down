package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3050d0;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class o45 implements gi4 {

    /* JADX INFO: renamed from: a */
    public final byte[] f53665a;

    public o45(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Can not use Ed25519 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            C3050d0.m13405a("Given private key's length is not %s", new Object[]{32});
            throw null;
        }
        byte[] bArrM51875b = kp4.m51875b(bArr);
        this.f53665a = bArrM51875b;
        kp4.m51874a(bArrM51875b);
    }

    /* JADX INFO: renamed from: b */
    public static gi4 m53730b(rz4 rz4Var) throws GeneralSecurityException {
        if (zo4.m58761a(1)) {
            try {
                return z25.m58497b(rz4Var);
            } catch (GeneralSecurityException unused) {
                return new o45(rz4Var.m55355g().m47660c(eh4.m48731a()), rz4Var.m55354f().mo48508c().m46049c(), rz4Var.m55353e().m54900c().equals(pz4.f54718d) ? new byte[]{0} : new byte[0]);
            }
        }
        C3558d.m15416a("Can not use Ed25519 in FIPS-mode.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.gi4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47576a(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
