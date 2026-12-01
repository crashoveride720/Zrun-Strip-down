package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class n55 implements nu4 {
    /* JADX INFO: renamed from: b */
    public static nu4 m53287b(lu4 lu4Var) throws GeneralSecurityException {
        nu4 nu4VarM55848b = su4.m55848b(lu4Var);
        try {
            return new m55(nu4VarM55848b, tu4.m56338b(lu4Var), null);
        } catch (GeneralSecurityException unused) {
            return nu4VarM55848b;
        }
    }
}
