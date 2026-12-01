package com.google.android.gms.internal.consent_sdk;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import java.io.IOException;
import java.util.Locale;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.bf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9769bf extends AbstractC9853ff {

    /* JADX INFO: renamed from: d */
    public final byte[] f61661d;

    /* JADX INFO: renamed from: e */
    public final int f61662e;

    /* JADX INFO: renamed from: f */
    public int f61663f;

    public C9769bf(byte[] bArr, int i10, int i11) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            C16412h0.m82600a(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
            throw null;
        }
        this.f61661d = bArr;
        this.f61663f = 0;
        this.f61662e = i11;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: A */
    public final void mo58898A(int i10, int i11) throws IOException {
        mo58899B(i10 << 3);
        mo58899B(i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: B */
    public final void mo58899B(int i10) throws IOException {
        int i11;
        int i12 = this.f61663f;
        while (true) {
            int i13 = i10 & ErrorCode.ERR_OUTPUT_EXCEPTION;
            byte[] bArr = this.f61661d;
            if (i13 == 0) {
                i11 = i12 + 1;
                bArr[i12] = (byte) i10;
                this.f61663f = i11;
                return;
            } else {
                i11 = i12 + 1;
                try {
                    bArr[i12] = (byte) (i10 | 128);
                    i10 >>>= 7;
                    i12 = i11;
                } catch (IndexOutOfBoundsException e10) {
                    throw new C9790cf(i11, this.f61662e, 1, e10);
                }
            }
            throw new C9790cf(i11, this.f61662e, 1, e10);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: C */
    public final void mo58900C(int i10, long j10) throws IOException {
        mo58899B(i10 << 3);
        mo58901D(j10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: D */
    public final void mo58901D(long j10) throws IOException {
        byte[] bArr;
        int i10;
        byte[] bArr2;
        int i11 = this.f61663f;
        if (!AbstractC9853ff.f61764c || this.f61662e - i11 < 10) {
            while (true) {
                long j11 = j10 & (-128);
                bArr = this.f61661d;
                if (j11 == 0) {
                    break;
                }
                i10 = i11 + 1;
                try {
                    bArr[i11] = (byte) (((int) j10) | 128);
                    j10 >>>= 7;
                    i11 = i10;
                } catch (IndexOutOfBoundsException e10) {
                    throw new C9790cf(i10, this.f61662e, 1, e10);
                }
                throw new C9790cf(i10, this.f61662e, 1, e10);
            }
            i10 = i11 + 1;
            bArr[i11] = (byte) j10;
        } else {
            while (true) {
                long j12 = j10 & (-128);
                bArr2 = this.f61661d;
                if (j12 == 0) {
                    break;
                }
                C9936ji.m59159s(bArr2, i11, (byte) (((int) j10) | 128));
                j10 >>>= 7;
                i11++;
            }
            i10 = i11 + 1;
            C9936ji.m59159s(bArr2, i11, (byte) j10);
        }
        this.f61663f = i10;
    }

    /* JADX INFO: renamed from: E */
    public final void m58902E(byte[] bArr, int i10, int i11) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.f61661d, this.f61663f, i11);
            this.f61663f += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new C9790cf(this.f61663f, this.f61662e, i11, e10);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff, com.google.android.gms.internal.consent_sdk.AbstractC10032oe
    /* JADX INFO: renamed from: a */
    public final void mo58903a(byte[] bArr, int i10, int i11) throws IOException {
        m58902E(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: h */
    public final void mo58904h() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: i */
    public final void mo58905i(byte b10) throws IOException {
        int i10 = this.f61663f;
        try {
            int i11 = i10 + 1;
            try {
                this.f61661d[i10] = b10;
                this.f61663f = i11;
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                i10 = i11;
                throw new C9790cf(i10, this.f61662e, 1, e);
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: j */
    public final void mo58906j(int i10, boolean z10) throws IOException {
        mo58899B(i10 << 3);
        mo58905i(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: k */
    public final void mo58907k(byte[] bArr, int i10, int i11) throws IOException {
        mo58899B(i11);
        m58902E(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: l */
    public final int mo58878l() {
        return this.f61662e - this.f61663f;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: m */
    public final void mo58908m(int i10, AbstractC10192we abstractC10192we) throws IOException {
        mo58899B((i10 << 3) | 2);
        mo58909n(abstractC10192we);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: n */
    public final void mo58909n(AbstractC10192we abstractC10192we) throws IOException {
        mo58899B(abstractC10192we.mo59323h());
        abstractC10192we.mo59378m(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: o */
    public final void mo58910o(int i10, int i11) throws IOException {
        mo58899B((i10 << 3) | 5);
        mo58911p(i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: p */
    public final void mo58911p(int i10) throws IOException {
        int i11 = this.f61663f;
        try {
            byte[] bArr = this.f61661d;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f61663f = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new C9790cf(i11, this.f61662e, 4, e10);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: q */
    public final void mo58912q(int i10, long j10) throws IOException {
        mo58899B((i10 << 3) | 1);
        mo58913r(j10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: r */
    public final void mo58913r(long j10) throws IOException {
        int i10 = this.f61663f;
        try {
            byte[] bArr = this.f61661d;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f61663f = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new C9790cf(i10, this.f61662e, 8, e10);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: s */
    public final void mo58914s(int i10, int i11) throws IOException {
        mo58899B(i10 << 3);
        mo58915t(i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: t */
    public final void mo58915t(int i10) throws IOException {
        if (i10 >= 0) {
            mo58899B(i10);
        } else {
            mo58901D(i10);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: u */
    public final void mo58916u(InterfaceC9792ch interfaceC9792ch) throws IOException {
        mo58899B(interfaceC9792ch.mo58938O0());
        interfaceC9792ch.mo58939a(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: v */
    public final void mo58917v(int i10, InterfaceC9792ch interfaceC9792ch) throws IOException {
        mo58899B(11);
        mo58898A(2, i10);
        mo58899B(26);
        mo58916u(interfaceC9792ch);
        mo58899B(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: w */
    public final void mo58918w(int i10, AbstractC10192we abstractC10192we) throws IOException {
        mo58899B(11);
        mo58898A(2, i10);
        mo58908m(3, abstractC10192we);
        mo58899B(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: x */
    public final void mo58919x(int i10, String str) throws IOException {
        mo58899B((i10 << 3) | 2);
        mo58920y(str);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: y */
    public final void mo58920y(String str) throws IOException {
        int i10 = this.f61663f;
        try {
            int iM59001d = AbstractC9853ff.m59001d(str.length() * 3);
            int iM59001d2 = AbstractC9853ff.m59001d(str.length());
            if (iM59001d2 != iM59001d) {
                mo58899B(C9976li.m59193b(str));
                byte[] bArr = this.f61661d;
                int i11 = this.f61663f;
                this.f61663f = C9976li.m59192a(str, bArr, i11, this.f61662e - i11);
                return;
            }
            int i12 = i10 + iM59001d2;
            this.f61663f = i12;
            int iM59192a = C9976li.m59192a(str, this.f61661d, i12, this.f61662e - i12);
            this.f61663f = i10;
            mo58899B((iM59192a - i10) - iM59001d2);
            this.f61663f = iM59192a;
        } catch (C9956ki e10) {
            this.f61663f = i10;
            m59004f(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new C9790cf(e11);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: z */
    public final void mo58921z(int i10, int i11) throws IOException {
        mo58899B((i10 << 3) | i11);
    }
}
