package com.baidu.mshield.p088b.p094f;

import android.content.pm.Signature;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* JADX INFO: renamed from: com.baidu.mshield.b.f.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4143b {
    /* JADX INFO: renamed from: a */
    public static PublicKey m18007a(String str) {
        JarFile jarFile;
        int i10;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArr = new byte[8192];
            jarFile = new JarFile(str);
            try {
                Enumeration<JarEntry> enumerationEntries = jarFile.entries();
                Certificate[] certificateArr = null;
                loop0: while (true) {
                    if (!enumerationEntries.hasMoreElements()) {
                        if (certificateArr == null || certificateArr.length <= 0) {
                            try {
                                jarFile.close();
                            } catch (IOException unused) {
                            }
                            return null;
                        }
                        PublicKey publicKey = certificateArr[0].getPublicKey();
                        try {
                            jarFile.close();
                        } catch (IOException unused2) {
                        }
                        return publicKey;
                    }
                    JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                    if (!jarEntryNextElement.isDirectory()) {
                        String name = jarEntryNextElement.getName();
                        if (!name.contains("../") && !name.startsWith("META-INF/")) {
                            Certificate[] certificateArrM18008a = m18008a(jarFile, jarEntryNextElement, bArr);
                            if (certificateArrM18008a != null && certificateArrM18008a.length != 0) {
                                if (certificateArr == null) {
                                    certificateArr = certificateArrM18008a;
                                } else {
                                    for (Certificate certificate : certificateArr) {
                                        while (true) {
                                            if (i10 >= certificateArrM18008a.length) {
                                                break loop0;
                                            }
                                            i10 = (certificate == null || !certificate.equals(certificateArrM18008a[i10])) ? i10 + 1 : 0;
                                        }
                                        if (certificateArr.length != certificateArrM18008a.length) {
                                            break loop0;
                                        }
                                    }
                                }
                            }
                            jarFile.close();
                            try {
                                jarFile.close();
                            } catch (IOException unused3) {
                            }
                            return null;
                        }
                    }
                }
                jarFile.close();
                try {
                    jarFile.close();
                } catch (IOException unused4) {
                }
                return null;
            } catch (Throwable unused5) {
                if (jarFile != null) {
                    try {
                        jarFile.close();
                    } catch (IOException unused6) {
                    }
                }
                return null;
            }
        } catch (Throwable unused7) {
            jarFile = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static PublicKey m18006a(Signature signature) {
        ByteArrayInputStream byteArrayInputStream;
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
            try {
                PublicKey publicKey = certificateFactory.generateCertificate(byteArrayInputStream).getPublicKey();
                try {
                    byteArrayInputStream.close();
                } catch (IOException unused) {
                }
                return publicKey;
            } catch (Throwable th2) {
                th = th2;
                try {
                    C4134a.m17966a(th);
                    return null;
                } finally {
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Certificate[] m18008a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) {
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(jarFile.getInputStream(jarEntry));
            do {
                try {
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        C4134a.m17966a(th);
                        return new Certificate[0];
                    } finally {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                    }
                }
            } while (bufferedInputStream2.read(bArr, 0, bArr.length) != -1);
            Certificate[] certificates = jarEntry != null ? jarEntry.getCertificates() : null;
            try {
                bufferedInputStream2.close();
            } catch (IOException unused2) {
            }
            return certificates;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
