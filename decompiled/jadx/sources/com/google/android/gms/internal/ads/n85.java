package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import java.io.IOException;
import java.io.OutputStream;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class n85 extends o85 {

    /* JADX INFO: renamed from: b */
    public final byte[] f53189b;

    /* JADX INFO: renamed from: c */
    public final int f53190c;

    /* JADX INFO: renamed from: d */
    public int f53191d;

    /* JADX INFO: renamed from: e */
    public int f53192e;

    /* JADX INFO: renamed from: f */
    public final OutputStream f53193f;

    public n85(OutputStream outputStream, int i10) {
        super(null);
        if (outputStream == null) {
            C3582i.m15514a("out");
            throw null;
        }
        this.f53193f = outputStream;
        if (i10 < 0) {
            C16412h0.m82600a("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i10, 20)];
        this.f53189b = bArr;
        this.f53190c = bArr.length;
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: A */
    public final int mo51711A() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    /* JADX INFO: renamed from: B */
    public final void m53311B(long j10) {
        int i10 = this.f53191d;
        int i11 = i10 + 1;
        long j11 = j10 & (-128);
        int i12 = (int) j10;
        int i13 = this.f53192e;
        byte[] bArr = this.f53189b;
        if (j11 == 0) {
            bArr[i10] = (byte) i12;
            this.f53191d = i11;
            this.f53192e = i13 + 1;
            return;
        }
        int i14 = i10 + 2;
        bArr[i10] = (byte) (i12 | 128);
        long j12 = j10 >>> 7;
        long j13 = j12 & (-128);
        int i15 = (int) j12;
        if (j13 == 0) {
            bArr[i11] = (byte) i15;
            this.f53191d = i14;
            this.f53192e = i13 + 2;
            return;
        }
        int i16 = i10 + 3;
        bArr[i11] = (byte) (i15 | 128);
        long j14 = j10 >>> 14;
        long j15 = j14 & (-128);
        int i17 = (int) j14;
        if (j15 == 0) {
            bArr[i14] = (byte) i17;
            this.f53191d = i16;
            this.f53192e = i13 + 3;
            return;
        }
        int i18 = i10 + 4;
        bArr[i14] = (byte) (i17 | 128);
        long j16 = j10 >>> 21;
        long j17 = j16 & (-128);
        int i19 = (int) j16;
        if (j17 == 0) {
            bArr[i16] = (byte) i19;
            this.f53191d = i18;
            this.f53192e = i13 + 4;
            return;
        }
        int i20 = i10 + 5;
        bArr[i16] = (byte) (i19 | 128);
        long j18 = j10 >>> 28;
        int i21 = (int) j18;
        if ((j18 & (-128)) == 0) {
            bArr[i18] = (byte) i21;
            this.f53191d = i20;
            this.f53192e = i13 + 5;
            return;
        }
        int i22 = i10 + 6;
        bArr[i18] = (byte) (i21 | 128);
        long j19 = j10 >>> 35;
        int i23 = (int) j19;
        if ((j19 & (-128)) == 0) {
            bArr[i20] = (byte) i23;
            this.f53191d = i22;
            this.f53192e = i13 + 6;
            return;
        }
        int i24 = i10 + 7;
        bArr[i20] = (byte) (i23 | 128);
        long j20 = j10 >>> 42;
        long j21 = j20 & (-128);
        int i25 = (int) j20;
        if (j21 == 0) {
            bArr[i22] = (byte) i25;
            this.f53191d = i24;
            this.f53192e = i13 + 7;
            return;
        }
        int i26 = i10 + 8;
        bArr[i22] = (byte) (i25 | 128);
        long j22 = j10 >>> 49;
        long j23 = j22 & (-128);
        int i27 = (int) j22;
        if (j23 == 0) {
            bArr[i24] = (byte) i27;
            this.f53191d = i26;
            this.f53192e = i13 + 8;
            return;
        }
        int i28 = i10 + 9;
        bArr[i24] = (byte) (i27 | 128);
        long j24 = j10 >>> 56;
        long j25 = j24 & (-128);
        int i29 = (int) j24;
        if (j25 == 0) {
            bArr[i26] = (byte) i29;
            this.f53191d = i28;
            this.f53192e = i13 + 9;
        } else {
            bArr[i26] = (byte) (i29 | 128);
            bArr[i28] = (byte) (j10 >>> 63);
            this.f53191d = i10 + 10;
            this.f53192e = i13 + 10;
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m53312C(int i10) {
        int i11 = this.f53191d;
        byte[] bArr = this.f53189b;
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 3] = (byte) (i10 >> 24);
        this.f53191d = i11 + 4;
        this.f53192e += 4;
    }

    /* JADX INFO: renamed from: D */
    public final void m53313D(long j10) {
        int i10 = this.f53191d;
        byte[] bArr = this.f53189b;
        bArr[i10] = (byte) j10;
        bArr[i10 + 1] = (byte) (j10 >> 8);
        bArr[i10 + 2] = (byte) (j10 >> 16);
        bArr[i10 + 3] = (byte) (j10 >> 24);
        bArr[i10 + 4] = (byte) (j10 >> 32);
        bArr[i10 + 5] = (byte) (j10 >> 40);
        bArr[i10 + 6] = (byte) (j10 >> 48);
        bArr[i10 + 7] = (byte) (j10 >> 56);
        this.f53191d = i10 + 8;
        this.f53192e += 8;
    }

    /* JADX INFO: renamed from: E */
    public final void m53314E(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f53190c;
        int i13 = this.f53191d;
        int i14 = i12 - i13;
        byte[] bArr2 = this.f53189b;
        if (i14 >= i11) {
            System.arraycopy(bArr, i10, bArr2, i13, i11);
            this.f53191d += i11;
            this.f53192e += i11;
            return;
        }
        System.arraycopy(bArr, i10, bArr2, i13, i14);
        int i15 = i10 + i14;
        this.f53191d = i12;
        this.f53192e += i14;
        m53316G();
        int i16 = i11 - i14;
        if (i16 <= i12) {
            System.arraycopy(bArr, i15, bArr2, 0, i16);
            this.f53191d = i16;
        } else {
            this.f53193f.write(bArr, i15, i16);
        }
        this.f53192e += i16;
    }

    /* JADX INFO: renamed from: F */
    public final void m53315F(int i10) throws IOException {
        if (this.f53190c - this.f53191d < i10) {
            m53316G();
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m53316G() throws IOException {
        this.f53193f.write(this.f53189b, 0, this.f53191d);
        this.f53191d = 0;
    }

    /* JADX INFO: renamed from: H */
    public final void m53317H(byte b10) {
        byte[] bArr = this.f53189b;
        int i10 = this.f53191d;
        bArr[i10] = b10;
        this.f53191d = i10 + 1;
        this.f53192e++;
    }

    /* JADX INFO: renamed from: I */
    public final void m53318I(int i10) {
        int i11 = this.f53191d;
        int i12 = i11 + 1;
        int i13 = i10 & ErrorCode.ERR_OUTPUT_EXCEPTION;
        int i14 = this.f53192e;
        byte[] bArr = this.f53189b;
        if (i13 == 0) {
            bArr[i11] = (byte) i10;
            this.f53191d = i12;
            this.f53192e = i14 + 1;
            return;
        }
        int i15 = i11 + 2;
        bArr[i11] = (byte) (i10 | 128);
        int i16 = i10 >>> 7;
        if ((i16 & ErrorCode.ERR_OUTPUT_EXCEPTION) == 0) {
            bArr[i12] = (byte) i16;
            this.f53191d = i15;
            this.f53192e = i14 + 2;
            return;
        }
        int i17 = i11 + 3;
        bArr[i12] = (byte) (i16 | 128);
        int i18 = i10 >>> 14;
        if ((i18 & ErrorCode.ERR_OUTPUT_EXCEPTION) == 0) {
            bArr[i15] = (byte) i18;
            this.f53191d = i17;
            this.f53192e = i14 + 3;
            return;
        }
        int i19 = i11 + 4;
        bArr[i15] = (byte) (i18 | 128);
        int i20 = i10 >>> 21;
        if ((i20 & ErrorCode.ERR_OUTPUT_EXCEPTION) == 0) {
            bArr[i17] = (byte) i20;
            this.f53191d = i19;
            this.f53192e = i14 + 4;
        } else {
            bArr[i17] = (byte) (i20 | 128);
            bArr[i19] = (byte) (i10 >>> 28);
            this.f53191d = i11 + 5;
            this.f53192e = i14 + 5;
        }
    }

    @Override // com.google.android.gms.internal.ads.t75
    /* JADX INFO: renamed from: a */
    public final void mo51713a(byte[] bArr, int i10, int i11) throws IOException {
        m53314E(bArr, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: e */
    public final void mo51714e(int i10, int i11) throws IOException {
        mo51730u((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: f */
    public final void mo51715f(int i10, int i11) throws IOException {
        m53315F(20);
        m53318I(i10 << 3);
        if (i11 >= 0) {
            m53318I(i11);
        } else {
            m53311B(i11);
        }
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: g */
    public final void mo51716g(int i10, int i11) throws IOException {
        m53315F(20);
        m53318I(i10 << 3);
        m53318I(i11);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: h */
    public final void mo51717h(int i10, int i11) throws IOException {
        m53315F(14);
        m53318I((i10 << 3) | 5);
        m53312C(i11);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: i */
    public final void mo51718i(int i10, long j10) throws IOException {
        m53315F(20);
        m53318I(i10 << 3);
        m53311B(j10);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: j */
    public final void mo51719j(int i10, long j10) throws IOException {
        m53315F(18);
        m53318I((i10 << 3) | 1);
        m53313D(j10);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: k */
    public final void mo51720k(int i10, boolean z10) throws IOException {
        m53315F(11);
        m53318I(i10 << 3);
        m53317H(z10 ? (byte) 1 : (byte) 0);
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
        m53314E(bArr, 0, i11);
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
        if (this.f53191d == this.f53190c) {
            m53316G();
        }
        m53317H(b10);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: t */
    public final void mo51729t(int i10) throws IOException {
        if (i10 >= 0) {
            mo51730u(i10);
        } else {
            mo51732w(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: u */
    public final void mo51730u(int i10) throws IOException {
        m53315F(5);
        m53318I(i10);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: v */
    public final void mo51731v(int i10) throws IOException {
        m53315F(4);
        m53312C(i10);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: w */
    public final void mo51732w(long j10) throws IOException {
        m53315F(10);
        m53311B(j10);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: x */
    public final void mo51733x(long j10) throws IOException {
        m53315F(8);
        m53313D(j10);
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: y */
    public final void mo51734y(String str) throws IOException {
        int iM48658b;
        int length = str.length() * 3;
        int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(length) * 9)) >>> 6;
        int i10 = iNumberOfLeadingZeros + length;
        int i11 = this.f53190c;
        if (i10 > i11) {
            byte[] bArr = new byte[length];
            int iM48659c = ec5.m48659c(str, bArr, 0, length);
            mo51730u(iM48659c);
            m53314E(bArr, 0, iM48659c);
            return;
        }
        if (i10 > i11 - this.f53191d) {
            m53316G();
        }
        int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(str.length()) * 9;
        int i12 = this.f53191d;
        int i13 = (352 - iNumberOfLeadingZeros2) >>> 6;
        try {
            if (i13 == iNumberOfLeadingZeros) {
                int i14 = i12 + i13;
                this.f53191d = i14;
                int iM48659c2 = ec5.m48659c(str, this.f53189b, i14, i11 - i14);
                this.f53191d = i12;
                iM48658b = (iM48659c2 - i12) - i13;
                m53318I(iM48658b);
                this.f53191d = iM48659c2;
            } else {
                iM48658b = ec5.m48658b(str);
                m53318I(iM48658b);
                this.f53191d = ec5.m48659c(str, this.f53189b, this.f53191d, iM48658b);
            }
            this.f53192e += iM48658b;
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw new m85(e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.o85
    /* JADX INFO: renamed from: z */
    public final void mo51735z() throws IOException {
        if (this.f53191d > 0) {
            m53316G();
        }
    }
}
