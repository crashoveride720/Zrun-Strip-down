package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p061a.C3553k;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class wn4 {

    /* JADX INFO: renamed from: a */
    public int[] f59186a;

    /* JADX INFO: renamed from: b */
    public final int f59187b;

    public wn4(byte[] bArr, int i10) throws InvalidKeyException {
        if (bArr.length != 32) {
            C3553k.m15397a("The key length in bytes must be 32.");
            throw null;
        }
        this.f59186a = un4.m56655d(bArr);
        this.f59187b = i10;
    }

    /* JADX INFO: renamed from: a */
    public abstract int[] mo57046a(int[] iArr, int i10);

    /* JADX INFO: renamed from: b */
    public abstract int mo57047b();

    /* JADX INFO: renamed from: c */
    public final byte[] m57487c(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        if (bArr.length != mo57047b()) {
            int iMo57047b = mo57047b();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iMo57047b).length() + 36);
            sb2.append("The nonce length (in bytes) must be ");
            sb2.append(iMo57047b);
            throw new GeneralSecurityException(sb2.toString());
        }
        int iRemaining = byteBuffer.remaining();
        int i10 = iRemaining / 64;
        for (int i11 = 0; i11 < i10 + 1; i11++) {
            ByteBuffer byteBufferM57488d = m57488d(bArr, this.f59187b + i11);
            if (i11 == i10) {
                l45.m52145c(byteBufferAllocate, byteBuffer, byteBufferM57488d, iRemaining % 64);
            } else {
                l45.m52145c(byteBufferAllocate, byteBuffer, byteBufferM57488d, 64);
            }
        }
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: d */
    public final ByteBuffer m57488d(byte[] bArr, int i10) {
        int[] iArrMo57046a = mo57046a(un4.m56655d(bArr), i10);
        int[] iArr = (int[]) iArrMo57046a.clone();
        un4.m56653b(iArr);
        for (int i11 = 0; i11 < 16; i11++) {
            iArrMo57046a[i11] = iArrMo57046a[i11] + iArr[i11];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrMo57046a, 0, 16);
        return byteBufferOrder;
    }
}
