package org.bouncycastle.pqc.crypto.gmss;

import java.lang.reflect.Array;
import java.security.SecureRandom;
import java.util.Vector;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSRandom;
import org.bouncycastle.pqc.crypto.gmss.util.WinternitzOTSVerify;
import org.bouncycastle.pqc.crypto.gmss.util.WinternitzOTSignature;

/* JADX INFO: loaded from: classes5.dex */
public class GMSSKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    public static final String OID = "1.3.6.1.4.1.8301.3.1.3.3";

    /* JADX INFO: renamed from: K */
    private int[] f88480K;
    private byte[][] currentRootSigs;
    private byte[][] currentSeeds;
    private GMSSDigestProvider digestProvider;
    private GMSSParameters gmssPS;
    private GMSSKeyGenerationParameters gmssParams;
    private GMSSRandom gmssRandom;
    private int[] heightOfTrees;
    private boolean initialized = false;
    private int mdLength;
    private Digest messDigestTree;
    private byte[][] nextNextSeeds;
    private int numLayer;
    private int[] otsIndex;

    public GMSSKeyPairGenerator(GMSSDigestProvider gMSSDigestProvider) {
        this.digestProvider = gMSSDigestProvider;
        Digest digest = gMSSDigestProvider.get();
        this.messDigestTree = digest;
        this.mdLength = digest.getDigestSize();
        this.gmssRandom = new GMSSRandom(this.messDigestTree);
    }

    private AsymmetricCipherKeyPair genKeyPair() {
        int i10;
        Class cls;
        int i11;
        int i12;
        if (!this.initialized) {
            initializeDefault();
        }
        int i13 = this.numLayer;
        byte[][][] bArr = new byte[i13][][];
        byte[][][] bArr2 = new byte[i13 - 1][][];
        Treehash[][] treehashArr = new Treehash[i13][];
        Treehash[][] treehashArr2 = new Treehash[i13 - 1][];
        Vector[] vectorArr = new Vector[i13];
        Vector[] vectorArr2 = new Vector[i13 - 1];
        Vector[][] vectorArr3 = new Vector[i13][];
        char c10 = 1;
        Vector[][] vectorArr4 = new Vector[i13 - 1][];
        int i14 = 0;
        while (true) {
            i10 = this.numLayer;
            cls = Byte.TYPE;
            if (i14 >= i10) {
                break;
            }
            int i15 = this.heightOfTrees[i14];
            char c11 = c10;
            int[] iArr = new int[2];
            iArr[c11] = this.mdLength;
            iArr[0] = i15;
            bArr[i14] = (byte[][]) Array.newInstance((Class<?>) cls, iArr);
            int i16 = this.heightOfTrees[i14];
            treehashArr[i14] = new Treehash[i16 - this.f88480K[i14]];
            if (i14 > 0) {
                int i17 = i14 - 1;
                int[] iArr2 = new int[2];
                iArr2[c11] = this.mdLength;
                iArr2[0] = i16;
                bArr2[i17] = (byte[][]) Array.newInstance((Class<?>) cls, iArr2);
                treehashArr2[i17] = new Treehash[this.heightOfTrees[i14] - this.f88480K[i14]];
            }
            vectorArr[i14] = new Vector();
            if (i14 > 0) {
                vectorArr2[i14 - 1] = new Vector();
            }
            i14++;
            c10 = c11;
        }
        char c12 = c10;
        int[] iArr3 = new int[2];
        iArr3[c12] = this.mdLength;
        iArr3[0] = i10;
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, iArr3);
        int i18 = this.numLayer - 1;
        int[] iArr4 = new int[2];
        iArr4[c12] = this.mdLength;
        iArr4[0] = i18;
        byte[][] bArr4 = (byte[][]) Array.newInstance((Class<?>) cls, iArr4);
        int i19 = this.numLayer;
        int[] iArr5 = new int[2];
        iArr5[c12] = this.mdLength;
        iArr5[0] = i19;
        byte[][] bArr5 = (byte[][]) Array.newInstance((Class<?>) cls, iArr5);
        int i20 = 0;
        while (true) {
            i11 = this.numLayer;
            if (i20 >= i11) {
                break;
            }
            System.arraycopy(this.currentSeeds[i20], 0, bArr5[i20], 0, this.mdLength);
            i20++;
            bArr5 = bArr5;
            bArr3 = bArr3;
        }
        byte[][] bArr6 = bArr5;
        byte[][] bArr7 = bArr3;
        int[] iArr6 = new int[2];
        iArr6[c12] = this.mdLength;
        iArr6[0] = i11 - 1;
        this.currentRootSigs = (byte[][]) Array.newInstance((Class<?>) cls, iArr6);
        int i21 = this.numLayer - 1;
        while (true) {
            i12 = this.numLayer;
            if (i21 < 0) {
                break;
            }
            GMSSRootCalc gMSSRootCalcGenerateCurrentAuthpathAndRoot = i21 == i12 + (-1) ? generateCurrentAuthpathAndRoot(null, vectorArr[i21], bArr6[i21], i21) : generateCurrentAuthpathAndRoot(bArr7[i21 + 1], vectorArr[i21], bArr6[i21], i21);
            int i22 = 0;
            while (i22 < this.heightOfTrees[i21]) {
                System.arraycopy(gMSSRootCalcGenerateCurrentAuthpathAndRoot.getAuthPath()[i22], 0, bArr[i21][i22], 0, this.mdLength);
                i22++;
                i21 = i21;
            }
            int i23 = i21;
            vectorArr3[i23] = gMSSRootCalcGenerateCurrentAuthpathAndRoot.getRetain();
            treehashArr[i23] = gMSSRootCalcGenerateCurrentAuthpathAndRoot.getTreehash();
            System.arraycopy(gMSSRootCalcGenerateCurrentAuthpathAndRoot.getRoot(), 0, bArr7[i23], 0, this.mdLength);
            i21 = i23 - 1;
        }
        int i24 = i12 - 2;
        while (i24 >= 0) {
            int i25 = i24 + 1;
            GMSSRootCalc gMSSRootCalcGenerateNextAuthpathAndRoot = generateNextAuthpathAndRoot(vectorArr2[i24], bArr6[i25], i25);
            int i26 = 0;
            while (i26 < this.heightOfTrees[i25]) {
                System.arraycopy(gMSSRootCalcGenerateNextAuthpathAndRoot.getAuthPath()[i26], 0, bArr2[i24][i26], 0, this.mdLength);
                i26++;
                gMSSRootCalcGenerateNextAuthpathAndRoot = gMSSRootCalcGenerateNextAuthpathAndRoot;
                i24 = i24;
            }
            GMSSRootCalc gMSSRootCalc = gMSSRootCalcGenerateNextAuthpathAndRoot;
            int i27 = i24;
            vectorArr4[i27] = gMSSRootCalc.getRetain();
            treehashArr2[i27] = gMSSRootCalc.getTreehash();
            System.arraycopy(gMSSRootCalc.getRoot(), 0, bArr4[i27], 0, this.mdLength);
            System.arraycopy(bArr6[i25], 0, this.nextNextSeeds[i27], 0, this.mdLength);
            i24 = i27 - 1;
        }
        return new AsymmetricCipherKeyPair((AsymmetricKeyParameter) new GMSSPublicKeyParameters(bArr7[0], this.gmssPS), (AsymmetricKeyParameter) new GMSSPrivateKeyParameters(this.currentSeeds, this.nextNextSeeds, bArr, bArr2, treehashArr, treehashArr2, vectorArr, vectorArr2, vectorArr3, vectorArr4, bArr4, this.currentRootSigs, this.gmssPS, this.digestProvider));
    }

    private GMSSRootCalc generateCurrentAuthpathAndRoot(byte[] bArr, Vector vector, byte[] bArr2, int i10) {
        byte[] bArrVerify;
        int i11 = this.mdLength;
        byte[] bArr3 = new byte[i11];
        byte[] bArr4 = new byte[i11];
        byte[] bArrNextSeed = this.gmssRandom.nextSeed(bArr2);
        GMSSRootCalc gMSSRootCalc = new GMSSRootCalc(this.heightOfTrees[i10], this.f88480K[i10], this.digestProvider);
        gMSSRootCalc.initialize(vector);
        int i12 = this.numLayer - 1;
        GMSSDigestProvider gMSSDigestProvider = this.digestProvider;
        if (i10 == i12) {
            bArrVerify = new WinternitzOTSignature(bArrNextSeed, gMSSDigestProvider.get(), this.otsIndex[i10]).getPublicKey();
        } else {
            this.currentRootSigs[i10] = new WinternitzOTSignature(bArrNextSeed, gMSSDigestProvider.get(), this.otsIndex[i10]).getSignature(bArr);
            bArrVerify = new WinternitzOTSVerify(this.digestProvider.get(), this.otsIndex[i10]).Verify(bArr, this.currentRootSigs[i10]);
        }
        gMSSRootCalc.update(bArrVerify);
        int i13 = 3;
        int i14 = 0;
        int i15 = 1;
        while (true) {
            int i16 = this.heightOfTrees[i10];
            if (i15 >= (1 << i16)) {
                break;
            }
            if (i15 == i13 && i14 < i16 - this.f88480K[i10]) {
                gMSSRootCalc.initializeTreehashSeed(bArr2, i14);
                i13 *= 2;
                i14++;
            }
            gMSSRootCalc.update(new WinternitzOTSignature(this.gmssRandom.nextSeed(bArr2), this.digestProvider.get(), this.otsIndex[i10]).getPublicKey());
            i15++;
        }
        if (gMSSRootCalc.wasFinished()) {
            return gMSSRootCalc;
        }
        System.err.println("Baum noch nicht fertig konstruiert!!!");
        return null;
    }

    private GMSSRootCalc generateNextAuthpathAndRoot(Vector vector, byte[] bArr, int i10) {
        byte[] bArr2 = new byte[this.numLayer];
        GMSSRootCalc gMSSRootCalc = new GMSSRootCalc(this.heightOfTrees[i10], this.f88480K[i10], this.digestProvider);
        gMSSRootCalc.initialize(vector);
        int i11 = 3;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = this.heightOfTrees[i10];
            if (i12 >= (1 << i14)) {
                break;
            }
            if (i12 == i11 && i13 < i14 - this.f88480K[i10]) {
                gMSSRootCalc.initializeTreehashSeed(bArr, i13);
                i11 *= 2;
                i13++;
            }
            gMSSRootCalc.update(new WinternitzOTSignature(this.gmssRandom.nextSeed(bArr), this.digestProvider.get(), this.otsIndex[i10]).getPublicKey());
            i12++;
        }
        if (gMSSRootCalc.wasFinished()) {
            return gMSSRootCalc;
        }
        System.err.println("N�chster Baum noch nicht fertig konstruiert!!!");
        return null;
    }

    private void initializeDefault() {
        initialize(new GMSSKeyGenerationParameters(null, new GMSSParameters(4, new int[]{10, 10, 10, 10}, new int[]{3, 3, 3, 3}, new int[]{2, 2, 2, 2})));
    }

    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
        return genKeyPair();
    }

    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters) {
        initialize(keyGenerationParameters);
    }

    public void initialize(KeyGenerationParameters keyGenerationParameters) {
        GMSSKeyGenerationParameters gMSSKeyGenerationParameters = (GMSSKeyGenerationParameters) keyGenerationParameters;
        this.gmssParams = gMSSKeyGenerationParameters;
        GMSSParameters gMSSParameters = new GMSSParameters(gMSSKeyGenerationParameters.getParameters().getNumOfLayers(), this.gmssParams.getParameters().getHeightOfTrees(), this.gmssParams.getParameters().getWinternitzParameter(), this.gmssParams.getParameters().getK());
        this.gmssPS = gMSSParameters;
        this.numLayer = gMSSParameters.getNumOfLayers();
        this.heightOfTrees = this.gmssPS.getHeightOfTrees();
        this.otsIndex = this.gmssPS.getWinternitzParameter();
        this.f88480K = this.gmssPS.getK();
        int[] iArr = {this.numLayer, this.mdLength};
        Class cls = Byte.TYPE;
        this.currentSeeds = (byte[][]) Array.newInstance((Class<?>) cls, iArr);
        this.nextNextSeeds = (byte[][]) Array.newInstance((Class<?>) cls, this.numLayer - 1, this.mdLength);
        SecureRandom random = keyGenerationParameters.getRandom();
        for (int i10 = 0; i10 < this.numLayer; i10++) {
            random.nextBytes(this.currentSeeds[i10]);
            this.gmssRandom.nextSeed(this.currentSeeds[i10]);
        }
        this.initialized = true;
    }

    public void initialize(int i10, SecureRandom secureRandom) {
        GMSSKeyGenerationParameters gMSSKeyGenerationParameters;
        if (i10 <= 10) {
            gMSSKeyGenerationParameters = new GMSSKeyGenerationParameters(secureRandom, new GMSSParameters(1, new int[]{10}, new int[]{3}, new int[]{2}));
        } else {
            gMSSKeyGenerationParameters = i10 <= 20 ? new GMSSKeyGenerationParameters(secureRandom, new GMSSParameters(2, new int[]{10, 10}, new int[]{5, 4}, new int[]{2, 2})) : new GMSSKeyGenerationParameters(secureRandom, new GMSSParameters(4, new int[]{10, 10, 10, 10}, new int[]{9, 9, 9, 3}, new int[]{2, 2, 2, 2}));
        }
        initialize(gMSSKeyGenerationParameters);
    }
}
