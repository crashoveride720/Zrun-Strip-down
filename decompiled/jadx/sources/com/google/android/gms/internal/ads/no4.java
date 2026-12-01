package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import com.baidu.p057b.p060c.p061a.C3553k;
import com.baidu.p057b.p060c.p062b.C3558d;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class no4 implements zg4 {

    /* JADX INFO: renamed from: a */
    public final byte[] f53448a;

    /* JADX INFO: renamed from: b */
    public final byte[] f53449b;

    /* JADX INFO: renamed from: c */
    public final Provider f53450c;

    public no4(byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            C3553k.m15397a("The key length in bytes must be 32.");
            throw null;
        }
        this.f53448a = bArr;
        this.f53449b = bArr2;
        this.f53450c = provider;
    }

    /* JADX INFO: renamed from: b */
    public static zg4 m53539b(hm4 hm4Var) throws GeneralSecurityException {
        return new no4(hm4Var.m50393e().m47660c(eh4.m48731a()), hm4Var.mo46288c().m46049c(), on4.m53947c().getProvider());
    }

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            C3582i.m15514a("ciphertext is null");
            return null;
        }
        byte[] bArr3 = this.f53449b;
        int length = bArr.length;
        int length2 = bArr3.length;
        if (length < length2 + 40) {
            C3558d.m15416a("ciphertext too short");
            return null;
        }
        if (!fs4.m49441c(bArr3, bArr)) {
            C3558d.m15416a("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArr4 = new byte[24];
        System.arraycopy(bArr, length2, bArr4, 0, 24);
        int[] iArrM56656e = un4.m56656e(un4.m56655d(this.f53448a), un4.m56655d(bArr4));
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(iArrM56656e.length * 4).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrM56656e);
        SecretKeySpec secretKeySpec = new SecretKeySpec(byteBufferOrder.array(), "ChaCha20");
        byte[] bArr5 = new byte[12];
        System.arraycopy(bArr4, 16, bArr5, 4, 8);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr5);
        Provider provider = this.f53450c;
        byte[] bArr6 = on4.f53984d;
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", provider);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, length2 + 24, (length - length2) - 24);
    }
}
