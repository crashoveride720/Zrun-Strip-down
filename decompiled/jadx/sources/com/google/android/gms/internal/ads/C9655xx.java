package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.xx */
/* JADX INFO: loaded from: classes4.dex */
public final class C9655xx extends AbstractC9468sx {

    /* JADX INFO: renamed from: c */
    public MessageDigest f59951c;

    @Override // com.google.android.gms.internal.ads.AbstractC9468sx
    /* JADX INFO: renamed from: a */
    public final byte[] mo47980a(String str) {
        byte[] bArr;
        byte[] bArrArray;
        String[] strArrSplit = str.split(" ");
        int length = strArrSplit.length;
        int i10 = 4;
        if (length == 1) {
            int iM57626a = C9618wx.m57626a(strArrSplit[0]);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(iM57626a);
            bArrArray = byteBufferAllocate.array();
        } else {
            if (length < 5) {
                bArr = new byte[length + length];
                for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                    int iM57626a2 = C9618wx.m57626a(strArrSplit[i11]);
                    int i12 = (iM57626a2 >> 16) ^ ((char) iM57626a2);
                    byte b10 = (byte) i12;
                    byte b11 = (byte) (i12 >> 8);
                    int i13 = i11 + i11;
                    bArr[i13] = new byte[]{b10, b11}[0];
                    bArr[i13 + 1] = b11;
                }
            } else {
                bArr = new byte[length];
                for (int i14 = 0; i14 < strArrSplit.length; i14++) {
                    int iM57626a3 = C9618wx.m57626a(strArrSplit[i14]);
                    bArr[i14] = (byte) ((iM57626a3 >> 24) ^ (((iM57626a3 & 255) ^ ((iM57626a3 >> 8) & 255)) ^ ((iM57626a3 >> 16) & 255)));
                }
            }
            bArrArray = bArr;
        }
        this.f59951c = m55908b();
        synchronized (this.f56680b) {
            try {
                MessageDigest messageDigest = this.f59951c;
                if (messageDigest == null) {
                    return new byte[0];
                }
                messageDigest.reset();
                this.f59951c.update(bArrArray);
                byte[] bArrDigest = this.f59951c.digest();
                int length2 = bArrDigest.length;
                if (length2 <= 4) {
                    i10 = length2;
                }
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArrDigest, 0, bArr2, 0, i10);
                return bArr2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
