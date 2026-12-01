package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class ni4 {
    /* JADX INFO: renamed from: a */
    public static sh4 m53486a(String str, ch4 ch4Var) throws GeneralSecurityException {
        String str2;
        try {
            try {
                jx4 jx4VarM51523i0 = jx4.m51523i0(fh4.m49265a(str).mo46995p().m51687e(), t85.m56047b());
                for (ix4 ix4Var : jx4VarM51523i0.m51528g0()) {
                    if (ix4Var.m50940f0().m46687m0() == 2 || ix4Var.m50940f0().m46687m0() == 3 || ix4Var.m50940f0().m46687m0() == 4) {
                        int iM46687m0 = ix4Var.m50940f0().m46687m0();
                        if (iM46687m0 == 2) {
                            str2 = "UNKNOWN_KEYMATERIAL";
                        } else if (iM46687m0 == 3) {
                            str2 = "SYMMETRIC";
                        } else if (iM46687m0 == 4) {
                            str2 = "ASYMMETRIC_PRIVATE";
                        } else if (iM46687m0 != 5) {
                            str2 = iM46687m0 != 6 ? "UNRECOGNIZED" : "REMOTE";
                        } else {
                            str2 = "ASYMMETRIC_PUBLIC";
                        }
                        throw new GeneralSecurityException(String.format("keyset contains key material of type %s for type url %s", str2, ix4Var.m50940f0().m46683f0()));
                    }
                }
                return sh4.m55681b(jx4VarM51523i0, ch4Var);
            } catch (ca5 unused) {
                throw new GeneralSecurityException("invalid keyset");
            }
        } catch (IOException unused2) {
            C3558d.m15416a("Parse keyset failed");
            return null;
        }
    }
}
