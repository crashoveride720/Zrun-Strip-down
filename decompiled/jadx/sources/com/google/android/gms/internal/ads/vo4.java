package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes4.dex */
public final class vo4 implements zg4 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f58673a = new to4();

    /* JADX INFO: renamed from: b */
    public static zg4 m57057b(ck4 ck4Var) throws GeneralSecurityException {
        return hn4.m50398c(ck4Var, new gn4() { // from class: com.google.android.gms.internal.ads.uo4
            @Override // com.google.android.gms.internal.ads.gn4
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo49800k() {
                return vo4.m57058c();
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Cipher m57058c() throws GeneralSecurityException {
        try {
            Cipher cipher = (Cipher) f58673a.get();
            if (cipher != null) {
                return cipher;
            }
            throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");
        } catch (IllegalStateException e10) {
            throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.", e10);
        }
    }
}
