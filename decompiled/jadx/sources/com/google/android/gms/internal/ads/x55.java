package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public final class x55 {
    /* JADX INFO: renamed from: a */
    public static String m57727a(j55 j55Var) throws GeneralSecurityException {
        y55.m58135b(j55Var);
        return j55Var.toString().concat("withECDSA");
    }

    /* JADX INFO: renamed from: b */
    public static String m57728b(j55 j55Var) throws GeneralSecurityException {
        int iOrdinal = j55Var.ordinal();
        if (iOrdinal == 0) {
            return McElieceCCA2KeyGenParameterSpec.SHA1;
        }
        if (iOrdinal == 1) {
            return McElieceCCA2KeyGenParameterSpec.SHA224;
        }
        if (iOrdinal == 2) {
            return "SHA-256";
        }
        if (iOrdinal == 3) {
            return McElieceCCA2KeyGenParameterSpec.SHA384;
        }
        if (iOrdinal == 4) {
            return "SHA-512";
        }
        throw new GeneralSecurityException("Unsupported hash ".concat(j55Var.toString()));
    }
}
