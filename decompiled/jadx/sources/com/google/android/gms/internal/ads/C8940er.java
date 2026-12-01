package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.er */
/* JADX INFO: loaded from: classes4.dex */
public final class C8940er {

    /* JADX INFO: renamed from: a */
    public static final Charset f47083a = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: b */
    public static boolean f47084b = false;

    /* JADX INFO: renamed from: c */
    public static MessageDigest f47085c = null;

    /* JADX INFO: renamed from: d */
    public static final Object f47086d = new Object();

    /* JADX INFO: renamed from: e */
    public static final Object f47087e = new Object();

    /* JADX INFO: renamed from: f */
    public static final CountDownLatch f47088f = new CountDownLatch(1);

    /* JADX INFO: renamed from: a */
    public static void m48812a() {
        synchronized (f47087e) {
            try {
                if (!f47084b) {
                    f47084b = true;
                    new Thread(new RunnableC8903dr(null)).start();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m48813b(byte[] bArr, String str) throws GeneralSecurityException {
        C9387qq c9387qqM48814c = m48814c(bArr, str);
        return C9536uq.m56671a(c9387qqM48814c == null ? m48819h(m48818g(4096).m51687e(), str, true) : ((C9424rq) c9387qqM48814c.m48133v()).m51687e(), true);
    }

    /* JADX INFO: renamed from: c */
    public static C9387qq m48814c(byte[] bArr, String str) throws NoSuchAlgorithmException {
        Vector vectorM48815d = m48815d(bArr, 255);
        if (vectorM48815d == null || vectorM48815d.isEmpty()) {
            return null;
        }
        C9387qq c9387qqM55223f0 = C9424rq.m55223f0();
        int size = vectorM48815d.size();
        for (int i10 = 0; i10 < size; i10++) {
            c9387qqM55223f0.m54786A(c85.m47680F(m48819h((byte[]) vectorM48815d.get(i10), str, false), 0, 256));
        }
        byte[] bArrM48816e = m48816e(bArr);
        c85 c85Var = c85.f45180b;
        c9387qqM55223f0.m54787B(c85.m47680F(bArrM48816e, 0, bArrM48816e.length));
        return c9387qqM55223f0;
    }

    /* JADX INFO: renamed from: d */
    public static Vector m48815d(byte[] bArr, int i10) {
        int length = bArr.length;
        if (length <= 0) {
            return null;
        }
        int i11 = length + 254;
        Vector vector = new Vector();
        for (int i12 = 0; i12 < i11 / 255; i12++) {
            int i13 = i12 * 255;
            try {
                int length2 = bArr.length;
                if (length2 - i13 > 255) {
                    length2 = i13 + 255;
                }
                vector.add(Arrays.copyOfRange(bArr, i13, length2));
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return vector;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m48816e(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrDigest;
        MessageDigest messageDigest;
        synchronized (f47086d) {
            try {
                m48812a();
                MessageDigest messageDigest2 = null;
                try {
                    if (f47088f.await(2L, TimeUnit.SECONDS) && (messageDigest = f47085c) != null) {
                        messageDigest2 = messageDigest;
                    }
                } catch (InterruptedException unused) {
                }
                if (messageDigest2 == null) {
                    throw new NoSuchAlgorithmException("Cannot compute hash");
                }
                messageDigest2.reset();
                messageDigest2.update(bArr);
                bArrDigest = f47085c.digest();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrDigest;
    }

    /* JADX INFO: renamed from: g */
    public static C9572vp m48818g(int i10) {
        C9497to c9497toM57061o1 = C9572vp.m57061o1();
        c9497toM57061o1.m56278y0(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
        return (C9572vp) c9497toM57061o1.m48133v();
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m48819h(byte[] bArr, String str, boolean z10) throws NoSuchAlgorithmException {
        byte[] bArrArray;
        int length = bArr.length;
        int i10 = true != z10 ? 255 : 239;
        if (length > i10) {
            bArr = m48818g(4096).m51687e();
        }
        int i11 = i10 + 1;
        int length2 = bArr.length;
        byte b10 = (byte) length2;
        if (length2 < i10) {
            byte[] bArr2 = new byte[i10 - length2];
            new SecureRandom().nextBytes(bArr2);
            bArrArray = ByteBuffer.allocate(i11).put(b10).put(bArr).put(bArr2).array();
        } else {
            bArrArray = ByteBuffer.allocate(i11).put(b10).put(bArr).array();
        }
        if (z10) {
            bArrArray = ByteBuffer.allocate(256).put(m48816e(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        InterfaceC8978fr[] interfaceC8978frArr = new C9500tr().f57189K2;
        int length3 = interfaceC8978frArr.length;
        for (int i12 = 0; i12 < 12; i12++) {
            interfaceC8978frArr[i12].mo49425a(bArrArray, bArr3);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            new C9461sq(str.getBytes(f47083a)).m55798a(bArr3);
        }
        return bArr3;
    }
}
