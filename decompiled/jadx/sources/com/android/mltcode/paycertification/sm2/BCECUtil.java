package com.android.mltcode.paycertification.sm2;

import androidx.annotation.Keep;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Null;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.p532x9.X962Parameters;
import org.bouncycastle.asn1.p532x9.X9ECParameters;
import org.bouncycastle.asn1.p532x9.X9ECPoint;
import org.bouncycastle.asn1.p532x9.X9ObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyGenerationParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.p537ec.BCECPrivateKey;
import org.bouncycastle.jcajce.provider.asymmetric.p537ec.BCECPublicKey;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECNamedCurveSpec;
import org.bouncycastle.jce.spec.ECParameterSpec;
import org.bouncycastle.math.p539ec.ECCurve;
import org.bouncycastle.math.p539ec.FixedPointCombMultiplier;
import org.bouncycastle.pqc.math.linearalgebra.ByteUtils;
import org.bouncycastle.util.p541io.pem.PemObject;
import org.bouncycastle.util.p541io.pem.PemReader;
import org.bouncycastle.util.p541io.pem.PemWriter;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class BCECUtil {
    private static final String ALGO_NAME_EC = "EC";
    private static final String PEM_STRING_ECPRIVATEKEY = "EC PRIVATE KEY";
    private static final String PEM_STRING_PUBLIC = "PUBLIC KEY";

    public static ECPublicKeyParameters buildECPublicKeyByPrivateKey(ECPrivateKeyParameters eCPrivateKeyParameters) {
        ECDomainParameters parameters = eCPrivateKeyParameters.getParameters();
        return new ECPublicKeyParameters(new FixedPointCombMultiplier().multiply(parameters.getG(), eCPrivateKeyParameters.getD()), parameters);
    }

    public static byte[] convertECPrivateKeyPEMToPKCS8(String str) throws IOException {
        return convertPEMToEncodedData(str);
    }

    public static String convertECPrivateKeyPKCS8ToPEM(byte[] bArr) throws IOException {
        return convertEncodedDataToPEM(PEM_STRING_ECPRIVATEKEY, bArr);
    }

    public static byte[] convertECPrivateKeySEC1ToPKCS8(byte[] bArr) throws IOException {
        X962Parameters domainParametersFromName = getDomainParametersFromName(SM2Util.JDK_EC_SPEC, false);
        DEROctetString dEROctetString = new DEROctetString(bArr);
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(0L));
        aSN1EncodableVector.add(new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, domainParametersFromName));
        aSN1EncodableVector.add(dEROctetString);
        return new DERSequence(aSN1EncodableVector).getEncoded(ASN1Encoding.DER);
    }

    public static byte[] convertECPrivateKeyToPKCS8(ECPrivateKeyParameters eCPrivateKeyParameters, ECPublicKeyParameters eCPublicKeyParameters) {
        ECDomainParameters parameters = eCPrivateKeyParameters.getParameters();
        ECParameterSpec eCParameterSpec = new ECParameterSpec(parameters.getCurve(), parameters.getG(), parameters.getN(), parameters.getH());
        return new BCECPrivateKey(ALGO_NAME_EC, eCPrivateKeyParameters, eCPublicKeyParameters != null ? new BCECPublicKey(ALGO_NAME_EC, eCPublicKeyParameters, eCParameterSpec, BouncyCastleProvider.CONFIGURATION) : null, eCParameterSpec, BouncyCastleProvider.CONFIGURATION).getEncoded();
    }

    public static byte[] convertECPrivateKeyToSEC1(ECPrivateKeyParameters eCPrivateKeyParameters, ECPublicKeyParameters eCPublicKeyParameters) throws IOException {
        return PrivateKeyInfo.getInstance(convertECPrivateKeyToPKCS8(eCPrivateKeyParameters, eCPublicKeyParameters)).parsePrivateKey().toASN1Primitive().getEncoded();
    }

    public static byte[] convertECPublicKeyPEMToX509(String str) throws IOException {
        return convertPEMToEncodedData(str);
    }

    public static byte[] convertECPublicKeyToX509(ECPublicKeyParameters eCPublicKeyParameters) {
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        return new BCECPublicKey(ALGO_NAME_EC, eCPublicKeyParameters, new ECParameterSpec(parameters.getCurve(), parameters.getG(), parameters.getN(), parameters.getH()), BouncyCastleProvider.CONFIGURATION).getEncoded();
    }

    public static String convertECPublicKeyX509ToPEM(byte[] bArr) throws IOException {
        return convertEncodedDataToPEM(PEM_STRING_PUBLIC, bArr);
    }

    private static String convertEncodedDataToPEM(String str, byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PemWriter pemWriter = new PemWriter(new OutputStreamWriter(byteArrayOutputStream));
        try {
            pemWriter.writeObject(new PemObject(str, bArr));
            return new String(byteArrayOutputStream.toByteArray());
        } finally {
            pemWriter.close();
        }
    }

    private static byte[] convertPEMToEncodedData(String str) throws IOException {
        PemReader pemReader = new PemReader(new InputStreamReader(new ByteArrayInputStream(str.getBytes())));
        try {
            return pemReader.readPemObject().getContent();
        } finally {
            pemReader.close();
        }
    }

    public static BCECPrivateKey convertPKCS8ToECPrivateKey(byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, NoSuchProviderException {
        return (BCECPrivateKey) KeyFactory.getInstance(ALGO_NAME_EC, BouncyCastleProvider.PROVIDER_NAME).generatePrivate(new PKCS8EncodedKeySpec(bArr));
    }

    public static ECPrivateKeyParameters convertPrivateKeyToParameters(BCECPrivateKey bCECPrivateKey) {
        ECParameterSpec parameters = bCECPrivateKey.getParameters();
        return new ECPrivateKeyParameters(bCECPrivateKey.getD(), new ECDomainParameters(parameters.getCurve(), parameters.getG(), parameters.getN(), parameters.getH()));
    }

    public static ECPublicKeyParameters convertPublicKeyToParameters(BCECPublicKey bCECPublicKey) {
        ECParameterSpec parameters = bCECPublicKey.getParameters();
        return new ECPublicKeyParameters(bCECPublicKey.getQ(), new ECDomainParameters(parameters.getCurve(), parameters.getG(), parameters.getN(), parameters.getH()));
    }

    public static BCECPrivateKey convertSEC1ToBCECPrivateKey(byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, IOException, NoSuchProviderException {
        return (BCECPrivateKey) KeyFactory.getInstance(ALGO_NAME_EC, BouncyCastleProvider.PROVIDER_NAME).generatePrivate(new PKCS8EncodedKeySpec(convertECPrivateKeySEC1ToPKCS8(bArr)));
    }

    public static ECPrivateKeyParameters convertSEC1ToECPrivateKey(byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, IOException, NoSuchProviderException {
        return convertPrivateKeyToParameters(convertSEC1ToBCECPrivateKey(bArr));
    }

    public static BCECPublicKey convertX509ToECPublicKey(byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, NoSuchProviderException {
        return (BCECPublicKey) KeyFactory.getInstance(ALGO_NAME_EC, BouncyCastleProvider.PROVIDER_NAME).generatePublic(new X509EncodedKeySpec(bArr));
    }

    public static ECPrivateKeyParameters createECPrivateKeyParameters(byte[] bArr, ECDomainParameters eCDomainParameters) {
        return createECPrivateKeyParameters(new BigInteger(1, bArr), eCDomainParameters);
    }

    public static ECPublicKeyParameters createECPublicKeyParameters(byte[] bArr, byte[] bArr2, ECCurve eCCurve, ECDomainParameters eCDomainParameters) {
        int curveLength = getCurveLength(eCDomainParameters);
        byte[] bArrFixToCurveLengthBytes = fixToCurveLengthBytes(curveLength, bArr);
        byte[] bArrFixToCurveLengthBytes2 = fixToCurveLengthBytes(curveLength, bArr2);
        byte[] bArr3 = new byte[bArrFixToCurveLengthBytes.length + 1 + bArrFixToCurveLengthBytes2.length];
        bArr3[0] = 4;
        System.arraycopy(bArrFixToCurveLengthBytes, 0, bArr3, 1, bArrFixToCurveLengthBytes.length);
        System.arraycopy(bArrFixToCurveLengthBytes2, 0, bArr3, bArrFixToCurveLengthBytes.length + 1, bArrFixToCurveLengthBytes2.length);
        return new ECPublicKeyParameters(eCCurve.decodePoint(bArr3), eCDomainParameters);
    }

    public static BCECPublicKey createPublicKeyFromSubjectPublicKeyInfo(SubjectPublicKeyInfo subjectPublicKeyInfo) throws InvalidKeySpecException, NoSuchAlgorithmException, IOException, NoSuchProviderException {
        return convertX509ToECPublicKey(subjectPublicKeyInfo.toASN1Primitive().getEncoded(ASN1Encoding.DER));
    }

    public static byte[] fixToCurveLengthBytes(int i10, byte[] bArr) {
        if (bArr.length == i10) {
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

    public static KeyPair generateKeyPair(ECDomainParameters eCDomainParameters, SecureRandom secureRandom) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(ALGO_NAME_EC, BouncyCastleProvider.PROVIDER_NAME);
        keyPairGenerator.initialize(new ECParameterSpec(eCDomainParameters.getCurve(), eCDomainParameters.getG(), eCDomainParameters.getN(), eCDomainParameters.getH()), secureRandom);
        return keyPairGenerator.generateKeyPair();
    }

    public static AsymmetricCipherKeyPair generateKeyPairParameter(ECDomainParameters eCDomainParameters, SecureRandom secureRandom) {
        ECKeyGenerationParameters eCKeyGenerationParameters = new ECKeyGenerationParameters(eCDomainParameters, secureRandom);
        ECKeyPairGenerator eCKeyPairGenerator = new ECKeyPairGenerator();
        eCKeyPairGenerator.init(eCKeyGenerationParameters);
        return eCKeyPairGenerator.generateKeyPair();
    }

    public static int getCurveLength(ECDomainParameters eCDomainParameters) {
        return (eCDomainParameters.getCurve().getFieldSize() + 7) / 8;
    }

    public static X9ECParameters getDomainParametersFromGenSpec(ECGenParameterSpec eCGenParameterSpec) {
        return getDomainParametersFromName(eCGenParameterSpec.getName());
    }

    public static X962Parameters getDomainParametersFromName(java.security.spec.ECParameterSpec eCParameterSpec, boolean z10) {
        if (!(eCParameterSpec instanceof ECNamedCurveSpec)) {
            if (eCParameterSpec == null) {
                return new X962Parameters((ASN1Null) DERNull.INSTANCE);
            }
            ECCurve eCCurveConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
            return new X962Parameters(new X9ECParameters(eCCurveConvertCurve, new X9ECPoint(EC5Util.convertPoint(eCCurveConvertCurve, eCParameterSpec.getGenerator()), z10), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed()));
        }
        ECNamedCurveSpec eCNamedCurveSpec = (ECNamedCurveSpec) eCParameterSpec;
        ASN1ObjectIdentifier namedCurveOid = ECUtil.getNamedCurveOid(eCNamedCurveSpec.getName());
        if (namedCurveOid == null) {
            namedCurveOid = new ASN1ObjectIdentifier(eCNamedCurveSpec.getName());
        }
        return new X962Parameters(namedCurveOid);
    }

    public static ECPrivateKeyParameters createECPrivateKeyParameters(String str, ECDomainParameters eCDomainParameters) {
        return createECPrivateKeyParameters(ByteUtils.fromHexString(str), eCDomainParameters);
    }

    public static ECPrivateKeyParameters createECPrivateKeyParameters(BigInteger bigInteger, ECDomainParameters eCDomainParameters) {
        return new ECPrivateKeyParameters(bigInteger, eCDomainParameters);
    }

    public static int getCurveLength(ECKeyParameters eCKeyParameters) {
        return getCurveLength(eCKeyParameters.getParameters());
    }

    public static ECPublicKeyParameters createECPublicKeyParameters(String str, String str2, ECCurve eCCurve, ECDomainParameters eCDomainParameters) {
        return createECPublicKeyParameters(ByteUtils.fromHexString(str), ByteUtils.fromHexString(str2), eCCurve, eCDomainParameters);
    }

    public static ECPublicKeyParameters createECPublicKeyParameters(BigInteger bigInteger, BigInteger bigInteger2, ECCurve eCCurve, ECDomainParameters eCDomainParameters) {
        return createECPublicKeyParameters(bigInteger.toByteArray(), bigInteger2.toByteArray(), eCCurve, eCDomainParameters);
    }

    public static X9ECParameters getDomainParametersFromName(String str) {
        try {
            if (str.charAt(0) >= '0' && str.charAt(0) <= '2') {
                return ECUtil.getNamedCurveByOid(new ASN1ObjectIdentifier(str));
            }
            if (str.indexOf(32) > 0) {
                return ECUtil.getNamedCurveByName(str.substring(str.indexOf(32) + 1));
            }
            return ECUtil.getNamedCurveByName(str);
        } catch (IllegalArgumentException unused) {
            return ECUtil.getNamedCurveByName(str);
        }
    }
}
