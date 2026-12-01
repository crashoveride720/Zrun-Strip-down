package com.google.android.gms.internal.ads;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class uk4 implements zg4 {

    /* JADX INFO: renamed from: c */
    public static final byte[] f57986c = new byte[0];

    /* JADX INFO: renamed from: d */
    public static final Set f57987d;

    /* JADX INFO: renamed from: a */
    public final String f57988a;

    /* JADX INFO: renamed from: b */
    public final zg4 f57989b;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f57987d = Collections.unmodifiableSet(hashSet);
    }

    @Deprecated
    public uk4(dx4 dx4Var, zg4 zg4Var) throws GeneralSecurityException {
        if (f57987d.contains(dx4Var.m48424f0())) {
            this.f57988a = dx4Var.m48424f0();
            cx4 cx4VarM48421j0 = dx4.m48421j0(dx4Var);
            cx4VarM48421j0.m47979C(5);
            pi4.m54288b(((dx4) cx4VarM48421j0.m48133v()).m51687e(), li4.m52300a());
            this.f57989b = zg4Var;
            return;
        }
        String strM48424f0 = dx4Var.m48424f0();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM48424f0).length() + 67);
        sb2.append("Unsupported DEK key type: ");
        sb2.append(strM48424f0);
        sb2.append(". Only Tink AEAD key types are supported.");
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.zg4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47182a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i10 = byteBufferWrap.getInt();
            if (i10 <= 0 || i10 > 4096 || i10 > bArr.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr3 = new byte[i10];
            byteBufferWrap.get(bArr3, 0, i10);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            byte[] bArrMo47182a = this.f57989b.mo47182a(bArr3, f57986c);
            String str = this.f57988a;
            c85 c85Var = c85.f45180b;
            return ((zg4) xq4.m57946a().m57949d(br4.m47229a().m47235g(ci4.m47804a(str, c85.m47680F(bArrMo47182a, 0, bArrMo47182a.length), ai4.f42779c, bi4.f44493e, null), eh4.m48731a()), zg4.class)).mo47182a(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e12) {
            e = e12;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
