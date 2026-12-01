package org.bouncycastle.crypto.digests;

import com.qix.library.command.CommandCode;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.MemoableResetException;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class SHA512tDigest extends LongDigest {
    private long H1t;
    private long H2t;
    private long H3t;
    private long H4t;
    private long H5t;
    private long H6t;
    private long H7t;
    private long H8t;
    private int digestLength;

    public SHA512tDigest(int i10) {
        if (i10 >= 512) {
            C16412h0.m82600a("bitLength cannot be >= 512");
            throw null;
        }
        if (i10 % 8 != 0) {
            C16412h0.m82600a("bitLength needs to be a multiple of 8");
            throw null;
        }
        if (i10 == 384) {
            C16412h0.m82600a("bitLength cannot be 384 use SHA384 instead");
            throw null;
        }
        int i11 = i10 / 8;
        this.digestLength = i11;
        tIvGenerate(i11 * 8);
        reset();
    }

    private static void intToBigEndian(int i10, byte[] bArr, int i11, int i12) {
        int iMin = Math.min(4, i12);
        while (true) {
            iMin--;
            if (iMin < 0) {
                return;
            } else {
                bArr[i11 + iMin] = (byte) (i10 >>> ((3 - iMin) * 8));
            }
        }
    }

    private static void longToBigEndian(long j10, byte[] bArr, int i10, int i11) {
        if (i11 > 0) {
            intToBigEndian((int) (j10 >>> 32), bArr, i10, i11);
            if (i11 > 4) {
                intToBigEndian((int) (j10 & 4294967295L), bArr, i10 + 4, i11 - 4);
            }
        }
    }

    private static int readDigestLength(byte[] bArr) {
        return Pack.bigEndianToInt(bArr, bArr.length - 4);
    }

    private void tIvGenerate(int i10) {
        this.f87835H1 = -3482333909917012819L;
        this.f87836H2 = 2216346199247487646L;
        this.f87837H3 = -7364697282686394994L;
        this.f87838H4 = 65953792586715988L;
        this.f87839H5 = -816286391624063116L;
        this.f87840H6 = 4512832404995164602L;
        this.f87841H7 = -5033199132376557362L;
        this.f87842H8 = -124578254951840548L;
        update(CommandCode.COMMAND_SHAVE_SWITCH);
        update(CommandCode.COMMAND_BIND_QR_CODE);
        update(CommandCode.COMMAND_SEND_NOTIFY);
        update(CommandCode.COMMAND_REQ_SPORT_DATA);
        update(CommandCode.COMMAND_SET_PAYMENT_INFO);
        update((byte) 49);
        update((byte) 50);
        update((byte) 47);
        if (i10 <= 100) {
            if (i10 > 10) {
            }
            update((byte) (i10 + 48));
            finish();
            this.H1t = this.f87835H1;
            this.H2t = this.f87836H2;
            this.H3t = this.f87837H3;
            this.H4t = this.f87838H4;
            this.H5t = this.f87839H5;
            this.H6t = this.f87840H6;
            this.H7t = this.f87841H7;
            this.H8t = this.f87842H8;
        }
        update((byte) ((i10 / 100) + 48));
        i10 %= 100;
        update((byte) ((i10 / 10) + 48));
        i10 %= 10;
        update((byte) (i10 + 48));
        finish();
        this.H1t = this.f87835H1;
        this.H2t = this.f87836H2;
        this.H3t = this.f87837H3;
        this.H4t = this.f87838H4;
        this.H5t = this.f87839H5;
        this.H6t = this.f87840H6;
        this.H7t = this.f87841H7;
        this.H8t = this.f87842H8;
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA512tDigest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        finish();
        longToBigEndian(this.f87835H1, bArr, i10, this.digestLength);
        longToBigEndian(this.f87836H2, bArr, i10 + 8, this.digestLength - 8);
        longToBigEndian(this.f87837H3, bArr, i10 + 16, this.digestLength - 16);
        longToBigEndian(this.f87838H4, bArr, i10 + 24, this.digestLength - 24);
        longToBigEndian(this.f87839H5, bArr, i10 + 32, this.digestLength - 32);
        longToBigEndian(this.f87840H6, bArr, i10 + 40, this.digestLength - 40);
        longToBigEndian(this.f87841H7, bArr, i10 + 48, this.digestLength - 48);
        longToBigEndian(this.f87842H8, bArr, i10 + 56, this.digestLength - 56);
        reset();
        return this.digestLength;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-512/" + Integer.toString(this.digestLength * 8);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return this.digestLength;
    }

    @Override // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        int encodedStateSize = getEncodedStateSize();
        byte[] bArr = new byte[encodedStateSize + 4];
        populateState(bArr);
        Pack.intToBigEndian(this.digestLength * 8, bArr, encodedStateSize);
        return bArr;
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        SHA512tDigest sHA512tDigest = (SHA512tDigest) memoable;
        if (this.digestLength != sHA512tDigest.digestLength) {
            throw new MemoableResetException("digestLength inappropriate in other");
        }
        super.copyIn(sHA512tDigest);
        this.H1t = sHA512tDigest.H1t;
        this.H2t = sHA512tDigest.H2t;
        this.H3t = sHA512tDigest.H3t;
        this.H4t = sHA512tDigest.H4t;
        this.H5t = sHA512tDigest.H5t;
        this.H6t = sHA512tDigest.H6t;
        this.H7t = sHA512tDigest.H7t;
        this.H8t = sHA512tDigest.H8t;
    }

    public SHA512tDigest(SHA512tDigest sHA512tDigest) {
        super(sHA512tDigest);
        this.digestLength = sHA512tDigest.digestLength;
        reset(sHA512tDigest);
    }

    public SHA512tDigest(byte[] bArr) {
        this(readDigestLength(bArr));
        restoreState(bArr);
    }

    @Override // org.bouncycastle.crypto.digests.LongDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.f87835H1 = this.H1t;
        this.f87836H2 = this.H2t;
        this.f87837H3 = this.H3t;
        this.f87838H4 = this.H4t;
        this.f87839H5 = this.H5t;
        this.f87840H6 = this.H6t;
        this.f87841H7 = this.H7t;
        this.f87842H8 = this.H8t;
    }
}
