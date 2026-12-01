package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import com.baidu.mapauto.auth.util.RSAUtil;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.C2923a0;
import com.qix.library.command.CommandCode;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p278d8.C13026c;
import p490n6.C16412h0;
import p515od.C16755h;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.kj */
/* JADX INFO: loaded from: classes4.dex */
public final class C9155kj {
    /* JADX INFO: renamed from: a */
    public static X509Certificate[][] m51824a(String str) throws C9045hj, SecurityException, IOException {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
        try {
            Pair pairM52304a = C9193lj.m52304a(randomAccessFile2);
            try {
                if (pairM52304a == null) {
                    long length = randomAccessFile2.length();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 82);
                    sb2.append("Not an APK file: ZIP End of Central Directory record not found in file with ");
                    sb2.append(length);
                    sb2.append(" bytes");
                    throw new C9045hj(sb2.toString());
                }
                ByteBuffer byteBuffer = (ByteBuffer) pairM52304a.first;
                long jLongValue = ((Long) pairM52304a.second).longValue();
                long j10 = (-20) + jLongValue;
                if (j10 >= 0) {
                    randomAccessFile2.seek(j10);
                    if (randomAccessFile2.readInt() == 1347094023) {
                        throw new C9045hj("ZIP64 APK not supported");
                    }
                }
                long jM52305b = C9193lj.m52305b(byteBuffer);
                if (jM52305b >= jLongValue) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(jM52305b).length() + 82 + String.valueOf(jLongValue).length());
                    sb3.append("ZIP Central Directory offset out of range: ");
                    sb3.append(jM52305b);
                    sb3.append(". ZIP End of Central Directory offset: ");
                    sb3.append(jLongValue);
                    throw new C9045hj(sb3.toString());
                }
                if (C9193lj.m52307d(byteBuffer) + jM52305b != jLongValue) {
                    throw new C9045hj("ZIP Central Directory is not immediately followed by End of Central Directory");
                }
                if (jM52305b < 32) {
                    StringBuilder sb4 = new StringBuilder(String.valueOf(jM52305b).length() + 67);
                    sb4.append("APK too small for APK Signing Block. ZIP Central Directory offset: ");
                    sb4.append(jM52305b);
                    throw new C9045hj(sb4.toString());
                }
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                byteBufferAllocate.order(byteOrder);
                randomAccessFile2.seek(jM52305b - ((long) byteBufferAllocate.capacity()));
                randomAccessFile2.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
                if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
                    throw new C9045hj("No APK Signing Block before ZIP Central Directory");
                }
                long j11 = jM52305b;
                long j12 = byteBufferAllocate.getLong(0);
                if (j12 < byteBufferAllocate.capacity() || j12 > 2147483639) {
                    StringBuilder sb5 = new StringBuilder(String.valueOf(j12).length() + 37);
                    sb5.append("APK Signing Block size out of range: ");
                    sb5.append(j12);
                    throw new C9045hj(sb5.toString());
                }
                int i10 = (int) (8 + j12);
                long j13 = j11 - ((long) i10);
                if (j13 < 0) {
                    StringBuilder sb6 = new StringBuilder(String.valueOf(j13).length() + 39);
                    sb6.append("APK Signing Block offset out of range: ");
                    sb6.append(j13);
                    throw new C9045hj(sb6.toString());
                }
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i10);
                byteBufferAllocate2.order(byteOrder);
                randomAccessFile2.seek(j13);
                randomAccessFile2.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
                long j14 = byteBufferAllocate2.getLong(0);
                if (j14 != j12) {
                    StringBuilder sb7 = new StringBuilder(String.valueOf(j14).length() + 63 + String.valueOf(j12).length());
                    sb7.append("APK Signing Block sizes in header and footer do not match: ");
                    sb7.append(j14);
                    sb7.append(" vs ");
                    sb7.append(j12);
                    throw new C9045hj(sb7.toString());
                }
                Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j13));
                ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
                long jLongValue2 = ((Long) pairCreate.second).longValue();
                if (byteBuffer2.order() != byteOrder) {
                    throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
                }
                int iCapacity = byteBuffer2.capacity() - 24;
                randomAccessFile = randomAccessFile2;
                if (iCapacity < 8) {
                    StringBuilder sb8 = new StringBuilder(String.valueOf(iCapacity).length() + 17);
                    sb8.append("end < start: ");
                    sb8.append(iCapacity);
                    sb8.append(" < 8");
                    throw new IllegalArgumentException(sb8.toString());
                }
                int iCapacity2 = byteBuffer2.capacity();
                if (iCapacity > byteBuffer2.capacity()) {
                    StringBuilder sb9 = new StringBuilder(String.valueOf(iCapacity).length() + 19 + String.valueOf(iCapacity2).length());
                    sb9.append("end > capacity: ");
                    sb9.append(iCapacity);
                    sb9.append(" > ");
                    sb9.append(iCapacity2);
                    throw new IllegalArgumentException(sb9.toString());
                }
                int iLimit = byteBuffer2.limit();
                int iPosition = byteBuffer2.position();
                try {
                    byteBuffer2.position(0);
                    byteBuffer2.limit(iCapacity);
                    byteBuffer2.position(8);
                    ByteBuffer byteBufferSlice = byteBuffer2.slice();
                    byteBufferSlice.order(byteBuffer2.order());
                    byteBuffer2.position(0);
                    byteBuffer2.limit(iLimit);
                    byteBuffer2.position(iPosition);
                    int i11 = 0;
                    while (byteBufferSlice.hasRemaining()) {
                        i11++;
                        if (byteBufferSlice.remaining() < 8) {
                            StringBuilder sb10 = new StringBuilder(String.valueOf(i11).length() + 59);
                            sb10.append("Insufficient data to read size of APK Signing Block entry #");
                            sb10.append(i11);
                            throw new C9045hj(sb10.toString());
                        }
                        long j15 = byteBufferSlice.getLong();
                        if (j15 < 4 || j15 > 2147483647L) {
                            StringBuilder sb11 = new StringBuilder(String.valueOf(i11).length() + 45 + String.valueOf(j15).length());
                            sb11.append("APK Signing Block entry #");
                            sb11.append(i11);
                            sb11.append(" size out of range: ");
                            sb11.append(j15);
                            throw new C9045hj(sb11.toString());
                        }
                        int i12 = (int) j15;
                        int iPosition2 = byteBufferSlice.position() + i12;
                        if (i12 > byteBufferSlice.remaining()) {
                            int iRemaining = byteBufferSlice.remaining();
                            StringBuilder sb12 = new StringBuilder(String.valueOf(i11).length() + 45 + String.valueOf(i12).length() + 13 + String.valueOf(iRemaining).length());
                            sb12.append("APK Signing Block entry #");
                            sb12.append(i11);
                            sb12.append(" size out of range: ");
                            sb12.append(i12);
                            sb12.append(", available: ");
                            sb12.append(iRemaining);
                            throw new C9045hj(sb12.toString());
                        }
                        if (byteBufferSlice.getInt() == 1896449818) {
                            X509Certificate[][] x509CertificateArrM51825b = m51825b(randomAccessFile.getChannel(), new C9008gj(m51832i(byteBufferSlice, i12 - 4), jLongValue2, j11, jLongValue, byteBuffer, null));
                            randomAccessFile.close();
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused) {
                            }
                            return x509CertificateArrM51825b;
                        }
                        long j16 = j11;
                        byteBufferSlice.position(iPosition2);
                        j11 = j16;
                    }
                    throw new C9045hj("No APK Signature Scheme v2 block in APK Signing Block");
                } catch (Throwable th2) {
                    byteBuffer2.position(0);
                    byteBuffer2.limit(iLimit);
                    byteBuffer2.position(iPosition);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = randomAccessFile2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static X509Certificate[][] m51825b(FileChannel fileChannel, C9008gj c9008gj) throws SecurityException {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferM51833j = m51833j(c9008gj.m49732a());
                int i10 = 0;
                while (byteBufferM51833j.hasRemaining()) {
                    i10++;
                    try {
                        arrayList.add(m51826c(m51833j(byteBufferM51833j), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e10) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 37);
                        sb2.append("Failed to parse/verify signer #");
                        sb2.append(i10);
                        sb2.append(" block");
                        throw new SecurityException(sb2.toString(), e10);
                    }
                }
                if (i10 <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                m51827d(map, fileChannel, c9008gj.m49733b(), c9008gj.m49734c(), c9008gj.m49735d(), c9008gj.m49736e());
                return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
            } catch (IOException e11) {
                throw new SecurityException("Failed to read list of signers", e11);
            }
        } catch (CertificateException e12) {
            C13026c.m70180a("Failed to obtain X.509 CertificateFactory", e12);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static X509Certificate[] m51826c(ByteBuffer byteBuffer, Map map, CertificateFactory certificateFactory) throws IOException, SecurityException {
        String str;
        Pair pairCreate;
        ByteBuffer byteBufferM51833j = m51833j(byteBuffer);
        ByteBuffer byteBufferM51833j2 = m51833j(byteBuffer);
        byte[] bArrM51834k = m51834k(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrM51834k2 = null;
        byte[] bArrM51834k3 = null;
        int i10 = -1;
        int i11 = 0;
        while (byteBufferM51833j2.hasRemaining()) {
            i11++;
            try {
                ByteBuffer byteBufferM51833j3 = m51833j(byteBufferM51833j2);
                if (byteBufferM51833j3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i12 = byteBufferM51833j3.getInt();
                arrayList.add(Integer.valueOf(i12));
                if (i12 != 513 && i12 != 514 && i12 != 769) {
                    switch (i12) {
                        case BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED /* 257 */:
                        case BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED /* 258 */:
                        case BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN /* 259 */:
                        case BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER /* 260 */:
                            break;
                        default:
                            continue;
                    }
                }
                if (i10 != -1) {
                    int iM51829f = m51829f(i12);
                    int iM51829f2 = m51829f(i10);
                    if (iM51829f != 1 && iM51829f2 == 1) {
                    }
                }
                bArrM51834k3 = m51834k(byteBufferM51833j3);
                i10 = i12;
            } catch (IOException e10) {
                e = e10;
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 34);
                sb2.append("Failed to parse signature record #");
                sb2.append(i11);
                throw new SecurityException(sb2.toString(), e);
            } catch (BufferUnderflowException e11) {
                e = e11;
                StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 34);
                sb3.append("Failed to parse signature record #");
                sb3.append(i11);
                throw new SecurityException(sb3.toString(), e);
            }
        }
        if (i10 == -1) {
            if (i11 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i10 == 513 || i10 == 514) {
            str = "EC";
        } else if (i10 != 769) {
            switch (i10) {
                case BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED /* 257 */:
                case BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED /* 258 */:
                case BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN /* 259 */:
                case BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER /* 260 */:
                    str = "RSA";
                    break;
                default:
                    C16412h0.m82600a("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i10))));
                    return null;
            }
        } else {
            str = "DSA";
        }
        if (i10 == 513) {
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i10 == 514) {
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i10 != 769) {
            switch (i10) {
                case BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED /* 257 */:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED /* 258 */:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN /* 259 */:
                    pairCreate = Pair.create(RSAUtil.SIGNATURE_ALGORITHM, null);
                    break;
                case BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER /* 260 */:
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    C16412h0.m82600a("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i10))));
                    return null;
            }
        } else {
            pairCreate = Pair.create("SHA256withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrM51834k));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferM51833j);
            if (!signature.verify(bArrM51834k3)) {
                throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
            }
            byteBufferM51833j.clear();
            ByteBuffer byteBufferM51833j4 = m51833j(byteBufferM51833j);
            ArrayList arrayList2 = new ArrayList();
            int i13 = 0;
            while (byteBufferM51833j4.hasRemaining()) {
                i13++;
                try {
                    ByteBuffer byteBufferM51833j5 = m51833j(byteBufferM51833j4);
                    if (byteBufferM51833j5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i14 = byteBufferM51833j5.getInt();
                    arrayList2.add(Integer.valueOf(i14));
                    if (i14 == i10) {
                        bArrM51834k2 = m51834k(byteBufferM51833j5);
                    }
                } catch (IOException e12) {
                    e = e12;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(i13).length() + 31);
                    sb4.append("Failed to parse digest record #");
                    sb4.append(i13);
                    throw new IOException(sb4.toString(), e);
                } catch (BufferUnderflowException e13) {
                    e = e13;
                    StringBuilder sb5 = new StringBuilder(String.valueOf(i13).length() + 31);
                    sb5.append("Failed to parse digest record #");
                    sb5.append(i13);
                    throw new IOException(sb5.toString(), e);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iM51829f3 = m51829f(i10);
            byte[] bArr = (byte[]) map.put(Integer.valueOf(iM51829f3), bArrM51834k2);
            if (bArr != null && !MessageDigest.isEqual(bArr, bArrM51834k2)) {
                throw new SecurityException(m51830g(iM51829f3).concat(" contents digest does not match the digest specified by a preceding signer"));
            }
            ByteBuffer byteBufferM51833j6 = m51833j(byteBufferM51833j);
            ArrayList arrayList3 = new ArrayList();
            int i15 = 0;
            while (byteBufferM51833j6.hasRemaining()) {
                i15++;
                byte[] bArrM51834k4 = m51834k(byteBufferM51833j6);
                try {
                    arrayList3.add(new C9082ij((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrM51834k4)), bArrM51834k4));
                } catch (CertificateException e14) {
                    StringBuilder sb6 = new StringBuilder(String.valueOf(i15).length() + 30);
                    sb6.append("Failed to decode certificate #");
                    sb6.append(i15);
                    throw new SecurityException(sb6.toString(), e14);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrM51834k, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException e15) {
            e = e15;
            StringBuilder sb7 = new StringBuilder(String.valueOf(str2).length() + 27);
            sb7.append("Failed to verify ");
            sb7.append(str2);
            sb7.append(" signature");
            throw new SecurityException(sb7.toString(), e);
        } catch (InvalidKeyException e16) {
            e = e16;
            StringBuilder sb8 = new StringBuilder(String.valueOf(str2).length() + 27);
            sb8.append("Failed to verify ");
            sb8.append(str2);
            sb8.append(" signature");
            throw new SecurityException(sb8.toString(), e);
        } catch (NoSuchAlgorithmException e17) {
            e = e17;
            StringBuilder sb9 = new StringBuilder(String.valueOf(str2).length() + 27);
            sb9.append("Failed to verify ");
            sb9.append(str2);
            sb9.append(" signature");
            throw new SecurityException(sb9.toString(), e);
        } catch (SignatureException e18) {
            e = e18;
            StringBuilder sb10 = new StringBuilder(String.valueOf(str2).length() + 27);
            sb10.append("Failed to verify ");
            sb10.append(str2);
            sb10.append(" signature");
            throw new SecurityException(sb10.toString(), e);
        } catch (InvalidKeySpecException e19) {
            e = e19;
            StringBuilder sb11 = new StringBuilder(String.valueOf(str2).length() + 27);
            sb11.append("Failed to verify ");
            sb11.append(str2);
            sb11.append(" signature");
            throw new SecurityException(sb11.toString(), e);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m51827d(Map map, FileChannel fileChannel, long j10, long j11, long j12, ByteBuffer byteBuffer) throws SecurityException {
        if (map.isEmpty()) {
            throw new SecurityException("No digests provided");
        }
        C8970fj c8970fj = new C8970fj(fileChannel, 0L, j10);
        C8970fj c8970fj2 = new C8970fj(fileChannel, j11, j12 - j11);
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        C9193lj.m52306c(byteBufferDuplicate, j10);
        C8858cj c8858cj = new C8858cj(byteBufferDuplicate);
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = ((Integer) it.next()).intValue();
            i10++;
        }
        try {
            byte[][] bArrM51828e = m51828e(iArr, new InterfaceC8932ej[]{c8970fj, c8970fj2, c8858cj});
            for (int i11 = 0; i11 < size; i11++) {
                int i12 = iArr[i11];
                if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i12)), bArrM51828e[i11])) {
                    throw new SecurityException(m51830g(i12).concat(" digest of contents did not verify"));
                }
            }
        } catch (DigestException e10) {
            throw new SecurityException("Failed to compute digest(s) of contents", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static byte[][] m51828e(int[] iArr, InterfaceC8932ej[] interfaceC8932ejArr) throws DigestException {
        long j10;
        int i10;
        int length;
        char c10;
        int i11;
        String str;
        int i12 = 0;
        long jMo47811k = 0;
        while (true) {
            j10 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            i10 = 3;
            if (i12 >= 3) {
                break;
            }
            jMo47811k += (interfaceC8932ejArr[i12].mo47811k() + 1048575) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            i12++;
        }
        if (jMo47811k >= 2097151) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(jMo47811k).length() + 17);
            sb2.append("Too many chunks: ");
            sb2.append(jMo47811k);
            throw new DigestException(sb2.toString());
        }
        byte[][] bArr = new byte[iArr.length][];
        int i13 = 0;
        while (true) {
            length = iArr.length;
            c10 = 5;
            i11 = 1;
            if (i13 >= length) {
                break;
            }
            int i14 = (int) jMo47811k;
            byte[] bArr2 = new byte[(m51831h(iArr[i13]) * i14) + 5];
            bArr2[0] = 90;
            m51835l(i14, bArr2, 1);
            bArr[i13] = bArr2;
            i13++;
        }
        byte[] bArr3 = new byte[5];
        bArr3[0] = CommandCode.COMMAND_TEST_RESTORE;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        int i15 = 0;
        while (true) {
            str = " digest not supported";
            if (i15 >= iArr.length) {
                break;
            }
            String strM51830g = m51830g(iArr[i15]);
            try {
                messageDigestArr[i15] = MessageDigest.getInstance(strM51830g);
                i15++;
            } catch (NoSuchAlgorithmException e10) {
                C13026c.m70180a(strM51830g.concat(" digest not supported"), e10);
                return null;
            }
        }
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < i10) {
            InterfaceC8932ej interfaceC8932ej = interfaceC8932ejArr[i16];
            int i19 = i16;
            long jMo47811k2 = interfaceC8932ej.mo47811k();
            long j11 = 0;
            while (jMo47811k2 > 0) {
                int i20 = i17;
                String str2 = str;
                int iMin = (int) Math.min(jMo47811k2, j10);
                m51835l(iMin, bArr3, i11);
                for (int i21 = 0; i21 < length; i21++) {
                    messageDigestArr[i21].update(bArr3);
                }
                try {
                    interfaceC8932ej.mo47810a(messageDigestArr, j11, iMin);
                    int i22 = 0;
                    while (i22 < iArr.length) {
                        int i23 = iArr[i22];
                        byte[] bArr4 = bArr[i22];
                        int iM51831h = m51831h(i23);
                        char c11 = c10;
                        MessageDigest messageDigest = messageDigestArr[i22];
                        int iDigest = messageDigest.digest(bArr4, (i20 * iM51831h) + 5, iM51831h);
                        if (iDigest != iM51831h) {
                            String algorithm = messageDigest.getAlgorithm();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(algorithm).length() + 35 + String.valueOf(iDigest).length());
                            sb3.append("Unexpected output size of ");
                            sb3.append(algorithm);
                            sb3.append(" digest: ");
                            sb3.append(iDigest);
                            throw new RuntimeException(sb3.toString());
                        }
                        i22++;
                        c10 = c11;
                    }
                    long j12 = iMin;
                    j11 += j12;
                    jMo47811k2 -= j12;
                    i17 = i20 + 1;
                    str = str2;
                    j10 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                    i11 = 1;
                } catch (IOException e11) {
                    StringBuilder sb4 = new StringBuilder(String.valueOf(i20).length() + 37 + String.valueOf(i18).length());
                    sb4.append("Failed to digest chunk #");
                    sb4.append(i20);
                    sb4.append(" of section #");
                    sb4.append(i18);
                    throw new DigestException(sb4.toString(), e11);
                }
            }
            i18++;
            i16 = i19 + 1;
            j10 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            i10 = 3;
            i11 = 1;
        }
        String str3 = str;
        byte[][] bArr5 = new byte[iArr.length][];
        for (int i24 = 0; i24 < iArr.length; i24++) {
            int i25 = iArr[i24];
            byte[] bArr6 = bArr[i24];
            String strM51830g2 = m51830g(i25);
            try {
                bArr5[i24] = MessageDigest.getInstance(strM51830g2).digest(bArr6);
            } catch (NoSuchAlgorithmException e12) {
                C13026c.m70180a(strM51830g2.concat(str3), e12);
                return null;
            }
        }
        return bArr5;
    }

    /* JADX INFO: renamed from: f */
    public static int m51829f(int i10) {
        if (i10 == 513) {
            return 1;
        }
        if (i10 == 514) {
            return 2;
        }
        if (i10 == 769) {
            return 1;
        }
        switch (i10) {
            case BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED /* 257 */:
            case BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN /* 259 */:
                return 1;
            case BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED /* 258 */:
            case BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER /* 260 */:
                return 2;
            default:
                C16412h0.m82600a("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i10))));
                return 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m51830g(int i10) {
        if (i10 == 1) {
            return "SHA-256";
        }
        if (i10 == 2) {
            return "SHA-512";
        }
        C16755h.m83887a(String.valueOf(i10).length() + 33, "Unknown content digest algorthm: ", i10);
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static int m51831h(int i10) {
        if (i10 == 1) {
            return 32;
        }
        if (i10 == 2) {
            return 64;
        }
        C16755h.m83887a(String.valueOf(i10).length() + 33, "Unknown content digest algorthm: ", i10);
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public static ByteBuffer m51832i(ByteBuffer byteBuffer, int i10) throws BufferUnderflowException {
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i11 = i10 + iPosition;
        if (i11 < iPosition || i11 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i11);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i11);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    /* JADX INFO: renamed from: j */
    public static ByteBuffer m51833j(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            int iRemaining = byteBuffer.remaining();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iRemaining).length() + 82);
            sb2.append("Remaining buffer too short to contain length of length-prefixed field. Remaining: ");
            sb2.append(iRemaining);
            throw new IOException(sb2.toString());
        }
        int i10 = byteBuffer.getInt();
        if (i10 < 0) {
            C16412h0.m82600a("Negative length");
            return null;
        }
        if (i10 <= byteBuffer.remaining()) {
            return m51832i(byteBuffer, i10);
        }
        int iRemaining2 = byteBuffer.remaining();
        StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 79 + String.valueOf(iRemaining2).length());
        sb3.append("Length-prefixed field longer than remaining buffer. Field length: ");
        sb3.append(i10);
        sb3.append(", remaining: ");
        sb3.append(iRemaining2);
        throw new IOException(sb3.toString());
    }

    /* JADX INFO: renamed from: k */
    public static byte[] m51834k(ByteBuffer byteBuffer) throws IOException {
        int i10 = byteBuffer.getInt();
        if (i10 < 0) {
            C2923a0.m12816a("Negative length");
            return null;
        }
        if (i10 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i10];
            byteBuffer.get(bArr);
            return bArr;
        }
        int iRemaining = byteBuffer.remaining();
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 68 + String.valueOf(iRemaining).length());
        sb2.append("Underflow while reading length-prefixed value. Length: ");
        sb2.append(i10);
        sb2.append(", available: ");
        sb2.append(iRemaining);
        throw new IOException(sb2.toString());
    }

    /* JADX INFO: renamed from: l */
    public static void m51835l(int i10, byte[] bArr, int i11) {
        bArr[1] = (byte) (i10 & 255);
        bArr[2] = (byte) ((i10 >>> 8) & 255);
        bArr[3] = (byte) ((i10 >>> 16) & 255);
        bArr[4] = (byte) (i10 >> 24);
    }
}
