package org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.engines.C17169b;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.prng.DigestRandomGenerator;
import org.bouncycastle.pqc.crypto.MessageEncryptor;
import org.bouncycastle.pqc.math.linearalgebra.ByteUtils;
import org.bouncycastle.pqc.math.linearalgebra.GF2Vector;
import org.bouncycastle.pqc.math.linearalgebra.IntegerFunctions;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class McElieceKobaraImaiCipher implements MessageEncryptor {
    private static final String DEFAULT_PRNG_NAME = "SHA1PRNG";
    public static final String OID = "1.3.6.1.4.1.8301.3.1.3.4.2.3";
    public static final byte[] PUBLIC_CONSTANT = "a predetermined public constant".getBytes();
    private boolean forEncryption;

    /* JADX INFO: renamed from: k */
    private int f88539k;
    McElieceCCA2KeyParameters key;
    private Digest messDigest;

    /* JADX INFO: renamed from: n */
    private int f88540n;

    /* JADX INFO: renamed from: sr */
    private SecureRandom f88541sr;

    /* JADX INFO: renamed from: t */
    private int f88542t;

    private void initCipherDecrypt(McElieceCCA2PrivateKeyParameters mcElieceCCA2PrivateKeyParameters) {
        this.messDigest = Utils.getDigest(mcElieceCCA2PrivateKeyParameters.getDigest());
        this.f88540n = mcElieceCCA2PrivateKeyParameters.getN();
        this.f88539k = mcElieceCCA2PrivateKeyParameters.getK();
        this.f88542t = mcElieceCCA2PrivateKeyParameters.getT();
    }

    private void initCipherEncrypt(McElieceCCA2PublicKeyParameters mcElieceCCA2PublicKeyParameters) {
        this.messDigest = Utils.getDigest(mcElieceCCA2PublicKeyParameters.getDigest());
        this.f88540n = mcElieceCCA2PublicKeyParameters.getN();
        this.f88539k = mcElieceCCA2PublicKeyParameters.getK();
        this.f88542t = mcElieceCCA2PublicKeyParameters.getT();
    }

    public int getKeySize(McElieceCCA2KeyParameters mcElieceCCA2KeyParameters) {
        if (mcElieceCCA2KeyParameters instanceof McElieceCCA2PublicKeyParameters) {
            return ((McElieceCCA2PublicKeyParameters) mcElieceCCA2KeyParameters).getN();
        }
        if (mcElieceCCA2KeyParameters instanceof McElieceCCA2PrivateKeyParameters) {
            return ((McElieceCCA2PrivateKeyParameters) mcElieceCCA2KeyParameters).getN();
        }
        C16412h0.m82600a("unsupported type");
        return 0;
    }

    @Override // org.bouncycastle.pqc.crypto.MessageEncryptor
    public void init(boolean z10, CipherParameters cipherParameters) {
        this.forEncryption = z10;
        if (!z10) {
            McElieceCCA2PrivateKeyParameters mcElieceCCA2PrivateKeyParameters = (McElieceCCA2PrivateKeyParameters) cipherParameters;
            this.key = mcElieceCCA2PrivateKeyParameters;
            initCipherDecrypt(mcElieceCCA2PrivateKeyParameters);
        } else {
            if (!(cipherParameters instanceof ParametersWithRandom)) {
                this.f88541sr = CryptoServicesRegistrar.getSecureRandom();
                McElieceCCA2PublicKeyParameters mcElieceCCA2PublicKeyParameters = (McElieceCCA2PublicKeyParameters) cipherParameters;
                this.key = mcElieceCCA2PublicKeyParameters;
                initCipherEncrypt(mcElieceCCA2PublicKeyParameters);
                return;
            }
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.f88541sr = parametersWithRandom.getRandom();
            McElieceCCA2PublicKeyParameters mcElieceCCA2PublicKeyParameters2 = (McElieceCCA2PublicKeyParameters) parametersWithRandom.getParameters();
            this.key = mcElieceCCA2PublicKeyParameters2;
            initCipherEncrypt(mcElieceCCA2PublicKeyParameters2);
        }
    }

    @Override // org.bouncycastle.pqc.crypto.MessageEncryptor
    public byte[] messageDecrypt(byte[] bArr) throws InvalidCipherTextException {
        String str;
        byte[] bArr2;
        if (this.forEncryption) {
            C18248r0.m88772a("cipher initialised for decryption");
            return null;
        }
        int i10 = this.f88540n >> 3;
        if (bArr.length >= i10) {
            int digestSize = this.messDigest.getDigestSize();
            int i11 = this.f88539k >> 3;
            int iBitLength = (IntegerFunctions.binomial(this.f88540n, this.f88542t).bitLength() - 1) >> 3;
            int length = bArr.length - i10;
            if (length > 0) {
                byte[][] bArrSplit = ByteUtils.split(bArr, length);
                bArr2 = bArrSplit[0];
                bArr = bArrSplit[1];
            } else {
                bArr2 = new byte[0];
            }
            GF2Vector[] gF2VectorArrDecryptionPrimitive = McElieceCCA2Primitives.decryptionPrimitive((McElieceCCA2PrivateKeyParameters) this.key, GF2Vector.OS2VP(this.f88540n, bArr));
            byte[] encoded = gF2VectorArrDecryptionPrimitive[0].getEncoded();
            GF2Vector gF2Vector = gF2VectorArrDecryptionPrimitive[1];
            if (encoded.length > i11) {
                encoded = ByteUtils.subArray(encoded, 0, i11);
            }
            byte[] bArrDecode = Conversions.decode(this.f88540n, this.f88542t, gF2Vector);
            if (bArrDecode.length < iBitLength) {
                byte[] bArr3 = new byte[iBitLength];
                System.arraycopy(bArrDecode, 0, bArr3, iBitLength - bArrDecode.length, bArrDecode.length);
                bArrDecode = bArr3;
            }
            byte[] bArrConcatenate = ByteUtils.concatenate(ByteUtils.concatenate(bArr2, bArrDecode), encoded);
            int length2 = bArrConcatenate.length - digestSize;
            byte[][] bArrSplit2 = ByteUtils.split(bArrConcatenate, digestSize);
            byte[] bArr4 = bArrSplit2[0];
            byte[] bArr5 = bArrSplit2[1];
            byte[] bArr6 = new byte[this.messDigest.getDigestSize()];
            this.messDigest.update(bArr5, 0, bArr5.length);
            this.messDigest.doFinal(bArr6, 0);
            for (int i12 = digestSize - 1; i12 >= 0; i12--) {
                bArr6[i12] = (byte) (bArr6[i12] ^ bArr4[i12]);
            }
            DigestRandomGenerator digestRandomGenerator = new DigestRandomGenerator(new SHA1Digest());
            digestRandomGenerator.addSeedMaterial(bArr6);
            byte[] bArr7 = new byte[length2];
            digestRandomGenerator.nextBytes(bArr7);
            for (int i13 = length2 - 1; i13 >= 0; i13--) {
                bArr7[i13] = (byte) (bArr7[i13] ^ bArr5[i13]);
            }
            byte[] bArr8 = PUBLIC_CONSTANT;
            byte[][] bArrSplit3 = ByteUtils.split(bArr7, length2 - bArr8.length);
            byte[] bArr9 = bArrSplit3[0];
            if (ByteUtils.equals(bArrSplit3[1], bArr8)) {
                return bArr9;
            }
            str = "Bad Padding: invalid ciphertext";
        } else {
            str = "Bad Padding: Ciphertext too short.";
        }
        C17169b.m84759a(str);
        return null;
    }

    @Override // org.bouncycastle.pqc.crypto.MessageEncryptor
    public byte[] messageEncrypt(byte[] bArr) {
        if (!this.forEncryption) {
            C18248r0.m88772a("cipher initialised for decryption");
            return null;
        }
        int digestSize = this.messDigest.getDigestSize();
        int i10 = this.f88539k >> 3;
        int iBitLength = (IntegerFunctions.binomial(this.f88540n, this.f88542t).bitLength() - 1) >> 3;
        byte[] bArr2 = PUBLIC_CONSTANT;
        int length = ((i10 + iBitLength) - digestSize) - bArr2.length;
        if (bArr.length > length) {
            length = bArr.length;
        }
        int length2 = bArr2.length + length;
        int i11 = ((length2 + digestSize) - i10) - iBitLength;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, length, bArr2.length);
        byte[] bArr4 = new byte[digestSize];
        this.f88541sr.nextBytes(bArr4);
        DigestRandomGenerator digestRandomGenerator = new DigestRandomGenerator(new SHA1Digest());
        digestRandomGenerator.addSeedMaterial(bArr4);
        byte[] bArr5 = new byte[length2];
        digestRandomGenerator.nextBytes(bArr5);
        for (int i12 = length2 - 1; i12 >= 0; i12--) {
            bArr5[i12] = (byte) (bArr5[i12] ^ bArr3[i12]);
        }
        byte[] bArr6 = new byte[this.messDigest.getDigestSize()];
        this.messDigest.update(bArr5, 0, length2);
        this.messDigest.doFinal(bArr6, 0);
        for (int i13 = digestSize - 1; i13 >= 0; i13--) {
            bArr6[i13] = (byte) (bArr6[i13] ^ bArr4[i13]);
        }
        byte[] bArrConcatenate = ByteUtils.concatenate(bArr6, bArr5);
        byte[] bArr7 = new byte[0];
        if (i11 > 0) {
            bArr7 = new byte[i11];
            System.arraycopy(bArrConcatenate, 0, bArr7, 0, i11);
        }
        byte[] bArr8 = new byte[iBitLength];
        System.arraycopy(bArrConcatenate, i11, bArr8, 0, iBitLength);
        byte[] bArr9 = new byte[i10];
        System.arraycopy(bArrConcatenate, iBitLength + i11, bArr9, 0, i10);
        byte[] encoded = McElieceCCA2Primitives.encryptionPrimitive((McElieceCCA2PublicKeyParameters) this.key, GF2Vector.OS2VP(this.f88539k, bArr9), Conversions.encode(this.f88540n, this.f88542t, bArr8)).getEncoded();
        return i11 > 0 ? ByteUtils.concatenate(bArr7, encoded) : encoded;
    }
}
