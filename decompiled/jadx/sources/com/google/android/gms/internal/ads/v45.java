package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class v45 implements y45 {

    /* JADX INFO: renamed from: a */
    public final i55 f58329a;

    @Override // com.google.android.gms.internal.ads.y45
    /* JADX INFO: renamed from: h */
    public final Object mo56841h(String str) throws GeneralSecurityException {
        Iterator it = z45.m58516a("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
        while (it.hasNext()) {
            try {
                return this.f58329a.mo46027a(str, (Provider) it.next());
            } catch (Exception unused) {
            }
        }
        return this.f58329a.mo46027a(str, null);
    }
}
