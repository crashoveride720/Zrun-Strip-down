package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class e45 implements l55 {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal f46724d = new d45();

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f46725a;

    /* JADX INFO: renamed from: b */
    public final int f46726b;

    /* JADX INFO: renamed from: c */
    public final int f46727c;

    public e45(byte[] bArr, int i10) throws GeneralSecurityException {
        if (!zo4.m58761a(2)) {
            C3558d.m15416a("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        y55.m58134a(bArr.length);
        this.f46725a = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) f46724d.get()).getBlockSize();
        this.f46727c = blockSize;
        if (i10 <= blockSize) {
            this.f46726b = i10;
        } else {
            C3558d.m15416a("invalid IV size");
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.l55
    /* JADX INFO: renamed from: a */
    public final byte[] mo48524a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f46726b;
        if (length < i10) {
            C3558d.m15416a("ciphertext too short");
            return null;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        int i11 = length - i10;
        byte[] bArr3 = new byte[i11];
        Cipher cipher = (Cipher) f46724d.get();
        byte[] bArr4 = new byte[this.f46727c];
        System.arraycopy(bArr2, 0, bArr4, 0, i10);
        cipher.init(2, this.f46725a, new IvParameterSpec(bArr4));
        if (cipher.doFinal(bArr, i10, i11, bArr3, 0) == i11) {
            return bArr3;
        }
        C3558d.m15416a("stored output's length does not match input's length");
        return null;
    }
}
