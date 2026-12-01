package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.os */
/* JADX INFO: loaded from: classes4.dex */
public final class C9314os {

    /* JADX INFO: renamed from: a */
    public static final Charset f54030a = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: b */
    public static Cipher f54031b = null;

    /* JADX INFO: renamed from: c */
    public static final Object f54032c = new Object();

    /* JADX INFO: renamed from: d */
    public static final Object f54033d = new Object();

    public C9314os(SecureRandom secureRandom) {
    }

    /* JADX INFO: renamed from: c */
    public static final Cipher m53986c() throws NoSuchPaddingException, NoSuchAlgorithmException {
        Cipher cipher;
        synchronized (f54033d) {
            try {
                if (f54031b == null) {
                    f54031b = Cipher.getInstance("AES/CBC/PKCS5Padding");
                }
                cipher = f54031b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cipher;
    }

    /* JADX INFO: renamed from: a */
    public final String m53987a(byte[] bArr, byte[] bArr2) throws C9277ns {
        byte[] bArrDoFinal;
        byte[] iv;
        int length = bArr.length;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f54032c) {
                m53986c().init(1, secretKeySpec, (SecureRandom) null);
                bArrDoFinal = m53986c().doFinal(bArr2);
                iv = m53986c().getIV();
            }
            int length2 = bArrDoFinal.length + iv.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(iv).put(bArrDoFinal);
            byteBufferAllocate.flip();
            byte[] bArr3 = new byte[length2];
            byteBufferAllocate.get(bArr3);
            return C9536uq.m56671a(bArr3, false);
        } catch (InvalidKeyException e10) {
            throw new C9277ns(this, e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new C9277ns(this, e11);
        } catch (BadPaddingException e12) {
            throw new C9277ns(this, e12);
        } catch (IllegalBlockSizeException e13) {
            throw new C9277ns(this, e13);
        } catch (NoSuchPaddingException e14) {
            throw new C9277ns(this, e14);
        }
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m53988b(byte[] bArr, String str) throws C9277ns {
        byte[] bArrDoFinal;
        int length = bArr.length;
        try {
            byte[] bArrM56672b = C9536uq.m56672b(str, false);
            int length2 = bArrM56672b.length;
            if (length2 <= 16) {
                throw new C9277ns(this);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(bArrM56672b);
            byteBufferAllocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[length2 - 16];
            byteBufferAllocate.get(bArr2);
            byteBufferAllocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f54032c) {
                m53986c().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                bArrDoFinal = m53986c().doFinal(bArr3);
            }
            return bArrDoFinal;
        } catch (IllegalArgumentException e10) {
            throw new C9277ns(this, e10);
        } catch (InvalidAlgorithmParameterException e11) {
            throw new C9277ns(this, e11);
        } catch (InvalidKeyException e12) {
            throw new C9277ns(this, e12);
        } catch (NoSuchAlgorithmException e13) {
            throw new C9277ns(this, e13);
        } catch (BadPaddingException e14) {
            throw new C9277ns(this, e14);
        } catch (IllegalBlockSizeException e15) {
            throw new C9277ns(this, e15);
        } catch (NoSuchPaddingException e16) {
            throw new C9277ns(this, e16);
        }
    }
}
