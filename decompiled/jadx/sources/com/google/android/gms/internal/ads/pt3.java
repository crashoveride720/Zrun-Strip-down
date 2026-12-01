package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class pt3 {

    /* JADX INFO: renamed from: a */
    public MessageDigest f54645a;

    /* JADX INFO: renamed from: b */
    public final a34 f54646b;

    /* JADX INFO: renamed from: c */
    public final Object f54647c = new Object();

    /* JADX INFO: renamed from: d */
    public boolean f54648d = false;

    /* JADX INFO: renamed from: e */
    public SecureRandom f54649e;

    public pt3(a34 a34Var) {
        this.f54646b = a34Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m54383a() {
        if (m54385c()) {
            return;
        }
        m54384b(new SecureRandom());
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m54384b(SecureRandom secureRandom) {
        y24 y24VarM46005a = this.f54646b.m46005a(202);
        try {
            try {
                try {
                    y24VarM46005a.m58087a();
                    this.f54649e = secureRandom;
                    this.f54645a = MessageDigest.getInstance("MD5");
                    this.f54648d = true;
                } catch (Throwable th2) {
                    y24VarM46005a.m58088b(th2);
                    throw th2;
                }
            } catch (NoSuchAlgorithmException e10) {
                y24VarM46005a.m58088b(e10);
            }
            y24VarM46005a.m58089c();
        } catch (Throwable th3) {
            y24VarM46005a.m58089c();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m54385c() {
        return this.f54648d;
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m54386d(byte[] bArr, String str, boolean z10) {
        int length = bArr.length;
        int i10 = true != z10 ? 255 : 239;
        g64.m49630a(length <= i10);
        ByteBuffer byteBufferPut = ByteBuffer.allocate(i10 + 1).put((byte) length);
        if (length < i10) {
            int i11 = i10 - length;
            byte[] bArr2 = new byte[i11];
            this.f54649e.nextBytes(bArr2);
            bArr = Arrays.copyOf(bArr, length + i11);
            System.arraycopy(bArr2, 0, bArr, length, i11);
        }
        byte[] bArrArray = byteBufferPut.put(bArr).array();
        if (z10) {
            bArrArray = ByteBuffer.allocate(256).put(m54387e(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        st3[] st3VarArr = new gu3().f48670K2;
        int length2 = st3VarArr.length;
        for (int i12 = 0; i12 < 12; i12++) {
            st3VarArr[i12].mo46582a(bArrArray, bArr3);
        }
        if (!y64.m58147c(str)) {
            new rt3(str.length() > 32 ? str.substring(0, 32).getBytes(StandardCharsets.UTF_8) : str.getBytes(StandardCharsets.UTF_8)).m55297a(bArr3);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m54387e(byte[] bArr) {
        byte[] bArrDigest;
        synchronized (this.f54647c) {
            this.f54645a.reset();
            this.f54645a.update(bArr);
            bArrDigest = this.f54645a.digest();
        }
        return bArrDigest;
    }

    /* JADX INFO: renamed from: f */
    public final C9387qq m54388f(byte[] bArr, String str) {
        C9387qq c9387qqM55223f0 = C9424rq.m55223f0();
        byte[] bArrM54387e = m54387e(bArr);
        c85 c85Var = c85.f45180b;
        c9387qqM55223f0.m54787B(c85.m47680F(bArrM54387e, 0, bArrM54387e.length));
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            int length = bArr.length;
            if (i10 >= ((length - 1) / 255) + 1) {
                break;
            }
            int i11 = i10 * 255;
            int i12 = i11 + 255;
            if (length > i12) {
                length = i12;
            }
            arrayList.add(Arrays.copyOfRange(bArr, i11, length));
            i10++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c9387qqM55223f0.m54786A(c85.m47680F(m54386d((byte[]) it.next(), str, false), 0, 256));
        }
        return c9387qqM55223f0;
    }

    /* JADX INFO: renamed from: g */
    public final String m54389g(int i10, String str) {
        C9497to c9497toM57061o1 = C9572vp.m57061o1();
        c9497toM57061o1.m56278y0(i10);
        return Base64.encodeToString(m54386d(((C9572vp) c9497toM57061o1.m48133v()).m51687e(), str, true), 11);
    }
}
