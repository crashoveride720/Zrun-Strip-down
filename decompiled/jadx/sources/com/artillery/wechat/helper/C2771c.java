package com.artillery.wechat.helper;

import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Calendar;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p614rp.C18211b1;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.C20238t;

/* JADX INFO: renamed from: com.artillery.wechat.helper.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2771c implements InterfaceC2798p0 {

    /* JADX INFO: renamed from: e */
    public static final a f13158e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final byte[] f13159f;

    /* JADX INFO: renamed from: a */
    public final InterfaceC16556a f13160a;

    /* JADX INFO: renamed from: b */
    public final String f13161b;

    /* JADX INFO: renamed from: c */
    public final String f13162c;

    /* JADX INFO: renamed from: d */
    public final String f13163d;

    static {
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = "query_device_result_cache:v1".getBytes(charset);
        bytes.getClass();
        f13159f = bytes;
    }

    public C2771c(InterfaceC16556a interfaceC16556a, String str) {
        interfaceC16556a.getClass();
        str.getClass();
        this.f13160a = interfaceC16556a;
        this.f13161b = str;
        this.f13162c = str + ".aes";
        this.f13163d = str + ".rsa";
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m12033a(byte[] bArr) throws IllegalAccessException, IOException, InvocationTargetException {
        byte[] bArrM12034a;
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        try {
            int unsignedByte = dataInputStream.readUnsignedByte();
            if (unsignedByte == 1) {
                byte[] bArrM12032a = m12032a(dataInputStream, 32);
                byte[] bArrM12032a2 = m12032a(dataInputStream, 1048576);
                if (dataInputStream.available() != 0) {
                    throw new IllegalArgumentException("queryDevice 缓存密文包含多余数据");
                }
                bArrM12034a = m12034a(bArrM12032a, bArrM12032a2);
            } else {
                if (unsignedByte != 2) {
                    throw new IllegalStateException(("不支持的 queryDevice 缓存加密方案：" + unsignedByte).toString());
                }
                byte[] bArrM12032a3 = m12032a(dataInputStream, 1024);
                byte[] bArrM12032a4 = m12032a(dataInputStream, 32);
                byte[] bArrM12032a5 = m12032a(dataInputStream, 1048576);
                if (dataInputStream.available() != 0) {
                    throw new IllegalArgumentException("queryDevice 缓存密文包含多余数据");
                }
                bArrM12034a = m12035a(bArrM12032a3, bArrM12032a4, bArrM12032a5);
            }
            C15099c.m78093a(dataInputStream, null);
            return bArrM12034a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(dataInputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final SecretKey m12037b() throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Key key = m12042d().getKey(this.f13162c, null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(this.f13162c, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(true).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        secretKeyGenerateKey.getClass();
        return secretKeyGenerateKey;
    }

    /* JADX INFO: renamed from: c */
    public final C20232n m12039c() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStoreM12042d = m12042d();
        Certificate certificate = keyStoreM12042d.getCertificate(this.f13163d);
        Key key = keyStoreM12042d.getKey(this.f13163d, null);
        PrivateKey privateKey = key instanceof PrivateKey ? (PrivateKey) key : null;
        if (certificate != null && privateKey != null) {
            return C20238t.m95628a(certificate.getPublicKey(), privateKey);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, -1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(1, 25);
        KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(((Context) this.f13160a.invoke()).getApplicationContext()).setAlias(this.f13163d).setSubject(new X500Principal("CN=Artillery WeChat queryDevice cache")).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
        keyPairGeneratorSpecBuild.getClass();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
        keyPairGenerator.generateKeyPair();
        KeyStore keyStoreM12042d2 = m12042d();
        Certificate certificate2 = keyStoreM12042d2.getCertificate(this.f13163d);
        if (certificate2 == null) {
            C18248r0.m88772a("无法创建 queryDevice 缓存 RSA 证书");
            return null;
        }
        Key key2 = keyStoreM12042d2.getKey(this.f13163d, null);
        PrivateKey privateKey2 = key2 instanceof PrivateKey ? (PrivateKey) key2 : null;
        if (privateKey2 != null) {
            return C20238t.m95628a(certificate2.getPublicKey(), privateKey2);
        }
        C18248r0.m88772a("无法创建 queryDevice 缓存 RSA 私钥");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m12043d(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        C20232n c20232nM12039c = m12039c();
        byte[] bArr2 = new byte[16];
        new SecureRandom().nextBytes(bArr2);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, (Key) c20232nM12039c.m95608c());
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        Cipher cipher2 = Cipher.getInstance("AES/GCM/NoPadding");
        cipher2.init(1, new SecretKeySpec(bArr2, "AES"));
        cipher2.updateAAD(f13159f);
        return m12031a(2, bArrDoFinal, cipher2.getIV(), cipher2.doFinal(bArr));
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ C2771c(InterfaceC16556a interfaceC16556a, String str, int i10, C15509j c15509j) {
        this(interfaceC16556a, (i10 & 2) != 0 ? "com.artillery.wechat.query_device_cache" : str);
    }

    /* JADX INFO: renamed from: d */
    public final KeyStore m12042d() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        return keyStore;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m12038b(byte[] bArr) {
        return m12041c(bArr);
    }

    @Override // com.artillery.wechat.helper.InterfaceC2798p0
    /* JADX INFO: renamed from: b */
    public synchronized String mo12036b(String str) {
        byte[] bArrM12033a;
        Charset charset;
        str.getClass();
        if (mo12040c(str)) {
            byte[] bArrDecode = Base64.decode(C19614g0.m93869F0(str, "ks1:"), 2);
            bArrDecode.getClass();
            bArrM12033a = m12033a(bArrDecode);
            charset = StandardCharsets.UTF_8;
            charset.getClass();
        } else {
            throw new IllegalArgumentException("queryDevice 缓存不是受支持的密文格式");
        }
        return new String(bArrM12033a, charset);
    }

    @Override // com.artillery.wechat.helper.InterfaceC2798p0
    /* JADX INFO: renamed from: a */
    public synchronized void mo12030a() {
        try {
            KeyStore keyStoreM12042d = m12042d();
            if (keyStoreM12042d.containsAlias(this.f13162c)) {
                keyStoreM12042d.deleteEntry(this.f13162c);
            }
            if (keyStoreM12042d.containsAlias(this.f13163d)) {
                keyStoreM12042d.deleteEntry(this.f13163d);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.artillery.wechat.helper.InterfaceC2798p0
    /* JADX INFO: renamed from: a */
    public synchronized String mo12029a(String str) {
        Object objM95611b;
        str.getClass();
        try {
            C20233o.a aVar = C20233o.f100018b;
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            objM95611b = C20233o.m95611b(m12038b(bytes));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95614e(objM95611b) != null) {
            mo12030a();
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            byte[] bytes2 = str.getBytes(charset2);
            bytes2.getClass();
            objM95611b = m12038b(bytes2);
        }
        return "ks1:" + Base64.encodeToString((byte[]) objM95611b, 2);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m12034a(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, InvalidAlgorithmParameterException {
        Key key = m12042d().getKey(this.f13162c, null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArr));
            cipher.updateAAD(f13159f);
            byte[] bArrDoFinal = cipher.doFinal(bArr2);
            bArrDoFinal.getClass();
            return bArrDoFinal;
        }
        C18248r0.m88772a("queryDevice 缓存 AES 密钥不存在");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m12035a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, InvalidAlgorithmParameterException {
        Key key = m12042d().getKey(this.f13163d, null);
        PrivateKey privateKey = key instanceof PrivateKey ? (PrivateKey) key : null;
        if (privateKey != null) {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(2, privateKey);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            Cipher cipher2 = Cipher.getInstance("AES/GCM/NoPadding");
            cipher2.init(2, new SecretKeySpec(bArrDoFinal, "AES"), new GCMParameterSpec(128, bArr2));
            cipher2.updateAAD(f13159f);
            byte[] bArrDoFinal2 = cipher2.doFinal(bArr3);
            bArrDoFinal2.getClass();
            return bArrDoFinal2;
        }
        C18248r0.m88772a("queryDevice 缓存 RSA 密钥不存在");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m12031a(int i10, byte[]... bArr) throws IllegalAccessException, IOException, InvocationTargetException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeByte(i10);
                for (byte[] bArr2 : bArr) {
                    dataOutputStream.writeInt(bArr2.length);
                    dataOutputStream.write(bArr2);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(dataOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                C15099c.m78093a(byteArrayOutputStream, null);
                byteArray.getClass();
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(dataOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C15099c.m78093a(byteArrayOutputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m12032a(DataInputStream dataInputStream, int i10) throws IOException {
        int i11 = dataInputStream.readInt();
        if (1 <= i11 && i11 <= i10) {
            byte[] bArr = new byte[i11];
            dataInputStream.readFully(bArr);
            return bArr;
        }
        C18211b1.m88531a("queryDevice 缓存字段长度无效：", i11);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m12041c(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, m12037b());
        cipher.updateAAD(f13159f);
        return m12031a(1, cipher.getIV(), cipher.doFinal(bArr));
    }

    @Override // com.artillery.wechat.helper.InterfaceC2798p0
    /* JADX INFO: renamed from: c */
    public boolean mo12040c(String str) {
        str.getClass();
        return C19606c0.m93828U(str, "ks1:", false, 2, null);
    }
}
