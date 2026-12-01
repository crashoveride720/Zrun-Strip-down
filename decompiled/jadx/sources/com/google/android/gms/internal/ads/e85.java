package com.google.android.gms.internal.ads;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e85 extends i85 {

    /* JADX INFO: renamed from: f */
    public final byte[] f46816f;

    /* JADX INFO: renamed from: g */
    public final int f46817g;

    /* JADX INFO: renamed from: h */
    public int f46818h;

    /* JADX INFO: renamed from: i */
    public int f46819i;

    /* JADX INFO: renamed from: j */
    public final int f46820j;

    /* JADX INFO: renamed from: k */
    public int f46821k;

    /* JADX INFO: renamed from: l */
    public int f46822l;

    public /* synthetic */ e85(byte[] bArr, int i10, int i11, boolean z10, byte[] bArr2) {
        super(null);
        this.f46822l = Integer.MAX_VALUE;
        this.f46816f = bArr;
        int i12 = i11 + i10;
        this.f46817g = i12;
        this.f46818h = i12;
        this.f46819i = i10;
        this.f46820j = i10;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: A */
    public final int mo48591A() throws IOException {
        return m48604N();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: B */
    public final long mo48592B() throws IOException {
        return m48596F();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: C */
    public final int mo48593C() throws IOException {
        int iMo48600J = mo48600J();
        return (-(iMo48600J & 1)) ^ (iMo48600J >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: D */
    public final long mo48594D() throws IOException {
        long jM48603M = m48603M();
        return (-(jM48603M & 1)) ^ (jM48603M >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: E */
    public final int mo48595E() throws IOException {
        return mo48601K();
    }

    /* JADX INFO: renamed from: F */
    public final long m48596F() throws IOException {
        int i10 = this.f46819i;
        if (this.f46818h - i10 < 8) {
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0L;
        }
        byte[] bArr = this.f46816f;
        this.f46819i = i10 + 8;
        long j10 = bArr[i10];
        long j11 = (((long) bArr[i10 + 1]) & 255) << 8;
        long j12 = bArr[i10 + 2];
        long j13 = bArr[i10 + 3];
        return ((((long) bArr[i10 + 6]) & 255) << 48) | (j10 & 255) | j11 | ((j12 & 255) << 16) | ((j13 & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: G */
    public final byte m48597G() throws IOException {
        int i10 = this.f46819i;
        if (i10 == this.f46818h) {
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return (byte) 0;
        }
        byte[] bArr = this.f46816f;
        this.f46819i = i10 + 1;
        return bArr[i10];
    }

    /* JADX INFO: renamed from: H */
    public final void m48598H(int i10) throws IOException {
        if (i10 >= 0) {
            int i11 = this.f46818h;
            int i12 = this.f46819i;
            if (i10 <= i11 - i12) {
                this.f46819i = i12 + i10;
                return;
            }
        }
        if (i10 < 0) {
            q75.m54621a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else {
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m48599I(int i10) {
        this.f46822l = i10;
        int i11 = this.f46817g;
        if (i10 > i11) {
            i10 = i11;
        }
        this.f46818h = i10;
    }

    /* JADX INFO: renamed from: J */
    public abstract int mo48600J() throws IOException;

    /* JADX INFO: renamed from: K */
    public abstract int mo48601K() throws IOException;

    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[PHI: r4
      0x0071: PHI (r4v5 int) = (r4v4 int), (r4v9 int), (r4v11 int) binds: [B:17:0x0044, B:21:0x0050, B:25:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: L */
    public final int m48602L() throws IOException {
        try {
            int i10 = this.f46819i;
            byte[] bArr = this.f46816f;
            int i11 = i10 + 1;
            int i12 = bArr[i10];
            if (i12 < 0) {
                int i13 = i10 + 2;
                int i14 = (bArr[i11] << 7) ^ i12;
                if (i14 < 0) {
                    i12 = (i14 == true ? 1 : 0) ^ ErrorCode.ERR_OUTPUT_EXCEPTION;
                } else {
                    int i15 = i10 + 3;
                    int i16 = (i14 == true ? 1 : 0) ^ (bArr[i13] << 14);
                    if (i16 >= 0) {
                        int i17 = i16 ^ 16256;
                        i11 = i15;
                        i12 = i17;
                    } else {
                        i13 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        if (i18 < 0) {
                            i12 = i18 ^ (-2080896);
                        } else {
                            int i19 = i10 + 5;
                            int i20 = bArr[i13];
                            int i21 = (i18 ^ (i20 << 28)) ^ 266354560;
                            if (i20 < 0) {
                                i13 = i10 + 6;
                                if (bArr[i19] < 0) {
                                    i19 = i10 + 7;
                                    if (bArr[i13] < 0) {
                                        i13 = i10 + 8;
                                        if (bArr[i19] < 0) {
                                            i19 = i10 + 9;
                                            if (bArr[i13] < 0) {
                                                int i22 = i10 + 10;
                                                if (bArr[i19] < 0) {
                                                    throw new ca5("CodedInputStream encountered a malformed varint.");
                                                }
                                                i12 = i21;
                                                i11 = i22;
                                            } else {
                                                int i23 = i19;
                                                i12 = i21;
                                                i11 = i23;
                                            }
                                        }
                                    } else {
                                        int i24 = i19;
                                        i12 = i21;
                                        i11 = i24;
                                    }
                                }
                                i12 = i21;
                            } else {
                                int i25 = i19;
                                i12 = i21;
                                i11 = i25;
                            }
                        }
                    }
                }
                i11 = i13;
            }
            this.f46819i = i11;
            if (i11 <= this.f46818h) {
                return i12;
            }
            throw new ca5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (ca5 e10) {
            if (this.f46819i <= this.f46818h) {
                throw e10;
            }
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        } catch (IndexOutOfBoundsException unused) {
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
    }

    /* JADX INFO: renamed from: M */
    public final long m48603M() throws IOException {
        long j10;
        long j11;
        long j12;
        int i10 = this.f46819i;
        int i11 = this.f46818h;
        long j13 = 0;
        if (i11 != i10) {
            byte[] bArr = this.f46816f;
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f46819i = i12;
                return b10;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                int i14 = (bArr[i12] << 7) ^ b10;
                if (i14 < 0) {
                    j10 = i14 ^ ErrorCode.ERR_OUTPUT_EXCEPTION;
                } else {
                    int i15 = i10 + 3;
                    int i16 = (bArr[i13] << 14) ^ i14;
                    if (i16 >= 0) {
                        j10 = i16 ^ 16256;
                    } else {
                        int i17 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        if (i18 < 0) {
                            j10 = (-2080896) ^ i18;
                            i13 = i17;
                        } else {
                            i15 = i10 + 5;
                            long j14 = (((long) bArr[i17]) << 28) ^ ((long) i18);
                            if (j14 >= 0) {
                                j10 = j14 ^ 266354560;
                            } else {
                                i13 = i10 + 6;
                                long j15 = (((long) bArr[i15]) << 35) ^ j14;
                                if (j15 < 0) {
                                    j12 = -34093383808L;
                                } else {
                                    int i19 = i10 + 7;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 42);
                                    if (j16 >= 0) {
                                        j11 = 4363953127296L;
                                    } else {
                                        i13 = i10 + 8;
                                        j15 = j16 ^ (((long) bArr[i19]) << 49);
                                        if (j15 < 0) {
                                            j12 = -558586000294016L;
                                        } else {
                                            i19 = i10 + 9;
                                            j16 = j15 ^ (((long) bArr[i13]) << 56);
                                            if (j16 >= 0) {
                                                j11 = 71499008037633920L;
                                            } else {
                                                i13 = i10 + 10;
                                                long j17 = j16 ^ (((long) bArr[i19]) << 63);
                                                if (j17 >= 0) {
                                                    j10 = (-9151873028817141888L) ^ j17;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j12 ^ j15;
                            }
                        }
                    }
                    i13 = i15;
                }
                this.f46819i = i13;
                return j10;
            }
        }
        for (int i20 = 0; i20 < 64; i20 += 7) {
            byte bM48597G = m48597G();
            j13 |= ((long) (bM48597G & 127)) << i20;
            if ((bM48597G & 128) == 0) {
                return j13;
            }
        }
        q75.m54621a("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    /* JADX INFO: renamed from: N */
    public final int m48604N() throws IOException {
        int i10 = this.f46819i;
        if (this.f46818h - i10 < 4) {
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        byte[] bArr = this.f46816f;
        this.f46819i = i10 + 4;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: a */
    public final int mo48605a(int i10) throws ca5 {
        if (i10 < 0) {
            q75.m54621a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i11 = this.f46819i;
        int i12 = i11 + i10;
        if (i12 < 0) {
            i12 = Integer.MAX_VALUE;
            if (i10 > Integer.MAX_VALUE - (i11 - this.f46820j)) {
                q75.m54621a("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
                return 0;
            }
        }
        int i13 = this.f46822l;
        if (i12 <= i13) {
            m48599I(i12);
            return i13;
        }
        q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: b */
    public final void mo48606b(int i10) {
        m48599I(i10);
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: c */
    public final int mo48607c() {
        int i10 = this.f46822l;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - this.f46819i;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: d */
    public final boolean mo48608d() throws IOException {
        return this.f46819i == this.f46818h;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: e */
    public final int mo48609e() {
        return this.f46819i - this.f46820j;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: k */
    public final int mo48610k() throws IOException {
        if (mo48608d()) {
            this.f46821k = 0;
            return 0;
        }
        int iMo48600J = mo48600J();
        this.f46821k = iMo48600J;
        if ((iMo48600J >>> 3) != 0) {
            return iMo48600J;
        }
        q75.m54621a("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: l */
    public final void mo48611l(int i10) throws ca5 {
        if (this.f46821k == i10) {
            return;
        }
        q75.m54621a("Protocol message end-group tag did not match expected tag.");
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: m */
    public final boolean mo48612m(int i10) throws IOException {
        int i11 = i10 & 7;
        int i12 = 0;
        if (i11 == 0) {
            if (this.f46818h - this.f46819i < 10) {
                while (i12 < 10) {
                    if (m48597G() < 0) {
                        i12++;
                    }
                }
                q75.m54621a("CodedInputStream encountered a malformed varint.");
                return false;
            }
            while (i12 < 10) {
                byte[] bArr = this.f46816f;
                int i13 = this.f46819i;
                this.f46819i = i13 + 1;
                if (bArr[i13] < 0) {
                    i12++;
                }
            }
            q75.m54621a("CodedInputStream encountered a malformed varint.");
            return false;
            return true;
        }
        if (i11 == 1) {
            m48598H(8);
            return true;
        }
        if (i11 == 2) {
            m48598H(mo48600J());
            return true;
        }
        if (i11 == 3) {
            m50650j();
            mo48611l(((i10 >>> 3) << 3) | 4);
            return true;
        }
        if (i11 == 4) {
            m50649i();
            return false;
        }
        if (i11 == 5) {
            m48598H(4);
            return true;
        }
        d85.m48117a();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: n */
    public final double mo48613n() throws IOException {
        return Double.longBitsToDouble(m48596F());
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: o */
    public final float mo48614o() throws IOException {
        return Float.intBitsToFloat(m48604N());
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: p */
    public final long mo48615p() throws IOException {
        return m48603M();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: q */
    public final long mo48616q() throws IOException {
        return m48603M();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: r */
    public final int mo48617r() throws IOException {
        return mo48601K();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: s */
    public final long mo48618s() throws IOException {
        return m48596F();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: t */
    public final int mo48619t() throws IOException {
        return m48604N();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: u */
    public final boolean mo48620u() throws IOException {
        return m48603M() != 0;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: v */
    public final String mo48621v() throws IOException {
        int iMo48600J = mo48600J();
        if (iMo48600J > 0) {
            int i10 = this.f46818h;
            int i11 = this.f46819i;
            if (iMo48600J <= i10 - i11) {
                String str = new String(this.f46816f, i11, iMo48600J, StandardCharsets.UTF_8);
                this.f46819i += iMo48600J;
                return str;
            }
        }
        if (iMo48600J == 0) {
            return "";
        }
        if (iMo48600J < 0) {
            q75.m54621a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: w */
    public final String mo48622w() throws IOException {
        int iMo48600J = mo48600J();
        if (iMo48600J > 0) {
            int i10 = this.f46818h;
            int i11 = this.f46819i;
            if (iMo48600J <= i10 - i11) {
                String strM48660d = ec5.m48660d(this.f46816f, i11, iMo48600J);
                this.f46819i += iMo48600J;
                return strM48660d;
            }
        }
        if (iMo48600J == 0) {
            return "";
        }
        if (iMo48600J <= 0) {
            q75.m54621a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: x */
    public final c85 mo48623x() throws IOException {
        int iMo48600J = mo48600J();
        if (iMo48600J > 0) {
            int i10 = this.f46818h;
            int i11 = this.f46819i;
            if (iMo48600J <= i10 - i11) {
                c85 c85VarM47681G = c85.m47681G(this.f46816f, i11, iMo48600J, false);
                this.f46819i += iMo48600J;
                return c85VarM47681G;
            }
        }
        if (iMo48600J == 0) {
            return c85.f45180b;
        }
        if (iMo48600J > 0) {
            int i12 = this.f46818h;
            int i13 = this.f46819i;
            if (iMo48600J <= i12 - i13) {
                int i14 = iMo48600J + i13;
                this.f46819i = i14;
                return c85.m47683I(Arrays.copyOfRange(this.f46816f, i13, i14), false);
            }
        }
        if (iMo48600J <= 0) {
            q75.m54621a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: y */
    public final int mo48624y() throws IOException {
        return mo48600J();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: z */
    public final int mo48625z() throws IOException {
        return mo48601K();
    }
}
