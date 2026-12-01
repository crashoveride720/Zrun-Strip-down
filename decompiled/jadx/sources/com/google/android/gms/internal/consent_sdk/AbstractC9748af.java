package com.google.android.gms.internal.consent_sdk;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.af */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9748af extends AbstractC9853ff {

    /* JADX INFO: renamed from: d */
    public final byte[] f61636d;

    /* JADX INFO: renamed from: e */
    public final int f61637e;

    /* JADX INFO: renamed from: f */
    public int f61638f;

    /* JADX INFO: renamed from: g */
    public int f61639g;

    public AbstractC9748af(int i10) {
        super(null);
        if (i10 < 0) {
            C16412h0.m82600a("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i10, 20)];
        this.f61636d = bArr;
        this.f61637e = bArr.length;
    }

    /* JADX INFO: renamed from: E */
    public final void m58873E(byte b10) {
        byte[] bArr = this.f61636d;
        int i10 = this.f61638f;
        bArr[i10] = b10;
        this.f61638f = i10 + 1;
        this.f61639g++;
    }

    /* JADX INFO: renamed from: F */
    public final void m58874F(int i10) {
        int i11 = this.f61638f;
        byte[] bArr = this.f61636d;
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 3] = (byte) (i10 >> 24);
        this.f61638f = i11 + 4;
        this.f61639g += 4;
    }

    /* JADX INFO: renamed from: G */
    public final void m58875G(long j10) {
        int i10 = this.f61638f;
        byte[] bArr = this.f61636d;
        bArr[i10] = (byte) j10;
        bArr[i10 + 1] = (byte) (j10 >> 8);
        bArr[i10 + 2] = (byte) (j10 >> 16);
        bArr[i10 + 3] = (byte) (j10 >> 24);
        bArr[i10 + 4] = (byte) (j10 >> 32);
        bArr[i10 + 5] = (byte) (j10 >> 40);
        bArr[i10 + 6] = (byte) (j10 >> 48);
        bArr[i10 + 7] = (byte) (j10 >> 56);
        this.f61638f = i10 + 8;
        this.f61639g += 8;
    }

    /* JADX INFO: renamed from: H */
    public final void m58876H(int i10) {
        if (AbstractC9853ff.f61764c) {
            long j10 = this.f61638f;
            while (true) {
                int i11 = i10 & ErrorCode.ERR_OUTPUT_EXCEPTION;
                byte[] bArr = this.f61636d;
                if (i11 == 0) {
                    int i12 = this.f61638f;
                    this.f61638f = i12 + 1;
                    C9936ji.m59159s(bArr, i12, (byte) i10);
                    this.f61639g += (int) (((long) this.f61638f) - j10);
                    return;
                }
                int i13 = this.f61638f;
                this.f61638f = i13 + 1;
                C9936ji.m59159s(bArr, i13, (byte) (i10 | 128));
                i10 >>>= 7;
            }
        } else {
            while (true) {
                int i14 = i10 & ErrorCode.ERR_OUTPUT_EXCEPTION;
                byte[] bArr2 = this.f61636d;
                if (i14 == 0) {
                    int i15 = this.f61638f;
                    this.f61638f = i15 + 1;
                    bArr2[i15] = (byte) i10;
                    this.f61639g++;
                    return;
                }
                int i16 = this.f61638f;
                this.f61638f = i16 + 1;
                bArr2[i16] = (byte) (i10 | 128);
                this.f61639g++;
                i10 >>>= 7;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m58877I(long j10) {
        if (AbstractC9853ff.f61764c) {
            long j11 = this.f61638f;
            while (true) {
                long j12 = j10 & (-128);
                int i10 = (int) j10;
                byte[] bArr = this.f61636d;
                if (j12 == 0) {
                    int i11 = this.f61638f;
                    this.f61638f = i11 + 1;
                    C9936ji.m59159s(bArr, i11, (byte) i10);
                    this.f61639g += (int) (((long) this.f61638f) - j11);
                    return;
                }
                int i12 = this.f61638f;
                this.f61638f = i12 + 1;
                C9936ji.m59159s(bArr, i12, (byte) (i10 | 128));
                j10 >>>= 7;
            }
        } else {
            while (true) {
                long j13 = j10 & (-128);
                int i13 = (int) j10;
                byte[] bArr2 = this.f61636d;
                if (j13 == 0) {
                    int i14 = this.f61638f;
                    this.f61638f = i14 + 1;
                    bArr2[i14] = (byte) i13;
                    this.f61639g++;
                    return;
                }
                int i15 = this.f61638f;
                this.f61638f = i15 + 1;
                bArr2[i15] = (byte) (i13 | 128);
                this.f61639g++;
                j10 >>>= 7;
            }
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: l */
    public final int mo58878l() {
        throw null;
    }
}
