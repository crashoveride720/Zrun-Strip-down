package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class j63 {
    public j63() {
        try {
            ri4.m55129a();
        } catch (GeneralSecurityException e10) {
            C21183m1.m98902k("Failed to Configure Aead. ".concat(e10.toString()));
            C19070s.m92446l().m57511l(e10, "CryptoUtils.registerAead");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m51113a() {
        byte[] bArrM53905b;
        try {
            bArrM53905b = oi4.m53905b(sh4.m55682g(jh4.m51363a(wq4.m57531a().m57533c("AES128_GCM"))), eh4.m48731a(), li4.m52300a());
        } catch (GeneralSecurityException e10) {
            C21183m1.m98902k("Failed to generate key".concat(e10.toString()));
            C19070s.m92446l().m57511l(e10, "CryptoUtils.generateKey");
            bArrM53905b = new byte[0];
        }
        return Base64.encodeToString(bArrM53905b, 11);
    }

    /* JADX INFO: renamed from: b */
    public static final String m51114b(byte[] bArr, byte[] bArr2, String str, e22 e22Var) {
        sh4 sh4VarM51115c;
        if (str != null && (sh4VarM51115c = m51115c(str)) != null) {
            try {
                byte[] bArrMo47182a = ((zg4) sh4VarM51115c.m55693h(bp4.m47188a(), zg4.class)).mo47182a(bArr, bArr2);
                e22Var.m48499c().put("ds", "1");
                return new String(bArrMo47182a, StandardCharsets.UTF_8);
            } catch (UnsupportedOperationException | GeneralSecurityException e10) {
                C21183m1.m98902k("Failed to decrypt ".concat(e10.toString()));
                C19070s.m92446l().m57511l(e10, "CryptoUtils.decrypt");
                e22Var.m48499c().put("dsf", e10.toString());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final sh4 m51115c(String str) {
        try {
            return oi4.m53904a(Base64.decode(str, 11), eh4.m48731a(), li4.m52300a());
        } catch (GeneralSecurityException e10) {
            C21183m1.m98902k("Failed to get keysethandle".concat(e10.toString()));
            C19070s.m92446l().m57511l(e10, "CryptoUtils.getHandle");
            return null;
        }
    }
}
