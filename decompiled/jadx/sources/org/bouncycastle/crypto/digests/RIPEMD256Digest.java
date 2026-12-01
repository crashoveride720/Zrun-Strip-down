package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

/* JADX INFO: loaded from: classes5.dex */
public class RIPEMD256Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH = 32;

    /* JADX INFO: renamed from: H0 */
    private int f87870H0;

    /* JADX INFO: renamed from: H1 */
    private int f87871H1;

    /* JADX INFO: renamed from: H2 */
    private int f87872H2;

    /* JADX INFO: renamed from: H3 */
    private int f87873H3;

    /* JADX INFO: renamed from: H4 */
    private int f87874H4;

    /* JADX INFO: renamed from: H5 */
    private int f87875H5;

    /* JADX INFO: renamed from: H6 */
    private int f87876H6;

    /* JADX INFO: renamed from: H7 */
    private int f87877H7;

    /* JADX INFO: renamed from: X */
    private int[] f87878X;
    private int xOff;

    public RIPEMD256Digest() {
        this.f87878X = new int[16];
        reset();
    }

    /* JADX INFO: renamed from: F1 */
    private int m84698F1(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84702RL(i10 + m84703f1(i11, i12, i13) + i14, i15);
    }

    /* JADX INFO: renamed from: F2 */
    private int m84699F2(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84702RL(i10 + m84704f2(i11, i12, i13) + i14 + 1518500249, i15);
    }

    /* JADX INFO: renamed from: F3 */
    private int m84700F3(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84702RL(i10 + m84705f3(i11, i12, i13) + i14 + 1859775393, i15);
    }

    /* JADX INFO: renamed from: F4 */
    private int m84701F4(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84702RL(((i10 + m84706f4(i11, i12, i13)) + i14) - 1894007588, i15);
    }

    private int FF1(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84702RL(i10 + m84703f1(i11, i12, i13) + i14, i15);
    }

    private int FF2(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84702RL(i10 + m84704f2(i11, i12, i13) + i14 + 1836072691, i15);
    }

    private int FF3(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84702RL(i10 + m84705f3(i11, i12, i13) + i14 + 1548603684, i15);
    }

    private int FF4(int i10, int i11, int i12, int i13, int i14, int i15) {
        return m84702RL(i10 + m84706f4(i11, i12, i13) + i14 + 1352829926, i15);
    }

    /* JADX INFO: renamed from: RL */
    private int m84702RL(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private void copyIn(RIPEMD256Digest rIPEMD256Digest) {
        super.copyIn((GeneralDigest) rIPEMD256Digest);
        this.f87870H0 = rIPEMD256Digest.f87870H0;
        this.f87871H1 = rIPEMD256Digest.f87871H1;
        this.f87872H2 = rIPEMD256Digest.f87872H2;
        this.f87873H3 = rIPEMD256Digest.f87873H3;
        this.f87874H4 = rIPEMD256Digest.f87874H4;
        this.f87875H5 = rIPEMD256Digest.f87875H5;
        this.f87876H6 = rIPEMD256Digest.f87876H6;
        this.f87877H7 = rIPEMD256Digest.f87877H7;
        int[] iArr = rIPEMD256Digest.f87878X;
        System.arraycopy(iArr, 0, this.f87878X, 0, iArr.length);
        this.xOff = rIPEMD256Digest.xOff;
    }

    /* JADX INFO: renamed from: f1 */
    private int m84703f1(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    /* JADX INFO: renamed from: f2 */
    private int m84704f2(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    /* JADX INFO: renamed from: f3 */
    private int m84705f3(int i10, int i11, int i12) {
        return (i10 | (~i11)) ^ i12;
    }

    /* JADX INFO: renamed from: f4 */
    private int m84706f4(int i10, int i11, int i12) {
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
        return new RIPEMD256Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i10) {
        finish();
        unpackWord(this.f87870H0, bArr, i10);
        unpackWord(this.f87871H1, bArr, i10 + 4);
        unpackWord(this.f87872H2, bArr, i10 + 8);
        unpackWord(this.f87873H3, bArr, i10 + 12);
        unpackWord(this.f87874H4, bArr, i10 + 16);
        unpackWord(this.f87875H5, bArr, i10 + 20);
        unpackWord(this.f87876H6, bArr, i10 + 24);
        unpackWord(this.f87877H7, bArr, i10 + 28);
        reset();
        return 32;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "RIPEMD256";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 32;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processBlock() {
        int i10 = this.f87870H0;
        int i11 = this.f87871H1;
        int i12 = this.f87872H2;
        int i13 = this.f87873H3;
        int i14 = this.f87874H4;
        int i15 = this.f87875H5;
        int i16 = this.f87876H6;
        int i17 = this.f87877H7;
        int iM84698F1 = m84698F1(i10, i11, i12, i13, this.f87878X[0], 11);
        int iM84698F2 = m84698F1(i13, iM84698F1, i11, i12, this.f87878X[1], 14);
        int iM84698F3 = m84698F1(i12, iM84698F2, iM84698F1, i11, this.f87878X[2], 15);
        int iM84698F4 = m84698F1(i11, iM84698F3, iM84698F2, iM84698F1, this.f87878X[3], 12);
        int iM84698F5 = m84698F1(iM84698F1, iM84698F4, iM84698F3, iM84698F2, this.f87878X[4], 5);
        int iM84698F6 = m84698F1(iM84698F2, iM84698F5, iM84698F4, iM84698F3, this.f87878X[5], 8);
        int iM84698F7 = m84698F1(iM84698F3, iM84698F6, iM84698F5, iM84698F4, this.f87878X[6], 7);
        int iM84698F8 = m84698F1(iM84698F4, iM84698F7, iM84698F6, iM84698F5, this.f87878X[7], 9);
        int iM84698F9 = m84698F1(iM84698F5, iM84698F8, iM84698F7, iM84698F6, this.f87878X[8], 11);
        int iM84698F10 = m84698F1(iM84698F6, iM84698F9, iM84698F8, iM84698F7, this.f87878X[9], 13);
        int iM84698F11 = m84698F1(iM84698F7, iM84698F10, iM84698F9, iM84698F8, this.f87878X[10], 14);
        int iM84698F12 = m84698F1(iM84698F8, iM84698F11, iM84698F10, iM84698F9, this.f87878X[11], 15);
        int iM84698F13 = m84698F1(iM84698F9, iM84698F12, iM84698F11, iM84698F10, this.f87878X[12], 6);
        int iM84698F14 = m84698F1(iM84698F10, iM84698F13, iM84698F12, iM84698F11, this.f87878X[13], 7);
        int iM84698F15 = m84698F1(iM84698F11, iM84698F14, iM84698F13, iM84698F12, this.f87878X[14], 9);
        int iM84698F16 = m84698F1(iM84698F12, iM84698F15, iM84698F14, iM84698F13, this.f87878X[15], 8);
        int iFF4 = FF4(i14, i15, i16, i17, this.f87878X[5], 8);
        int iFF5 = FF4(i17, iFF4, i15, i16, this.f87878X[14], 9);
        int iFF6 = FF4(i16, iFF5, iFF4, i15, this.f87878X[7], 9);
        int iFF7 = FF4(i15, iFF6, iFF5, iFF4, this.f87878X[0], 11);
        int iFF8 = FF4(iFF4, iFF7, iFF6, iFF5, this.f87878X[9], 13);
        int iFF9 = FF4(iFF5, iFF8, iFF7, iFF6, this.f87878X[2], 15);
        int iFF10 = FF4(iFF6, iFF9, iFF8, iFF7, this.f87878X[11], 15);
        int iFF11 = FF4(iFF7, iFF10, iFF9, iFF8, this.f87878X[4], 5);
        int iFF12 = FF4(iFF8, iFF11, iFF10, iFF9, this.f87878X[13], 7);
        int iFF13 = FF4(iFF9, iFF12, iFF11, iFF10, this.f87878X[6], 7);
        int iFF14 = FF4(iFF10, iFF13, iFF12, iFF11, this.f87878X[15], 8);
        int iFF15 = FF4(iFF11, iFF14, iFF13, iFF12, this.f87878X[8], 11);
        int iFF16 = FF4(iFF12, iFF15, iFF14, iFF13, this.f87878X[1], 14);
        int iFF17 = FF4(iFF13, iFF16, iFF15, iFF14, this.f87878X[10], 14);
        int iFF18 = FF4(iFF14, iFF17, iFF16, iFF15, this.f87878X[3], 12);
        int iFF19 = FF4(iFF15, iFF18, iFF17, iFF16, this.f87878X[12], 6);
        int iM84699F2 = m84699F2(iFF16, iM84698F16, iM84698F15, iM84698F14, this.f87878X[7], 7);
        int iM84699F3 = m84699F2(iM84698F14, iM84699F2, iM84698F16, iM84698F15, this.f87878X[4], 6);
        int iM84699F4 = m84699F2(iM84698F15, iM84699F3, iM84699F2, iM84698F16, this.f87878X[13], 8);
        int iM84699F5 = m84699F2(iM84698F16, iM84699F4, iM84699F3, iM84699F2, this.f87878X[1], 13);
        int iM84699F6 = m84699F2(iM84699F2, iM84699F5, iM84699F4, iM84699F3, this.f87878X[10], 11);
        int iM84699F7 = m84699F2(iM84699F3, iM84699F6, iM84699F5, iM84699F4, this.f87878X[6], 9);
        int iM84699F8 = m84699F2(iM84699F4, iM84699F7, iM84699F6, iM84699F5, this.f87878X[15], 7);
        int iM84699F9 = m84699F2(iM84699F5, iM84699F8, iM84699F7, iM84699F6, this.f87878X[3], 15);
        int iM84699F10 = m84699F2(iM84699F6, iM84699F9, iM84699F8, iM84699F7, this.f87878X[12], 7);
        int iM84699F11 = m84699F2(iM84699F7, iM84699F10, iM84699F9, iM84699F8, this.f87878X[0], 12);
        int iM84699F12 = m84699F2(iM84699F8, iM84699F11, iM84699F10, iM84699F9, this.f87878X[9], 15);
        int iM84699F13 = m84699F2(iM84699F9, iM84699F12, iM84699F11, iM84699F10, this.f87878X[5], 9);
        int iM84699F14 = m84699F2(iM84699F10, iM84699F13, iM84699F12, iM84699F11, this.f87878X[2], 11);
        int iM84699F15 = m84699F2(iM84699F11, iM84699F14, iM84699F13, iM84699F12, this.f87878X[14], 7);
        int iM84699F16 = m84699F2(iM84699F12, iM84699F15, iM84699F14, iM84699F13, this.f87878X[11], 13);
        int iM84699F17 = m84699F2(iM84699F13, iM84699F16, iM84699F15, iM84699F14, this.f87878X[8], 12);
        int iFF3 = FF3(iM84698F13, iFF19, iFF18, iFF17, this.f87878X[6], 9);
        int iFF20 = FF3(iFF17, iFF3, iFF19, iFF18, this.f87878X[11], 13);
        int iFF21 = FF3(iFF18, iFF20, iFF3, iFF19, this.f87878X[3], 15);
        int iFF22 = FF3(iFF19, iFF21, iFF20, iFF3, this.f87878X[7], 7);
        int iFF23 = FF3(iFF3, iFF22, iFF21, iFF20, this.f87878X[0], 12);
        int iFF24 = FF3(iFF20, iFF23, iFF22, iFF21, this.f87878X[13], 8);
        int iFF25 = FF3(iFF21, iFF24, iFF23, iFF22, this.f87878X[5], 9);
        int iFF26 = FF3(iFF22, iFF25, iFF24, iFF23, this.f87878X[10], 11);
        int iFF27 = FF3(iFF23, iFF26, iFF25, iFF24, this.f87878X[14], 7);
        int iFF28 = FF3(iFF24, iFF27, iFF26, iFF25, this.f87878X[15], 7);
        int iFF29 = FF3(iFF25, iFF28, iFF27, iFF26, this.f87878X[8], 12);
        int iFF30 = FF3(iFF26, iFF29, iFF28, iFF27, this.f87878X[12], 7);
        int iFF31 = FF3(iFF27, iFF30, iFF29, iFF28, this.f87878X[4], 6);
        int iFF32 = FF3(iFF28, iFF31, iFF30, iFF29, this.f87878X[9], 15);
        int iFF33 = FF3(iFF29, iFF32, iFF31, iFF30, this.f87878X[1], 13);
        int iFF34 = FF3(iFF30, iFF33, iFF32, iFF31, this.f87878X[2], 11);
        int iM84700F3 = m84700F3(iM84699F14, iFF34, iM84699F16, iM84699F15, this.f87878X[3], 11);
        int iM84700F4 = m84700F3(iM84699F15, iM84700F3, iFF34, iM84699F16, this.f87878X[10], 13);
        int iM84700F5 = m84700F3(iM84699F16, iM84700F4, iM84700F3, iFF34, this.f87878X[14], 6);
        int iM84700F6 = m84700F3(iFF34, iM84700F5, iM84700F4, iM84700F3, this.f87878X[4], 7);
        int iM84700F7 = m84700F3(iM84700F3, iM84700F6, iM84700F5, iM84700F4, this.f87878X[9], 14);
        int iM84700F8 = m84700F3(iM84700F4, iM84700F7, iM84700F6, iM84700F5, this.f87878X[15], 9);
        int iM84700F9 = m84700F3(iM84700F5, iM84700F8, iM84700F7, iM84700F6, this.f87878X[8], 13);
        int iM84700F10 = m84700F3(iM84700F6, iM84700F9, iM84700F8, iM84700F7, this.f87878X[1], 15);
        int iM84700F11 = m84700F3(iM84700F7, iM84700F10, iM84700F9, iM84700F8, this.f87878X[2], 14);
        int iM84700F12 = m84700F3(iM84700F8, iM84700F11, iM84700F10, iM84700F9, this.f87878X[7], 8);
        int iM84700F13 = m84700F3(iM84700F9, iM84700F12, iM84700F11, iM84700F10, this.f87878X[0], 13);
        int iM84700F14 = m84700F3(iM84700F10, iM84700F13, iM84700F12, iM84700F11, this.f87878X[6], 6);
        int iM84700F15 = m84700F3(iM84700F11, iM84700F14, iM84700F13, iM84700F12, this.f87878X[13], 5);
        int iM84700F16 = m84700F3(iM84700F12, iM84700F15, iM84700F14, iM84700F13, this.f87878X[11], 12);
        int iM84700F17 = m84700F3(iM84700F13, iM84700F16, iM84700F15, iM84700F14, this.f87878X[5], 7);
        int iM84700F18 = m84700F3(iM84700F14, iM84700F17, iM84700F16, iM84700F15, this.f87878X[12], 5);
        int iFF2 = FF2(iFF31, iM84699F17, iFF33, iFF32, this.f87878X[15], 9);
        int iFF35 = FF2(iFF32, iFF2, iM84699F17, iFF33, this.f87878X[5], 7);
        int iFF36 = FF2(iFF33, iFF35, iFF2, iM84699F17, this.f87878X[1], 15);
        int iFF37 = FF2(iM84699F17, iFF36, iFF35, iFF2, this.f87878X[3], 11);
        int iFF38 = FF2(iFF2, iFF37, iFF36, iFF35, this.f87878X[7], 8);
        int iFF39 = FF2(iFF35, iFF38, iFF37, iFF36, this.f87878X[14], 6);
        int iFF40 = FF2(iFF36, iFF39, iFF38, iFF37, this.f87878X[6], 6);
        int iFF41 = FF2(iFF37, iFF40, iFF39, iFF38, this.f87878X[9], 14);
        int iFF42 = FF2(iFF38, iFF41, iFF40, iFF39, this.f87878X[11], 12);
        int iFF43 = FF2(iFF39, iFF42, iFF41, iFF40, this.f87878X[8], 13);
        int iFF44 = FF2(iFF40, iFF43, iFF42, iFF41, this.f87878X[12], 5);
        int iFF45 = FF2(iFF41, iFF44, iFF43, iFF42, this.f87878X[2], 14);
        int iFF46 = FF2(iFF42, iFF45, iFF44, iFF43, this.f87878X[10], 13);
        int iFF47 = FF2(iFF43, iFF46, iFF45, iFF44, this.f87878X[0], 13);
        int iFF48 = FF2(iFF44, iFF47, iFF46, iFF45, this.f87878X[4], 7);
        int iFF49 = FF2(iFF45, iFF48, iFF47, iFF46, this.f87878X[13], 5);
        int iM84701F4 = m84701F4(iM84700F15, iM84700F18, iFF48, iM84700F16, this.f87878X[1], 11);
        int iM84701F5 = m84701F4(iM84700F16, iM84701F4, iM84700F18, iFF48, this.f87878X[9], 12);
        int iM84701F6 = m84701F4(iFF48, iM84701F5, iM84701F4, iM84700F18, this.f87878X[11], 14);
        int iM84701F7 = m84701F4(iM84700F18, iM84701F6, iM84701F5, iM84701F4, this.f87878X[10], 15);
        int iM84701F8 = m84701F4(iM84701F4, iM84701F7, iM84701F6, iM84701F5, this.f87878X[0], 14);
        int iM84701F9 = m84701F4(iM84701F5, iM84701F8, iM84701F7, iM84701F6, this.f87878X[8], 15);
        int iM84701F10 = m84701F4(iM84701F6, iM84701F9, iM84701F8, iM84701F7, this.f87878X[12], 9);
        int iM84701F11 = m84701F4(iM84701F7, iM84701F10, iM84701F9, iM84701F8, this.f87878X[4], 8);
        int iM84701F12 = m84701F4(iM84701F8, iM84701F11, iM84701F10, iM84701F9, this.f87878X[13], 9);
        int iM84701F13 = m84701F4(iM84701F9, iM84701F12, iM84701F11, iM84701F10, this.f87878X[3], 14);
        int iM84701F14 = m84701F4(iM84701F10, iM84701F13, iM84701F12, iM84701F11, this.f87878X[7], 5);
        int iM84701F15 = m84701F4(iM84701F11, iM84701F14, iM84701F13, iM84701F12, this.f87878X[15], 6);
        int iM84701F16 = m84701F4(iM84701F12, iM84701F15, iM84701F14, iM84701F13, this.f87878X[14], 8);
        int iM84701F17 = m84701F4(iM84701F13, iM84701F16, iM84701F15, iM84701F14, this.f87878X[5], 6);
        int iM84701F18 = m84701F4(iM84701F14, iM84701F17, iM84701F16, iM84701F15, this.f87878X[6], 5);
        int iM84701F19 = m84701F4(iM84701F15, iM84701F18, iM84701F17, iM84701F16, this.f87878X[2], 12);
        int iFF1 = FF1(iFF46, iFF49, iM84700F17, iFF47, this.f87878X[8], 15);
        int iFF50 = FF1(iFF47, iFF1, iFF49, iM84700F17, this.f87878X[6], 5);
        int iFF51 = FF1(iM84700F17, iFF50, iFF1, iFF49, this.f87878X[4], 8);
        int iFF52 = FF1(iFF49, iFF51, iFF50, iFF1, this.f87878X[1], 11);
        int iFF53 = FF1(iFF1, iFF52, iFF51, iFF50, this.f87878X[3], 14);
        int iFF54 = FF1(iFF50, iFF53, iFF52, iFF51, this.f87878X[11], 14);
        int iFF55 = FF1(iFF51, iFF54, iFF53, iFF52, this.f87878X[15], 6);
        int iFF56 = FF1(iFF52, iFF55, iFF54, iFF53, this.f87878X[0], 14);
        int iFF57 = FF1(iFF53, iFF56, iFF55, iFF54, this.f87878X[5], 6);
        int iFF58 = FF1(iFF54, iFF57, iFF56, iFF55, this.f87878X[12], 9);
        int iFF59 = FF1(iFF55, iFF58, iFF57, iFF56, this.f87878X[2], 12);
        int iFF60 = FF1(iFF56, iFF59, iFF58, iFF57, this.f87878X[13], 9);
        int iFF61 = FF1(iFF57, iFF60, iFF59, iFF58, this.f87878X[9], 12);
        int iFF62 = FF1(iFF58, iFF61, iFF60, iFF59, this.f87878X[7], 5);
        int iFF63 = FF1(iFF59, iFF62, iFF61, iFF60, this.f87878X[10], 15);
        int iFF64 = FF1(iFF60, iFF63, iFF62, iFF61, this.f87878X[14], 8);
        this.f87870H0 += iM84701F16;
        this.f87871H1 += iM84701F19;
        this.f87872H2 += iM84701F18;
        this.f87873H3 += iFF62;
        this.f87874H4 += iFF61;
        this.f87875H5 += iFF64;
        this.f87876H6 += iFF63;
        this.f87877H7 += iM84701F17;
        this.xOff = 0;
        int i18 = 0;
        while (true) {
            int[] iArr = this.f87878X;
            if (i18 == iArr.length) {
                return;
            }
            iArr[i18] = 0;
            i18++;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processLength(long j10) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f87878X;
        iArr[14] = (int) j10;
        iArr[15] = (int) (j10 >>> 32);
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i10) {
        int[] iArr = this.f87878X;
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
        this.f87870H0 = 1732584193;
        this.f87871H1 = -271733879;
        this.f87872H2 = -1732584194;
        this.f87873H3 = 271733878;
        this.f87874H4 = 1985229328;
        this.f87875H5 = -19088744;
        this.f87876H6 = -1985229329;
        this.f87877H7 = 19088743;
        this.xOff = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f87878X;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public RIPEMD256Digest(RIPEMD256Digest rIPEMD256Digest) {
        super(rIPEMD256Digest);
        this.f87878X = new int[16];
        copyIn(rIPEMD256Digest);
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((RIPEMD256Digest) memoable);
    }
}
