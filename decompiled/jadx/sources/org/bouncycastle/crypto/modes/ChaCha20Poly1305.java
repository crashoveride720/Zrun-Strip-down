package org.bouncycastle.crypto.modes;

import com.baidu.p055ar.C3091e0;
import com.baidu.p057b.C3582i;
import com.umeng.analytics.pro.C11759a0;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.engines.C17169b;
import org.bouncycastle.crypto.engines.ChaCha7539Engine;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.macs.Poly1305;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class ChaCha20Poly1305 implements AEADCipher {
    private static final long AAD_LIMIT = -1;
    private static final int BUF_SIZE = 64;
    private static final long DATA_LIMIT = 274877906880L;
    private static final int KEY_SIZE = 32;
    private static final int MAC_SIZE = 16;
    private static final int NONCE_SIZE = 12;
    private static final byte[] ZEROES = new byte[15];
    private long aadCount;
    private final byte[] buf;
    private int bufPos;
    private final ChaCha7539Engine chacha20;
    private long dataCount;
    private byte[] initialAAD;
    private final byte[] key;
    private final byte[] mac;
    private final byte[] nonce;
    private final Mac poly1305;
    private int state;

    public static final class State {
        static final int DEC_AAD = 6;
        static final int DEC_DATA = 7;
        static final int DEC_FINAL = 8;
        static final int DEC_INIT = 5;
        static final int ENC_AAD = 2;
        static final int ENC_DATA = 3;
        static final int ENC_FINAL = 4;
        static final int ENC_INIT = 1;
        static final int UNINITIALIZED = 0;

        private State() {
        }
    }

    public ChaCha20Poly1305(Mac mac) {
        this.key = new byte[32];
        this.nonce = new byte[12];
        this.buf = new byte[80];
        this.mac = new byte[16];
        this.state = 0;
        if (mac == null) {
            C3582i.m15514a("'poly1305' cannot be null");
            throw null;
        }
        if (16 != mac.getMacSize()) {
            C16412h0.m82600a("'poly1305' must be a 128-bit MAC");
            throw null;
        }
        this.chacha20 = new ChaCha7539Engine();
        this.poly1305 = mac;
    }

    private void checkAAD() {
        int i10 = this.state;
        if (i10 == 1) {
            this.state = 2;
            return;
        }
        if (i10 != 2) {
            if (i10 == 4) {
                C18248r0.m88772a("ChaCha20Poly1305 cannot be reused for encryption");
            } else if (i10 == 5) {
                this.state = 6;
            } else {
                if (i10 == 6) {
                    return;
                }
                C11759a0.m64510a();
            }
        }
    }

    private void checkData() {
        switch (this.state) {
            case 1:
            case 2:
                finishAAD(3);
                break;
            case 3:
            case 7:
                break;
            case 4:
                C18248r0.m88772a("ChaCha20Poly1305 cannot be reused for encryption");
                break;
            case 5:
            case 6:
                finishAAD(7);
                break;
            default:
                C11759a0.m64510a();
                break;
        }
    }

    private void finishAAD(int i10) {
        padMAC(this.aadCount);
        this.state = i10;
    }

    private void finishData(int i10) {
        padMAC(this.dataCount);
        byte[] bArr = new byte[16];
        Pack.longToLittleEndian(this.aadCount, bArr, 0);
        Pack.longToLittleEndian(this.dataCount, bArr, 8);
        this.poly1305.update(bArr, 0, 16);
        this.poly1305.doFinal(this.mac, 0);
        this.state = i10;
    }

    private long incrementCount(long j10, int i10, long j11) {
        long j12 = i10;
        if (j10 - Long.MIN_VALUE <= (j11 - j12) - Long.MIN_VALUE) {
            return j10 + j12;
        }
        C18248r0.m88772a("Limit exceeded");
        return 0L;
    }

    private void initMAC() {
        byte[] bArr = new byte[64];
        try {
            this.chacha20.processBytes(bArr, 0, 64, bArr, 0);
            this.poly1305.init(new KeyParameter(bArr, 0, 32));
        } finally {
            Arrays.clear(bArr);
        }
    }

    private void padMAC(long j10) {
        int i10 = ((int) j10) & 15;
        if (i10 != 0) {
            this.poly1305.update(ZEROES, 0, 16 - i10);
        }
    }

    private void processData(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i12 > bArr2.length - i11) {
            C17170a.m84760a("Output buffer too short");
        } else {
            this.chacha20.processBytes(bArr, i10, i11, bArr2, i12);
            this.dataCount = incrementCount(this.dataCount, i11, DATA_LIMIT);
        }
    }

    private void reset(boolean z10, boolean z11) {
        Arrays.clear(this.buf);
        if (z10) {
            Arrays.clear(this.mac);
        }
        this.aadCount = 0L;
        this.dataCount = 0L;
        this.bufPos = 0;
        switch (this.state) {
            case 1:
            case 5:
                break;
            case 2:
            case 3:
            case 4:
                this.state = 4;
                return;
            case 6:
            case 7:
            case 8:
                this.state = 5;
                break;
            default:
                C11759a0.m64510a();
                return;
        }
        if (z11) {
            this.chacha20.reset();
        }
        initMAC();
        byte[] bArr = this.initialAAD;
        if (bArr != null) {
            processAADBytes(bArr, 0, bArr.length);
        }
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int doFinal(byte[] bArr, int i10) throws InvalidCipherTextException, IllegalStateException {
        int i11;
        int i12;
        if (bArr == null) {
            C3582i.m15514a("'out' cannot be null");
            return 0;
        }
        if (i10 < 0) {
            C16412h0.m82600a("'outOff' cannot be negative");
            return 0;
        }
        checkData();
        Arrays.clear(this.mac);
        int i13 = this.state;
        if (i13 == 3) {
            int i14 = this.bufPos;
            int i15 = i14 + 16;
            if (i10 > bArr.length - i15) {
                C17170a.m84760a("Output buffer too short");
                return 0;
            }
            if (i14 > 0) {
                processData(this.buf, 0, i14, bArr, i10);
                this.poly1305.update(bArr, i10, this.bufPos);
            }
            finishData(4);
            System.arraycopy(this.mac, 0, bArr, this.bufPos + i10, 16);
            i11 = i15;
        } else {
            if (i13 != 7) {
                C11759a0.m64510a();
                return 0;
            }
            int i16 = this.bufPos;
            if (i16 < 16) {
                C17169b.m84759a("data too short");
                return 0;
            }
            int i17 = i16 - 16;
            if (i10 > bArr.length - i17) {
                C17170a.m84760a("Output buffer too short");
                return 0;
            }
            if (i17 > 0) {
                this.poly1305.update(this.buf, 0, i17);
                i12 = i17;
                processData(this.buf, 0, i12, bArr, i10);
            } else {
                i12 = i17;
            }
            finishData(8);
            if (!Arrays.constantTimeAreEqual(16, this.mac, 0, this.buf, i12)) {
                C17169b.m84759a("mac check in ChaCha20Poly1305 failed");
                return 0;
            }
            i11 = i12;
        }
        reset(false, true);
        return i11;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public String getAlgorithmName() {
        return "ChaCha20Poly1305";
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public byte[] getMac() {
        return Arrays.clone(this.mac);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int getOutputSize(int i10) {
        int iMax = Math.max(0, i10) + this.bufPos;
        int i11 = this.state;
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return iMax + 16;
        }
        if (i11 == 5 || i11 == 6 || i11 == 7) {
            return Math.max(0, iMax - 16);
        }
        C11759a0.m64510a();
        return 0;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int getUpdateOutputSize(int i10) {
        int iMax = Math.max(0, i10) + this.bufPos;
        int i11 = this.state;
        if (i11 != 1 && i11 != 2 && i11 != 3) {
            if (i11 != 5 && i11 != 6 && i11 != 7) {
                C11759a0.m64510a();
                return 0;
            }
            iMax = Math.max(0, iMax - 16);
        }
        return iMax - (iMax % 64);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void init(boolean z10, CipherParameters cipherParameters) throws IllegalArgumentException {
        ParametersWithIV parametersWithIV;
        KeyParameter key;
        byte[] iv;
        if (cipherParameters instanceof AEADParameters) {
            AEADParameters aEADParameters = (AEADParameters) cipherParameters;
            int macSize = aEADParameters.getMacSize();
            if (128 != macSize) {
                C3091e0.m13616a("Invalid value for MAC size: ", macSize);
                return;
            }
            key = aEADParameters.getKey();
            iv = aEADParameters.getNonce();
            parametersWithIV = new ParametersWithIV(key, iv);
            this.initialAAD = aEADParameters.getAssociatedText();
        } else {
            if (!(cipherParameters instanceof ParametersWithIV)) {
                C16412h0.m82600a("invalid parameters passed to ChaCha20Poly1305");
                return;
            }
            parametersWithIV = (ParametersWithIV) cipherParameters;
            key = (KeyParameter) parametersWithIV.getParameters();
            iv = parametersWithIV.getIV();
            this.initialAAD = null;
        }
        if (key == null) {
            if (this.state == 0) {
                C16412h0.m82600a("Key must be specified in initial init");
                return;
            }
        } else if (32 != key.getKey().length) {
            C16412h0.m82600a("Key must be 256 bits");
            return;
        }
        if (iv == null || 12 != iv.length) {
            C16412h0.m82600a("Nonce must be 96 bits");
            return;
        }
        if (this.state != 0 && z10 && Arrays.areEqual(this.nonce, iv) && (key == null || Arrays.areEqual(this.key, key.getKey()))) {
            C16412h0.m82600a("cannot reuse nonce for ChaCha20Poly1305 encryption");
            return;
        }
        if (key != null) {
            System.arraycopy(key.getKey(), 0, this.key, 0, 32);
        }
        System.arraycopy(iv, 0, this.nonce, 0, 12);
        this.chacha20.init(true, parametersWithIV);
        this.state = z10 ? 1 : 5;
        reset(true, false);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void processAADByte(byte b10) {
        checkAAD();
        this.aadCount = incrementCount(this.aadCount, 1, -1L);
        this.poly1305.update(b10);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void processAADBytes(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            C3582i.m15514a("'in' cannot be null");
            return;
        }
        if (i10 < 0) {
            C16412h0.m82600a("'inOff' cannot be negative");
            return;
        }
        if (i11 < 0) {
            C16412h0.m82600a("'len' cannot be negative");
            return;
        }
        if (i10 > bArr.length - i11) {
            C17176b.m84767a("Input buffer too short");
            return;
        }
        checkAAD();
        if (i11 > 0) {
            this.aadCount = incrementCount(this.aadCount, i11, -1L);
            this.poly1305.update(bArr, i10, i11);
        }
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int processByte(byte b10, byte[] bArr, int i10) throws DataLengthException {
        checkData();
        int i11 = this.state;
        if (i11 == 3) {
            byte[] bArr2 = this.buf;
            int i12 = this.bufPos;
            bArr2[i12] = b10;
            int i13 = i12 + 1;
            this.bufPos = i13;
            if (i13 != 64) {
                return 0;
            }
            processData(bArr2, 0, 64, bArr, i10);
            this.poly1305.update(bArr, i10, 64);
            this.bufPos = 0;
            return 64;
        }
        if (i11 != 7) {
            C11759a0.m64510a();
            return 0;
        }
        byte[] bArr3 = this.buf;
        int i14 = this.bufPos;
        bArr3[i14] = b10;
        int i15 = i14 + 1;
        this.bufPos = i15;
        if (i15 != bArr3.length) {
            return 0;
        }
        this.poly1305.update(bArr3, 0, 64);
        processData(this.buf, 0, 64, bArr, i10);
        byte[] bArr4 = this.buf;
        System.arraycopy(bArr4, 64, bArr4, 0, 16);
        this.bufPos = 16;
        return 64;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        String str;
        int i13;
        int i14;
        if (bArr == null) {
            C3582i.m15514a("'in' cannot be null");
            return 0;
        }
        if (i10 < 0) {
            str = "'inOff' cannot be negative";
        } else if (i11 < 0) {
            str = "'len' cannot be negative";
        } else {
            if (i10 > bArr.length - i11) {
                C17176b.m84767a("Input buffer too short");
                return 0;
            }
            if (i12 >= 0) {
                checkData();
                int i15 = this.state;
                if (i15 != 3) {
                    if (i15 != 7) {
                        C11759a0.m64510a();
                        return 0;
                    }
                    int i16 = 0;
                    for (int i17 = 0; i17 < i11; i17++) {
                        byte[] bArr3 = this.buf;
                        int i18 = this.bufPos;
                        bArr3[i18] = bArr[i10 + i17];
                        int i19 = i18 + 1;
                        this.bufPos = i19;
                        if (i19 == bArr3.length) {
                            this.poly1305.update(bArr3, 0, 64);
                            processData(this.buf, 0, 64, bArr2, i12 + i16);
                            byte[] bArr4 = this.buf;
                            System.arraycopy(bArr4, 64, bArr4, 0, 16);
                            this.bufPos = 16;
                            i16 += 64;
                        }
                    }
                    return i16;
                }
                if (this.bufPos == 0) {
                    i13 = i10;
                    i14 = 0;
                    break;
                }
                while (true) {
                    if (i11 <= 0) {
                        i13 = i10;
                        i14 = 0;
                        break;
                    }
                    i11--;
                    byte[] bArr5 = this.buf;
                    int i20 = this.bufPos;
                    int i21 = i10 + 1;
                    bArr5[i20] = bArr[i10];
                    int i22 = i20 + 1;
                    this.bufPos = i22;
                    if (i22 == 64) {
                        processData(bArr5, 0, 64, bArr2, i12);
                        this.poly1305.update(bArr2, i12, 64);
                        this.bufPos = 0;
                        i14 = 64;
                        i13 = i21;
                        break;
                    }
                    i10 = i21;
                }
                while (i11 >= 64) {
                    int i23 = i12 + i14;
                    processData(bArr, i13, 64, bArr2, i23);
                    this.poly1305.update(bArr2, i23, 64);
                    i13 += 64;
                    i11 -= 64;
                    i14 += 64;
                }
                if (i11 > 0) {
                    System.arraycopy(bArr, i13, this.buf, 0, i11);
                    this.bufPos = i11;
                }
                return i14;
            }
            str = "'outOff' cannot be negative";
        }
        C16412h0.m82600a(str);
        return 0;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void reset() {
        reset(true, true);
    }

    public ChaCha20Poly1305() {
        this(new Poly1305());
    }
}
