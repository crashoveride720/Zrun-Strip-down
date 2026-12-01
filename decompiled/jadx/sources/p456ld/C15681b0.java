package p456ld;

import com.qix.library.command.CommandCode;
import java.nio.charset.Charset;
import java.util.Arrays;
import p416jg.C14882e;
import p679vb.C19320y;

/* JADX INFO: renamed from: ld.b0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15681b0 {

    /* JADX INFO: renamed from: a */
    public byte[] f83771a;

    /* JADX INFO: renamed from: b */
    public int f83772b;

    /* JADX INFO: renamed from: c */
    public int f83773c;

    public C15681b0(int i10) {
        this.f83771a = new byte[i10];
        this.f83773c = i10;
    }

    /* JADX INFO: renamed from: A */
    public String m80419A(int i10) {
        return m80420B(i10, C14882e.f81050c);
    }

    /* JADX INFO: renamed from: B */
    public String m80420B(int i10, Charset charset) {
        String str = new String(this.f83771a, this.f83772b, i10, charset);
        this.f83772b += i10;
        return str;
    }

    /* JADX INFO: renamed from: C */
    public int m80421C() {
        return (m80422D() << 21) | (m80422D() << 14) | (m80422D() << 7) | m80422D();
    }

    /* JADX INFO: renamed from: D */
    public int m80422D() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        this.f83772b = i10 + 1;
        return bArr[i10] & 255;
    }

    /* JADX INFO: renamed from: E */
    public int m80423E() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f83772b = i10 + 2;
        int i13 = (bArr[i11] & 255) | i12;
        this.f83772b = i10 + 4;
        return i13;
    }

    /* JADX INFO: renamed from: F */
    public long m80424F() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i12 = i10 + 2;
        this.f83772b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i13 = i10 + 3;
        this.f83772b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        this.f83772b = i10 + 4;
        return (((long) bArr[i13]) & 255) | j12;
    }

    /* JADX INFO: renamed from: G */
    public int m80425G() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        int i12 = (bArr[i10] & 255) << 16;
        int i13 = i10 + 2;
        this.f83772b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f83772b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    /* JADX INFO: renamed from: H */
    public int m80426H() {
        int iM80449n = m80449n();
        if (iM80449n >= 0) {
            return iM80449n;
        }
        C19320y.m93367a(29, "Top bit not zero: ", iM80449n);
        return 0;
    }

    /* JADX INFO: renamed from: I */
    public long m80427I() {
        long jM80458w = m80458w();
        if (jM80458w >= 0) {
            return jM80458w;
        }
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("Top bit not zero: ");
        sb2.append(jM80458w);
        throw new IllegalStateException(sb2.toString());
    }

    /* JADX INFO: renamed from: J */
    public int m80428J() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f83772b = i10 + 2;
        return (bArr[i11] & 255) | i12;
    }

    /* JADX INFO: renamed from: K */
    public long m80429K() {
        int i10;
        int i11;
        long j10 = this.f83771a[this.f83772b];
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
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("Invalid UTF-8 sequence first byte: ");
            sb2.append(j10);
            throw new NumberFormatException(sb2.toString());
        }
        for (i10 = 1; i10 < i11; i10++) {
            byte b10 = this.f83771a[this.f83772b + i10];
            if ((b10 & CommandCode.COMMAND_REQ_UPDATE) != 128) {
                StringBuilder sb3 = new StringBuilder(62);
                sb3.append("Invalid UTF-8 sequence continuation byte: ");
                sb3.append(j10);
                throw new NumberFormatException(sb3.toString());
            }
            j10 = (j10 << 6) | ((long) (b10 & 63));
        }
        this.f83772b += i11;
        return j10;
    }

    /* JADX INFO: renamed from: L */
    public void m80430L(int i10) {
        m80432N(m80437b() < i10 ? new byte[i10] : this.f83771a, i10);
    }

    /* JADX INFO: renamed from: M */
    public void m80431M(byte[] bArr) {
        m80432N(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: N */
    public void m80432N(byte[] bArr, int i10) {
        this.f83771a = bArr;
        this.f83773c = i10;
        this.f83772b = 0;
    }

    /* JADX INFO: renamed from: O */
    public void m80433O(int i10) {
        C15678a.m80389a(i10 >= 0 && i10 <= this.f83771a.length);
        this.f83773c = i10;
    }

    /* JADX INFO: renamed from: P */
    public void m80434P(int i10) {
        C15678a.m80389a(i10 >= 0 && i10 <= this.f83773c);
        this.f83772b = i10;
    }

    /* JADX INFO: renamed from: Q */
    public void m80435Q(int i10) {
        m80434P(this.f83772b + i10);
    }

    /* JADX INFO: renamed from: a */
    public int m80436a() {
        return this.f83773c - this.f83772b;
    }

    /* JADX INFO: renamed from: b */
    public int m80437b() {
        return this.f83771a.length;
    }

    /* JADX INFO: renamed from: c */
    public void m80438c(int i10) {
        if (i10 > m80437b()) {
            this.f83771a = Arrays.copyOf(this.f83771a, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public byte[] m80439d() {
        return this.f83771a;
    }

    /* JADX INFO: renamed from: e */
    public int m80440e() {
        return this.f83772b;
    }

    /* JADX INFO: renamed from: f */
    public int m80441f() {
        return this.f83773c;
    }

    /* JADX INFO: renamed from: g */
    public char m80442g() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        return (char) ((bArr[i10 + 1] & 255) | ((bArr[i10] & 255) << 8));
    }

    /* JADX INFO: renamed from: h */
    public int m80443h() {
        return this.f83771a[this.f83772b] & 255;
    }

    /* JADX INFO: renamed from: i */
    public void m80444i(C15679a0 c15679a0, int i10) {
        m80445j(c15679a0.f83766a, 0, i10);
        c15679a0.m80413p(0);
    }

    /* JADX INFO: renamed from: j */
    public void m80445j(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.f83771a, this.f83772b, bArr, i10, i11);
        this.f83772b += i11;
    }

    /* JADX INFO: renamed from: k */
    public String m80446k(char c10) {
        if (m80436a() == 0) {
            return null;
        }
        int i10 = this.f83772b;
        while (i10 < this.f83773c && this.f83771a[i10] != c10) {
            i10++;
        }
        byte[] bArr = this.f83771a;
        int i11 = this.f83772b;
        String strM80577B = C15703m0.m80577B(bArr, i11, i10 - i11);
        this.f83772b = i10;
        if (i10 < this.f83773c) {
            this.f83772b = i10 + 1;
        }
        return strM80577B;
    }

    /* JADX INFO: renamed from: l */
    public double m80447l() {
        return Double.longBitsToDouble(m80458w());
    }

    /* JADX INFO: renamed from: m */
    public float m80448m() {
        return Float.intBitsToFloat(m80449n());
    }

    /* JADX INFO: renamed from: n */
    public int m80449n() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f83772b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f83772b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f83772b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    /* JADX INFO: renamed from: o */
    public int m80450o() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        int i12 = ((bArr[i10] & 255) << 24) >> 8;
        int i13 = i10 + 2;
        this.f83772b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f83772b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX INFO: renamed from: p */
    public String m80451p() {
        int i10;
        if (m80436a() == 0) {
            return null;
        }
        int i11 = this.f83772b;
        while (i11 < this.f83773c && !C15703m0.m80647p0(this.f83771a[i11])) {
            i11++;
        }
        int i12 = this.f83772b;
        if (i11 - i12 >= 3) {
            byte[] bArr = this.f83771a;
            if (bArr[i12] == -17 && bArr[i12 + 1] == -69 && bArr[i12 + 2] == -65) {
                this.f83772b = i12 + 3;
            }
        }
        byte[] bArr2 = this.f83771a;
        int i13 = this.f83772b;
        String strM80577B = C15703m0.m80577B(bArr2, i13, i11 - i13);
        this.f83772b = i11;
        int i14 = this.f83773c;
        if (i11 != i14) {
            byte[] bArr3 = this.f83771a;
            if (bArr3[i11] == 13) {
                int i15 = i11 + 1;
                this.f83772b = i15;
                if (i15 != i14) {
                    i10 = this.f83772b;
                    if (bArr3[i10] == 10) {
                        this.f83772b = i10 + 1;
                    }
                }
            } else {
                i10 = this.f83772b;
                if (bArr3[i10] == 10) {
                    this.f83772b = i10 + 1;
                }
            }
        }
        return strM80577B;
    }

    /* JADX INFO: renamed from: q */
    public int m80452q() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f83772b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        int i15 = i10 + 3;
        this.f83772b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f83772b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    /* JADX INFO: renamed from: r */
    public long m80453r() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f83772b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f83772b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        this.f83772b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        this.f83772b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        this.f83772b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        this.f83772b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        this.f83772b = i10 + 8;
        return ((((long) bArr[i17]) & 255) << 56) | j16;
    }

    /* JADX INFO: renamed from: s */
    public short m80454s() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        int i12 = bArr[i10] & 255;
        this.f83772b = i10 + 2;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    /* JADX INFO: renamed from: t */
    public long m80455t() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f83772b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f83772b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        this.f83772b = i10 + 4;
        return ((((long) bArr[i13]) & 255) << 24) | j12;
    }

    /* JADX INFO: renamed from: u */
    public int m80456u() {
        int iM80452q = m80452q();
        if (iM80452q >= 0) {
            return iM80452q;
        }
        C19320y.m93367a(29, "Top bit not zero: ", iM80452q);
        return 0;
    }

    /* JADX INFO: renamed from: v */
    public int m80457v() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        int i12 = bArr[i10] & 255;
        this.f83772b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    /* JADX INFO: renamed from: w */
    public long m80458w() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.f83772b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.f83772b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.f83772b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.f83772b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.f83772b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.f83772b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.f83772b = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    /* JADX INFO: renamed from: x */
    public String m80459x() {
        return m80446k((char) 0);
    }

    /* JADX INFO: renamed from: y */
    public String m80460y(int i10) {
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f83772b;
        int i12 = (i11 + i10) - 1;
        String strM80577B = C15703m0.m80577B(this.f83771a, i11, (i12 >= this.f83773c || this.f83771a[i12] != 0) ? i10 : i10 - 1);
        this.f83772b += i10;
        return strM80577B;
    }

    /* JADX INFO: renamed from: z */
    public short m80461z() {
        byte[] bArr = this.f83771a;
        int i10 = this.f83772b;
        int i11 = i10 + 1;
        this.f83772b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f83772b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public C15681b0() {
        this.f83771a = C15703m0.f83827f;
    }

    public C15681b0(byte[] bArr) {
        this.f83771a = bArr;
        this.f83773c = bArr.length;
    }

    public C15681b0(byte[] bArr, int i10) {
        this.f83771a = bArr;
        this.f83773c = i10;
    }
}
