package com.google.android.gms.internal.ads;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.qix.library.command.CommandCode;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class h85 extends i85 {

    /* JADX INFO: renamed from: f */
    public final InputStream f49153f;

    /* JADX INFO: renamed from: g */
    public final byte[] f49154g;

    /* JADX INFO: renamed from: h */
    public int f49155h;

    /* JADX INFO: renamed from: i */
    public int f49156i;

    /* JADX INFO: renamed from: j */
    public int f49157j;

    /* JADX INFO: renamed from: k */
    public int f49158k;

    /* JADX INFO: renamed from: l */
    public int f49159l;

    /* JADX INFO: renamed from: m */
    public int f49160m;

    public /* synthetic */ h85(InputStream inputStream, int i10, byte[] bArr) {
        super(null);
        this.f49160m = Integer.MAX_VALUE;
        this.f49153f = inputStream;
        this.f49154g = new byte[4096];
        this.f49155h = 0;
        this.f49157j = 0;
        this.f49159l = 0;
    }

    /* JADX INFO: renamed from: H */
    private final void m50239H(int i10) throws IOException {
        if (m50243I(i10)) {
            return;
        }
        if (i10 > (Integer.MAX_VALUE - this.f49159l) - this.f49157j) {
            q75.m54621a("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        } else {
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: renamed from: M */
    public static boolean m50240M(int i10, int i11, int i12) {
        return i12 < i10 || i11 > i12 - i10;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: A */
    public final int mo48591A() throws IOException {
        return m50249P();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: B */
    public final long mo48592B() throws IOException {
        return m50250Q();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: C */
    public final int mo48593C() throws IOException {
        int iMo48595E = mo48595E();
        return (-(iMo48595E & 1)) ^ (iMo48595E >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: D */
    public final long mo48594D() throws IOException {
        long jM50247N = m50247N();
        return (-(jM50247N & 1)) ^ (jM50247N >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: E */
    public final int mo48595E() throws IOException {
        int i10;
        int i11 = this.f49157j;
        int i12 = this.f49155h;
        if (i12 != i11) {
            byte[] bArr = this.f49154g;
            int i13 = i11 + 1;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f49157j = i13;
                return b10;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b10;
                if (i15 < 0) {
                    i10 = i15 ^ ErrorCode.ERR_OUTPUT_EXCEPTION;
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    if (i17 >= 0) {
                        i10 = i17 ^ 16256;
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << 21);
                        if (i19 < 0) {
                            i10 = (-2080896) ^ i19;
                        } else {
                            i16 = i11 + 5;
                            byte b11 = bArr[i18];
                            int i20 = (i19 ^ (b11 << CommandCode.COMMAND_SET_PUSH_DIAL)) ^ 266354560;
                            if (b11 < 0) {
                                i18 = i11 + 6;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 7;
                                    if (bArr[i18] < 0) {
                                        i18 = i11 + 8;
                                        if (bArr[i16] < 0) {
                                            i16 = i11 + 9;
                                            if (bArr[i18] < 0) {
                                                int i21 = i11 + 10;
                                                if (bArr[i16] >= 0) {
                                                    i14 = i21;
                                                    i10 = i20;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i20;
                            }
                            i10 = i20;
                        }
                        i14 = i18;
                    }
                    i14 = i16;
                }
                this.f49157j = i14;
                return i10;
            }
        }
        return (int) m50248O();
    }

    /* JADX INFO: renamed from: F */
    public final void m50241F(int i10) throws IOException {
        int i11 = this.f49155h;
        int i12 = this.f49157j;
        int i13 = i11 - i12;
        if (i10 <= i13 && i10 >= 0) {
            this.f49157j = i12 + i10;
            return;
        }
        if (i10 < 0) {
            q75.m54621a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return;
        }
        int i14 = this.f49159l + i12;
        if (m50240M(i14, i10, Integer.MAX_VALUE)) {
            q75.m54621a("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return;
        }
        int i15 = this.f49160m;
        if (m50240M(i14, i10, i15)) {
            if (i15 >= i14) {
                m50241F(i15 - i14);
            }
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return;
        }
        this.f49159l = i14;
        this.f49155h = 0;
        this.f49157j = 0;
        while (i13 < i10) {
            try {
                long j10 = i10 - i13;
                try {
                    long jSkip = this.f49153f.skip(j10);
                    if (jSkip < 0 || jSkip > j10) {
                        String strValueOf = String.valueOf(this.f49153f.getClass());
                        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 31 + String.valueOf(jSkip).length() + 41);
                        sb2.append(strValueOf);
                        sb2.append("#skip returned invalid result: ");
                        sb2.append(jSkip);
                        sb2.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb2.toString());
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i13 += (int) jSkip;
                    }
                } catch (ca5 e10) {
                    e10.m47705a();
                    throw e10;
                }
            } catch (Throwable th2) {
                this.f49159l += i13;
                m50242G();
                throw th2;
            }
        }
        this.f49159l += i13;
        m50242G();
        if (i13 >= i10) {
            return;
        }
        int i16 = this.f49155h;
        int i17 = i16 - this.f49157j;
        this.f49157j = i16;
        m50239H(1);
        while (true) {
            int i18 = i10 - i17;
            int i19 = this.f49155h;
            if (i18 <= i19) {
                this.f49157j = i18;
                return;
            } else {
                i17 += i19;
                this.f49157j = i19;
                m50239H(1);
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m50242G() {
        int i10 = this.f49155h + this.f49156i;
        this.f49155h = i10;
        int i11 = this.f49159l + i10;
        int i12 = this.f49160m;
        if (i11 <= i12) {
            this.f49156i = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f49156i = i13;
        this.f49155h = i10 - i13;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m50243I(int i10) throws IOException {
        int i11 = this.f49157j;
        int i12 = i11 + i10;
        int i13 = this.f49155h;
        if (i12 <= i13) {
            rh4.m55121a(String.valueOf(i10).length() + 66, "refillBuffer() called when ", i10, " bytes were already available in buffer");
            return false;
        }
        int i14 = this.f49159l;
        int i15 = i14 + i11;
        if (m50240M(i15, i10, Integer.MAX_VALUE) || m50240M(i15, i10, this.f49160m)) {
            return false;
        }
        if (i11 > 0) {
            if (i13 > i11) {
                byte[] bArr = this.f49154g;
                System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
            }
            i14 = this.f49159l + i11;
            this.f49159l = i14;
            i13 = this.f49155h - i11;
            this.f49155h = i13;
            this.f49157j = 0;
        }
        try {
            int i16 = this.f49153f.read(this.f49154g, i13, Math.min(4096 - i13, (Integer.MAX_VALUE - i14) - i13));
            if (i16 != 0 && i16 >= -1 && i16 <= 4096) {
                if (i16 <= 0) {
                    return false;
                }
                this.f49155h += i16;
                m50242G();
                return this.f49155h >= i10 || m50243I(i10);
            }
            String strValueOf = String.valueOf(this.f49153f.getClass());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39 + String.valueOf(i16).length() + 41);
            sb2.append(strValueOf);
            sb2.append("#read(byte[]) returned invalid result: ");
            sb2.append(i16);
            sb2.append("\nThe InputStream implementation is buggy.");
            throw new IllegalStateException(sb2.toString());
        } catch (ca5 e10) {
            e10.m47705a();
            throw e10;
        }
    }

    /* JADX INFO: renamed from: J */
    public final byte[] m50244J(int i10, boolean z10) throws IOException {
        byte[] bArrM50245K = m50245K(i10);
        if (bArrM50245K != null) {
            return bArrM50245K;
        }
        int i11 = this.f49157j;
        int i12 = this.f49155h;
        int i13 = i12 - i11;
        this.f49159l += i12;
        this.f49157j = 0;
        this.f49155h = 0;
        List<byte[]> listM50246L = m50246L(i10 - i13);
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f49154g, i11, bArr, 0, i13);
        for (byte[] bArr2 : listM50246L) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i13, length);
            i13 += length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: K */
    public final byte[] m50245K(int i10) throws IOException {
        if (i10 == 0) {
            return x95.f59669a;
        }
        int i11 = this.f49159l;
        int i12 = this.f49157j;
        int i13 = i11 + i12;
        if (m50240M(i13, i10, Integer.MAX_VALUE)) {
            q75.m54621a("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return null;
        }
        int i14 = this.f49160m;
        if (m50240M(i13, i10, i14)) {
            if (i14 >= i13) {
                m50241F(i14 - i13);
            }
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        int i15 = this.f49155h - i12;
        int i16 = i10 - i15;
        if (i16 >= 4096) {
            try {
                if (i16 > this.f49153f.available()) {
                    return null;
                }
            } catch (ca5 e10) {
                e10.m47705a();
                throw e10;
            }
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f49154g, this.f49157j, bArr, 0, i15);
        this.f49159l += this.f49155h;
        this.f49157j = 0;
        this.f49155h = 0;
        while (i15 < i10) {
            try {
                int i17 = this.f49153f.read(bArr, i15, i10 - i15);
                if (i17 == -1) {
                    q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return null;
                }
                this.f49159l += i17;
                i15 += i17;
            } catch (ca5 e11) {
                e11.m47705a();
                throw e11;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: L */
    public final List m50246L(int i10) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i10 > 0) {
            int iMin = Math.min(i10, 4096);
            byte[] bArr = new byte[iMin];
            int i11 = 0;
            while (i11 < iMin) {
                try {
                    int i12 = this.f49153f.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        return null;
                    }
                    this.f49159l += i12;
                    i11 += i12;
                } catch (ca5 e10) {
                    e10.m47705a();
                    throw e10;
                }
            }
            i10 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: N */
    public final long m50247N() throws IOException {
        long j10;
        long j11;
        long j12;
        int i10 = this.f49157j;
        int i11 = this.f49155h;
        if (i11 != i10) {
            byte[] bArr = this.f49154g;
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f49157j = i12;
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
                            long j13 = (-2080896) ^ i18;
                            i13 = i17;
                            j10 = j13;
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
                                                    j10 = j17 ^ (-9151873028817141888L);
                                                }
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    i13 = i15;
                }
                this.f49157j = i13;
                return j10;
            }
        }
        return m50248O();
    }

    /* JADX INFO: renamed from: O */
    public final long m50248O() throws IOException {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            byte bM50251R = m50251R();
            j10 |= ((long) (bM50251R & 127)) << i10;
            if ((bM50251R & 128) == 0) {
                return j10;
            }
        }
        q75.m54621a("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    /* JADX INFO: renamed from: P */
    public final int m50249P() throws IOException {
        int i10 = this.f49157j;
        if (this.f49155h - i10 < 4) {
            m50239H(4);
            i10 = this.f49157j;
        }
        byte[] bArr = this.f49154g;
        this.f49157j = i10 + 4;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    /* JADX INFO: renamed from: Q */
    public final long m50250Q() throws IOException {
        int i10 = this.f49157j;
        if (this.f49155h - i10 < 8) {
            m50239H(8);
            i10 = this.f49157j;
        }
        byte[] bArr = this.f49154g;
        this.f49157j = i10 + 8;
        long j10 = bArr[i10];
        long j11 = (((long) bArr[i10 + 1]) & 255) << 8;
        long j12 = bArr[i10 + 2];
        long j13 = bArr[i10 + 3];
        return ((((long) bArr[i10 + 6]) & 255) << 48) | (j10 & 255) | j11 | ((j12 & 255) << 16) | ((j13 & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: R */
    public final byte m50251R() throws IOException {
        if (this.f49157j == this.f49155h) {
            m50239H(1);
        }
        byte[] bArr = this.f49154g;
        int i10 = this.f49157j;
        this.f49157j = i10 + 1;
        return bArr[i10];
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: a */
    public final int mo48605a(int i10) throws ca5 {
        if (i10 < 0) {
            q75.m54621a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i11 = this.f49159l + this.f49157j;
        if (i10 > Integer.MAX_VALUE - i11) {
            q75.m54621a("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return 0;
        }
        int i12 = this.f49160m;
        if (m50240M(i11, i10, i12)) {
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.f49160m = i11 + i10;
        m50242G();
        return i12;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: b */
    public final void mo48606b(int i10) {
        this.f49160m = i10;
        m50242G();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: c */
    public final int mo48607c() {
        int i10 = this.f49160m;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f49159l + this.f49157j);
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: d */
    public final boolean mo48608d() throws IOException {
        return this.f49157j == this.f49155h && !m50243I(1);
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: e */
    public final int mo48609e() {
        return this.f49159l + this.f49157j;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: k */
    public final int mo48610k() throws IOException {
        if (mo48608d()) {
            this.f49158k = 0;
            return 0;
        }
        int iMo48595E = mo48595E();
        this.f49158k = iMo48595E;
        if ((iMo48595E >>> 3) != 0) {
            return iMo48595E;
        }
        q75.m54621a("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: l */
    public final void mo48611l(int i10) throws ca5 {
        if (this.f49158k == i10) {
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
            if (this.f49155h - this.f49157j < 10) {
                while (i12 < 10) {
                    if (m50251R() < 0) {
                        i12++;
                    }
                }
                q75.m54621a("CodedInputStream encountered a malformed varint.");
                return false;
            }
            while (i12 < 10) {
                byte[] bArr = this.f49154g;
                int i13 = this.f49157j;
                this.f49157j = i13 + 1;
                if (bArr[i13] < 0) {
                    i12++;
                }
            }
            q75.m54621a("CodedInputStream encountered a malformed varint.");
            return false;
            return true;
        }
        if (i11 == 1) {
            m50241F(8);
            return true;
        }
        if (i11 == 2) {
            m50241F(mo48595E());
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
            m50241F(4);
            return true;
        }
        d85.m48117a();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: n */
    public final double mo48613n() throws IOException {
        return Double.longBitsToDouble(m50250Q());
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: o */
    public final float mo48614o() throws IOException {
        return Float.intBitsToFloat(m50249P());
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: p */
    public final long mo48615p() throws IOException {
        return m50247N();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: q */
    public final long mo48616q() throws IOException {
        return m50247N();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: r */
    public final int mo48617r() throws IOException {
        return mo48595E();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: s */
    public final long mo48618s() throws IOException {
        return m50250Q();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: t */
    public final int mo48619t() throws IOException {
        return m50249P();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: u */
    public final boolean mo48620u() throws IOException {
        return m50247N() != 0;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: v */
    public final String mo48621v() throws IOException {
        int iMo48595E = mo48595E();
        if (iMo48595E > 0) {
            int i10 = this.f49155h;
            int i11 = this.f49157j;
            if (iMo48595E <= i10 - i11) {
                String str = new String(this.f49154g, i11, iMo48595E, StandardCharsets.UTF_8);
                this.f49157j += iMo48595E;
                return str;
            }
        }
        if (iMo48595E == 0) {
            return "";
        }
        if (iMo48595E < 0) {
            q75.m54621a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        if (iMo48595E > this.f49155h) {
            return new String(m50244J(iMo48595E, false), StandardCharsets.UTF_8);
        }
        m50239H(iMo48595E);
        String str2 = new String(this.f49154g, this.f49157j, iMo48595E, StandardCharsets.UTF_8);
        this.f49157j += iMo48595E;
        return str2;
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: w */
    public final String mo48622w() throws IOException {
        byte[] bArrM50244J;
        int iMo48595E = mo48595E();
        int i10 = this.f49157j;
        int i11 = this.f49155h;
        if (iMo48595E <= i11 - i10 && iMo48595E > 0) {
            bArrM50244J = this.f49154g;
            this.f49157j = i10 + iMo48595E;
        } else {
            if (iMo48595E == 0) {
                return "";
            }
            if (iMo48595E < 0) {
                q75.m54621a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return null;
            }
            i10 = 0;
            if (iMo48595E <= i11) {
                m50239H(iMo48595E);
                bArrM50244J = this.f49154g;
                this.f49157j = iMo48595E;
            } else {
                bArrM50244J = m50244J(iMo48595E, false);
            }
        }
        return ec5.m48660d(bArrM50244J, i10, iMo48595E);
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: x */
    public final c85 mo48623x() throws IOException {
        int iMo48595E = mo48595E();
        int i10 = this.f49155h;
        int i11 = this.f49157j;
        if (iMo48595E <= i10 - i11 && iMo48595E > 0) {
            c85 c85VarM47681G = c85.m47681G(this.f49154g, i11, iMo48595E, false);
            this.f49157j += iMo48595E;
            return c85VarM47681G;
        }
        if (iMo48595E == 0) {
            return c85.f45180b;
        }
        if (iMo48595E < 0) {
            q75.m54621a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        byte[] bArrM50245K = m50245K(iMo48595E);
        if (bArrM50245K != null) {
            return c85.m47681G(bArrM50245K, 0, bArrM50245K.length, false);
        }
        int i12 = this.f49157j;
        int i13 = this.f49155h;
        int i14 = i13 - i12;
        this.f49159l += i13;
        this.f49157j = 0;
        this.f49155h = 0;
        List<byte[]> listM50246L = m50246L(iMo48595E - i14);
        byte[] bArr = new byte[iMo48595E];
        System.arraycopy(this.f49154g, i12, bArr, 0, i14);
        for (byte[] bArr2 : listM50246L) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i14, length);
            i14 += length;
        }
        return c85.m47682H(bArr);
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: y */
    public final int mo48624y() throws IOException {
        return mo48595E();
    }

    @Override // com.google.android.gms.internal.ads.i85
    /* JADX INFO: renamed from: z */
    public final int mo48625z() throws IOException {
        return mo48595E();
    }
}
