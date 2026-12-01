package com.baidu.mapauto.auth.org.spongycastle.asn1;

import androidx.recyclerview.widget.C1178w;
import com.baidu.mapauto.auth.C3930a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C3980m extends AbstractC3996r {

    /* JADX INFO: renamed from: c */
    public static final ConcurrentHashMap f20004c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final String f20005a;

    /* JADX INFO: renamed from: b */
    public byte[] f20006b;

    /* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.m$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f20007a;

        /* JADX INFO: renamed from: b */
        public final byte[] f20008b;

        public a(byte[] bArr) {
            this.f20007a = C4020a.m17369b(bArr);
            this.f20008b = bArr;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return C4020a.m17367a(this.f20008b, ((a) obj).f20008b);
            }
            return false;
        }

        public final int hashCode() {
            return this.f20007a;
        }
    }

    public C3980m(byte[] bArr) {
        boolean z10;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z11 = true;
        long j10 = 0;
        BigInteger bigIntegerShiftLeft = null;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            byte b10 = bArr[i10];
            if (j10 <= 72057594037927808L) {
                z10 = z11;
                long j11 = j10 + ((long) (b10 & 127));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        if (j11 < 40) {
                            stringBuffer.append('0');
                        } else if (j11 < 80) {
                            stringBuffer.append('1');
                            j11 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j11 -= 80;
                        }
                        z11 = false;
                    } else {
                        z11 = z10;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j11);
                    j10 = 0;
                } else {
                    j10 = j11 << 7;
                    z11 = z10;
                }
            } else {
                z10 = z11;
                BigInteger bigIntegerOr = (bigIntegerShiftLeft == null ? BigInteger.valueOf(j10) : bigIntegerShiftLeft).or(BigInteger.valueOf(b10 & 127));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        stringBuffer.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z11 = false;
                    } else {
                        z11 = z10;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(bigIntegerOr);
                    j10 = 0;
                    bigIntegerShiftLeft = null;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                    z11 = z10;
                }
            }
        }
        this.f20005a = stringBuffer.toString();
        this.f20006b = C4020a.m17368a(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static C3980m m17333a(InterfaceC3953d interfaceC3953d) {
        if (interfaceC3953d == 0 || (interfaceC3953d instanceof C3980m)) {
            return (C3980m) interfaceC3953d;
        }
        if (interfaceC3953d.mo17312c() instanceof C3980m) {
            return (C3980m) interfaceC3953d.mo17312c();
        }
        if (!(interfaceC3953d instanceof byte[])) {
            C1178w.m6392a(C3930a.m17285a("illegal object in getInstance: "), interfaceC3953d.getClass().getName());
            return null;
        }
        try {
            return (C3980m) AbstractC3996r.m17349a((byte[]) interfaceC3953d);
        } catch (IOException e10) {
            C1178w.m6392a(C3930a.m17285a("failed to construct object identifier from byte[]: "), e10.getMessage());
            return null;
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() throws IOException {
        int length = m17335i().length;
        return C4007u1.m17356a(length) + 1 + length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        return this.f20005a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final synchronized byte[] m17335i() {
        String strSubstring;
        int i10;
        String strSubstring2;
        int i11;
        String strSubstring3;
        try {
            if (this.f20006b == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                String str = this.f20005a;
                int i12 = 46;
                int iIndexOf = str.indexOf(46, 0);
                if (iIndexOf == -1) {
                    strSubstring = str.substring(0);
                    i10 = -1;
                } else {
                    strSubstring = str.substring(0, iIndexOf);
                    i10 = iIndexOf + 1;
                }
                int i13 = Integer.parseInt(strSubstring) * 40;
                if (i10 == -1) {
                    i11 = i10;
                    strSubstring2 = null;
                } else {
                    int iIndexOf2 = str.indexOf(46, i10);
                    if (iIndexOf2 == -1) {
                        strSubstring2 = str.substring(i10);
                        i11 = -1;
                    } else {
                        strSubstring2 = str.substring(i10, iIndexOf2);
                        i11 = iIndexOf2 + 1;
                    }
                }
                if (strSubstring2.length() <= 18) {
                    long j10 = Long.parseLong(strSubstring2) + ((long) i13);
                    byte[] bArr = new byte[9];
                    bArr[8] = (byte) (((int) j10) & 127);
                    int i14 = 8;
                    while (j10 >= 128) {
                        j10 >>= 7;
                        i14--;
                        bArr[i14] = (byte) ((((int) j10) & 127) | 128);
                    }
                    byteArrayOutputStream.write(bArr, i14, 9 - i14);
                } else {
                    m17334a(byteArrayOutputStream, new BigInteger(strSubstring2).add(BigInteger.valueOf(i13)));
                }
                int i15 = i11;
                while (i15 != -1) {
                    if (i15 == -1) {
                        strSubstring3 = null;
                    } else {
                        int iIndexOf3 = str.indexOf(i12, i15);
                        if (iIndexOf3 == -1) {
                            strSubstring3 = str.substring(i15);
                            i15 = -1;
                        } else {
                            String strSubstring4 = str.substring(i15, iIndexOf3);
                            i15 = iIndexOf3 + 1;
                            strSubstring3 = strSubstring4;
                        }
                    }
                    if (strSubstring3.length() <= 18) {
                        long j11 = Long.parseLong(strSubstring3);
                        byte[] bArr2 = new byte[9];
                        bArr2[8] = (byte) (((int) j11) & 127);
                        int i16 = 8;
                        while (j11 >= 128) {
                            j11 >>= 7;
                            i16--;
                            bArr2[i16] = (byte) ((((int) j11) & 127) | 128);
                        }
                        byteArrayOutputStream.write(bArr2, i16, 9 - i16);
                    } else {
                        m17334a(byteArrayOutputStream, new BigInteger(strSubstring3));
                    }
                    i12 = 46;
                }
                this.f20006b = byteArrayOutputStream.toByteArray();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f20006b;
    }

    public final String toString() {
        return this.f20005a;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (abstractC3996r == this) {
            return true;
        }
        if (abstractC3996r instanceof C3980m) {
            return this.f20005a.equals(((C3980m) abstractC3996r).f20005a);
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        byte[] bArrM17335i = m17335i();
        c3989p.mo17342a(6);
        c3989p.m17347b(bArrM17335i.length);
        c3989p.f20020a.write(bArrM17335i);
    }

    /* JADX INFO: renamed from: a */
    public static void m17334a(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i10 = iBitLength - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            bArr[i11] = (byte) ((bigInteger.intValue() & 127) | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i10] = (byte) (bArr[i10] & 127);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }
}
