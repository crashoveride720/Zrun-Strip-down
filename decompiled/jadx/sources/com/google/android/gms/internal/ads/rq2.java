package com.google.android.gms.internal.ads;

import com.qix.library.command.CommandCode;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class rq2 {

    /* JADX INFO: renamed from: d */
    public static final char[] f55749d = {'\r', '\n'};

    /* JADX INFO: renamed from: e */
    public static final char[] f55750e = {'\n'};

    /* JADX INFO: renamed from: f */
    public static final w94 f55751f = w94.m57304v(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: g */
    public static final AtomicReference f55752g = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public byte[] f55753a;

    /* JADX INFO: renamed from: b */
    public int f55754b;

    /* JADX INFO: renamed from: c */
    public int f55755c;

    public rq2(int i10) {
        this.f55753a = new byte[i10];
        this.f55755c = i10;
    }

    /* JADX INFO: renamed from: v */
    public static int m55229v(Charset charset) {
        g64.m49635f(f55751f.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m55230x(byte b10) {
        return (b10 & CommandCode.COMMAND_REQ_UPDATE) == 128;
    }

    /* JADX INFO: renamed from: y */
    public static int m55231y(int i10, int i11, int i12, int i13) {
        return ((jd4.m51270a(((i10 & 7) << 2) | ((i11 & 48) >> 4)) & 255) << 16) | ((jd4.m51270a(((i11 & 15) << 4) | ((i12 & 60) >> 2)) & 255) << 8) | (jd4.m51270a(((i12 & 3) << 6) | (i13 & 63)) & 255);
    }

    /* JADX INFO: renamed from: A */
    public final void m55232A(byte[] bArr, int i10) {
        this.f55753a = bArr;
        this.f55755c = i10;
        this.f55754b = 0;
    }

    /* JADX INFO: renamed from: B */
    public final void m55233B(int i10) {
        byte[] bArr = this.f55753a;
        if (i10 > bArr.length) {
            this.f55753a = Arrays.copyOf(bArr, i10);
        }
    }

    /* JADX INFO: renamed from: C */
    public final int m55234C() {
        return Math.max(this.f55755c - this.f55754b, 0);
    }

    /* JADX INFO: renamed from: D */
    public final int m55235D() {
        return this.f55755c;
    }

    /* JADX INFO: renamed from: E */
    public final void m55236E(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= this.f55753a.length) {
            z10 = true;
        }
        g64.m49630a(z10);
        this.f55755c = i10;
    }

    /* JADX INFO: renamed from: F */
    public final int m55237F() {
        return this.f55754b;
    }

    /* JADX INFO: renamed from: G */
    public final void m55238G(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= this.f55755c) {
            z10 = true;
        }
        g64.m49630a(z10);
        this.f55754b = i10;
    }

    /* JADX INFO: renamed from: H */
    public final byte[] m55239H() {
        return this.f55753a;
    }

    /* JADX INFO: renamed from: I */
    public final int m55240I() {
        return this.f55753a.length;
    }

    /* JADX INFO: renamed from: J */
    public final void m55241J(int i10) {
        m55238G(this.f55754b + i10);
    }

    /* JADX INFO: renamed from: K */
    public final void m55242K(gl2 gl2Var, int i10) {
        m55243L(gl2Var.f48403a, 0, i10);
        gl2Var.m49762f(0);
    }

    /* JADX INFO: renamed from: L */
    public final void m55243L(byte[] bArr, int i10, int i11) {
        m55278w(i11, hm2.f49347a);
        System.arraycopy(this.f55753a, this.f55754b, bArr, i10, i11);
        this.f55754b += i11;
    }

    /* JADX INFO: renamed from: M */
    public final int m55244M() {
        m55278w(1, hm2.f49347a);
        return this.f55753a[this.f55754b] & 255;
    }

    /* JADX INFO: renamed from: N */
    public final char m55245N() {
        return m55275s(ByteOrder.BIG_ENDIAN, 0);
    }

    /* JADX INFO: renamed from: O */
    public final int m55246O(Charset charset) {
        int iM55277u = m55277u(charset);
        if (iM55277u != 0) {
            return fd4.m49195a(iM55277u >>> 8);
        }
        return 1114112;
    }

    /* JADX INFO: renamed from: P */
    public final int m55247P() {
        if (m55234C() >= 3) {
            int iM55254W = m55254W();
            this.f55754b -= 3;
            return iM55254W;
        }
        int i10 = this.f55754b;
        int i11 = this.f55755c;
        u92.m56442a(String.valueOf(i10).length() + 17 + String.valueOf(i11).length(), "position=", i10, ", limit=", i11);
        return 0;
    }

    /* JADX INFO: renamed from: Q */
    public final int m55248Q() {
        if (m55234C() >= 4) {
            int iM55258b = m55258b();
            this.f55754b -= 4;
            return iM55258b;
        }
        int i10 = this.f55754b;
        int i11 = this.f55755c;
        u92.m56442a(String.valueOf(i10).length() + 17 + String.valueOf(i11).length(), "position=", i10, ", limit=", i11);
        return 0;
    }

    /* JADX INFO: renamed from: R */
    public final int m55249R() {
        m55278w(1, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        this.f55754b = i10 + 1;
        return bArr[i10] & 255;
    }

    /* JADX INFO: renamed from: S */
    public final int m55250S() {
        m55278w(2, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        int i12 = bArr[i10] & 255;
        this.f55754b = i10 + 2;
        return (bArr[i11] & 255) | (i12 << 8);
    }

    /* JADX INFO: renamed from: T */
    public final int m55251T() {
        m55278w(2, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        int i12 = bArr[i10] & 255;
        this.f55754b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    /* JADX INFO: renamed from: U */
    public final short m55252U() {
        m55278w(2, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        int i12 = bArr[i10] & 255;
        this.f55754b = i10 + 2;
        return (short) ((bArr[i11] & 255) | (i12 << 8));
    }

    /* JADX INFO: renamed from: V */
    public final short m55253V() {
        m55278w(2, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        int i12 = bArr[i10] & 255;
        this.f55754b = i10 + 2;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    /* JADX INFO: renamed from: W */
    public final int m55254W() {
        m55278w(3, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f55754b = i13;
        int i14 = bArr[i11] & 255;
        this.f55754b = i10 + 3;
        return (bArr[i13] & 255) | (i12 << 16) | (i14 << 8);
    }

    /* JADX INFO: renamed from: X */
    public final int m55255X() {
        m55278w(3, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f55754b = i13;
        int i14 = bArr[i11] & 255;
        this.f55754b = i10 + 3;
        return (bArr[i13] & 255) | ((i12 << 24) >> 8) | (i14 << 8);
    }

    /* JADX INFO: renamed from: Y */
    public final long m55256Y() {
        m55278w(4, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        long j10 = bArr[i10];
        int i12 = i10 + 2;
        this.f55754b = i12;
        long j11 = bArr[i11];
        int i13 = i10 + 3;
        this.f55754b = i13;
        long j12 = bArr[i12];
        this.f55754b = i10 + 4;
        return (((long) bArr[i13]) & 255) | ((j10 & 255) << 24) | ((j11 & 255) << 16) | ((j12 & 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    public final long m55257a() {
        m55278w(4, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        long j10 = bArr[i10];
        int i12 = i10 + 2;
        this.f55754b = i12;
        long j11 = bArr[i11];
        int i13 = i10 + 3;
        this.f55754b = i13;
        long j12 = bArr[i12];
        this.f55754b = i10 + 4;
        return ((((long) bArr[i13]) & 255) << 24) | (255 & j10) | ((j11 & 255) << 8) | ((j12 & 255) << 16);
    }

    /* JADX INFO: renamed from: b */
    public final int m55258b() {
        m55278w(4, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f55754b = i13;
        int i14 = bArr[i11] & 255;
        int i15 = i10 + 3;
        this.f55754b = i15;
        int i16 = bArr[i13] & 255;
        this.f55754b = i10 + 4;
        return (bArr[i15] & 255) | (i12 << 24) | (i14 << 16) | (i16 << 8);
    }

    /* JADX INFO: renamed from: c */
    public final int m55259c() {
        m55278w(4, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f55754b = i13;
        int i14 = bArr[i11] & 255;
        int i15 = i10 + 3;
        this.f55754b = i15;
        int i16 = bArr[i13] & 255;
        this.f55754b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | (i14 << 8) | i12 | (i16 << 16);
    }

    /* JADX INFO: renamed from: d */
    public final long m55260d() {
        m55278w(8, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        long j10 = bArr[i10];
        int i12 = i10 + 2;
        this.f55754b = i12;
        long j11 = bArr[i11];
        int i13 = i10 + 3;
        this.f55754b = i13;
        long j12 = bArr[i12];
        int i14 = i10 + 4;
        this.f55754b = i14;
        long j13 = bArr[i13];
        int i15 = i10 + 5;
        this.f55754b = i15;
        long j14 = bArr[i14];
        int i16 = i10 + 6;
        this.f55754b = i16;
        long j15 = bArr[i15];
        int i17 = i10 + 7;
        this.f55754b = i17;
        long j16 = bArr[i16];
        this.f55754b = i10 + 8;
        return ((j16 & 255) << 8) | ((j10 & 255) << 56) | ((j11 & 255) << 48) | ((j12 & 255) << 40) | ((j13 & 255) << 32) | ((j14 & 255) << 24) | ((j15 & 255) << 16) | (bArr[i17] & 255);
    }

    /* JADX INFO: renamed from: e */
    public final long m55261e() {
        m55278w(8, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        long j10 = bArr[i10];
        int i12 = i10 + 2;
        this.f55754b = i12;
        long j11 = bArr[i11];
        int i13 = i10 + 3;
        this.f55754b = i13;
        long j12 = bArr[i12];
        int i14 = i10 + 4;
        this.f55754b = i14;
        long j13 = bArr[i13];
        int i15 = i10 + 5;
        this.f55754b = i15;
        long j14 = bArr[i14];
        int i16 = i10 + 6;
        this.f55754b = i16;
        long j15 = bArr[i15];
        int i17 = i10 + 7;
        this.f55754b = i17;
        long j16 = bArr[i16];
        this.f55754b = i10 + 8;
        return ((j16 & 255) << 48) | (j10 & 255) | ((j11 & 255) << 8) | ((j12 & 255) << 16) | ((j13 & 255) << 24) | ((j14 & 255) << 32) | ((j15 & 255) << 40) | ((bArr[i17] & 255) << 56);
    }

    /* JADX INFO: renamed from: f */
    public final int m55262f() {
        m55278w(4, hm2.f49347a);
        byte[] bArr = this.f55753a;
        int i10 = this.f55754b;
        int i11 = i10 + 1;
        this.f55754b = i11;
        int i12 = bArr[i10] & 255;
        this.f55754b = i10 + 2;
        int i13 = bArr[i11] & 255;
        this.f55754b = i10 + 4;
        return i13 | (i12 << 8);
    }

    /* JADX INFO: renamed from: g */
    public final int m55263g() {
        return (m55249R() << 21) | (m55249R() << 14) | (m55249R() << 7) | m55249R();
    }

    /* JADX INFO: renamed from: h */
    public final int m55264h() {
        int iM55258b = m55258b();
        if (iM55258b >= 0) {
            return iM55258b;
        }
        qq2.m54794a(String.valueOf(iM55258b).length() + 18, "Top bit not zero: ", iM55258b);
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public final int m55265i() {
        int iM55259c = m55259c();
        if (iM55259c >= 0) {
            return iM55259c;
        }
        qq2.m54794a(String.valueOf(iM55259c).length() + 18, "Top bit not zero: ", iM55259c);
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public final long m55266j() {
        long jM55260d = m55260d();
        if (jM55260d >= 0) {
            return jM55260d;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(jM55260d).length() + 18);
        sb2.append("Top bit not zero: ");
        sb2.append(jM55260d);
        throw new IllegalStateException(sb2.toString());
    }

    /* JADX INFO: renamed from: k */
    public final String m55267k(int i10, Charset charset) {
        m55278w(i10, new x54() { // from class: com.google.android.gms.internal.ads.pp2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return new StringIndexOutOfBoundsException((String) obj);
            }
        });
        byte[] bArr = this.f55753a;
        int i11 = this.f55754b;
        String str = new String(bArr, i11, i10, charset);
        this.f55754b = i11 + i10;
        return str;
    }

    /* JADX INFO: renamed from: l */
    public final String m55268l(int i10) {
        m55278w(i10, new x54() { // from class: com.google.android.gms.internal.ads.jo2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return new StringIndexOutOfBoundsException((String) obj);
            }
        });
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f55754b;
        int i12 = (i11 + i10) - 1;
        String strM52690K = m93.m52690K(this.f55753a, i11, (i12 >= this.f55755c || this.f55753a[i12] != 0) ? i10 : i10 - 1);
        this.f55754b += i10;
        return strM52690K;
    }

    /* JADX INFO: renamed from: m */
    public final String m55269m(char c10) {
        if (m55234C() == 0) {
            return null;
        }
        int i10 = this.f55754b;
        while (i10 < this.f55755c && this.f55753a[i10] != 0) {
            i10++;
        }
        byte[] bArr = this.f55753a;
        int i11 = this.f55754b;
        String strM52690K = m93.m52690K(bArr, i11, i10 - i11);
        this.f55754b = i10;
        if (i10 < this.f55755c) {
            this.f55754b = i10 + 1;
        }
        return strM52690K;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4 A[SYNTHETIC] */
    /* JADX INFO: renamed from: n */
    public final String m55270n(Charset charset) {
        byte[] bArr;
        g64.m49635f(f55751f.contains(charset), "Unsupported charset: %s", charset);
        if (m55234C() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            m55274r();
        }
        int i10 = 1;
        if (!charset.equals(StandardCharsets.UTF_8) && !charset.equals(charset2)) {
            i10 = 2;
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                C16412h0.m82600a("Unsupported charset: ".concat(String.valueOf(charset)));
                return null;
            }
        }
        int i11 = this.f55754b;
        while (true) {
            int i12 = this.f55755c;
            if (i11 >= i12 - (i10 - 1)) {
                i11 = i12;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && m93.m52691L(this.f55753a[i11])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr2 = this.f55753a;
                if (bArr2[i11] == 0 && m93.m52691L(bArr2[i11 + 1])) {
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f55753a;
                    if (bArr[i11 + 1] == 0 && m93.m52691L(bArr[i11])) {
                        break;
                    }
                }
                i11 += i10;
            } else {
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f55753a;
                    if (bArr[i11 + 1] == 0) {
                        continue;
                    }
                }
                i11 += i10;
            }
        }
        String strM55267k = m55267k(i11 - this.f55754b, charset);
        if (this.f55754b != this.f55755c && m55276t(charset, f55749d) == '\r') {
            m55276t(charset, f55750e);
        }
        return strM55267k;
    }

    /* JADX INFO: renamed from: o */
    public final long m55271o() {
        int i10;
        hm2 hm2Var = hm2.f49347a;
        m55278w(1, hm2Var);
        long j10 = this.f55753a[this.f55754b];
        int i11 = 7;
        while (true) {
            i10 = 0;
            if (i11 < 0) {
                break;
            }
            int i12 = 1 << i11;
            if ((((long) i12) & j10) == 0) {
                if (i11 >= 6) {
                    if (i11 != 7) {
                        break;
                    }
                    i10 = 1;
                    break;
                }
                j10 &= (long) (i12 - 1);
                i10 = 7 - i11;
                break;
            }
            i11--;
        }
        if (i10 == 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 35);
            sb2.append("Invalid UTF-8 sequence first byte: ");
            sb2.append(j10);
            throw new NumberFormatException(sb2.toString());
        }
        m55278w(i10, hm2Var);
        for (int i13 = 1; i13 < i10; i13++) {
            byte b10 = this.f55753a[this.f55754b + i13];
            if ((b10 & CommandCode.COMMAND_REQ_UPDATE) != 128) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(j10).length() + 42);
                sb3.append("Invalid UTF-8 sequence continuation byte: ");
                sb3.append(j10);
                throw new NumberFormatException(sb3.toString());
            }
            j10 = (j10 << 6) | ((long) (b10 & 63));
        }
        this.f55754b += i10;
        return j10;
    }

    /* JADX INFO: renamed from: p */
    public final long m55272p() {
        long j10 = 0;
        for (int i10 = 0; i10 < 9; i10++) {
            if (this.f55754b == this.f55755c) {
                C18248r0.m88772a("Attempting to read a byte over the limit.");
                return 0L;
            }
            long jM55249R = m55249R();
            j10 |= (127 & jM55249R) << (i10 * 7);
            if ((jM55249R & 128) == 0) {
                return j10;
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: q */
    public final void m55273q() {
        while ((m55249R() & 128) != 0) {
        }
    }

    /* JADX INFO: renamed from: r */
    public final Charset m55274r() {
        if (m55234C() >= 3) {
            byte[] bArr = this.f55753a;
            int i10 = this.f55754b;
            if (bArr[i10] == -17 && bArr[i10 + 1] == -69 && bArr[i10 + 2] == -65) {
                this.f55754b = i10 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (m55234C() < 2) {
            return null;
        }
        byte[] bArr2 = this.f55753a;
        int i11 = this.f55754b;
        byte b10 = bArr2[i11];
        if (b10 == -2) {
            if (bArr2[i11 + 1] != -1) {
                return null;
            }
            this.f55754b = i11 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b10 != -1 || bArr2[i11 + 1] != -2) {
            return null;
        }
        this.f55754b = i11 + 2;
        return StandardCharsets.UTF_16LE;
    }

    /* JADX INFO: renamed from: s */
    public final char m55275s(ByteOrder byteOrder, int i10) {
        byte b10;
        byte b11;
        m55278w(2, hm2.f49347a);
        ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
        byte[] bArr = this.f55753a;
        if (byteOrder == byteOrder2) {
            int i11 = this.f55754b + i10;
            b10 = bArr[i11];
            b11 = bArr[i11 + 1];
        } else {
            int i12 = this.f55754b + i10;
            b10 = bArr[i12 + 1];
            b11 = bArr[i12];
        }
        return (char) ((b11 & 255) | (b10 << 8));
    }

    /* JADX INFO: renamed from: t */
    public final char m55276t(Charset charset, char[] cArr) {
        int iM55277u;
        if (m55234C() >= m55229v(charset) && (iM55277u = m55277u(charset)) != 0) {
            int i10 = iM55277u >>> 8;
            if (!Character.isSupplementaryCodePoint(i10)) {
                long j10 = i10;
                char c10 = (char) j10;
                g64.m49634e(((long) c10) == j10, "Out of range: %s", j10);
                for (char c11 : cArr) {
                    if (c11 == c10) {
                        this.f55754b += fd4.m49195a(iM55277u & 255);
                        return c10;
                    }
                }
            }
        }
        return (char) 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX INFO: renamed from: u */
    public final int m55277u(Charset charset) {
        int codePoint;
        int i10;
        int unsignedInt;
        g64.m49635f(f55751f.contains(charset), "Unsupported charset: %s", charset);
        if (m55234C() < m55229v(charset)) {
            int i11 = this.f55754b;
            int i12 = this.f55755c;
            u92.m56442a(String.valueOf(i11).length() + 17 + String.valueOf(i12).length(), "position=", i11, ", limit=", i12);
            return 0;
        }
        int i13 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b10 = this.f55753a[this.f55754b];
            if ((b10 & 128) == 0) {
                codePoint = Byte.toUnsignedInt(b10);
                return (codePoint << 8) | i13;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte b11 = this.f55753a[this.f55754b];
            if ((b11 & 128) == 0) {
                i10 = 1;
            } else if ((b11 & CommandCode.COMMAND_RET_CHATAI) == 192 && m55234C() >= 2 && m55230x(this.f55753a[this.f55754b + 1])) {
                i10 = 2;
            } else if ((this.f55753a[this.f55754b] & 240) == 224 && m55234C() >= 3) {
                byte[] bArr = this.f55753a;
                int i14 = this.f55754b;
                if (m55230x(bArr[i14 + 1]) && m55230x(bArr[i14 + 2])) {
                    i10 = 3;
                } else if ((this.f55753a[this.f55754b] & 248) == 240) {
                    i10 = 0;
                } else {
                    i10 = 0;
                }
            } else if ((this.f55753a[this.f55754b] & 248) == 240 || m55234C() < 4) {
                i10 = 0;
            } else {
                byte[] bArr2 = this.f55753a;
                int i15 = this.f55754b;
                if (m55230x(bArr2[i15 + 1]) && m55230x(bArr2[i15 + 2]) && m55230x(bArr2[i15 + 3])) {
                    i10 = 4;
                } else {
                    i10 = 0;
                }
            }
            if (i10 == 1) {
                unsignedInt = Byte.toUnsignedInt(this.f55753a[this.f55754b]);
            } else if (i10 == 2) {
                byte[] bArr3 = this.f55753a;
                int i16 = this.f55754b;
                unsignedInt = m55231y(0, 0, bArr3[i16], bArr3[i16 + 1]);
            } else {
                if (i10 != 3) {
                    if (i10 == 4) {
                        byte[] bArr4 = this.f55753a;
                        int i17 = this.f55754b;
                        unsignedInt = m55231y(bArr4[i17], bArr4[i17 + 1], bArr4[i17 + 2], bArr4[i17 + 3]);
                    }
                    return 0;
                }
                byte[] bArr5 = this.f55753a;
                int i18 = this.f55754b;
                unsignedInt = m55231y(0, bArr5[i18] & 15, bArr5[i18 + 1], bArr5[i18 + 2]);
            }
            i13 = i10;
            codePoint = unsignedInt;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cM55275s = m55275s(byteOrder, 0);
            if (!Character.isHighSurrogate(cM55275s) || m55234C() < 4) {
                codePoint = cM55275s;
                i13 = 2;
            } else {
                codePoint = Character.toCodePoint(cM55275s, m55275s(byteOrder, 2));
                i13 = 4;
            }
        }
        return (codePoint << 8) | i13;
    }

    /* JADX INFO: renamed from: w */
    public final void m55278w(int i10, x54 x54Var) {
        Boolean bool = (Boolean) f55752g.get();
        if (!(bool != null ? bool.booleanValue() : in2.f49976a) || m55234C() >= i10) {
            return;
        }
        int iM55234C = m55234C();
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 25 + String.valueOf(iM55234C).length());
        sb2.append("bytesNeeded= ");
        sb2.append(i10);
        sb2.append(", bytesLeft=");
        sb2.append(iM55234C);
        throw ((RuntimeException) x54Var.apply(sb2.toString()));
    }

    /* JADX INFO: renamed from: z */
    public final void m55279z(int i10) {
        byte[] bArr = this.f55753a;
        if (bArr.length < i10) {
            bArr = new byte[i10];
        }
        m55232A(bArr, i10);
    }

    public rq2() {
        this.f55753a = m93.f52495b;
    }

    public rq2(byte[] bArr, int i10) {
        this.f55753a = bArr;
        this.f55755c = i10;
    }

    public rq2(byte[] bArr) {
        this.f55753a = bArr;
        this.f55755c = bArr.length;
    }
}
