package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;
import p555p8.InterfaceC17417b;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8216c extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final OutputStream f39859a;

    /* JADX INFO: renamed from: b */
    public byte[] f39860b;

    /* JADX INFO: renamed from: c */
    public InterfaceC17417b f39861c;

    /* JADX INFO: renamed from: d */
    public int f39862d;

    public C8216c(OutputStream outputStream, InterfaceC17417b interfaceC17417b, int i10) {
        this.f39859a = outputStream;
        this.f39861c = interfaceC17417b;
        this.f39860b = (byte[]) interfaceC17417b.mo85175c(i10, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f39859a.close();
            m43695k();
        } catch (Throwable th2) {
            this.f39859a.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m43693g();
        this.f39859a.flush();
    }

    /* JADX INFO: renamed from: g */
    public final void m43693g() throws IOException {
        int i10 = this.f39862d;
        if (i10 > 0) {
            this.f39859a.write(this.f39860b, 0, i10);
            this.f39862d = 0;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m43694j() throws IOException {
        if (this.f39862d == this.f39860b.length) {
            m43693g();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m43695k() {
        byte[] bArr = this.f39860b;
        if (bArr != null) {
            this.f39861c.put(bArr);
            this.f39860b = null;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f39862d;
            if (i15 == 0 && i13 >= this.f39860b.length) {
                this.f39859a.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f39860b.length - i15);
            System.arraycopy(bArr, i14, this.f39860b, this.f39862d, iMin);
            this.f39862d += iMin;
            i12 += iMin;
            m43694j();
        } while (i12 < i11);
    }

    public C8216c(OutputStream outputStream, InterfaceC17417b interfaceC17417b) {
        this(outputStream, interfaceC17417b, 65536);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f39860b;
        int i11 = this.f39862d;
        this.f39862d = i11 + 1;
        bArr[i11] = (byte) i10;
        m43694j();
    }
}
