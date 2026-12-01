package com.baidu.navisdk.util.common;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.z */
/* JADX INFO: loaded from: classes3.dex */
public class C7302z {

    /* JADX INFO: renamed from: e */
    static final byte[] f34851e = {-128, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a */
    private long[] f34852a = new long[4];

    /* JADX INFO: renamed from: b */
    private long[] f34853b = new long[2];

    /* JADX INFO: renamed from: c */
    private byte[] f34854c = new byte[64];

    /* JADX INFO: renamed from: d */
    private byte[] f34855d = new byte[16];

    public C7302z() {
        m38346b();
    }

    /* JADX INFO: renamed from: a */
    private void m38338a(byte[] bArr, int i10) {
        int i11;
        int i12;
        byte[] bArr2 = new byte[64];
        long[] jArr = this.f34853b;
        long j10 = jArr[0];
        int i13 = ((int) (j10 >>> 3)) & 63;
        long j11 = i10 << 3;
        long j12 = j10 + j11;
        jArr[0] = j12;
        if (j12 < j11) {
            jArr[1] = jArr[1] + 1;
        }
        jArr[1] = jArr[1] + ((long) (i10 >>> 29));
        int i14 = 64 - i13;
        if (i10 >= i14) {
            m38339a(this.f34854c, bArr, i13, 0, i14);
            m38347b(this.f34854c);
            i12 = i14;
            while (i12 + 63 < i10) {
                m38339a(bArr2, bArr, 0, i12, 64);
                m38347b(bArr2);
                i12 += 64;
            }
            i11 = 0;
        } else {
            i11 = i13;
            i12 = 0;
        }
        m38339a(this.f34854c, bArr, i11, i12, i10 - i12);
    }

    /* JADX INFO: renamed from: b */
    private void m38347b(byte[] bArr) {
        long[] jArr = this.f34852a;
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long[] jArr2 = new long[16];
        m38341a(jArr2, bArr, 64);
        long jM38334a = m38334a(j10, j11, j12, j13, jArr2[0], 7L, 3614090360L);
        long jM38334a2 = m38334a(j13, jM38334a, j11, j12, jArr2[1], 12L, 3905402710L);
        long jM38334a3 = m38334a(j12, jM38334a2, jM38334a, j11, jArr2[2], 17L, 606105819L);
        long jM38334a4 = m38334a(j11, jM38334a3, jM38334a2, jM38334a, jArr2[3], 22L, 3250441966L);
        long jM38334a5 = m38334a(jM38334a, jM38334a4, jM38334a3, jM38334a2, jArr2[4], 7L, 4118548399L);
        long jM38334a6 = m38334a(jM38334a2, jM38334a5, jM38334a4, jM38334a3, jArr2[5], 12L, 1200080426L);
        long jM38334a7 = m38334a(jM38334a3, jM38334a6, jM38334a5, jM38334a4, jArr2[6], 17L, 2821735955L);
        long jM38334a8 = m38334a(jM38334a4, jM38334a7, jM38334a6, jM38334a5, jArr2[7], 22L, 4249261313L);
        long jM38334a9 = m38334a(jM38334a5, jM38334a8, jM38334a7, jM38334a6, jArr2[8], 7L, 1770035416L);
        long jM38334a10 = m38334a(jM38334a6, jM38334a9, jM38334a8, jM38334a7, jArr2[9], 12L, 2336552879L);
        long jM38334a11 = m38334a(jM38334a7, jM38334a10, jM38334a9, jM38334a8, jArr2[10], 17L, 4294925233L);
        long jM38334a12 = m38334a(jM38334a8, jM38334a11, jM38334a10, jM38334a9, jArr2[11], 22L, 2304563134L);
        long jM38334a13 = m38334a(jM38334a9, jM38334a12, jM38334a11, jM38334a10, jArr2[12], 7L, 1804603682L);
        long jM38334a14 = m38334a(jM38334a10, jM38334a13, jM38334a12, jM38334a11, jArr2[13], 12L, 4254626195L);
        long jM38334a15 = m38334a(jM38334a11, jM38334a14, jM38334a13, jM38334a12, jArr2[14], 17L, 2792965006L);
        long jM38334a16 = m38334a(jM38334a12, jM38334a15, jM38334a14, jM38334a13, jArr2[15], 22L, 1236535329L);
        long jM38343b = m38343b(jM38334a13, jM38334a16, jM38334a15, jM38334a14, jArr2[1], 5L, 4129170786L);
        long jM38343b2 = m38343b(jM38334a14, jM38343b, jM38334a16, jM38334a15, jArr2[6], 9L, 3225465664L);
        long jM38343b3 = m38343b(jM38334a15, jM38343b2, jM38343b, jM38334a16, jArr2[11], 14L, 643717713L);
        long jM38343b4 = m38343b(jM38334a16, jM38343b3, jM38343b2, jM38343b, jArr2[0], 20L, 3921069994L);
        long jM38343b5 = m38343b(jM38343b, jM38343b4, jM38343b3, jM38343b2, jArr2[5], 5L, 3593408605L);
        long jM38343b6 = m38343b(jM38343b2, jM38343b5, jM38343b4, jM38343b3, jArr2[10], 9L, 38016083L);
        long jM38343b7 = m38343b(jM38343b3, jM38343b6, jM38343b5, jM38343b4, jArr2[15], 14L, 3634488961L);
        long jM38343b8 = m38343b(jM38343b4, jM38343b7, jM38343b6, jM38343b5, jArr2[4], 20L, 3889429448L);
        long jM38343b9 = m38343b(jM38343b5, jM38343b8, jM38343b7, jM38343b6, jArr2[9], 5L, 568446438L);
        long jM38343b10 = m38343b(jM38343b6, jM38343b9, jM38343b8, jM38343b7, jArr2[14], 9L, 3275163606L);
        long jM38343b11 = m38343b(jM38343b7, jM38343b10, jM38343b9, jM38343b8, jArr2[3], 14L, 4107603335L);
        long jM38343b12 = m38343b(jM38343b8, jM38343b11, jM38343b10, jM38343b9, jArr2[8], 20L, 1163531501L);
        long jM38343b13 = m38343b(jM38343b9, jM38343b12, jM38343b11, jM38343b10, jArr2[13], 5L, 2850285829L);
        long jM38343b14 = m38343b(jM38343b10, jM38343b13, jM38343b12, jM38343b11, jArr2[2], 9L, 4243563512L);
        long jM38343b15 = m38343b(jM38343b11, jM38343b14, jM38343b13, jM38343b12, jArr2[7], 14L, 1735328473L);
        long jM38343b16 = m38343b(jM38343b12, jM38343b15, jM38343b14, jM38343b13, jArr2[12], 20L, 2368359562L);
        long jM38349c = m38349c(jM38343b13, jM38343b16, jM38343b15, jM38343b14, jArr2[5], 4L, 4294588738L);
        long jM38349c2 = m38349c(jM38343b14, jM38349c, jM38343b16, jM38343b15, jArr2[8], 11L, 2272392833L);
        long jM38349c3 = m38349c(jM38343b15, jM38349c2, jM38349c, jM38343b16, jArr2[11], 16L, 1839030562L);
        long jM38349c4 = m38349c(jM38343b16, jM38349c3, jM38349c2, jM38349c, jArr2[14], 23L, 4259657740L);
        long jM38349c5 = m38349c(jM38349c, jM38349c4, jM38349c3, jM38349c2, jArr2[1], 4L, 2763975236L);
        long jM38349c6 = m38349c(jM38349c2, jM38349c5, jM38349c4, jM38349c3, jArr2[4], 11L, 1272893353L);
        long jM38349c7 = m38349c(jM38349c3, jM38349c6, jM38349c5, jM38349c4, jArr2[7], 16L, 4139469664L);
        long jM38349c8 = m38349c(jM38349c4, jM38349c7, jM38349c6, jM38349c5, jArr2[10], 23L, 3200236656L);
        long jM38349c9 = m38349c(jM38349c5, jM38349c8, jM38349c7, jM38349c6, jArr2[13], 4L, 681279174L);
        long jM38349c10 = m38349c(jM38349c6, jM38349c9, jM38349c8, jM38349c7, jArr2[0], 11L, 3936430074L);
        long jM38349c11 = m38349c(jM38349c7, jM38349c10, jM38349c9, jM38349c8, jArr2[3], 16L, 3572445317L);
        long jM38349c12 = m38349c(jM38349c8, jM38349c11, jM38349c10, jM38349c9, jArr2[6], 23L, 76029189L);
        long jM38349c13 = m38349c(jM38349c9, jM38349c12, jM38349c11, jM38349c10, jArr2[9], 4L, 3654602809L);
        long jM38349c14 = m38349c(jM38349c10, jM38349c13, jM38349c12, jM38349c11, jArr2[12], 11L, 3873151461L);
        long jM38349c15 = m38349c(jM38349c11, jM38349c14, jM38349c13, jM38349c12, jArr2[15], 16L, 530742520L);
        long jM38349c16 = m38349c(jM38349c12, jM38349c15, jM38349c14, jM38349c13, jArr2[2], 23L, 3299628645L);
        long jM38352d = m38352d(jM38349c13, jM38349c16, jM38349c15, jM38349c14, jArr2[0], 6L, 4096336452L);
        long jM38352d2 = m38352d(jM38349c14, jM38352d, jM38349c16, jM38349c15, jArr2[7], 10L, 1126891415L);
        long jM38352d3 = m38352d(jM38349c15, jM38352d2, jM38352d, jM38349c16, jArr2[14], 15L, 2878612391L);
        long jM38352d4 = m38352d(jM38349c16, jM38352d3, jM38352d2, jM38352d, jArr2[5], 21L, 4237533241L);
        long jM38352d5 = m38352d(jM38352d, jM38352d4, jM38352d3, jM38352d2, jArr2[12], 6L, 1700485571L);
        long jM38352d6 = m38352d(jM38352d2, jM38352d5, jM38352d4, jM38352d3, jArr2[3], 10L, 2399980690L);
        long jM38352d7 = m38352d(jM38352d3, jM38352d6, jM38352d5, jM38352d4, jArr2[10], 15L, 4293915773L);
        long jM38352d8 = m38352d(jM38352d4, jM38352d7, jM38352d6, jM38352d5, jArr2[1], 21L, 2240044497L);
        long jM38352d9 = m38352d(jM38352d5, jM38352d8, jM38352d7, jM38352d6, jArr2[8], 6L, 1873313359L);
        long jM38352d10 = m38352d(jM38352d6, jM38352d9, jM38352d8, jM38352d7, jArr2[15], 10L, 4264355552L);
        long jM38352d11 = m38352d(jM38352d7, jM38352d10, jM38352d9, jM38352d8, jArr2[6], 15L, 2734768916L);
        long jM38352d12 = m38352d(jM38352d8, jM38352d11, jM38352d10, jM38352d9, jArr2[13], 21L, 1309151649L);
        long jM38352d13 = m38352d(jM38352d9, jM38352d12, jM38352d11, jM38352d10, jArr2[4], 6L, 4149444226L);
        long jM38352d14 = m38352d(jM38352d10, jM38352d13, jM38352d12, jM38352d11, jArr2[11], 10L, 3174756917L);
        long jM38352d15 = m38352d(jM38352d11, jM38352d14, jM38352d13, jM38352d12, jArr2[2], 15L, 718787259L);
        long jM38352d16 = m38352d(jM38352d12, jM38352d15, jM38352d14, jM38352d13, jArr2[9], 21L, 3951481745L);
        long[] jArr3 = this.f34852a;
        jArr3[0] = jArr3[0] + jM38352d13;
        jArr3[1] = jArr3[1] + jM38352d16;
        jArr3[2] = jArr3[2] + jM38352d15;
        jArr3[3] = jArr3[3] + jM38352d14;
    }

    /* JADX INFO: renamed from: c */
    public static String m38350c(byte b10) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        return new String(new char[]{cArr[(b10 >>> 4) & 15], cArr[b10 & 15]});
    }

