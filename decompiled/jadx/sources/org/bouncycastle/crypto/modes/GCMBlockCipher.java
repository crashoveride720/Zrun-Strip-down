package org.bouncycastle.crypto.modes;

import com.baidu.p055ar.C3091e0;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.C17169b;
import org.bouncycastle.crypto.fpe.C17170a;
import org.bouncycastle.crypto.macs.C17176b;
import org.bouncycastle.crypto.modes.gcm.BasicGCMExponentiator;
import org.bouncycastle.crypto.modes.gcm.GCMExponentiator;
import org.bouncycastle.crypto.modes.gcm.GCMMultiplier;
import org.bouncycastle.crypto.modes.gcm.GCMUtil;
import org.bouncycastle.crypto.modes.gcm.Tables4kGCMMultiplier;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class GCMBlockCipher implements AEADBlockCipher {
    private static final int BLOCK_SIZE = 16;

    /* JADX INFO: renamed from: H */
    private byte[] f88133H;

    /* JADX INFO: renamed from: J0 */
    private byte[] f88134J0;

    /* JADX INFO: renamed from: S */
    private byte[] f88135S;
    private byte[] S_at;
    private byte[] S_atPre;
    private byte[] atBlock;
    private int atBlockPos;
    private long atLength;
    private long atLengthPre;
    private int blocksRemaining;
    private byte[] bufBlock;
    private int bufOff;
    private BlockCipher cipher;
    private byte[] counter;
    private GCMExponentiator exp;
    private boolean forEncryption;
    private byte[] initialAssociatedText;
    private boolean initialised;
    private byte[] lastKey;
    private byte[] macBlock;
    private int macSize;
    private GCMMultiplier multiplier;
    private byte[] nonce;
    private long totalLength;

    public GCMBlockCipher(BlockCipher blockCipher, GCMMultiplier gCMMultiplier) {
        if (blockCipher.getBlockSize() != 16) {
            C16412h0.m82600a("cipher required with a block size of 16.");
            throw null;
        }
        gCMMultiplier = gCMMultiplier == null ? new Tables4kGCMMultiplier() : gCMMultiplier;
        this.cipher = blockCipher;
        this.multiplier = gCMMultiplier;
    }

    private void checkStatus() {
        if (this.initialised) {
            return;
        }
        C18248r0.m88772a(this.forEncryption ? "GCM cipher cannot be reused for encryption" : "GCM cipher needs to be initialised");
    }

    private void gHASH(byte[] bArr, byte[] bArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11 += 16) {
            gHASHPartial(bArr, bArr2, i11, Math.min(i10 - i11, 16));
        }
    }

    private void gHASHBlock(byte[] bArr, byte[] bArr2) {
        GCMUtil.xor(bArr, bArr2);
        this.multiplier.multiplyH(bArr);
    }

    private void gHASHPartial(byte[] bArr, byte[] bArr2, int i10, int i11) {
        GCMUtil.xor(bArr, bArr2, i10, i11);
        this.multiplier.multiplyH(bArr);
    }

    private void getNextCTRBlock(byte[] bArr) {
        int i10 = this.blocksRemaining;
        if (i10 == 0) {
            C18248r0.m88772a("Attempt to process too many blocks");
            return;
        }
        this.blocksRemaining = i10 - 1;
        byte[] bArr2 = this.counter;
        int i11 = (bArr2[15] & 255) + 1;
        bArr2[15] = (byte) i11;
        int i12 = (i11 >>> 8) + (bArr2[14] & 255);
        bArr2[14] = (byte) i12;
        int i13 = (i12 >>> 8) + (bArr2[13] & 255);
        bArr2[13] = (byte) i13;
        bArr2[12] = (byte) ((i13 >>> 8) + (bArr2[12] & 255));
        this.cipher.processBlock(bArr2, 0, bArr, 0);
    }

    private void initCipher() {
        if (this.atLength > 0) {
            System.arraycopy(this.S_at, 0, this.S_atPre, 0, 16);
            this.atLengthPre = this.atLength;
        }
        int i10 = this.atBlockPos;
        if (i10 > 0) {
            gHASHPartial(this.S_atPre, this.atBlock, 0, i10);
            this.atLengthPre += (long) this.atBlockPos;
        }
        if (this.atLengthPre > 0) {
            System.arraycopy(this.S_atPre, 0, this.f88135S, 0, 16);
        }
    }

    private void processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (bArr2.length - i11 < 16) {
            C17170a.m84760a("Output buffer too short");
            return;
        }
        if (this.totalLength == 0) {
            initCipher();
        }
        byte[] bArr3 = new byte[16];
        getNextCTRBlock(bArr3);
        if (this.forEncryption) {
            GCMUtil.xor(bArr3, bArr, i10);
            gHASHBlock(this.f88135S, bArr3);
            System.arraycopy(bArr3, 0, bArr2, i11, 16);
        } else {
            gHASHBlock(this.f88135S, bArr, i10);
            GCMUtil.xor(bArr3, 0, bArr, i10, bArr2, i11);
        }
        this.totalLength += 16;
    }

    private void processPartial(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        byte[] bArr3 = new byte[16];
        getNextCTRBlock(bArr3);
        if (this.forEncryption) {
            GCMUtil.xor(bArr, i10, bArr3, 0, i11);
            gHASHPartial(this.f88135S, bArr, i10, i11);
        } else {
            gHASHPartial(this.f88135S, bArr, i10, i11);
            GCMUtil.xor(bArr, i10, bArr3, 0, i11);
        }
        System.arraycopy(bArr, i10, bArr2, i12, i11);
        this.totalLength += (long) i11;
    }

    private void reset(boolean z10) {
        this.cipher.reset();
        this.f88135S = new byte[16];
        this.S_at = new byte[16];
        this.S_atPre = new byte[16];
        this.atBlock = new byte[16];
        this.atBlockPos = 0;
        this.atLength = 0L;
        this.atLengthPre = 0L;
        this.counter = Arrays.clone(this.f88134J0);
        this.blocksRemaining = -2;
        this.bufOff = 0;
        this.totalLength = 0L;
        byte[] bArr = this.bufBlock;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
        if (z10) {
            this.macBlock = null;
        }
        if (this.forEncryption) {
            this.initialised = false;
            return;
        }
        byte[] bArr2 = this.initialAssociatedText;
        if (bArr2 != null) {
            processAADBytes(bArr2, 0, bArr2.length);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if ((r14.length - r15) >= (r13.macSize + r0)) goto L9;
     */
    @Override // org.bouncycastle.crypto.modes.AEADCipher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int doFinal(byte[] bArr, int i10) throws InvalidCipherTextException, IllegalStateException {
        String str;
        GCMBlockCipher gCMBlockCipher;
        byte[] bArr2;
        int i11;
        checkStatus();
        if (this.totalLength == 0) {
            initCipher();
        }
        int i12 = this.bufOff;
        if (!this.forEncryption) {
            int i13 = this.macSize;
            if (i12 >= i13) {
                i12 -= i13;
                if (bArr.length - i10 < i12) {
                    C17170a.m84760a("Output buffer too short");
                    return 0;
                }
                int i14 = i12;
                if (i14 > 0) {
                    gCMBlockCipher = this;
                    bArr2 = bArr;
                    i11 = i10;
                    gCMBlockCipher.processPartial(this.bufBlock, 0, i14, bArr2, i11);
                } else {
                    gCMBlockCipher = this;
                    bArr2 = bArr;
                    i11 = i10;
                }
                long j10 = gCMBlockCipher.atLength;
                int i15 = gCMBlockCipher.atBlockPos;
                long j11 = j10 + ((long) i15);
                gCMBlockCipher.atLength = j11;
                if (j11 > gCMBlockCipher.atLengthPre) {
                    if (i15 > 0) {
                        gHASHPartial(gCMBlockCipher.S_at, gCMBlockCipher.atBlock, 0, i15);
                    }
                    if (gCMBlockCipher.atLengthPre > 0) {
                        GCMUtil.xor(gCMBlockCipher.S_at, gCMBlockCipher.S_atPre);
                    }
                    long j12 = ((gCMBlockCipher.totalLength * 8) + 127) >>> 7;
                    byte[] bArr3 = new byte[16];
                    if (gCMBlockCipher.exp == null) {
                        BasicGCMExponentiator basicGCMExponentiator = new BasicGCMExponentiator();
                        gCMBlockCipher.exp = basicGCMExponentiator;
                        basicGCMExponentiator.init(gCMBlockCipher.f88133H);
                    }
                    gCMBlockCipher.exp.exponentiateX(j12, bArr3);
                    GCMUtil.multiply(gCMBlockCipher.S_at, bArr3);
                    GCMUtil.xor(gCMBlockCipher.f88135S, gCMBlockCipher.S_at);
                }
                byte[] bArr4 = new byte[16];
                Pack.longToBigEndian(gCMBlockCipher.atLength * 8, bArr4, 0);
                Pack.longToBigEndian(gCMBlockCipher.totalLength * 8, bArr4, 8);
                gHASHBlock(gCMBlockCipher.f88135S, bArr4);
                byte[] bArr5 = new byte[16];
                gCMBlockCipher.cipher.processBlock(gCMBlockCipher.f88134J0, 0, bArr5, 0);
                GCMUtil.xor(bArr5, gCMBlockCipher.f88135S);
                int i16 = gCMBlockCipher.macSize;
                byte[] bArr6 = new byte[i16];
                gCMBlockCipher.macBlock = bArr6;
                System.arraycopy(bArr5, 0, bArr6, 0, i16);
                if (gCMBlockCipher.forEncryption) {
                    System.arraycopy(gCMBlockCipher.macBlock, 0, bArr2, gCMBlockCipher.bufOff + i11, gCMBlockCipher.macSize);
                    i14 += gCMBlockCipher.macSize;
                } else {
                    int i17 = gCMBlockCipher.macSize;
                    byte[] bArr7 = new byte[i17];
                    System.arraycopy(gCMBlockCipher.bufBlock, i14, bArr7, 0, i17);
                    str = Arrays.constantTimeAreEqual(gCMBlockCipher.macBlock, bArr7) ? "data too short" : "mac check in GCM failed";
                }
                reset(false);
                return i14;
            }
        }
        C17169b.m84759a(str);
        return 0;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName() + "/GCM";
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public byte[] getMac() {
        byte[] bArr = this.macBlock;
        return bArr == null ? new byte[this.macSize] : Arrays.clone(bArr);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int getOutputSize(int i10) {
        int i11 = i10 + this.bufOff;
        boolean z10 = this.forEncryption;
        int i12 = this.macSize;
        if (z10) {
            return i11 + i12;
        }
        if (i11 < i12) {
            return 0;
        }
        return i11 - i12;
    }

    @Override // org.bouncycastle.crypto.modes.AEADBlockCipher
    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int getUpdateOutputSize(int i10) {
        int i11 = i10 + this.bufOff;
        if (!this.forEncryption) {
            int i12 = this.macSize;
            if (i11 < i12) {
                return 0;
            }
            i11 -= i12;
        }
        return i11 - (i11 % 16);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void init(boolean z10, CipherParameters cipherParameters) throws IllegalArgumentException {
        byte[] iv;
        KeyParameter key;
        byte[] bArr;
        this.forEncryption = z10;
        this.macBlock = null;
        this.initialised = true;
        if (cipherParameters instanceof AEADParameters) {
            AEADParameters aEADParameters = (AEADParameters) cipherParameters;
            iv = aEADParameters.getNonce();
            this.initialAssociatedText = aEADParameters.getAssociatedText();
            int macSize = aEADParameters.getMacSize();
            if (macSize < 32 || macSize > 128 || macSize % 8 != 0) {
                C3091e0.m13616a("Invalid value for MAC size: ", macSize);
                return;
            } else {
                this.macSize = macSize / 8;
                key = aEADParameters.getKey();
            }
        } else {
            if (!(cipherParameters instanceof ParametersWithIV)) {
                C16412h0.m82600a("invalid parameters passed to GCM");
                return;
            }
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            iv = parametersWithIV.getIV();
            this.initialAssociatedText = null;
            this.macSize = 16;
            key = (KeyParameter) parametersWithIV.getParameters();
        }
        this.bufBlock = new byte[z10 ? 16 : this.macSize + 16];
        if (iv == null || iv.length < 1) {
            C16412h0.m82600a("IV must be at least 1 byte");
            return;
        }
        if (z10 && (bArr = this.nonce) != null && Arrays.areEqual(bArr, iv)) {
            if (key == null) {
                C16412h0.m82600a("cannot reuse nonce for GCM encryption");
                return;
            }
            byte[] bArr2 = this.lastKey;
            if (bArr2 != null && Arrays.areEqual(bArr2, key.getKey())) {
                C16412h0.m82600a("cannot reuse nonce for GCM encryption");
                return;
            }
        }
        this.nonce = iv;
        if (key != null) {
            this.lastKey = key.getKey();
        }
        if (key != null) {
            this.cipher.init(true, key);
            byte[] bArr3 = new byte[16];
            this.f88133H = bArr3;
            this.cipher.processBlock(bArr3, 0, bArr3, 0);
            this.multiplier.init(this.f88133H);
            this.exp = null;
        } else if (this.f88133H == null) {
            C16412h0.m82600a("Key must be specified in initial init");
            return;
        }
        byte[] bArr4 = new byte[16];
        this.f88134J0 = bArr4;
        byte[] bArr5 = this.nonce;
        if (bArr5.length == 12) {
            System.arraycopy(bArr5, 0, bArr4, 0, bArr5.length);
            this.f88134J0[15] = 1;
        } else {
            gHASH(bArr4, bArr5, bArr5.length);
            byte[] bArr6 = new byte[16];
            Pack.longToBigEndian(((long) this.nonce.length) * 8, bArr6, 8);
            gHASHBlock(this.f88134J0, bArr6);
        }
        this.f88135S = new byte[16];
        this.S_at = new byte[16];
        this.S_atPre = new byte[16];
        this.atBlock = new byte[16];
        this.atBlockPos = 0;
        this.atLength = 0L;
        this.atLengthPre = 0L;
        this.counter = Arrays.clone(this.f88134J0);
        this.blocksRemaining = -2;
        this.bufOff = 0;
        this.totalLength = 0L;
        byte[] bArr7 = this.initialAssociatedText;
        if (bArr7 != null) {
            processAADBytes(bArr7, 0, bArr7.length);
        }
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void processAADByte(byte b10) {
        checkStatus();
        byte[] bArr = this.atBlock;
        int i10 = this.atBlockPos;
        bArr[i10] = b10;
        int i11 = i10 + 1;
        this.atBlockPos = i11;
        if (i11 == 16) {
            gHASHBlock(this.S_at, bArr);
            this.atBlockPos = 0;
            this.atLength += 16;
        }
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void processAADBytes(byte[] bArr, int i10, int i11) {
        checkStatus();
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr2 = this.atBlock;
            int i13 = this.atBlockPos;
            bArr2[i13] = bArr[i10 + i12];
            int i14 = i13 + 1;
            this.atBlockPos = i14;
            if (i14 == 16) {
                gHASHBlock(this.S_at, bArr2);
                this.atBlockPos = 0;
                this.atLength += 16;
            }
        }
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int processByte(byte b10, byte[] bArr, int i10) throws DataLengthException {
        checkStatus();
        byte[] bArr2 = this.bufBlock;
        int i11 = this.bufOff;
        bArr2[i11] = b10;
        int i12 = i11 + 1;
        this.bufOff = i12;
        if (i12 != bArr2.length) {
            return 0;
        }
        processBlock(bArr2, 0, bArr, i10);
        if (this.forEncryption) {
            this.bufOff = 0;
        } else {
            byte[] bArr3 = this.bufBlock;
            System.arraycopy(bArr3, 16, bArr3, 0, this.macSize);
            this.bufOff = this.macSize;
        }
        return 16;
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException {
        int i13;
        checkStatus();
        if (bArr.length - i10 < i11) {
            C17176b.m84767a("Input buffer too short");
            return 0;
        }
        if (!this.forEncryption) {
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                byte[] bArr3 = this.bufBlock;
                int i16 = this.bufOff;
                bArr3[i16] = bArr[i10 + i15];
                int i17 = i16 + 1;
                this.bufOff = i17;
                if (i17 == bArr3.length) {
                    processBlock(bArr3, 0, bArr2, i12 + i14);
                    byte[] bArr4 = this.bufBlock;
                    System.arraycopy(bArr4, 16, bArr4, 0, this.macSize);
                    this.bufOff = this.macSize;
                    i14 += 16;
                }
            }
            return i14;
        }
        if (this.bufOff == 0) {
            i13 = 0;
            break;
        }
        while (true) {
            if (i11 <= 0) {
                i13 = 0;
                break;
            }
            i11--;
            byte[] bArr5 = this.bufBlock;
            int i18 = this.bufOff;
            int i19 = i10 + 1;
            bArr5[i18] = bArr[i10];
            int i20 = i18 + 1;
            this.bufOff = i20;
            if (i20 == 16) {
                processBlock(bArr5, 0, bArr2, i12);
                this.bufOff = 0;
                i13 = 16;
                i10 = i19;
                break;
            }
            i10 = i19;
        }
        while (i11 >= 16) {
            processBlock(bArr, i10, bArr2, i12 + i13);
            i10 += 16;
            i11 -= 16;
            i13 += 16;
        }
        if (i11 > 0) {
            System.arraycopy(bArr, i10, this.bufBlock, 0, i11);
            this.bufOff = i11;
        }
        return i13;
    }

    private void gHASHBlock(byte[] bArr, byte[] bArr2, int i10) {
        GCMUtil.xor(bArr, bArr2, i10);
        this.multiplier.multiplyH(bArr);
    }

    public GCMBlockCipher(BlockCipher blockCipher) {
        this(blockCipher, null);
    }

    @Override // org.bouncycastle.crypto.modes.AEADCipher
    public void reset() {
        reset(true);
    }
}
