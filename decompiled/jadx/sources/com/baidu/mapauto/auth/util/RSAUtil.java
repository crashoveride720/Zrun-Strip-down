package com.baidu.mapauto.auth.util;

import android.text.TextUtils;
import com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3999s;
import com.baidu.mapauto.auth.org.spongycastle.asn1.C3968i;
import com.baidu.mapauto.auth.org.spongycastle.asn1.C3981m0;
import com.baidu.mapauto.auth.org.spongycastle.asn1.pkcs.C3992a;
import com.baidu.mapauto.auth.org.spongycastle.asn1.x509.C4015b;
import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import com.baidu.mapauto.auth.org.spongycastle.util.p082io.pem.C4030b;
import com.baidu.mapauto.auth.org.spongycastle.util.p082io.pem.C4031c;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: loaded from: classes2.dex */
public final class RSAUtil {
    private static final String ALGORITHMS = "RSA/ECB/OAEPWithSHA-1AndMGF1Padding";
    private static final String ALGORITHM_KEY = "RSA";
    private static final int KEY_SIZE = 2048;
    public static final String SIGNATURE_ALGORITHM = "SHA256withRSA";
    private static KeyPair keyPair;

    public static String byte2Hex(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
        }
        return sb2.toString();
    }

    public static String convertCS2Pem(byte[] bArr) {
        try {
            C4030b c4030b = new C4030b(C4030b.f20074c, bArr);
            StringWriter stringWriter = new StringWriter();
            C4031c c4031c = new C4031c(stringWriter);
            c4031c.m17374a(c4030b);
            c4031c.close();
            return stringWriter.toString();
        } catch (IOException unused) {
            return null;
        }
    }

    public static byte[] decode(String str, PrivateKey privateKey) {
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWITHSHA-1ANDMGF1PADDING");
            cipher.init(2, privateKey, new OAEPParameterSpec("SHA1", "MGF1", new MGF1ParameterSpec(McElieceCCA2KeyGenParameterSpec.SHA1), PSource.PSpecified.DEFAULT));
            return cipher.doFinal(hex2Byte(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] decryptHexStringBySec(String str, PrivateKey privateKey) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrHex2Byte = hex2Byte(str);
            Cipher cipher = Cipher.getInstance(ALGORITHMS);
            cipher.init(2, privateKey);
            return cipher.doFinal(bArrHex2Byte);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static String encrypt(String str, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWITHSHA-1ANDMGF1PADDING");
        cipher.init(1, publicKey, new OAEPParameterSpec("SHA1", "MGF1", new MGF1ParameterSpec(McElieceCCA2KeyGenParameterSpec.SHA1), PSource.PSpecified.DEFAULT));
        return byte2Hex(cipher.doFinal(str.getBytes("UTF-8")));
    }

    public static String encryptToHexStringPub(String str, PublicKey publicKey) {
        if (!TextUtils.isEmpty(str) && publicKey != null) {
            try {
                Cipher cipher = Cipher.getInstance(ALGORITHMS);
                cipher.init(1, publicKey);
                return byte2Hex(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static byte[] formatPublicKeyPKCS1ToPKCS8(byte[] bArr) {
        C3992a c3992a;
        if (bArr instanceof C3992a) {
            c3992a = (C3992a) bArr;
        } else {
            c3992a = bArr != 0 ? new C3992a(AbstractC3999s.m17351a((Object) bArr)) : null;
        }
        try {
            return KeyFactory.getInstance(ALGORITHM_KEY).generatePublic(new RSAPublicKeySpec(c3992a.f20024a, c3992a.f20025b)).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static KeyPair generateKeyPair() {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(ALGORITHM_KEY);
            keyPairGenerator.initialize(2048, new SecureRandom());
            if (keyPair == null) {
                keyPair = keyPairGenerator.generateKeyPair();
            }
            return keyPair;
        } catch (Exception unused) {
            return null;
        }
    }

    public static PrivateKey getPrivateKeyFrom16(String str) {
        try {
            return KeyFactory.getInstance(ALGORITHM_KEY).generatePrivate(new PKCS8EncodedKeySpec(hex2Byte(str)));
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static PrivateKey getPrivateKeyFromPemString(String str, boolean z10) {
        if (!z10) {
            str = pemString2PemFormat(str);
        }
        try {
            return (PrivateKey) KeyFactory.getInstance(ALGORITHM_KEY).generatePublic(new PKCS8EncodedKeySpec(Base64Util.decode(str.getBytes(StandardCharsets.UTF_8))));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
            return null;
        }
    }

    public static String getPrivateKeyStr(PrivateKey privateKey) throws Exception {
        return byte2Hex(privateKey.getEncoded());
    }

    @Deprecated
    public static PublicKey getPublicKey(String str) {
        try {
            return KeyFactory.getInstance(ALGORITHM_KEY).generatePublic(new X509EncodedKeySpec(Base64Util.decode(str.getBytes(StandardCharsets.UTF_8))));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String getPublicKeyCS1Pem(PublicKey publicKey) {
        C4015b c4015b;
        try {
            byte[] encoded = publicKey.getEncoded();
            if (encoded instanceof C4015b) {
                c4015b = (C4015b) encoded;
            } else {
                c4015b = encoded != 0 ? new C4015b(AbstractC3999s.m17351a((Object) encoded)) : null;
            }
            c4015b.getClass();
            C3981m0 c3981m0 = c4015b.f20057b;
            if (c3981m0.f19967b != 0) {
                throw new IllegalStateException("attempt to get non-octet aligned data from BIT STRING");
            }
            byte[] bArrM17332d = new C3968i(C4020a.m17368a(c3981m0.f19966a)).m17325a().m17332d();
            formatPublicKeyPKCS1ToPKCS8(bArrM17332d);
            return pemFormat2PemString(convertCS2Pem(bArrM17332d));
        } catch (IOException unused) {
            return null;
        }
    }

    public static PublicKey getPublicKeyFromPemString(String str, boolean z10) {
        if (!z10) {
            str = pemString2PemFormat(str);
        }
        try {
            return KeyFactory.getInstance(ALGORITHM_KEY).generatePublic(new X509EncodedKeySpec(formatPublicKeyPKCS1ToPKCS8(Base64Util.decode(str.getBytes(StandardCharsets.UTF_8)))));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
            return null;
        }
    }

    public static byte[] hex2Byte(String str) {
        if (str == null || str.length() < 1) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i10 = 0; i10 < str.length() / 2; i10++) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            bArr[i10] = (byte) ((Integer.parseInt(str.substring(i11, i12), 16) * 16) + Integer.parseInt(str.substring(i12, i11 + 2), 16));
        }
        return bArr;
    }

    public static String pemFormat2PemString(String str) {
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(str.getBytes(Charset.forName("utf8"))), Charset.forName("utf8")));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return sb2.toString();
                }
                if (!line.contains("-----END RSA PUBLIC KEY-----") && !line.contains("-----BEGIN RSA PUBLIC KEY-----")) {
                    sb2.append(line);
                }
            } catch (IOException unused) {
                return sb2.toString();
            }
        }
    }

    public static String pemString2PemFormat(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (i10 != 0 && i10 % 64 == 0) {
                stringBuffer.append('\n');
            }
            stringBuffer.append(str.charAt(i10));
        }
        return stringBuffer.toString();
    }

    public static boolean verify(String str, PublicKey publicKey, String str2) {
        try {
            Signature signature = Signature.getInstance(SIGNATURE_ALGORITHM);
            signature.initVerify(publicKey);
            signature.update(str.getBytes(StandardCharsets.UTF_8));
            return signature.verify(hex2Byte(str2));
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
