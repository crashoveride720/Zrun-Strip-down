package com.google.android.gms.internal.ads;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import java.io.IOException;
import java.util.Locale;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class k85 extends o85 {

    /* JADX INFO: renamed from: b */
    public final byte[] f51231b;

    /* JADX INFO: renamed from: c */
    public final int f51232c;

    /* JADX INFO: renamed from: d */
    public int f51233d;

    public k85(byte[] bArr, int i10, int i11, l85 l85Var) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            C16412h0.m82600a(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
            throw null;
        }
        this.f51231b = bArr;
        this.f51233d = 0;
        this.f51232c = i11;
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: A */
    public final int mo51711A() {
        return this.f51232c - this.f51233d;
    }

    /* JADX INFO: renamed from: B */
    public final void m51712B(byte[] bArr, int i10, int i11) throws IOException {
        try {
            System.arraycopy(bArr, i10, this.f51231b, this.f51233d, i11);
            this.f51233d += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new m85(this.f51233d, this.f51232c, i11, e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.t75
    /* JADX INFO: renamed from: a */
    public final void mo51713a(byte[] bArr, int i10, int i11) throws IOException {
        m51712B(bArr, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: e */
    public final void mo51714e(int i10, int i11) throws IOException {
        mo51730u((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: f */
    public final void mo51715f(int i10, int i11) throws IOException {
        mo51730u(i10 << 3);
        mo51729t(i11);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: g */
    public final void mo51716g(int i10, int i11) throws IOException {
        mo51730u(i10 << 3);
        mo51730u(i11);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: h */
    public final void mo51717h(int i10, int i11) throws IOException {
        mo51730u((i10 << 3) | 5);
        mo51731v(i11);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: i */
    public final void mo51718i(int i10, long j10) throws IOException {
        mo51730u(i10 << 3);
        mo51732w(j10);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: j */
    public final void mo51719j(int i10, long j10) throws IOException {
        mo51730u((i10 << 3) | 1);
        mo51733x(j10);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: k */
    public final void mo51720k(int i10, boolean z10) throws IOException {
        mo51730u(i10 << 3);
        mo51728s(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: l */
    public final void mo51721l(int i10, String str) throws IOException {
        mo51730u((i10 << 3) | 2);
        mo51734y(str);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: m */
    public final void mo51722m(int i10, c85 c85Var) throws IOException {
        mo51730u((i10 << 3) | 2);
        mo51723n(c85Var);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: n */
    public final void mo51723n(c85 c85Var) throws IOException {
        mo51730u(c85Var.mo46096o());
        c85Var.mo46101u(this);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: o */
    public final void mo51724o(byte[] bArr, int i10, int i11) throws IOException {
        mo51730u(i11);
        m51712B(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: p */
    public final void mo51725p(int i10, ra5 ra5Var) throws IOException {
        mo51730u(11);
        mo51716g(2, i10);
        mo51730u(26);
        mo51727r(ra5Var);
        mo51730u(12);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: q */
    public final void mo51726q(int i10, c85 c85Var) throws IOException {
        mo51730u(11);
        mo51716g(2, i10);
        mo51722m(3, c85Var);
        mo51730u(12);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: r */
    public final void mo51727r(ra5 ra5Var) throws IOException {
        mo51730u(ra5Var.mo52207g());
        ra5Var.mo52158f(this);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: s */
    public final void mo51728s(byte b10) throws IOException {
        int i10 = this.f51233d;
        try {
            int i11 = i10 + 1;
            try {
                this.f51231b[i10] = b10;
                this.f51233d = i11;
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                i10 = i11;
                throw new m85(i10, this.f51232c, 1, e);
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: t */
    public final void mo51729t(int i10) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i10 >= 0) {
            mo51730u(i10);
            return;
        }
        int i11 = this.f51233d;
        try {
            byte[] bArr = this.f51231b;
            long j10 = i10;
            int i12 = i11 + 1;
            try {
                bArr[i11] = (byte) (((int) j10) | 128);
                int i13 = i11 + 2;
                try {
                    bArr[i12] = (byte) (((int) (j10 >>> 7)) | 128);
                    int i14 = i11 + 3;
                    bArr[i13] = (byte) (((int) (j10 >>> 14)) | 128);
                    i13 = i11 + 4;
                    bArr[i14] = (byte) (((int) (j10 >>> 21)) | 128);
                    int i15 = i11 + 5;
                    bArr[i13] = (byte) (((int) (j10 >>> 28)) | 128);
                    int i16 = i11 + 6;
                    try {
                        bArr[i15] = -1;
                        int i17 = i11 + 7;
                        bArr[i16] = -1;
                        i16 = i11 + 8;
                        bArr[i17] = -1;
                        i12 = i11 + 9;
                        bArr[i16] = -1;
                        i11 += 10;
                        bArr[i12] = 1;
                        this.f51233d = i11;
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i11 = i16;
                        throw new m85(i11, this.f51232c, 10, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i11 = i13;
                }
            } catch (IndexOutOfBoundsException e12) {
                i11 = i12;
                indexOutOfBoundsException = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
        }
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: u */
    public final void mo51730u(int i10) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i11 = this.f51233d;
        int i12 = i10 & ErrorCode.ERR_OUTPUT_EXCEPTION;
        byte[] bArr = this.f51231b;
        try {
            if (i12 == 0) {
                int i13 = i11 + 1;
                bArr[i11] = (byte) i10;
                this.f51233d = i13;
                return;
            }
            int i14 = i11 + 1;
            bArr[i11] = (byte) (i10 | 128);
            int i15 = i10 >>> 7;
            try {
                if ((i15 & ErrorCode.ERR_OUTPUT_EXCEPTION) == 0) {
                    int i16 = i11 + 2;
                    bArr[i14] = (byte) i15;
                    this.f51233d = i16;
                    return;
                }
                int i17 = i11 + 2;
                try {
                    bArr[i14] = (byte) (i15 | 128);
                    int i18 = i10 >>> 14;
                    if ((i18 & ErrorCode.ERR_OUTPUT_EXCEPTION) == 0) {
                        int i19 = i11 + 3;
                        bArr[i17] = (byte) i18;
                        this.f51233d = i19;
                        return;
                    }
                    int i20 = i11 + 3;
                    try {
                        bArr[i17] = (byte) (i18 | 128);
                        int i21 = i10 >>> 21;
                        if ((i21 & ErrorCode.ERR_OUTPUT_EXCEPTION) == 0) {
                            int i22 = i11 + 4;
                            bArr[i20] = (byte) i21;
                            this.f51233d = i22;
                            return;
                        } else {
                            i17 = i11 + 4;
                            bArr[i20] = (byte) (i21 | 128);
                            int i23 = i11 + 5;
                            bArr[i17] = (byte) (i10 >>> 28);
                            this.f51233d = i23;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i12 = i20;
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i12 = i17;
                }
                throw new m85(i12, this.f51232c, 1, indexOutOfBoundsException);
            } catch (IndexOutOfBoundsException e12) {
                i12 = i10;
                indexOutOfBoundsException = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
        }
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: v */
    public final void mo51731v(int i10) throws IOException {
        int i11 = this.f51233d;
        try {
            byte[] bArr = this.f51231b;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f51233d = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new m85(i11, this.f51232c, 4, e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: w */
    public final void mo51732w(long j10) throws IOException {
        long j11 = j10 & (-128);
        int i10 = this.f51233d;
        byte[] bArr = this.f51231b;
        try {
            if (j11 == 0) {
                bArr[i10] = (byte) j10;
                this.f51233d = i10 + 1;
                return;
            }
            bArr[i10] = (byte) (((int) j10) | 128);
            int i11 = i10 + 1;
            long j12 = j10 >>> 7;
            long j13 = j12 & (-128);
            int i12 = (int) j12;
            if (j13 == 0) {
                bArr[i11] = (byte) i12;
                this.f51233d = i10 + 2;
                return;
            }
            bArr[i11] = (byte) (i12 | 128);
            int i13 = i10 + 2;
            long j14 = j10 >>> 14;
            long j15 = j14 & (-128);
            int i14 = (int) j14;
            if (j15 == 0) {
                bArr[i13] = (byte) i14;
                this.f51233d = i10 + 3;
                return;
            }
            bArr[i13] = (byte) (i14 | 128);
            int i15 = i10 + 3;
            long j16 = j10 >>> 21;
            long j17 = j16 & (-128);
            int i16 = (int) j16;
            if (j17 == 0) {
                bArr[i15] = (byte) i16;
                this.f51233d = i10 + 4;
                return;
            }
            bArr[i15] = (byte) (i16 | 128);
            int i17 = i10 + 4;
            long j18 = j10 >>> 28;
            long j19 = j18 & (-128);
            int i18 = (int) j18;
            if (j19 == 0) {
                bArr[i17] = (byte) i18;
                this.f51233d = i10 + 5;
                return;
            }
            bArr[i17] = (byte) (i18 | 128);
            int i19 = i10 + 5;
            long j20 = j10 >>> 35;
            long j21 = j20 & (-128);
            int i20 = (int) j20;
            if (j21 == 0) {
                bArr[i19] = (byte) i20;
                this.f51233d = i10 + 6;
                return;
            }
            bArr[i19] = (byte) (i20 | 128);
            int i21 = i10 + 6;
            long j22 = j10 >>> 42;
            long j23 = j22 & (-128);
            int i22 = (int) j22;
            if (j23 == 0) {
                bArr[i21] = (byte) i22;
                this.f51233d = i10 + 7;
                return;
            }
            bArr[i21] = (byte) (i22 | 128);
            int i23 = i10 + 7;
            long j24 = j10 >>> 49;
            long j25 = j24 & (-128);
            int i24 = (int) j24;
            if (j25 == 0) {
                bArr[i23] = (byte) i24;
                this.f51233d = i10 + 8;
                return;
            }
            bArr[i23] = (byte) (i24 | 128);
            int i25 = i10 + 8;
            long j26 = j10 >>> 56;
            int i26 = (int) j26;
            if (((-128) & j26) == 0) {
                bArr[i25] = (byte) i26;
                this.f51233d = i10 + 9;
            } else {
                bArr[i25] = (byte) (i26 | 128);
                bArr[i10 + 9] = (byte) (j10 >>> 63);
                this.f51233d = i10 + 10;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new m85(i10, this.f51232c, 1, e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: x */
    public final void mo51733x(long j10) throws IOException {
        int i10 = this.f51233d;
        try {
            byte[] bArr = this.f51231b;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f51233d = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new m85(i10, this.f51232c, 8, e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: y */
    public final void mo51734y(String str) throws IOException {
        int i10 = ec5.f46880a;
        int i11 = this.f51233d;
        try {
            int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(str.length()) * 9)) >>> 6;
            int i12 = i11 + iNumberOfLeadingZeros;
            this.f51233d = i12;
            byte[] bArr = this.f51231b;
            int iM48659c = (ec5.m48659c(str, bArr, i12, bArr.length - i12) - i11) - iNumberOfLeadingZeros;
            int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(iM48659c) * 9)) >>> 6;
            if (iNumberOfLeadingZeros2 != iNumberOfLeadingZeros) {
                System.arraycopy(bArr, i12, bArr, i11 + iNumberOfLeadingZeros2, iM48659c);
            }
            this.f51233d = i11;
            mo51730u(iM48659c);
            this.f51233d = i11 + iNumberOfLeadingZeros2 + iM48659c;
        } catch (IndexOutOfBoundsException e10) {
            throw new m85(e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: z */
    public final void mo51735z() {
        throw null;
    }
}
