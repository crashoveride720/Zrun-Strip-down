package p365h9;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: h9.i */
/* JADX INFO: loaded from: classes3.dex */
public class C14194i extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public int f78316a;

    public C14194i(InputStream inputStream) {
        super(inputStream);
        this.f78316a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i10 = this.f78316a;
        return i10 == Integer.MIN_VALUE ? super.available() : Math.min(i10, super.available());
    }

    /* JADX INFO: renamed from: d */
    public final long m74650d(long j10) {
        int i10 = this.f78316a;
        if (i10 == 0) {
            return -1L;
        }
        return (i10 == Integer.MIN_VALUE || j10 <= ((long) i10)) ? j10 : i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m74651e(long j10) {
        int i10 = this.f78316a;
        if (i10 == Integer.MIN_VALUE || j10 == -1) {
            return;
        }
        this.f78316a = (int) (((long) i10) - j10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        super.mark(i10);
        this.f78316a = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (m74650d(1L) == -1) {
            return -1;
        }
        int i10 = super.read();
        m74651e(1L);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.f78316a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) throws IOException {
        long jM74650d = m74650d(j10);
        if (jM74650d == -1) {
            return 0L;
        }
        long jSkip = super.skip(jM74650d);
        m74651e(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int iM74650d = (int) m74650d(i11);
        if (iM74650d == -1) {
            return -1;
        }
        int i12 = super.read(bArr, i10, iM74650d);
        m74651e(i12);
        return i12;
    }
}
