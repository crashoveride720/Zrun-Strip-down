package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3007c0;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes4.dex */
public final class f45 extends ThreadLocal {
    /* JADX INFO: renamed from: a */
    public static final Cipher m49053a() {
        try {
            return (Cipher) z45.f60795b.m58517b("AES/CTR/NOPADDING");
        } catch (GeneralSecurityException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    @Override // java.lang.ThreadLocal
    public final /* bridge */ /* synthetic */ Object initialValue() {
        return m49053a();
    }
}
