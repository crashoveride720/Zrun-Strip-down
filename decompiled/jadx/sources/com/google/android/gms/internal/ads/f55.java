package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes4.dex */
public final class f55 implements i55 {
    @Override // com.google.android.gms.internal.ads.i55
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo46027a(String str, Provider provider) throws GeneralSecurityException {
        return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
    }
}
