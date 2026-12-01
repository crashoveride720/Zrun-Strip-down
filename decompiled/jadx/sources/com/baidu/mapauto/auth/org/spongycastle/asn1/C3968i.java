package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import com.baidu.p055ar.C2923a0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.internal.http2.C16892b;
import p490n6.C16412h0;
import p627sp.C18539m;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C3968i extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final int f19991a;

    /* JADX INFO: renamed from: b */
    public final boolean f19992b;

    /* JADX INFO: renamed from: c */
    public final byte[][] f19993c;

    public C3968i(InputStream inputStream, int i10, boolean z10) {
        super(inputStream);
        this.f19991a = i10;
        this.f19992b = z10;
        this.f19993c = new byte[11][];
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:70:0x0101  */
    /* JADX INFO: renamed from: a */
    public static AbstractC3996r m17323a(int i10, C3988o1 c3988o1, byte[][] bArr) throws IOException {
        byte[] bArrM17340c;
        int i11;
        byte[] bArrM17340c2;
        byte b10;
        byte[] bArrM17340c3;
        int i12 = 0;
        if (i10 == 10) {
            int i13 = c3988o1.f20019d;
            if (i13 < bArr.length) {
                bArrM17340c = bArr[i13];
                if (bArrM17340c == null) {
                    bArrM17340c = new byte[i13];
                    bArr[i13] = bArrM17340c;
                }
                int length = bArrM17340c.length;
                int i14 = 0;
                while (i14 < length) {
                    int i15 = c3988o1.read(bArrM17340c, i14, length - i14);
                    if (i15 < 0) {
                        break;
                    }
                    i14 += i15;
                }
            } else {
                bArrM17340c = c3988o1.m17340c();
            }
            if (bArrM17340c.length > 1) {
                return new C3959f(bArrM17340c);
            }
            if (bArrM17340c.length == 0) {
                C16412h0.m82600a("ENUMERATED has zero length");
                return null;
            }
            int i16 = bArrM17340c[0] & 255;
            C3959f[] c3959fArr = C3959f.f19982b;
            if (i16 >= 12) {
                return new C3959f(C4020a.m17368a(bArrM17340c));
            }
            C3959f c3959f = c3959fArr[i16];
            if (c3959f != null) {
                return c3959f;
            }
            C3959f c3959f2 = new C3959f(C4020a.m17368a(bArrM17340c));
            c3959fArr[i16] = c3959f2;
            return c3959f2;
        }
        if (i10 == 12) {
            return new C3961f1(c3988o1.m17340c());
        }
        if (i10 == 30) {
            int i17 = c3988o1.f20019d / 2;
            char[] cArr = new char[i17];
            while (i12 < i17) {
                int i18 = c3988o1.read();
                if (i18 < 0 || (i11 = c3988o1.read()) < 0) {
                    break;
                }
                cArr[i12] = (char) ((i18 << 8) | (i11 & 255));
                i12++;
            }
            return new C3978l0(cArr);
        }
        switch (i10) {
            case 1:
                int i19 = c3988o1.f20019d;
                if (i19 < bArr.length) {
                    bArrM17340c2 = bArr[i19];
                    if (bArrM17340c2 == null) {
                        bArrM17340c2 = new byte[i19];
                        bArr[i19] = bArrM17340c2;
                    }
                    int length2 = bArrM17340c2.length;
                    int i20 = 0;
                    while (i20 < length2) {
                        int i21 = c3988o1.read(bArrM17340c2, i20, length2 - i20);
                        if (i21 >= 0) {
                            i20 += i21;
                        }
                    }
                } else {
                    bArrM17340c2 = c3988o1.m17340c();
                }
                byte[] bArr2 = C3950c.f19972b;
                if (bArrM17340c2.length != 1) {
                    C16412h0.m82600a("BOOLEAN value should have 1 byte in it");
                    return null;
                }
                byte b11 = bArrM17340c2[0];
                if (b11 == 0) {
                    return C3950c.f19974d;
                }
                return (b11 & 255) == 255 ? C3950c.f19975e : new C3950c(bArrM17340c2);
            case 2:
                return new C3971j(c3988o1.m17340c());
            case 3:
                int i22 = c3988o1.f20019d;
                if (i22 < 1) {
                    C16412h0.m82600a("truncated BIT STRING detected");
                    return null;
                }
                int i23 = c3988o1.read();
                int i24 = i22 - 1;
                byte[] bArr3 = new byte[i24];
                if (i24 != 0) {
                    while (i12 < i24) {
                        int i25 = c3988o1.read(bArr3, i12, i24 - i12);
                        if (i25 >= 0) {
                            i12 += i25;
                        } else {
                            if (i12 == i24) {
                                throw new EOFException("EOF encountered in middle of BIT STRING");
                            }
                            if (i23 > 0 && i23 < 8) {
                                b10 = bArr3[i22 - 2];
                                if (b10 != ((byte) ((255 << i23) & b10))) {
                                    return new C3973j1(bArr3, i23);
                                }
                            }
                        }
                    }
                    if (i12 == i24) {
                        throw new EOFException("EOF encountered in middle of BIT STRING");
                    }
                    if (i23 > 0) {
                        b10 = bArr3[i22 - 2];
                        if (b10 != ((byte) ((255 << i23) & b10))) {
                            return new C3973j1(bArr3, i23);
                        }
                    }
                }
                return new C3981m0(bArr3, i23);
            case 4:
                return new C4009v0(c3988o1.m17340c());
            case 5:
                return C4003t0.f20038a;
            case 6:
                int i26 = c3988o1.f20019d;
                if (i26 < bArr.length) {
                    bArrM17340c3 = bArr[i26];
                    if (bArrM17340c3 == null) {
                        bArrM17340c3 = new byte[i26];
                        bArr[i26] = bArrM17340c3;
                    }
                    int length3 = bArrM17340c3.length;
                    while (i12 < length3) {
                        int i27 = c3988o1.read(bArrM17340c3, i12, length3 - i12);
                        if (i27 >= 0) {
                            i12 += i27;
                        }
                    }
                } else {
                    bArrM17340c3 = c3988o1.m17340c();
                }
                C3980m c3980m = (C3980m) C3980m.f20004c.get(new C3980m.a(bArrM17340c3));
                return c3980m == null ? new C3980m(bArrM17340c3) : c3980m;
            default:
                switch (i10) {
                    case 18:
                        return new C4006u0(c3988o1.m17340c());
                    case 19:
                        return new C4017y0(c3988o1.m17340c());
                    case 20:
                        return new C3955d1(c3988o1.m17340c());
                    case 21:
                        return new C3967h1(c3988o1.m17340c());
                    case 22:
                        return new C4000s0(c3988o1.m17340c());
                    case 23:
                        return new C4012x(c3988o1.m17340c());
                    case 24:
                        return new C3965h(c3988o1.m17340c());
                    case 25:
                        return new C3997r0(c3988o1.m17340c());
                    case 26:
                        return new C3970i1(c3988o1.m17340c());
                    case 27:
                        return new C3994q0(c3988o1.m17340c());
                    case 28:
                        return new C3964g1(c3988o1.m17340c());
                    default:
                        C16892b.m84294a("unknown tag ", i10, " encountered");
                        return null;
                }
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m17324b(int i10, InputStream inputStream) throws IOException {
        int i11 = i10 & 31;
        if (i11 != 31) {
            return i11;
        }
        int i12 = inputStream.read();
        if ((i12 & 127) == 0) {
            C2923a0.m12816a("corrupted stream - invalid high tag number found");
            return 0;
        }
        int i13 = 0;
        while (i12 >= 0 && (i12 & 128) != 0) {
            i13 = ((i12 & 127) | i13) << 7;
            i12 = inputStream.read();
        }
        if (i12 >= 0) {
            return (i12 & 127) | i13;
        }
        throw new EOFException("EOF found inside tag value.");
    }

    public C3968i(int i10, InputStream inputStream) {
        this(inputStream, i10, false);
    }

    public C3968i(byte[] bArr) {
        this(bArr.length, new ByteArrayInputStream(bArr));
    }

    public C3968i(byte[] bArr, int i10) {
        this(new ByteArrayInputStream(bArr), bArr.length, true);
    }

    /* JADX INFO: renamed from: a */
    public static C3956e m17322a(C3988o1 c3988o1) throws IOException {
        C3968i c3968i = new C3968i(c3988o1, C4007u1.m17357a(c3988o1), false);
        C3956e c3956e = new C3956e();
        while (true) {
            AbstractC3996r abstractC3996rM17325a = c3968i.m17325a();
            if (abstractC3996rM17325a == null) {
                return c3956e;
            }
            c3956e.f19980a.addElement(abstractC3996rM17325a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC3996r m17326a(int i10, int i11, int i12) throws IOException {
        boolean z10 = (i10 & 32) != 0;
        C3988o1 c3988o1 = new C3988o1(i12, this);
        if ((i10 & 64) != 0) {
            return new C3975k0(z10, i11, c3988o1.m17340c());
        }
        if ((i10 & 128) != 0) {
            return new C4008v(C4007u1.m17357a(c3988o1), c3988o1).m17360a(z10, i11);
        }
        if (!z10) {
            return m17323a(i11, c3988o1, this.f19993c);
        }
        if (i11 == 4) {
            C3956e c3956eM17322a = m17322a(c3988o1);
            int size = c3956eM17322a.f19980a.size();
            AbstractC3983n[] abstractC3983nArr = new AbstractC3983n[size];
            for (int i13 = 0; i13 != size; i13++) {
                abstractC3983nArr[i13] = (AbstractC3983n) c3956eM17322a.m17320a(i13);
            }
            return new C3948b0(abstractC3983nArr);
        }
        if (i11 == 8) {
            return new C3984n0(m17322a(c3988o1));
        }
        if (i11 == 16) {
            if (this.f19992b) {
                return new C4001s1(c3988o1.m17340c());
            }
            C3956e c3956eM17322a2 = m17322a(c3988o1);
            return c3956eM17322a2.f19980a.size() < 1 ? C3990p0.f20022a : new C3979l1(c3956eM17322a2);
        }
        if (i11 != 17) {
            C16892b.m84294a("unknown tag ", i11, " encountered");
            return null;
        }
        C3956e c3956eM17322a3 = m17322a(c3988o1);
        C4019z0 c4019z0 = C3990p0.f20022a;
        return c3956eM17322a3.f19980a.size() < 1 ? C3990p0.f20023b : new C3982m1(c3956eM17322a3);
    }

    /* JADX INFO: renamed from: a */
    public static int m17321a(int i10, InputStream inputStream) throws IOException {
        String str;
        int i11 = inputStream.read();
        if (i11 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (i11 == 128) {
            return -1;
        }
        if (i11 <= 127) {
            return i11;
        }
        int i12 = i11 & 127;
        if (i12 > 4) {
            C18539m.m89902a("DER length more than 4 bytes: ", i12);
            return 0;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = inputStream.read();
            if (i15 < 0) {
                throw new EOFException("EOF found reading length");
            }
            i13 = (i13 << 8) + i15;
        }
        if (i13 < 0) {
            str = "corrupted stream - negative length found";
        } else {
            if (i13 < i10) {
                return i13;
            }
            str = "corrupted stream - out of bounds length found";
        }
        C2923a0.m12816a(str);
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC3996r m17325a() throws IOException {
        int i10 = read();
        if (i10 <= 0) {
            if (i10 != 0) {
                return null;
            }
            C2923a0.m12816a("unexpected end-of-contents marker");
            return null;
        }
        int iM17324b = m17324b(i10, this);
        boolean z10 = (i10 & 32) != 0;
        int iM17321a = m17321a(this.f19991a, this);
        if (iM17321a >= 0) {
            try {
                return m17326a(i10, iM17324b, iM17321a);
            } catch (IllegalArgumentException e10) {
                throw new C3962g("corrupted stream detected", e10);
            }
        }
        if (z10) {
            C4008v c4008v = new C4008v(this.f19991a, new C3995q1(this.f19991a, this));
            if ((i10 & 64) != 0) {
                return new C4016y(iM17324b, c4008v.m17361b());
            }
            if ((i10 & 128) != 0) {
                return c4008v.m17360a(true, iM17324b);
            }
            if (iM17324b != 4) {
                if (iM17324b == 8) {
                    try {
                        return new C3984n0(c4008v.m17361b());
                    } catch (IllegalArgumentException e11) {
                        throw new C3962g(e11.getMessage(), e11);
                    }
                }
                if (iM17324b == 16) {
                    return new C3954d0(c4008v.m17361b());
                }
                if (iM17324b == 17) {
                    return new C3960f0(c4008v.m17361b());
                }
                C2923a0.m12816a("unknown BER object encountered");
                return null;
            }
            C3972j0 c3972j0 = new C3972j0(c4008v);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i11 = c3972j0.read(bArr, 0, 4096);
                if (i11 < 0) {
                    return new C3948b0(byteArrayOutputStream.toByteArray());
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } else {
            C2923a0.m12816a("indefinite-length primitive encoding encountered");
            return null;
        }
    }
}
