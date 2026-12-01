package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public final class iu3 {

    /* JADX INFO: renamed from: a */
    public static final Charset f50085a = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: b */
    public static Cipher f50086b = null;

    /* JADX INFO: renamed from: c */
    public static final Object f50087c = new Object();

    /* JADX INFO: renamed from: d */
    public static final Object f50088d = new Object();

    /* JADX INFO: renamed from: c */
    public static final Cipher m50906c() throws NoSuchPaddingException, NoSuchAlgorithmException {
        Cipher cipher;
        synchronized (f50088d) {
            try {
                if (f50086b == null) {
                    f50086b = Cipher.getInstance("AES/CBC/PKCS5Padding");
                }
                cipher = f50086b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cipher;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m50907a(byte[] bArr, String str) throws hu3 {
        byte[] bArrDoFinal;
        int length = bArr.length;
        try {
            byte[] bArrM53071b = mq3.m53071b(str, false);
            int length2 = bArrM53071b.length;
            if (length2 <= 16) {
                throw new hu3();
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(bArrM53071b);
            byteBufferAllocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[length2 - 16];
            byteBufferAllocate.get(bArr2);
            byteBufferAllocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f50087c) {
                m50906c().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                bArrDoFinal = m50906c().doFinal(bArr3);
            }
            return bArrDoFinal;
        } catch (IllegalArgumentException e10) {
            e = e10;
            throw new hu3(e);
        } catch (InvalidAlgorithmParameterException e11) {
            e = e11;
            throw new hu3(e);
        } catch (InvalidKeyException e12) {
            e = e12;
            throw new hu3(e);
        } catch (NoSuchAlgorithmException e13) {
            e = e13;
            throw new hu3(e);
        } catch (BadPaddingException e14) {
            e = e14;
            throw new hu3(e);
        } catch (IllegalBlockSizeException e15) {
            e = e15;
            throw new hu3(e);
        } catch (NoSuchPaddingException e16) {
            e = e16;
            throw new hu3(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m50908b(byte[] bArr, String str) throws hu3 {
        return new String(m50907a(bArr, str), f50085a);
    }
}
