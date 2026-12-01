package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

/* JADX INFO: loaded from: classes5.dex */
public class RIPEMD128Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH = 16;

    /* JADX INFO: renamed from: H0 */
    private int f87859H0;

    /* JADX INFO: renamed from: H1 */
    private int f87860H1;

    /* JADX INFO: renamed from: H2 */
    private int f87861H2;

    /* JADX INFO: renamed from: H3 */
    private int f87862H3;

    /* JADX INFO: renamed from: X */
    private int[] f87863X;
    private int xOff;

    public RIPEMD128Digest() {
        this.f87863X = new int[16];
        reset();
    }

    /* JADX INFO: renamed from: F1 */
    private int m84683F1(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84687RL(i10 + m84688f1(i11, i12, i13) + i14, i15);
    }

    /* JADX INFO: renamed from: F2 */
    private int m84684F2(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84687RL(i10 + m84689f2(i11, i12, i13) + i14 + 1518500249, i15);
    }

    /* JADX INFO: renamed from: F3 */
    private int m84685F3(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84687RL(i10 + m84690f3(i11, i12, i13) + i14 + 1859775393, i15);
    }

    /* JADX INFO: renamed from: F4 */
    private int m84686F4(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84687RL(((i10 + m84691f4(i11, i12, i13)) + i14) - 1894007588, i15);
    }

    private int FF1(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84687RL(i10 + m84688f1(i11, i12, i13) + i14, i15);
    }

    private int FF2(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84687RL(i10 + m84689f2(i11, i12, i13) + i14 + 1836072691, i15);
    }

    private int FF3(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84687RL(i10 + m84690f3(i11, i12, i13) + i14 + 1548603684, i15);
    }

    private int FF4(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84687RL(i10 + m84691f4(i11, i12, i13) + i14 + 1352829926, i15);
    }

    /* JADX INFO: renamed from: RL */
    private int m84687RL(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private void copyIn(RIPEMD128Digest rIPEMD128Digest) {
        super.copyIn((GeneralDigest) rIPEMD128Digest);
        this.f87859H0 = rIPEMD128Digest.f87859H0;
        this.f87860H1 = rIPEMD128Digest.f87860H1;
        this.f87861H2 = rIPEMD128Digest.f87861H2;
        this.f87862H3 = rIPEMD128Digest.f87862H3;
        int[] iArr = rIPEMD128Digest.f87863X;
        System.arraycopy(iArr, 0, this.f87863X, 0, iArr.length);
        this.xOff = rIPEMD128Digest.xOff;
    }

    /* JADX INFO: renamed from: f1 */
    private int m84688f1(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    /* JADX INFO: renamed from: f2 */
    private int m84689f2(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    /* JADX INFO: renamed from: f3 */
    private int m84690f3(int i10, int i11, int i12) {
        return (i10 | (~i11)) ^ i12;
    }

    /* JADX INFO: renamed from: f4 */
    private int m84691f4(int i10, int i11, int i12) {
        return (i10 & i12) | (i11 & (~i12));
    }

    private void unpackWord(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new RIPEMD128Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        finish();
        unpackWord(this.f87859H0, bArr, i10);
        unpackWord(this.f87860H1, bArr, i10 + 4);
        unpackWord(this.f87861H2, bArr, i10 + 8);
        unpackWord(this.f87862H3, bArr, i10 + 12);
        reset();
        return 16;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "RIPEMD128";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processBlock() {
        int i10 = this.f87859H0;
        int i11 = this.f87860H1;
        int i12 = this.f87861H2;
        int i13 = this.f87862H3;
        int iM84683F1 = m84683F1(i10, i11, i12, i13, this.f87863X[0], 11);
        int iM84683F2 = m84683F1(i13, iM84683F1, i11, i12, this.f87863X[1], 14);
        int iM84683F3 = m84683F1(i12, iM84683F2, iM84683F1, i11, this.f87863X[2], 15);
        int iM84683F4 = m84683F1(i11, iM84683F3, iM84683F2, iM84683F1, this.f87863X[3], 12);
        int iM84683F5 = m84683F1(iM84683F1, iM84683F4, iM84683F3, iM84683F2, this.f87863X[4], 5);
        int iM84683F6 = m84683F1(iM84683F2, iM84683F5, iM84683F4, iM84683F3, this.f87863X[5], 8);
        int iM84683F7 = m84683F1(iM84683F3, iM84683F6, iM84683F5, iM84683F4, this.f87863X[6], 7);
        int iM84683F8 = m84683F1(iM84683F4, iM84683F7, iM84683F6, iM84683F5, this.f87863X[7], 9);
        int iM84683F9 = m84683F1(iM84683F5, iM84683F8, iM84683F7, iM84683F6, this.f87863X[8], 11);
        int iM84683F10 = m84683F1(iM84683F6, iM84683F9, iM84683F8, iM84683F7, this.f87863X[9], 13);
        int iM84683F11 = m84683F1(iM84683F7, iM84683F10, iM84683F9, iM84683F8, this.f87863X[10], 14);
        int iM84683F12 = m84683F1(iM84683F8, iM84683F11, iM84683F10, iM84683F9, this.f87863X[11], 15);
        int iM84683F13 = m84683F1(iM84683F9, iM84683F12, iM84683F11, iM84683F10, this.f87863X[12], 6);
        int iM84683F14 = m84683F1(iM84683F10, iM84683F13, iM84683F12, iM84683F11, this.f87863X[13], 7);
        int iM84683F15 = m84683F1(iM84683F11, iM84683F14, iM84683F13, iM84683F12, this.f87863X[14], 9);
        int iM84683F16 = m84683F1(iM84683F12, iM84683F15, iM84683F14, iM84683F13, this.f87863X[15], 8);
        int iM84684F2 = m84684F2(iM84683F13, iM84683F16, iM84683F15, iM84683F14, this.f87863X[7], 7);
        int iM84684F3 = m84684F2(iM84683F14, iM84684F2, iM84683F16, iM84683F15, this.f87863X[4], 6);
        int iM84684F4 = m84684F2(iM84683F15, iM84684F3, iM84684F2, iM84683F16, this.f87863X[13], 8);
        int iM84684F5 = m84684F2(iM84683F16, iM84684F4, iM84684F3, iM84684F2, this.f87863X[1], 13);
        int iM84684F6 = m84684F2(iM84684F2, iM84684F5, iM84684F4, iM84684F3, this.f87863X[10], 11);
        int iM84684F7 = m84684F2(iM84684F3, iM84684F6, iM84684F5, iM84684F4, this.f87863X[6], 9);
        int iM84684F8 = m84684F2(iM84684F4, iM84684F7, iM84684F6, iM84684F5, this.f87863X[15], 7);
        int iM84684F9 = m84684F2(iM84684F5, iM84684F8, iM84684F7, iM84684F6, this.f87863X[3], 15);
        int iM84684F10 = m84684F2(iM84684F6, iM84684F9, iM84684F8, iM84684F7, this.f87863X[12], 7);
        int iM84684F11 = m84684F2(iM84684F7, iM84684F10, iM84684F9, iM84684F8, this.f87863X[0], 12);
        int iM84684F12 = m84684F2(iM84684F8, iM84684F11, iM84684F10, iM84684F9, this.f87863X[9], 15);
        int iM84684F13 = m84684F2(iM84684F9, iM84684F12, iM84684F11, iM84684F10, this.f87863X[5], 9);
        int iM84684F14 = m84684F2(iM84684F10, iM84684F13, iM84684F12, iM84684F11, this.f87863X[2], 11);
        int iM84684F15 = m84684F2(iM84684F11, iM84684F14, iM84684F13, iM84684F12, this.f87863X[14], 7);
        int iM84684F16 = m84684F2(iM84684F12, iM84684F15, iM84684F14, iM84684F13, this.f87863X[11], 13);
        int iM84684F17 = m84684F2(iM84684F13, iM84684F16, iM84684F15, iM84684F14, this.f87863X[8], 12);
        int iM84685F3 = m84685F3(iM84684F14, iM84684F17, iM84684F16, iM84684F15, this.f87863X[3], 11);
        int iM84685F4 = m84685F3(iM84684F15, iM84685F3, iM84684F17, iM84684F16, this.f87863X[10], 13);
        int iM84685F5 = m84685F3(iM84684F16, iM84685F4, iM84685F3, iM84684F17, this.f87863X[14], 6);
        int iM84685F6 = m84685F3(iM84684F17, iM84685F5, iM84685F4, iM84685F3, this.f87863X[4], 7);
        int iM84685F7 = m84685F3(iM84685F3, iM84685F6, iM84685F5, iM84685F4, this.f87863X[9], 14);
        int iM84685F8 = m84685F3(iM84685F4, iM84685F7, iM84685F6, iM84685F5, this.f87863X[15], 9);
        int iM84685F9 = m84685F3(iM84685F5, iM84685F8, iM84685F7, iM84685F6, this.f87863X[8], 13);
        int iM84685F10 = m84685F3(iM84685F6, iM84685F9, iM84685F8, iM84685F7, this.f87863X[1], 15);
        int iM84685F11 = m84685F3(iM84685F7, iM84685F10, iM84685F9, iM84685F8, this.f87863X[2], 14);
        int iM84685F12 = m84685F3(iM84685F8, iM84685F11, iM84685F10, iM84685F9, this.f87863X[7], 8);
        int iM84685F13 = m84685F3(iM84685F9, iM84685F12, iM84685F11, iM84685F10, this.f87863X[0], 13);
        int iM84685F14 = m84685F3(iM84685F10, iM84685F13, iM84685F12, iM84685F11, this.f87863X[6], 6);
        int iM84685F15 = m84685F3(iM84685F11, iM84685F14, iM84685F13, iM84685F12, this.f87863X[13], 5);
        int iM84685F16 = m84685F3(iM84685F12, iM84685F15, iM84685F14, iM84685F13, this.f87863X[11], 12);
        int iM84685F17 = m84685F3(iM84685F13, iM84685F16, iM84685F15, iM84685F14, this.f87863X[5], 7);
        int iM84685F18 = m84685F3(iM84685F14, iM84685F17, iM84685F16, iM84685F15, this.f87863X[12], 5);
        int iM84686F4 = m84686F4(iM84685F15, iM84685F18, iM84685F17, iM84685F16, this.f87863X[1], 11);
        int iM84686F5 = m84686F4(iM84685F16, iM84686F4, iM84685F18, iM84685F17, this.f87863X[9], 12);
        int iM84686F6 = m84686F4(iM84685F17, iM84686F5, iM84686F4, iM84685F18, this.f87863X[11], 14);
        int iM84686F7 = m84686F4(iM84685F18, iM84686F6, iM84686F5, iM84686F4, this.f87863X[10], 15);
        int iM84686F8 = m84686F4(iM84686F4, iM84686F7, iM84686F6, iM84686F5, this.f87863X[0], 14);
        int iM84686F9 = m84686F4(iM84686F5, iM84686F8, iM84686F7, iM84686F6, this.f87863X[8], 15);
        int iM84686F10 = m84686F4(iM84686F6, iM84686F9, iM84686F8, iM84686F7, this.f87863X[12], 9);
        int iM84686F11 = m84686F4(iM84686F7, iM84686F10, iM84686F9, iM84686F8, this.f87863X[4], 8);
        int iM84686F12 = m84686F4(iM84686F8, iM84686F11, iM84686F10, iM84686F9, this.f87863X[13], 9);
        int iM84686F13 = m84686F4(iM84686F9, iM84686F12, iM84686F11, iM84686F10, this.f87863X[3], 14);
        int iM84686F14 = m84686F4(iM84686F10, iM84686F13, iM84686F12, iM84686F11, this.f87863X[7], 5);
        int iM84686F15 = m84686F4(iM84686F11, iM84686F14, iM84686F13, iM84686F12, this.f87863X[15], 6);
        int iM84686F16 = m84686F4(iM84686F12, iM84686F15, iM84686F14, iM84686F13, this.f87863X[14], 8);
        int iM84686F17 = m84686F4(iM84686F13, iM84686F16, iM84686F15, iM84686F14, this.f87863X[5], 6);
        int iM84686F18 = m84686F4(iM84686F14, iM84686F17, iM84686F16, iM84686F15, this.f87863X[6], 5);
        int iM84686F19 = m84686F4(iM84686F15, iM84686F18, iM84686F17, iM84686F16, this.f87863X[2], 12);
        int iFF4 = FF4(i10, i11, i12, i13, this.f87863X[5], 8);
        int iFF5 = FF4(i13, iFF4, i11, i12, this.f87863X[14], 9);
        int iFF6 = FF4(i12, iFF5, iFF4, i11, this.f87863X[7], 9);
        int iFF7 = FF4(i11, iFF6, iFF5, iFF4, this.f87863X[0], 11);
        int iFF8 = FF4(iFF4, iFF7, iFF6, iFF5, this.f87863X[9], 13);
        int iFF9 = FF4(iFF5, iFF8, iFF7, iFF6, this.f87863X[2], 15);
        int iFF10 = FF4(iFF6, iFF9, iFF8, iFF7, this.f87863X[11], 15);
        int iFF11 = FF4(iFF7, iFF10, iFF9, iFF8, this.f87863X[4], 5);
        int iFF12 = FF4(iFF8, iFF11, iFF10, iFF9, this.f87863X[13], 7);
        int iFF13 = FF4(iFF9, iFF12, iFF11, iFF10, this.f87863X[6], 7);
        int iFF14 = FF4(iFF10, iFF13, iFF12, iFF11, this.f87863X[15], 8);
        int iFF15 = FF4(iFF11, iFF14, iFF13, iFF12, this.f87863X[8], 11);
        int iFF16 = FF4(iFF12, iFF15, iFF14, iFF13, this.f87863X[1], 14);
        int iFF17 = FF4(iFF13, iFF16, iFF15, iFF14, this.f87863X[10], 14);
        int iFF18 = FF4(iFF14, iFF17, iFF16, iFF15, this.f87863X[3], 12);
        int iFF19 = FF4(iFF15, iFF18, iFF17, iFF16, this.f87863X[12], 6);
        int iFF3 = FF3(iFF16, iFF19, iFF18, iFF17, this.f87863X[6], 9);
        int iFF20 = FF3(iFF17, iFF3, iFF19, iFF18, this.f87863X[11], 13);
        int iFF21 = FF3(iFF18, iFF20, iFF3, iFF19, this.f87863X[3], 15);
        int iFF22 = FF3(iFF19, iFF21, iFF20, iFF3, this.f87863X[7], 7);
        int iFF23 = FF3(iFF3, iFF22, iFF21, iFF20, this.f87863X[0], 12);
        int iFF24 = FF3(iFF20, iFF23, iFF22, iFF21, this.f87863X[13], 8);
        int iFF25 = FF3(iFF21, iFF24, iFF23, iFF22, this.f87863X[5], 9);
        int iFF26 = FF3(iFF22, iFF25, iFF24, iFF23, this.f87863X[10], 11);
        int iFF27 = FF3(iFF23, iFF26, iFF25, iFF24, this.f87863X[14], 7);
        int iFF28 = FF3(iFF24, iFF27, iFF26, iFF25, this.f87863X[15], 7);
        int iFF29 = FF3(iFF25, iFF28, iFF27, iFF26, this.f87863X[8], 12);
        int iFF30 = FF3(iFF26, iFF29, iFF28, iFF27, this.f87863X[12], 7);
        int iFF31 = FF3(iFF27, iFF30, iFF29, iFF28, this.f87863X[4], 6);
        int iFF32 = FF3(iFF28, iFF31, iFF30, iFF29, this.f87863X[9], 15);
        int iFF33 = FF3(iFF29, iFF32, iFF31, iFF30, this.f87863X[1], 13);
        int iFF34 = FF3(iFF30, iFF33, iFF32, iFF31, this.f87863X[2], 11);
        int iFF2 = FF2(iFF31, iFF34, iFF33, iFF32, this.f87863X[15], 9);
        int iFF35 = FF2(iFF32, iFF2, iFF34, iFF33, this.f87863X[5], 7);
        int iFF36 = FF2(iFF33, iFF35, iFF2, iFF34, this.f87863X[1], 15);
        int iFF37 = FF2(iFF34, iFF36, iFF35, iFF2, this.f87863X[3], 11);
        int iFF38 = FF2(iFF2, iFF37, iFF36, iFF35, this.f87863X[7], 8);
        int iFF39 = FF2(iFF35, iFF38, iFF37, iFF36, this.f87863X[14], 6);
        int iFF40 = FF2(iFF36, iFF39, iFF38, iFF37, this.f87863X[6], 6);
        int iFF41 = FF2(iFF37, iFF40, iFF39, iFF38, this.f87863X[9], 14);
        int iFF42 = FF2(iFF38, iFF41, iFF40, iFF39, this.f87863X[11], 12);
        int iFF43 = FF2(iFF39, iFF42, iFF41, iFF40, this.f87863X[8], 13);
        int iFF44 = FF2(iFF40, iFF43, iFF42, iFF41, this.f87863X[12], 5);
        int iFF45 = FF2(iFF41, iFF44, iFF43, iFF42, this.f87863X[2], 14);
        int iFF46 = FF2(iFF42, iFF45, iFF44, iFF43, this.f87863X[10], 13);
        int iFF47 = FF2(iFF43, iFF46, iFF45, iFF44, this.f87863X[0], 13);
        int iFF48 = FF2(iFF44, iFF47, iFF46, iFF45, this.f87863X[4], 7);
        int iFF49 = FF2(iFF45, iFF48, iFF47, iFF46, this.f87863X[13], 5);
        int iFF1 = FF1(iFF46, iFF49, iFF48, iFF47, this.f87863X[8], 15);
        int iFF50 = FF1(iFF47, iFF1, iFF49, iFF48, this.f87863X[6], 5);
        int iFF51 = FF1(iFF48, iFF50, iFF1, iFF49, this.f87863X[4], 8);
        int iFF52 = FF1(iFF49, iFF51, iFF50, iFF1, this.f87863X[1], 11);
        int iFF53 = FF1(iFF1, iFF52, iFF51, iFF50, this.f87863X[3], 14);
        int iFF54 = FF1(iFF50, iFF53, iFF52, iFF51, this.f87863X[11], 14);
        int iFF55 = FF1(iFF51, iFF54, iFF53, iFF52, this.f87863X[15], 6);
        int iFF56 = FF1(iFF52, iFF55, iFF54, iFF53, this.f87863X[0], 14);
        int iFF57 = FF1(iFF53, iFF56, iFF55, iFF54, this.f87863X[5], 6);
        int iFF58 = FF1(iFF54, iFF57, iFF56, iFF55, this.f87863X[12], 9);
        int iFF59 = FF1(iFF55, iFF58, iFF57, iFF56, this.f87863X[2], 12);
        int iFF60 = FF1(iFF56, iFF59, iFF58, iFF57, this.f87863X[13], 9);
        int iFF61 = FF1(iFF57, iFF60, iFF59, iFF58, this.f87863X[9], 12);
        int iFF62 = FF1(iFF58, iFF61, iFF60, iFF59, this.f87863X[7], 5);
        int iFF63 = FF1(iFF59, iFF62, iFF61, iFF60, this.f87863X[10], 15);
        int iFF64 = FF1(iFF60, iFF63, iFF62, iFF61, this.f87863X[14], 8);
        int i14 = iFF62 + iM84686F18 + this.f87860H1;
        this.f87860H1 = this.f87861H2 + iM84686F17 + iFF61;
        this.f87861H2 = this.f87862H3 + iM84686F16 + iFF64;
        this.f87862H3 = this.f87859H0 + iM84686F19 + iFF63;
        this.f87859H0 = i14;
        this.xOff = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f87863X;
            if (i15 == iArr.length) {
                return;
            }
            iArr[i15] = 0;
            i15++;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processLength(long j10) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f87863X;
        iArr[14] = (int) j10;
        iArr[15] = (int) (j10 >>> 32);
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i10) {
        int[] iArr = this.f87863X;
        int i11 = this.xOff;
        int i12 = i11 + 1;
        this.xOff = i12;
        iArr[i11] = ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        if (i12 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.f87859H0 = 1732584193;
        this.f87860H1 = -271733879;
        this.f87861H2 = -1732584194;
        this.f87862H3 = 271733878;
        this.xOff = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f87863X;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public RIPEMD128Digest(RIPEMD128Digest rIPEMD128Digest) {
        super(rIPEMD128Digest);
        this.f87863X = new int[16];
        copyIn(rIPEMD128Digest);
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((RIPEMD128Digest) memoable);
    }
}
