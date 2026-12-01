package p631t2;

import com.baidu.p055ar.C2968b0;
import com.baidu.p057b.p059b.C3541g;
import com.google.gson.C10590a;
import com.qix.library.command.CommandCode;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kg.AbstractC15357e0;
import ng.C16471b;
import ng.C16475f;
import ng.C16478i;
import ng.C16479j;
import p614rp.C18248r0;

/* JADX INFO: renamed from: t2.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18615i0 {

    /* JADX INFO: renamed from: d */
    public static final char[] f94452d = {'\r', '\n'};

    /* JADX INFO: renamed from: e */
    public static final char[] f94453e = {'\n'};

    /* JADX INFO: renamed from: f */
    public static final AbstractC15357e0<Charset> f94454f = AbstractC15357e0.m79444D(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: a */
    public byte[] f94455a;

    /* JADX INFO: renamed from: b */
    public int f94456b;

    /* JADX INFO: renamed from: c */
    public int f94457c;

    public C18615i0(int i10) {
        this.f94455a = new byte[i10];
        this.f94457c = i10;
    }

    /* JADX INFO: renamed from: c */
    public static int m90082c(int i10, int i11, int i12, int i13) {
        byte b10 = (byte) i12;
        return C16475f.m82786i((byte) 0, C16478i.m82803a(((i10 & 7) << 2) | ((i11 & 48) >> 4)), C16478i.m82803a(((((byte) i11) & 15) << 4) | ((b10 & 60) >> 2)), C16478i.m82803a(((b10 & 3) << 6) | (((byte) i13) & 63)));
    }

    /* JADX INFO: renamed from: h */
    public static int m90083h(Charset charset) {
        C18598a.m90013b(f94454f.contains(charset), "Unsupported charset: " + charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m90084i(byte b10) {
        return (b10 & CommandCode.COMMAND_REQ_UPDATE) == 128;
    }

    /* JADX INFO: renamed from: A */
    public short m90085A() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        int i12 = bArr[i10] & 255;
        this.f94456b = i10 + 2;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    /* JADX INFO: renamed from: B */
    public long m90086B() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f94456b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f94456b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        this.f94456b = i10 + 4;
        return ((((long) bArr[i13]) & 255) << 24) | j12;
    }

    /* JADX INFO: renamed from: C */
    public int m90087C() {
        int iM90136y = m90136y();
        if (iM90136y >= 0) {
            return iM90136y;
        }
        C10590a.m61652a("Top bit not zero: ", iM90136y);
        return 0;
    }

    /* JADX INFO: renamed from: D */
    public int m90088D() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        int i12 = bArr[i10] & 255;
        this.f94456b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    /* JADX INFO: renamed from: E */
    public long m90089E() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.f94456b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.f94456b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.f94456b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.f94456b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.f94456b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.f94456b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.f94456b = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    /* JADX INFO: renamed from: F */
    public String m90090F() {
        return m90130s((char) 0);
    }

    /* JADX INFO: renamed from: G */
    public String m90091G(int i10) {
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f94456b;
        int i12 = (i11 + i10) - 1;
        String strM90362G = C18643w0.m90362G(this.f94455a, i11, (i12 >= this.f94457c || this.f94455a[i12] != 0) ? i10 : i10 - 1);
        this.f94456b += i10;
        return strM90362G;
    }

    /* JADX INFO: renamed from: H */
    public short m90092H() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f94456b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    /* JADX INFO: renamed from: I */
    public String m90093I(int i10) {
        return m90094J(i10, StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: J */
    public String m90094J(int i10, Charset charset) {
        String str = new String(this.f94455a, this.f94456b, i10, charset);
        this.f94456b += i10;
        return str;
    }

    /* JADX INFO: renamed from: K */
    public int m90095K() {
        return (m90096L() << 21) | (m90096L() << 14) | (m90096L() << 7) | m90096L();
    }

    /* JADX INFO: renamed from: L */
    public int m90096L() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        this.f94456b = i10 + 1;
        return bArr[i10] & 255;
    }

    /* JADX INFO: renamed from: M */
    public int m90097M() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f94456b = i10 + 2;
        int i13 = (bArr[i11] & 255) | i12;
        this.f94456b = i10 + 4;
        return i13;
    }

    /* JADX INFO: renamed from: N */
    public long m90098N() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i12 = i10 + 2;
        this.f94456b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i13 = i10 + 3;
        this.f94456b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        this.f94456b = i10 + 4;
        return (((long) bArr[i13]) & 255) | j12;
    }

    /* JADX INFO: renamed from: O */
    public int m90099O() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        int i12 = (bArr[i10] & 255) << 16;
        int i13 = i10 + 2;
        this.f94456b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f94456b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    /* JADX INFO: renamed from: P */
    public int m90100P() {
        int iM90132u = m90132u();
        if (iM90132u >= 0) {
            return iM90132u;
        }
        C10590a.m61652a("Top bit not zero: ", iM90132u);
        return 0;
    }

    /* JADX INFO: renamed from: Q */
    public int m90101Q() {
        return C16475f.m82782e(m90102R());
    }

    /* JADX INFO: renamed from: R */
    public long m90102R() {
        long j10 = 0;
        for (int i10 = 0; i10 < 9; i10++) {
            if (this.f94456b == this.f94457c) {
                C18248r0.m88772a("Attempting to read a byte over the limit.");
                return 0L;
            }
            long jM90096L = m90096L();
            j10 |= (127 & jM90096L) << (i10 * 7);
            if ((jM90096L & 128) == 0) {
                return j10;
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: S */
    public long m90103S() {
        long jM90089E = m90089E();
        if (jM90089E >= 0) {
            return jM90089E;
        }
        throw new IllegalStateException("Top bit not zero: " + jM90089E);
    }

    /* JADX INFO: renamed from: T */
    public int m90104T() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f94456b = i10 + 2;
        return (bArr[i11] & 255) | i12;
    }

    /* JADX INFO: renamed from: U */
    public long m90105U() {
        int i10;
        int i11;
        long j10 = this.f94455a[this.f94456b];
        int i12 = 7;
        while (true) {
            if (i12 >= 0) {
                int i13 = 1 << i12;
                if ((((long) i13) & j10) == 0) {
                    if (i12 < 6) {
                        j10 &= (long) (i13 - 1);
                        i11 = 7 - i12;
                        break;
                    }
                    if (i12 == 7) {
                        i11 = 1;
                        break;
                    }
                } else {
                    i12--;
                }
            }
            i11 = 0;
            break;
        }
        if (i11 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j10);
        }
        for (i10 = 1; i10 < i11; i10++) {
            byte b10 = this.f94455a[this.f94456b + i10];
            if ((b10 & CommandCode.COMMAND_REQ_UPDATE) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j10);
            }
            j10 = (j10 << 6) | ((long) (b10 & 63));
        }
        this.f94456b += i11;
        return j10;
    }

    /* JADX INFO: renamed from: V */
    public Charset m90106V() {
        if (m90111a() >= 3) {
            byte[] bArr = this.f94455a;
            int i10 = this.f94456b;
            if (bArr[i10] == -17 && bArr[i10 + 1] == -69 && bArr[i10 + 2] == -65) {
                this.f94456b = i10 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (m90111a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f94455a;
        int i11 = this.f94456b;
        byte b10 = bArr2[i11];
        if (b10 == -2 && bArr2[i11 + 1] == -1) {
            this.f94456b = i11 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b10 != -1 || bArr2[i11 + 1] != -2) {
            return null;
        }
        this.f94456b = i11 + 2;
        return StandardCharsets.UTF_16LE;
    }

    /* JADX INFO: renamed from: W */
    public void m90107W(int i10) {
        m90109Y(m90113b() < i10 ? new byte[i10] : this.f94455a, i10);
    }

    /* JADX INFO: renamed from: X */
    public void m90108X(byte[] bArr) {
        m90109Y(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: Y */
    public void m90109Y(byte[] bArr, int i10) {
        this.f94455a = bArr;
        this.f94457c = i10;
        this.f94456b = 0;
    }

    /* JADX INFO: renamed from: Z */
    public void m90110Z(int i10) {
        C18598a.m90012a(i10 >= 0 && i10 <= this.f94455a.length);
        this.f94457c = i10;
    }

    /* JADX INFO: renamed from: a */
    public int m90111a() {
        return Math.max(this.f94457c - this.f94456b, 0);
    }

    /* JADX INFO: renamed from: a0 */
    public void m90112a0(int i10) {
        C18598a.m90012a(i10 >= 0 && i10 <= this.f94457c);
        this.f94456b = i10;
    }

    /* JADX INFO: renamed from: b */
    public int m90113b() {
        return this.f94455a.length;
    }

    /* JADX INFO: renamed from: b0 */
    public void m90114b0(int i10) {
        m90112a0(this.f94456b + i10);
    }

    /* JADX INFO: renamed from: c0 */
    public void m90115c0() {
        while ((m90096L() & 128) != 0) {
        }
    }

    /* JADX INFO: renamed from: d */
    public void m90116d(int i10) {
        if (i10 > m90113b()) {
            this.f94455a = Arrays.copyOf(this.f94455a, i10);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m90117d0(Charset charset) {
        if (m90129r(charset, f94452d) == '\r') {
            m90129r(charset, f94453e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093 A[SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final int m90118e(Charset charset) {
        int i10;
        byte[] bArr;
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
            i10 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                C2968b0.m13077a("Unsupported charset: ", charset);
                return 0;
            }
            i10 = 2;
        }
        int i11 = this.f94456b;
        while (true) {
            int i12 = this.f94457c;
            if (i11 >= i12 - (i10 - 1)) {
                return i12;
            }
            if ((!charset.equals(StandardCharsets.UTF_8) && !charset.equals(StandardCharsets.US_ASCII)) || !C18643w0.m90461z0(this.f94455a[i11])) {
                if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                    byte[] bArr2 = this.f94455a;
                    if (bArr2[i11] != 0 || !C18643w0.m90461z0(bArr2[i11 + 1])) {
                        if (charset.equals(StandardCharsets.UTF_16LE)) {
                            bArr = this.f94455a;
                            if (bArr[i11 + 1] != 0 || !C18643w0.m90461z0(bArr[i11])) {
                            }
                        }
                        i11 += i10;
                    }
                } else {
                    if (charset.equals(StandardCharsets.UTF_16LE)) {
                        bArr = this.f94455a;
                        if (bArr[i11 + 1] != 0) {
                            continue;
                        }
                    }
                    i11 += i10;
                }
            }
            return i11;
        }
    }

    /* JADX INFO: renamed from: f */
    public byte[] m90119f() {
        return this.f94455a;
    }

    /* JADX INFO: renamed from: g */
    public int m90120g() {
        return this.f94456b;
    }

    /* JADX INFO: renamed from: j */
    public int m90121j() {
        return this.f94457c;
    }

    /* JADX INFO: renamed from: k */
    public final char m90122k(ByteOrder byteOrder, int i10) {
        ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
        byte[] bArr = this.f94455a;
        if (byteOrder == byteOrder2) {
            int i11 = this.f94456b;
            return C16471b.m82771c(bArr[i11 + i10], bArr[i11 + i10 + 1]);
        }
        int i12 = this.f94456b;
        return C16471b.m82771c(bArr[i12 + i10 + 1], bArr[i12 + i10]);
    }

    /* JADX INFO: renamed from: l */
    public int m90123l(Charset charset) {
        int iM90124m = m90124m(charset);
        if (iM90124m != 0) {
            return C16475f.m82782e(iM90124m >>> 8);
        }
        return 1114112;
    }

    /* JADX INFO: renamed from: m */
    public final int m90124m(Charset charset) {
        int codePoint;
        int iM82804b;
        C18598a.m90013b(f94454f.contains(charset), "Unsupported charset: " + charset);
        if (m90111a() < m90083h(charset)) {
            C3541g.m15357a("position=", this.f94456b, ", limit=", this.f94457c);
            return 0;
        }
        byte b10 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b11 = this.f94455a[this.f94456b];
            if ((b11 & 128) != 0) {
                return 0;
            }
            codePoint = C16478i.m82804b(b11);
        } else if (charset.equals(StandardCharsets.UTF_8)) {
            byte bM90126o = m90126o();
            if (bM90126o == 1) {
                iM82804b = C16478i.m82804b(this.f94455a[this.f94456b]);
            } else if (bM90126o == 2) {
                byte[] bArr = this.f94455a;
                int i10 = this.f94456b;
                iM82804b = m90082c(0, 0, bArr[i10], bArr[i10 + 1]);
            } else if (bM90126o == 3) {
                byte[] bArr2 = this.f94455a;
                int i11 = this.f94456b;
                iM82804b = m90082c(0, bArr2[i11] & 15, bArr2[i11 + 1], bArr2[i11 + 2]);
            } else {
                if (bM90126o != 4) {
                    return 0;
                }
                byte[] bArr3 = this.f94455a;
                int i12 = this.f94456b;
                iM82804b = m90082c(bArr3[i12], bArr3[i12 + 1], bArr3[i12 + 2], bArr3[i12 + 3]);
            }
            b10 = bM90126o;
            codePoint = iM82804b;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cM90122k = m90122k(byteOrder, 0);
            if (!Character.isHighSurrogate(cM90122k) || m90111a() < 4) {
                codePoint = cM90122k;
                b10 = 2;
            } else {
                codePoint = Character.toCodePoint(cM90122k, m90122k(byteOrder, 2));
                b10 = 4;
            }
        }
        return (codePoint << 8) | b10;
    }

    /* JADX INFO: renamed from: n */
    public int m90125n() {
        return this.f94455a[this.f94456b] & 255;
    }

    /* JADX INFO: renamed from: o */
    public final byte m90126o() {
        byte b10 = this.f94455a[this.f94456b];
        if ((b10 & 128) == 0) {
            return (byte) 1;
        }
        if ((b10 & CommandCode.COMMAND_RET_CHATAI) == 192 && m90111a() >= 2 && m90084i(this.f94455a[this.f94456b + 1])) {
            return (byte) 2;
        }
        if ((this.f94455a[this.f94456b] & 240) == 224 && m90111a() >= 3 && m90084i(this.f94455a[this.f94456b + 1]) && m90084i(this.f94455a[this.f94456b + 2])) {
            return (byte) 3;
        }
        return ((this.f94455a[this.f94456b] & 248) == 240 && m90111a() >= 4 && m90084i(this.f94455a[this.f94456b + 1]) && m90084i(this.f94455a[this.f94456b + 2]) && m90084i(this.f94455a[this.f94456b + 3])) ? (byte) 4 : (byte) 0;
    }

    /* JADX INFO: renamed from: p */
    public void m90127p(C18613h0 c18613h0, int i10) {
        m90128q(c18613h0.f94447a, 0, i10);
        c18613h0.m90073p(0);
    }

    /* JADX INFO: renamed from: q */
    public void m90128q(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.f94455a, this.f94456b, bArr, i10, i11);
        this.f94456b += i11;
    }

    /* JADX INFO: renamed from: r */
    public final char m90129r(Charset charset, char[] cArr) {
        int iM90124m;
        if (m90111a() < m90083h(charset) || (iM90124m = m90124m(charset)) == 0) {
            return (char) 0;
        }
        int iM82805a = C16479j.m82805a(iM90124m >>> 8);
        if (Character.isSupplementaryCodePoint(iM82805a)) {
            return (char) 0;
        }
        char cM82769a = C16471b.m82769a(iM82805a);
        if (!C16471b.m82770b(cArr, cM82769a)) {
            return (char) 0;
        }
        this.f94456b += C16475f.m82782e(iM90124m & 255);
        return cM82769a;
    }

    /* JADX INFO: renamed from: s */
    public String m90130s(char c10) {
        if (m90111a() == 0) {
            return null;
        }
        int i10 = this.f94456b;
        while (i10 < this.f94457c && this.f94455a[i10] != c10) {
            i10++;
        }
        byte[] bArr = this.f94455a;
        int i11 = this.f94456b;
        String strM90362G = C18643w0.m90362G(bArr, i11, i10 - i11);
        this.f94456b = i10;
        if (i10 < this.f94457c) {
            this.f94456b = i10 + 1;
        }
        return strM90362G;
    }

    /* JADX INFO: renamed from: t */
    public double m90131t() {
        return Double.longBitsToDouble(m90089E());
    }

    /* JADX INFO: renamed from: u */
    public int m90132u() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f94456b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f94456b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f94456b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    /* JADX INFO: renamed from: v */
    public int m90133v() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        int i12 = ((bArr[i10] & 255) << 24) >> 8;
        int i13 = i10 + 2;
        this.f94456b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f94456b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    /* JADX INFO: renamed from: w */
    public String m90134w() {
        return m90135x(StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: x */
    public String m90135x(Charset charset) {
        C18598a.m90013b(f94454f.contains(charset), "Unsupported charset: " + charset);
        if (m90111a() == 0) {
            return null;
        }
        if (!charset.equals(StandardCharsets.US_ASCII)) {
            m90106V();
        }
        String strM90094J = m90094J(m90118e(charset) - this.f94456b, charset);
        if (this.f94456b == this.f94457c) {
            return strM90094J;
        }
        m90117d0(charset);
        return strM90094J;
    }

    /* JADX INFO: renamed from: y */
    public int m90136y() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f94456b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        int i15 = i10 + 3;
        this.f94456b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f94456b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    /* JADX INFO: renamed from: z */
    public long m90137z() {
        byte[] bArr = this.f94455a;
        int i10 = this.f94456b;
        int i11 = i10 + 1;
        this.f94456b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f94456b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f94456b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        this.f94456b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        this.f94456b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        this.f94456b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        this.f94456b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        this.f94456b = i10 + 8;
        return ((((long) bArr[i17]) & 255) << 56) | j16;
    }

    public C18615i0() {
        this.f94455a = C18643w0.f94552f;
    }

    public C18615i0(byte[] bArr) {
        this.f94455a = bArr;
        this.f94457c = bArr.length;
    }

    public C18615i0(byte[] bArr, int i10) {
        this.f94455a = bArr;
        this.f94457c = i10;
    }
}
