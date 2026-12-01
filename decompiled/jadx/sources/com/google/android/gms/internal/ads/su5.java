package com.google.android.gms.internal.ads;

import com.android.mltcode.paycertification.utils.Constant;
import java.nio.ByteBuffer;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class su5 extends yz0 {

    /* JADX INFO: renamed from: i */
    public int f56616i;

    /* JADX INFO: renamed from: j */
    public boolean f56617j;

    /* JADX INFO: renamed from: k */
    public int f56618k;

    /* JADX INFO: renamed from: l */
    public long f56619l;

    /* JADX INFO: renamed from: n */
    public byte[] f56621n;

    /* JADX INFO: renamed from: q */
    public byte[] f56624q;

    /* JADX INFO: renamed from: m */
    public int f56620m = 0;

    /* JADX INFO: renamed from: o */
    public int f56622o = 0;

    /* JADX INFO: renamed from: p */
    public int f56623p = 0;

    public su5(long j10, float f10, long j11, int i10, short s10) {
        byte[] bArr = m93.f52495b;
        this.f56621n = bArr;
        this.f56624q = bArr;
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m55851s(byte b10, byte b11) {
        return Math.abs((b10 << 8) | (b11 & 255)) > 1024;
    }

    @Override // com.google.android.gms.internal.ads.xy0
    /* JADX INFO: renamed from: b */
    public final void mo48072b(ByteBuffer byteBuffer) {
        int iLimit;
        int i10;
        int iPosition;
        while (byteBuffer.hasRemaining() && !m58442g()) {
            if (this.f56618k != 0) {
                g64.m49637h(this.f56622o < this.f56621n.length);
                int iLimit2 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    } else {
                        if (m55851s(byteBuffer.get(iPosition2), byteBuffer.get(iPosition2 - 1))) {
                            int i11 = this.f56616i;
                            iLimit = i11 * (iPosition2 / i11);
                            break;
                        }
                        iPosition2 += 2;
                    }
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int i12 = this.f56622o;
                int i13 = this.f56623p;
                int i14 = i12 + i13;
                int length = this.f56621n.length;
                if (i14 < length) {
                    i10 = length - i14;
                } else {
                    i14 = i13 - (length - i12);
                    i10 = i12 - i14;
                }
                int iMin = Math.min(iPosition3, i10);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.f56621n, i14, iMin);
                int i15 = this.f56623p + iMin;
                this.f56623p = i15;
                g64.m49637h(i15 <= this.f56621n.length);
                boolean z10 = iLimit < iLimit2 && iPosition3 < i10;
                m55857o(z10);
                if (z10) {
                    this.f56618k = 0;
                    this.f56620m = 0;
                }
                byteBuffer.limit(iLimit2);
            } else {
                int iLimit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit3, byteBuffer.position() + this.f56621n.length));
                int iLimit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit4 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else {
                        if (m55851s(byteBuffer.get(iLimit4), byteBuffer.get(iLimit4 - 1))) {
                            int i16 = this.f56616i;
                            iPosition = ((iLimit4 / i16) * i16) + i16;
                            break;
                        }
                        iLimit4 -= 2;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.f56618k = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    m58441f(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit3);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: h */
    public final tu0 mo48562h(tu0 tu0Var) throws wx0 {
        if (tu0Var.f57389c == 2) {
            return tu0Var.f57387a == -1 ? tu0.f57386e : tu0Var;
        }
        throw new wx0("Unhandled input format:", tu0Var);
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: j */
    public final void mo55852j() {
        if (this.f56623p > 0) {
            m55857o(true);
            this.f56620m = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: k */
    public final void mo55853k(vw0 vw0Var) {
        if (zzc()) {
            int i10 = this.f60611b.f57388b;
            this.f56616i = i10 + i10;
            int iM55860r = m55860r(100000L) / 2;
            int i11 = this.f56616i;
            int i12 = (iM55860r / i11) * i11;
            int i13 = i12 + i12;
            if (this.f56621n.length != i13) {
                this.f56621n = new byte[i13];
                this.f56624q = new byte[i13];
            }
        }
        this.f56618k = 0;
        this.f56619l = 0L;
        this.f56620m = 0;
        this.f56622o = 0;
        this.f56623p = 0;
    }

    @Override // com.google.android.gms.internal.ads.yz0
    /* JADX INFO: renamed from: l */
    public final void mo55854l() {
        this.f56617j = false;
        byte[] bArr = m93.f52495b;
        this.f56621n = bArr;
        this.f56624q = bArr;
    }

    /* JADX INFO: renamed from: m */
    public final void m55855m(boolean z10) {
        this.f56617j = z10;
    }

    /* JADX INFO: renamed from: n */
    public final long m55856n() {
        return this.f56619l;
    }

    /* JADX INFO: renamed from: o */
    public final void m55857o(boolean z10) {
        int i10;
        int length;
        int i11 = this.f56623p;
        int length2 = this.f56621n.length;
        if (i11 != length2) {
            if (!z10) {
                return;
            } else {
                z10 = true;
            }
        }
        if (this.f56620m == 0) {
            if (z10) {
                m55859q(i11, 3);
                length = i11;
            } else {
                g64.m49637h(i11 >= (length2 >> 1));
                length = this.f56621n.length >> 1;
                m55859q(length, 0);
            }
            i10 = length;
        } else {
            int i12 = length2 >> 1;
            int i13 = i11 - i12;
            if (z10) {
                int iM55858p = m55858p(i13) + (this.f56621n.length >> 1);
                m55859q(iM55858p, 2);
                int i14 = i12 + i13;
                i10 = iM55858p;
                length = i14;
            } else {
                int iM55858p2 = m55858p(i13);
                m55859q(iM55858p2, 1);
                i10 = iM55858p2;
                length = i13;
            }
        }
        if (length % this.f56616i != 0) {
            C18248r0.m88772a(y64.m58148d("bytesConsumed is not aligned to frame size: %s", Integer.valueOf(length)));
            return;
        }
        g64.m49637h(i11 >= i10);
        this.f56623p -= length;
        int i15 = this.f56622o + length;
        this.f56622o = i15;
        this.f56622o = i15 % this.f56621n.length;
        int i16 = this.f56620m;
        int i17 = this.f56616i;
        this.f56620m = i16 + (i10 / i17);
        this.f56619l += (long) ((length - i10) / i17);
    }

    /* JADX INFO: renamed from: p */
    public final int m55858p(int i10) {
        int iM55860r = ((m55860r(2000000L) - this.f56620m) * this.f56616i) - (this.f56621n.length >> 1);
        g64.m49637h(iM55860r >= 0);
        int iMin = (int) Math.min((i10 * 0.2f) + 0.5f, iM55860r);
        int i11 = this.f56616i;
        return (iMin / i11) * i11;
    }

    /* JADX INFO: renamed from: q */
    public final void m55859q(int i10, int i11) {
        int i12;
        if (i10 == 0) {
            return;
        }
        g64.m49630a(this.f56623p >= i10);
        int i13 = this.f56622o;
        if (i11 == 2) {
            int i14 = this.f56623p;
            int i15 = i13 + i14;
            byte[] bArr = this.f56621n;
            int length = bArr.length;
            if (i15 <= length) {
                System.arraycopy(bArr, i15 - i10, this.f56624q, 0, i10);
            } else {
                int i16 = i14 - (length - i13);
                byte[] bArr2 = this.f56624q;
                if (i16 >= i10) {
                    System.arraycopy(bArr, i16 - i10, bArr2, 0, i10);
                } else {
                    int i17 = i10 - i16;
                    System.arraycopy(bArr, length - i17, bArr2, 0, i17);
                    System.arraycopy(this.f56621n, 0, this.f56624q, i17, i16);
                }
            }
        } else {
            int i18 = i13 + i10;
            byte[] bArr3 = this.f56621n;
            int length2 = bArr3.length;
            byte[] bArr4 = this.f56624q;
            if (i18 <= length2) {
                System.arraycopy(bArr3, i13, bArr4, 0, i10);
            } else {
                int i19 = length2 - i13;
                System.arraycopy(bArr3, i13, bArr4, 0, i19);
                System.arraycopy(this.f56621n, 0, this.f56624q, i19, i10 - i19);
            }
        }
        g64.m49633d(i10 % this.f56616i == 0, "sizeToOutput is not aligned to frame size: %s", i10);
        g64.m49637h(this.f56622o < this.f56621n.length);
        byte[] bArr5 = this.f56624q;
        g64.m49633d(i10 % this.f56616i == 0, "byteOutput size is not aligned to frame size %s", i10);
        if (i11 != 3) {
            for (int i20 = 0; i20 < i10; i20 += 2) {
                int i21 = i20 + 1;
                byte b10 = bArr5[i21];
                int i22 = bArr5[i20] & 255;
                int i23 = b10 << 8;
                if (i11 == 0) {
                    i12 = ((((i20 * 1000) / (i10 - 1)) * (-90)) / 1000) + 100;
                } else {
                    i12 = 10;
                    if (i11 == 2) {
                        i12 = 10 + (((Constant.RESULT_CODE_90000 * i20) / (i10 - 1)) / 1000);
                    }
                }
                int i24 = ((i23 | i22) * i12) / 100;
                if (i24 >= 32767) {
                    bArr5[i20] = -1;
                    bArr5[i21] = 127;
                } else if (i24 <= -32768) {
                    bArr5[i20] = 0;
                    bArr5[i21] = -128;
                } else {
                    bArr5[i20] = (byte) (i24 & 255);
                    bArr5[i21] = (byte) (i24 >> 8);
                }
            }
        }
        m58441f(i10).put(bArr5, 0, i10).flip();
    }

    /* JADX INFO: renamed from: r */
    public final int m55860r(long j10) {
        return (int) ((j10 * ((long) this.f60611b.f57387a)) / 1000000);
    }

    @Override // com.google.android.gms.internal.ads.yz0, com.google.android.gms.internal.ads.xy0
    public final boolean zzc() {
        return super.zzc() && this.f56617j;
    }
}
