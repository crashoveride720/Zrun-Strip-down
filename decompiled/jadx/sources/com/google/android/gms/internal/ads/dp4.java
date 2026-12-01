package com.google.android.gms.internal.ads;

import java.security.Provider;
import java.security.Security;

/* JADX INFO: loaded from: classes4.dex */
public final class dp4 {

    /* JADX INFO: renamed from: a */
    public static final String[] f46100a = {"AndroidOpenSSL", "GmsCore_OpenSSL", "Conscrypt"};

    /* JADX INFO: renamed from: a */
    public static Provider m48309a() {
        String[] strArr = f46100a;
        for (int i10 = 0; i10 < 3; i10++) {
            Provider provider = Security.getProvider(strArr[i10]);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }
}
