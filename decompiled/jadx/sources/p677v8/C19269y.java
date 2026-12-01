package p677v8;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p555p8.InterfaceC17417b;

/* JADX INFO: renamed from: v8.y */
/* JADX INFO: loaded from: classes3.dex */
public class C19269y extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public volatile byte[] f97309a;

    /* JADX INFO: renamed from: b */
    public int f97310b;

    /* JADX INFO: renamed from: c */
    public int f97311c;

    /* JADX INFO: renamed from: d */
    public int f97312d;

    /* JADX INFO: renamed from: e */
    public int f97313e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC17417b f97314f;

    /* JADX INFO: renamed from: v8.y$a */
    public static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }

    public C19269y(InputStream inputStream, InterfaceC17417b interfaceC17417b, int i10) {
        super(inputStream);
        this.f97312d = -1;
        this.f97314f = interfaceC17417b;
        this.f97309a = (byte[]) interfaceC17417b.mo85175c(i10, byte[].class);
    }

    /* JADX INFO: renamed from: k */
    public static IOException m93018k() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f97309a == null || inputStream == null) {
            throw m93018k();
        }
        return (this.f97310b - this.f97313e) + inputStream.available();
    }

    /* JADX INFO: renamed from: c */
    public final int m93019c(InputStream inputStream, byte[] bArr) throws IOException {
        int i10 = this.f97312d;
        if (i10 != -1) {
            int i11 = this.f97313e - i10;
            int i12 = this.f97311c;
            if (i11 < i12) {
                if (i10 == 0 && i12 > bArr.length && this.f97310b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i12) {
                        i12 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f97314f.mo85175c(i12, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f97309a = bArr2;
                    this.f97314f.put(bArr);
                    bArr = bArr2;
                } else if (i10 > 0) {
                    System.arraycopy(bArr, i10, bArr, 0, bArr.length - i10);
                }
                int i13 = this.f97313e - this.f97312d;
                this.f97313e = i13;
                this.f97312d = 0;
                this.f97310b = 0;
                int i14 = inputStream.read(bArr, i13, bArr.length - i13);
                int i15 = this.f97313e;
                if (i14 > 0) {
                    i15 += i14;
                }
                this.f97310b = i15;
                return i14;
            }
        }
        int i16 = inputStream.read(bArr);
        if (i16 > 0) {
            this.f97312d = -1;
            this.f97313e = 0;
            this.f97310b = i16;
        }
        return i16;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f97309a != null) {
            this.f97314f.put(this.f97309a);
            this.f97309a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m93020g() {
        this.f97311c = this.f97309a.length;
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m93021j() {
        if (this.f97309a != null) {
            this.f97314f.put(this.f97309a);
            this.f97309a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        this.f97311c = Math.max(this.f97311c, i10);
        this.f97312d = this.f97313e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13;
        byte[] bArr2 = this.f97309a;
        if (bArr2 == null) {
            throw m93018k();
        }
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m93018k();
        }
        int i14 = this.f97313e;
        int i15 = this.f97310b;
        if (i14 < i15) {
            int i16 = i15 - i14 >= i11 ? i11 : i15 - i14;
            System.arraycopy(bArr2, i14, bArr, i10, i16);
            this.f97313e += i16;
            if (i16 == i11 || inputStream.available() == 0) {
                return i16;
            }
            i10 += i16;
            i12 = i11 - i16;
        } else {
            i12 = i11;
        }
        while (true) {
            if (this.f97312d == -1 && i12 >= bArr2.length) {
                i13 = inputStream.read(bArr, i10, i12);
                if (i13 == -1) {
                    return i12 != i11 ? i11 - i12 : -1;
                }
            } else {
                if (m93019c(inputStream, bArr2) == -1) {
                    return i12 != i11 ? i11 - i12 : -1;
                }
                if (bArr2 != this.f97309a && (bArr2 = this.f97309a) == null) {
                    throw m93018k();
                }
                int i17 = this.f97310b;
                int i18 = this.f97313e;
                i13 = i17 - i18 >= i12 ? i12 : i17 - i18;
                System.arraycopy(bArr2, i18, bArr, i10, i13);
                this.f97313e += i13;
            }
            i12 -= i13;
            if (i12 == 0) {
                return i11;
            }
            if (inputStream.available() == 0) {
                return i11 - i12;
            }
            i10 += i13;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f97309a == null) {
            throw new IOException("Stream is closed");
        }
        int i10 = this.f97312d;
        if (-1 == i10) {
            throw new a("Mark has been invalidated, pos: " + this.f97313e + " markLimit: " + this.f97311c);
        }
        this.f97313e = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) throws IOException {
        if (j10 < 1) {
            return 0L;
        }
        byte[] bArr = this.f97309a;
        if (bArr == null) {
            throw m93018k();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m93018k();
        }
        int i10 = this.f97310b;
        int i11 = this.f97313e;
        if (i10 - i11 >= j10) {
            this.f97313e = (int) (((long) i11) + j10);
            return j10;
        }
        long j11 = ((long) i10) - ((long) i11);
        this.f97313e = i10;
        if (this.f97312d == -1 || j10 > this.f97311c) {
            long jSkip = inputStream.skip(j10 - j11);
            if (jSkip > 0) {
                this.f97312d = -1;
            }
            return j11 + jSkip;
        }
        if (m93019c(inputStream, bArr) == -1) {
            return j11;
        }
        int i12 = this.f97310b;
        int i13 = this.f97313e;
        if (i12 - i13 >= j10 - j11) {
            this.f97313e = (int) ((((long) i13) + j10) - j11);
            return j10;
        }
        long j12 = (j11 + ((long) i12)) - ((long) i13);
        this.f97313e = i12;
        return j12;
    }

    public C19269y(InputStream inputStream, InterfaceC17417b interfaceC17417b) {
        this(inputStream, interfaceC17417b, 65536);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f97309a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr != null && inputStream != null) {
            if (this.f97313e >= this.f97310b && m93019c(inputStream, bArr) == -1) {
                return -1;
            }
            if (bArr != this.f97309a && (bArr = this.f97309a) == null) {
                throw m93018k();
            }
            int i10 = this.f97310b;
            int i11 = this.f97313e;
            if (i10 - i11 <= 0) {
                return -1;
            }
            this.f97313e = i11 + 1;
            return bArr[i11] & 255;
        }
        throw m93018k();
    }
}
