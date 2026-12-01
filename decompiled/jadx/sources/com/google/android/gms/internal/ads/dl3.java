package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import se.C18472k;

/* JADX INFO: loaded from: classes4.dex */
public final class dl3 {

    /* JADX INFO: renamed from: a */
    public final C8797aw f46019a;

    /* JADX INFO: renamed from: b */
    public final File f46020b;

    /* JADX INFO: renamed from: c */
    public final File f46021c;

    /* JADX INFO: renamed from: d */
    public final File f46022d;

    /* JADX INFO: renamed from: e */
    public byte[] f46023e;

    public dl3(C8797aw c8797aw, File file, File file2, File file3) {
        this.f46019a = c8797aw;
        this.f46020b = file;
        this.f46021c = file3;
        this.f46022d = file2;
    }

    /* JADX INFO: renamed from: a */
    public final C8797aw m48269a() {
        return this.f46019a;
    }

    /* JADX INFO: renamed from: b */
    public final File m48270b() {
        return this.f46020b;
    }

    /* JADX INFO: renamed from: c */
    public final File m48271c() {
        return this.f46021c;
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m48272d() throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArrM47695e;
        FileInputStream fileInputStream2 = null;
        if (this.f46023e == null) {
            try {
                fileInputStream = new FileInputStream(this.f46022d);
                try {
                    c85 c85Var = c85.f45180b;
                    ArrayList arrayList = new ArrayList();
                    int iMin = 256;
                    while (true) {
                        byte[] bArr = new byte[iMin];
                        int i10 = 0;
                        while (i10 < iMin) {
                            int i11 = fileInputStream.read(bArr, i10, iMin - i10);
                            if (i11 == -1) {
                                break;
                            }
                            i10 += i11;
                        }
                        c85 c85VarM47680F = i10 == 0 ? null : c85.m47680F(bArr, 0, i10);
                        if (c85VarM47680F == null) {
                            break;
                        }
                        arrayList.add(c85VarM47680F);
                        iMin = Math.min(iMin + iMin, 8192);
                    }
                    bArrM47695e = c85.m47685K(arrayList).m47695e();
                    C18472k.m89649a(fileInputStream);
                } catch (IOException unused) {
                    C18472k.m89649a(fileInputStream);
                    bArrM47695e = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    C18472k.m89649a(fileInputStream2);
                    throw th;
                }
            } catch (IOException unused2) {
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
            this.f46023e = bArrM47695e;
        }
        byte[] bArr2 = this.f46023e;
        if (bArr2 == null) {
            return null;
        }
        return Arrays.copyOf(bArr2, bArr2.length);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m48273e(long j10) {
        return this.f46019a.m46648h0() - (System.currentTimeMillis() / 1000) < 3600;
    }
}
