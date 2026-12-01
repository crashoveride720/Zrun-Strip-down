package com.android.mltcode.paycertification.sm2;

import androidx.annotation.Keep;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.SM2Engine;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithID;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.SM2Signer;
import org.bouncycastle.jcajce.provider.asymmetric.p537ec.BCECPrivateKey;
import org.bouncycastle.jcajce.provider.asymmetric.p537ec.BCECPublicKey;
import org.bouncycastle.math.p539ec.ECPoint;
import org.bouncycastle.math.p539ec.custom.p540gm.SM2P256V1Curve;
import p776z7.C21092h;
import p776z7.C21099o;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class SM2Util extends C21092h {
    public static final SM2P256V1Curve CURVE;
    public static final int CURVE_LEN;
    public static final ECDomainParameters DOMAIN_PARAMS;
    public static final ECPoint G_POINT;
    public static final EllipticCurve JDK_CURVE;
    public static final ECParameterSpec JDK_EC_SPEC;
    public static final java.security.spec.ECPoint JDK_G_POINT;
    public static final BigInteger SM2_ECC_A;
    public static final BigInteger SM2_ECC_B;
    public static final BigInteger SM2_ECC_GX;
    public static final BigInteger SM2_ECC_GY;
    public static final BigInteger SM2_ECC_H;
    public static final BigInteger SM2_ECC_N;
    public static final BigInteger SM2_ECC_P;
    public static final int SM3_DIGEST_LENGTH = 32;

    static {
        SM2P256V1Curve sM2P256V1Curve = new SM2P256V1Curve();
        CURVE = sM2P256V1Curve;
        BigInteger q10 = sM2P256V1Curve.getQ();
        SM2_ECC_P = q10;
        BigInteger bigInteger = sM2P256V1Curve.getA().toBigInteger();
        SM2_ECC_A = bigInteger;
        BigInteger bigInteger2 = sM2P256V1Curve.getB().toBigInteger();
        SM2_ECC_B = bigInteger2;
        BigInteger order = sM2P256V1Curve.getOrder();
        SM2_ECC_N = order;
        BigInteger cofactor = sM2P256V1Curve.getCofactor();
        SM2_ECC_H = cofactor;
        BigInteger bigInteger3 = new BigInteger("32C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7", 16);
        SM2_ECC_GX = bigInteger3;
        BigInteger bigInteger4 = new BigInteger("BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0", 16);
        SM2_ECC_GY = bigInteger4;
        ECPoint eCPointCreatePoint = sM2P256V1Curve.createPoint(bigInteger3, bigInteger4);
        G_POINT = eCPointCreatePoint;
        ECDomainParameters eCDomainParameters = new ECDomainParameters(sM2P256V1Curve, eCPointCreatePoint, order, cofactor);
        DOMAIN_PARAMS = eCDomainParameters;
        CURVE_LEN = BCECUtil.getCurveLength(eCDomainParameters);
        EllipticCurve ellipticCurve = new EllipticCurve(new ECFieldFp(q10), bigInteger, bigInteger2);
        JDK_CURVE = ellipticCurve;
        java.security.spec.ECPoint eCPoint = new java.security.spec.ECPoint(eCPointCreatePoint.getAffineXCoord().toBigInteger(), eCPointCreatePoint.getAffineYCoord().toBigInteger());
        JDK_G_POINT = eCPoint;
        JDK_EC_SPEC = new ECParameterSpec(ellipticCurve, eCPoint, order, cofactor.intValue());
    }

    public static byte[] decodeDERSM2Cipher(SM2Engine.Mode mode, byte[] bArr) throws Exception {
        byte[] octets;
        byte[] octets2;
        ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(bArr);
        byte[] byteArray = ((ASN1Integer) aSN1Sequence.getObjectAt(0)).getValue().toByteArray();
        byte[] byteArray2 = ((ASN1Integer) aSN1Sequence.getObjectAt(1)).getValue().toByteArray();
        byte[] bArrFixToCurveLengthBytes = fixToCurveLengthBytes(byteArray);
        byte[] bArrFixToCurveLengthBytes2 = fixToCurveLengthBytes(byteArray2);
        SM2Engine.Mode mode2 = SM2Engine.Mode.C1C2C3;
        if (mode == mode2) {
            octets = ((DEROctetString) aSN1Sequence.getObjectAt(2)).getOctets();
            octets2 = ((DEROctetString) aSN1Sequence.getObjectAt(3)).getOctets();
        } else {
            if (mode != SM2Engine.Mode.C1C3C2) {
                throw new Exception("Unsupported mode:" + mode);
            }
            byte[] octets3 = ((DEROctetString) aSN1Sequence.getObjectAt(2)).getOctets();
            octets = ((DEROctetString) aSN1Sequence.getObjectAt(3)).getOctets();
            octets2 = octets3;
        }
        byte[] bArr2 = new byte[bArrFixToCurveLengthBytes.length + 1 + bArrFixToCurveLengthBytes2.length + octets.length + octets2.length];
        bArr2[0] = 4;
        System.arraycopy(bArrFixToCurveLengthBytes, 0, bArr2, 1, bArrFixToCurveLengthBytes.length);
        int length = bArrFixToCurveLengthBytes.length + 1;
        System.arraycopy(bArrFixToCurveLengthBytes2, 0, bArr2, length, bArrFixToCurveLengthBytes2.length);
        int length2 = length + bArrFixToCurveLengthBytes2.length;
        if (mode == mode2) {
            System.arraycopy(octets, 0, bArr2, length2, octets.length);
            System.arraycopy(octets2, 0, bArr2, length2 + octets.length, octets2.length);
            return bArr2;
        }
        if (mode == SM2Engine.Mode.C1C3C2) {
            System.arraycopy(octets2, 0, bArr2, length2, octets2.length);
            System.arraycopy(octets, 0, bArr2, length2 + octets2.length, octets.length);
        }
        return bArr2;
    }

    public static byte[] decodeDERSM2Sign(byte[] bArr) {
        ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(bArr);
        byte[] byteArray = ((ASN1Integer) aSN1Sequence.getObjectAt(0)).getValue().toByteArray();
        byte[] byteArray2 = ((ASN1Integer) aSN1Sequence.getObjectAt(1)).getValue().toByteArray();
        byte[] bArrFixToCurveLengthBytes = fixToCurveLengthBytes(byteArray);
        byte[] bArrFixToCurveLengthBytes2 = fixToCurveLengthBytes(byteArray2);
        byte[] bArr2 = new byte[bArrFixToCurveLengthBytes.length + bArrFixToCurveLengthBytes2.length];
        System.arraycopy(bArrFixToCurveLengthBytes, 0, bArr2, 0, bArrFixToCurveLengthBytes.length);
        System.arraycopy(bArrFixToCurveLengthBytes2, 0, bArr2, bArrFixToCurveLengthBytes.length, bArrFixToCurveLengthBytes2.length);
        return bArr2;
    }

    public static byte[] decrypt(SM2Engine.Mode mode, ECPrivateKeyParameters eCPrivateKeyParameters, byte[] bArr) throws InvalidCipherTextException {
        SM2Engine sM2Engine = new SM2Engine(mode);
        sM2Engine.init(false, eCPrivateKeyParameters);
        return sM2Engine.processBlock(bArr, 0, bArr.length);
    }

    public static byte[] encodeSM2CipherToDER(SM2Engine.Mode mode, int i10, int i11, byte[] bArr) throws Exception {
        byte[] bArr2 = new byte[i10];
        byte[] bArr3 = new byte[i10];
        int length = (((bArr.length - i10) - i10) - 1) - i11;
        byte[] bArr4 = new byte[length];
        byte[] bArr5 = new byte[i11];
        System.arraycopy(bArr, 1, bArr2, 0, i10);
        int i12 = i10 + 1;
        System.arraycopy(bArr, i12, bArr3, 0, i10);
        int i13 = i12 + i10;
        SM2Engine.Mode mode2 = SM2Engine.Mode.C1C2C3;
        if (mode == mode2) {
            System.arraycopy(bArr, i13, bArr4, 0, length);
            System.arraycopy(bArr, i13 + length, bArr5, 0, i11);
        } else {
            if (mode != SM2Engine.Mode.C1C3C2) {
                throw new Exception("Unsupported mode:" + mode);
            }
            System.arraycopy(bArr, i13, bArr5, 0, i11);
            System.arraycopy(bArr, i13 + i11, bArr4, 0, length);
        }
        ASN1Encodable[] aSN1EncodableArr = new ASN1Encodable[4];
        aSN1EncodableArr[0] = new ASN1Integer(new BigInteger(1, bArr2));
        aSN1EncodableArr[1] = new ASN1Integer(new BigInteger(1, bArr3));
        if (mode == mode2) {
            aSN1EncodableArr[2] = new DEROctetString(bArr4);
            aSN1EncodableArr[3] = new DEROctetString(bArr5);
        } else if (mode == SM2Engine.Mode.C1C3C2) {
            aSN1EncodableArr[2] = new DEROctetString(bArr5);
            aSN1EncodableArr[3] = new DEROctetString(bArr4);
        }
        return new DERSequence(aSN1EncodableArr).getEncoded(ASN1Encoding.DER);
    }

    public static byte[] encodeSM2SignToDER(byte[] bArr) throws IOException {
        BigInteger bigInteger = new BigInteger(1, extractBytes(bArr, 0, 32));
        BigInteger bigInteger2 = new BigInteger(1, extractBytes(bArr, 32, 32));
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(bigInteger));
        aSN1EncodableVector.add(new ASN1Integer(bigInteger2));
        return new DERSequence(aSN1EncodableVector).getEncoded(ASN1Encoding.DER);
    }

    public static byte[] encrypt(SM2Engine.Mode mode, ECPublicKeyParameters eCPublicKeyParameters, byte[] bArr) throws InvalidCipherTextException {
        SM2Engine sM2Engine = new SM2Engine(mode);
        sM2Engine.init(true, new ParametersWithRandom(eCPublicKeyParameters, new SecureRandom()));
        return sM2Engine.processBlock(bArr, 0, bArr.length);
    }

    private static byte[] extractBytes(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    private static byte[] fixToCurveLengthBytes(byte[] bArr) {
        int length = bArr.length;
        int i10 = CURVE_LEN;
        if (length == i10) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        if (bArr.length > i10) {
            System.arraycopy(bArr, bArr.length - i10, bArr2, 0, i10);
            return bArr2;
        }
        System.arraycopy(bArr, 0, bArr2, i10 - bArr.length, bArr.length);
        return bArr2;
    }

    public static KeyPair generateKeyPair() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        return BCECUtil.generateKeyPair(DOMAIN_PARAMS, new SecureRandom());
    }

    public static AsymmetricCipherKeyPair generateKeyPairParameter() {
        return BCECUtil.generateKeyPairParameter(DOMAIN_PARAMS, new SecureRandom());
    }

    public static byte[] getRawPrivateKey(BCECPrivateKey bCECPrivateKey) {
        return fixToCurveLengthBytes(bCECPrivateKey.getD().toByteArray());
    }

    public static byte[] getRawPublicKey(BCECPublicKey bCECPublicKey) {
        byte[] encoded = bCECPublicKey.getQ().getEncoded(false);
        int i10 = CURVE_LEN * 2;
        byte[] bArr = new byte[i10];
        System.arraycopy(encoded, 1, bArr, 0, i10);
        return bArr;
    }

    public static C21099o parseSM2Cipher(SM2Engine.Mode mode, int i10, int i11, byte[] bArr) throws Exception {
        int i12 = (i10 * 2) + 1;
        byte[] bArr2 = new byte[i12];
        int length = (bArr.length - i12) - i11;
        byte[] bArr3 = new byte[length];
        byte[] bArr4 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i12);
        if (mode == SM2Engine.Mode.C1C2C3) {
            System.arraycopy(bArr, i12, bArr3, 0, length);
            System.arraycopy(bArr, i12 + length, bArr4, 0, i11);
        } else {
            if (mode != SM2Engine.Mode.C1C3C2) {
                throw new Exception("Unsupported mode:" + mode);
            }
            System.arraycopy(bArr, i12, bArr4, 0, i11);
            System.arraycopy(bArr, i12 + i11, bArr3, 0, length);
        }
        C21099o c21099o = new C21099o();
        c21099o.m98562a(bArr2);
        c21099o.m98563b(bArr3);
        c21099o.m98564c(bArr4);
        c21099o.m98565d(bArr);
        return c21099o;
    }

    public static byte[] sign(ECPrivateKeyParameters eCPrivateKeyParameters, byte[] bArr, byte[] bArr2) throws CryptoException {
        SM2Signer sM2Signer = new SM2Signer();
        CipherParameters parametersWithRandom = new ParametersWithRandom(eCPrivateKeyParameters, new SecureRandom());
        if (bArr != null) {
            parametersWithRandom = new ParametersWithID(parametersWithRandom, bArr);
        }
        sM2Signer.init(true, parametersWithRandom);
        sM2Signer.update(bArr2, 0, bArr2.length);
        return sM2Signer.generateSignature();
    }

    public static boolean verify(ECPublicKeyParameters eCPublicKeyParameters, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        SM2Signer sM2Signer = new SM2Signer();
        CipherParameters parametersWithID = eCPublicKeyParameters;
        if (bArr != null) {
            parametersWithID = new ParametersWithID(eCPublicKeyParameters, bArr);
        }
        sM2Signer.init(false, parametersWithID);
        sM2Signer.update(bArr2, 0, bArr2.length);
        return sM2Signer.verifySignature(bArr3);
    }

    public static byte[] getRawPrivateKey(BigInteger bigInteger) {
        return fixToCurveLengthBytes(bigInteger.toByteArray());
    }

    public static byte[] decrypt(SM2Engine.Mode mode, BCECPrivateKey bCECPrivateKey, byte[] bArr) throws InvalidCipherTextException {
        return decrypt(mode, BCECUtil.convertPrivateKeyToParameters(bCECPrivateKey), bArr);
    }

    public static byte[] decrypt(ECPrivateKeyParameters eCPrivateKeyParameters, byte[] bArr) throws InvalidCipherTextException {
        return decrypt(SM2Engine.Mode.C1C3C2, eCPrivateKeyParameters, bArr);
    }

    public static byte[] decrypt(BCECPrivateKey bCECPrivateKey, byte[] bArr) throws InvalidCipherTextException {
        return decrypt(SM2Engine.Mode.C1C3C2, BCECUtil.convertPrivateKeyToParameters(bCECPrivateKey), bArr);
    }

    public static byte[] getRawPublicKey(ECPoint eCPoint) {
        byte[] encoded = eCPoint.getEncoded(false);
        int i10 = CURVE_LEN * 2;
        byte[] bArr = new byte[i10];
        System.arraycopy(encoded, 1, bArr, 0, i10);
        return bArr;
    }

    public static byte[] encrypt(SM2Engine.Mode mode, BCECPublicKey bCECPublicKey, byte[] bArr) throws InvalidCipherTextException {
        return encrypt(mode, BCECUtil.convertPublicKeyToParameters(bCECPublicKey), bArr);
    }

    public static boolean verify(ECPublicKeyParameters eCPublicKeyParameters, byte[] bArr, byte[] bArr2) {
        return verify(eCPublicKeyParameters, (byte[]) null, bArr, bArr2);
    }

    public static boolean verify(BCECPublicKey bCECPublicKey, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return verify(BCECUtil.convertPublicKeyToParameters(bCECPublicKey), bArr, bArr2, bArr3);
    }

    public static byte[] encrypt(ECPublicKeyParameters eCPublicKeyParameters, byte[] bArr) throws InvalidCipherTextException {
        return encrypt(SM2Engine.Mode.C1C3C2, eCPublicKeyParameters, bArr);
    }

    public static byte[] encrypt(BCECPublicKey bCECPublicKey, byte[] bArr) throws InvalidCipherTextException {
        return encrypt(SM2Engine.Mode.C1C3C2, BCECUtil.convertPublicKeyToParameters(bCECPublicKey), bArr);
    }

    public static boolean verify(BCECPublicKey bCECPublicKey, byte[] bArr, byte[] bArr2) {
        return verify(BCECUtil.convertPublicKeyToParameters(bCECPublicKey), (byte[]) null, bArr, bArr2);
    }

    public static byte[] sign(ECPrivateKeyParameters eCPrivateKeyParameters, byte[] bArr) throws CryptoException {
        return sign(eCPrivateKeyParameters, (byte[]) null, bArr);
    }

    public static byte[] sign(BCECPrivateKey bCECPrivateKey, byte[] bArr, byte[] bArr2) throws CryptoException {
        return sign(BCECUtil.convertPrivateKeyToParameters(bCECPrivateKey), bArr, bArr2);
    }

    public static byte[] sign(BCECPrivateKey bCECPrivateKey, byte[] bArr) throws CryptoException {
        return sign(BCECUtil.convertPrivateKeyToParameters(bCECPrivateKey), (byte[]) null, bArr);
    }

    public static C21099o parseSM2Cipher(SM2Engine.Mode mode, byte[] bArr) throws Exception {
        return parseSM2Cipher(mode, BCECUtil.getCurveLength(DOMAIN_PARAMS), 32, bArr);
    }

    public static C21099o parseSM2Cipher(int i10, int i11, byte[] bArr) throws Exception {
        return parseSM2Cipher(SM2Engine.Mode.C1C3C2, i10, i11, bArr);
    }

    public static C21099o parseSM2Cipher(byte[] bArr) throws Exception {
        return parseSM2Cipher(SM2Engine.Mode.C1C3C2, BCECUtil.getCurveLength(DOMAIN_PARAMS), 32, bArr);
    }

    public static byte[] encodeSM2CipherToDER(SM2Engine.Mode mode, byte[] bArr) throws Exception {
        return encodeSM2CipherToDER(mode, BCECUtil.getCurveLength(DOMAIN_PARAMS), 32, bArr);
    }

    public static byte[] encodeSM2CipherToDER(int i10, int i11, byte[] bArr) throws Exception {
        return encodeSM2CipherToDER(SM2Engine.Mode.C1C3C2, i10, i11, bArr);
    }

    public static byte[] encodeSM2CipherToDER(byte[] bArr) throws Exception {
        return encodeSM2CipherToDER(SM2Engine.Mode.C1C3C2, BCECUtil.getCurveLength(DOMAIN_PARAMS), 32, bArr);
    }

    public static byte[] decodeDERSM2Cipher(byte[] bArr) throws Exception {
        return decodeDERSM2Cipher(SM2Engine.Mode.C1C3C2, bArr);
    }
}