    /* JADX INFO: renamed from: d */
    private long m38352d(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        int iM38351d = (int) (j10 + m38351d(j11, j12, j13) + j14 + j16);
        return ((long) ((iM38351d >>> ((int) (32 - j15))) | (iM38351d << ((int) j15)))) + j11;
    }

    /* JADX INFO: renamed from: d */
    private long m38351d(long j10, long j11, long j12) {
        return (j10 | (~j12)) ^ j11;
    }

    /* JADX INFO: renamed from: c */
    private long m38349c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        int iM38348c = (int) (j10 + m38348c(j11, j12, j13) + j14 + j16);
        return ((long) ((iM38348c >>> ((int) (32 - j15))) | (iM38348c << ((int) j15)))) + j11;
    }

    /* JADX INFO: renamed from: c */
    private long m38348c(long j10, long j11, long j12) {
        return (j10 ^ j11) ^ j12;
    }

    /* JADX INFO: renamed from: a */
    private long m38333a(long j10, long j11, long j12) {
        return ((~j10) & j12) | (j11 & j10);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m38353a(byte[] bArr) {
        m38346b();
        m38338a(bArr, bArr.length);
        m38337a();
        return this.f34855d;
    }

    /* JADX INFO: renamed from: a */
    private long m38334a(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        int iM38333a = (int) (j10 + m38333a(j11, j12, j13) + j14 + j16);
        return ((long) ((iM38333a >>> ((int) (32 - j15))) | (iM38333a << ((int) j15)))) + j11;
    }

    /* JADX INFO: renamed from: a */
    public static long m38332a(byte b10) {
        return b10 < 0 ? b10 & 255 : b10;
    }

    /* JADX INFO: renamed from: a */
    private void m38337a() {
        byte[] bArr = new byte[8];
        m38340a(bArr, this.f34853b, 8);
        int i10 = ((int) (this.f34853b[0] >>> 3)) & 63;
        m38338a(f34851e, i10 < 56 ? 56 - i10 : 120 - i10);
        m38338a(bArr, 8);
        m38340a(this.f34855d, this.f34852a, 16);
    }

    /* JADX INFO: renamed from: a */
    private void m38339a(byte[] bArr, byte[] bArr2, int i10, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[i10 + i13] = bArr2[i11 + i13];
        }
    }

    /* JADX INFO: renamed from: a */
    private void m38340a(byte[] bArr, long[] jArr, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12 += 4) {
            long j10 = jArr[i11];
            bArr[i12] = (byte) (j10 & 255);
            bArr[i12 + 1] = (byte) ((j10 >>> 8) & 255);
            bArr[i12 + 2] = (byte) ((j10 >>> 16) & 255);
            bArr[i12 + 3] = (byte) ((j10 >>> 24) & 255);
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m38341a(long[] jArr, byte[] bArr, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12 += 4) {
            jArr[i11] = m38332a(bArr[i12]) | (m38332a(bArr[i12 + 1]) << 8) | (m38332a(bArr[i12 + 2]) << 16) | (m38332a(bArr[i12 + 3]) << 24);
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m38336a(String str, String str2) {
        byte[] bytes;
        try {
            bytes = str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        byte[] bArrM38353a = new C7302z().m38353a(bytes);
        String str3 = "";
        for (int i10 = 0; i10 < 16; i10++) {
            str3 = str3 + m38344b(bArrM38353a[i10]);
        }
        return str3;
    }

    /* JADX INFO: renamed from: a */
    public static String m38335a(String str) {
        MessageDigest messageDigest;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        if (messageDigest == null) {
            return "";
        }
        messageDigest.update(bytes);
        try {
            byte[] bArrDigest = messageDigest.digest();
            String str2 = "";
            for (byte b10 : bArrDigest) {
                str2 = str2 + m38350c(b10);
            }
            return str2;
        } catch (Exception unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    private void m38346b() {
        long[] jArr = this.f34853b;
        jArr[0] = 0;
        jArr[1] = 0;
        long[] jArr2 = this.f34852a;
        jArr2[0] = 1732584193;
        jArr2[1] = 4023233417L;
        jArr2[2] = 2562383102L;
        jArr2[3] = 271733878;
    }

    /* JADX INFO: renamed from: b */
    private long m38343b(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        int iM38342b = (int) (j10 + m38342b(j11, j12, j13) + j14 + j16);
        return ((long) ((iM38342b >>> ((int) (32 - j15))) | (iM38342b << ((int) j15)))) + j11;
    }

    /* JADX INFO: renamed from: b */
    private long m38342b(long j10, long j11, long j12) {
        return (j10 & j12) | (j11 & (~j12));
    }

    /* JADX INFO: renamed from: b */
    public static String m38344b(byte b10) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        return new String(new char[]{cArr[(b10 >>> 4) & 15], cArr[b10 & 15]});
    }

    /* JADX INFO: renamed from: b */
    public static String m38345b(String str) {
        return m38336a(str, "ISO8859_1");
    }
}
