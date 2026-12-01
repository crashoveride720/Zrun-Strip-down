package com.google.android.gms.internal.ads;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class b85 extends OutputStream {

    /* JADX INFO: renamed from: f */
    public static final byte[] f44358f = new byte[0];

    /* JADX INFO: renamed from: c */
    public int f44361c;

    /* JADX INFO: renamed from: e */
    public int f44363e;

    /* JADX INFO: renamed from: a */
    public final int f44359a = 128;

    /* JADX INFO: renamed from: b */
    public final ArrayList f44360b = new ArrayList();

    /* JADX INFO: renamed from: d */
    public byte[] f44362d = new byte[128];

    public b85(int i10) {
    }

    /* JADX INFO: renamed from: g */
    public final synchronized c85 m46872g() {
        try {
            int i10 = this.f44363e;
            byte[] bArr = this.f44362d;
            if (i10 >= bArr.length) {
                this.f44360b.add(new a85(this.f44362d));
                this.f44362d = f44358f;
            } else if (i10 > 0) {
                this.f44360b.add(new a85(Arrays.copyOf(bArr, i10)));
            }
            this.f44361c += this.f44363e;
            this.f44363e = 0;
        } catch (Throwable th2) {
            throw th2;
        }
        return c85.m47685K(this.f44360b);
    }

    /* JADX INFO: renamed from: j */
    public final synchronized int m46873j() {
        return this.f44361c + this.f44363e;
    }

    /* JADX INFO: renamed from: k */
    public final void m46874k(int i10) {
        this.f44360b.add(new a85(this.f44362d));
        int length = this.f44361c + this.f44362d.length;
        this.f44361c = length;
        this.f44362d = new byte[Math.max(this.f44359a, Math.max(i10, length >>> 1))];
        this.f44363e = 0;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(m46873j()));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = this.f44362d;
        int length = bArr2.length;
        int i12 = this.f44363e;
        int i13 = length - i12;
        if (i11 <= i13) {
            System.arraycopy(bArr, i10, bArr2, i12, i11);
            this.f44363e += i11;
            return;
        }
        System.arraycopy(bArr, i10, bArr2, i12, i13);
        int i14 = i11 - i13;
        m46874k(i14);
        System.arraycopy(bArr, i10 + i13, this.f44362d, 0, i14);
        this.f44363e = i14;
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i10) {
        try {
            if (this.f44363e == this.f44362d.length) {
                m46874k(1);
            }
            byte[] bArr = this.f44362d;
            int i11 = this.f44363e;
            this.f44363e = i11 + 1;
            bArr[i11] = (byte) i10;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
