package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class q45 implements hi4 {
    /* JADX INFO: renamed from: b */
    public static hi4 m54589b(yz4 yz4Var) throws GeneralSecurityException {
        if (zo4.m58761a(1)) {
            try {
                return b35.m46812b(yz4Var);
            } catch (GeneralSecurityException unused) {
                return new p45(yz4Var.m58445e().m46049c(), yz4Var.mo48508c().m46049c(), yz4Var.m58446f().m54900c().equals(pz4.f54718d) ? new byte[]{0} : new byte[0], null);
            }
        }
        C3558d.m15416a("Can not use Ed25519 in FIPS-mode.");
        return null;
    }
}
