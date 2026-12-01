package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3007c0;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes4.dex */
public final class zm4 extends ThreadLocal {
    /* JADX INFO: renamed from: a */
    public static final Cipher m58753a() {
        try {
            return (Cipher) z45.f60795b.m58517b("AES/GCM/NoPadding");
        } catch (GeneralSecurityException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    @Override // java.lang.ThreadLocal
    public final /* bridge */ /* synthetic */ Object initialValue() {
        return m58753a();
    }
}
