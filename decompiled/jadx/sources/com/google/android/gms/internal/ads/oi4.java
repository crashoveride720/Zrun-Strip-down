package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class oi4 {
    /* JADX INFO: renamed from: a */
    public static sh4 m53904a(byte[] bArr, mi4 mi4Var, ch4 ch4Var) throws GeneralSecurityException {
        try {
            return sh4.m55681b(bh4.m46994a(bArr).mo46995p(), ch4Var);
        } catch (IOException unused) {
            C3558d.m15416a("Parse keyset failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m53905b(sh4 sh4Var, mi4 mi4Var, ch4 ch4Var) throws GeneralSecurityException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                sh4Var.m55689c(ch4Var).mo51685c(byteArrayOutputStream);
                return byteArrayOutputStream.toByteArray();
            } finally {
                byteArrayOutputStream.close();
            }
        } catch (IOException | IllegalArgumentException e10) {
            throw new GeneralSecurityException("Serialize keyset failed", e10);
        }
    }
}
