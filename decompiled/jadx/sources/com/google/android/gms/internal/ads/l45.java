package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class l45 {
    /* JADX INFO: renamed from: a */
    public static byte[] m52143a(byte[]... bArr) throws GeneralSecurityException {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= bArr.length) {
                byte[] bArr2 = new byte[i11];
                int i12 = 0;
                for (byte[] bArr3 : bArr) {
                    int length = bArr3.length;
                    System.arraycopy(bArr3, 0, bArr2, i12, length);
                    i12 += length;
                }
                return bArr2;
            }
            int length2 = bArr[i10].length;
            if (i11 > Integer.MAX_VALUE - length2) {
                C3558d.m15416a("exceeded size limit");
                return null;
            }
            i11 += length2;
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m52144b(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        if (bArr.length - 16 < i10) {
            C16412h0.m82600a("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
            return null;
        }
        byte[] bArr3 = new byte[16];
        for (int i13 = 0; i13 < 16; i13++) {
            bArr3[i13] = (byte) (bArr[i13 + i10] ^ bArr2[i13]);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: c */
    public static final void m52145c(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        if (i10 < 0 || byteBuffer2.remaining() < i10 || byteBuffer3.remaining() < i10 || byteBuffer.remaining() < i10) {
            C16412h0.m82600a("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }
}
