package p365h9;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: h9.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C14188c extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final long f78300a;

    /* JADX INFO: renamed from: b */
    public int f78301b;

    public C14188c(InputStream inputStream, long j10) {
        super(inputStream);
        this.f78300a = j10;
    }

    /* JADX INFO: renamed from: d */
    public static InputStream m74630d(InputStream inputStream, long j10) {
        return new C14188c(inputStream, j10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f78300a - ((long) this.f78301b), ((FilterInputStream) this).in.available());
    }

    /* JADX INFO: renamed from: c */
    public final int m74631c(int i10) throws IOException {
        if (i10 >= 0) {
            this.f78301b += i10;
            return i10;
        }
        if (this.f78300a - ((long) this.f78301b) <= 0) {
            return i10;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f78300a + ", but read: " + this.f78301b);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i10;
        i10 = super.read();
        m74631c(i10 >= 0 ? 1 : -1);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) throws IOException {
        return m74631c(super.read(bArr, i10, i11));
    }
}
