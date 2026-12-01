package p508o6;

import com.artillery.ctc.uitls.MemoryConstants;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: o6.l */
/* JADX INFO: loaded from: classes.dex */
public final class C16674l extends InputStream {

    /* JADX INFO: renamed from: a */
    public final InputStream f86612a;

    /* JADX INFO: renamed from: b */
    public int f86613b = MemoryConstants.f12967GB;

    public C16674l(InputStream inputStream) {
        this.f86612a = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f86613b;
    }

    /* JADX INFO: renamed from: c */
    public final int m83516c(int i10) {
        if (i10 == -1) {
            this.f86613b = 0;
        }
        return i10;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f86612a.close();
    }

    @Override // java.io.InputStream
    public int read() {
        return m83516c(this.f86612a.read());
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        return this.f86612a.skip(j10);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return m83516c(this.f86612a.read(bArr));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        return m83516c(this.f86612a.read(bArr, i10, i11));
    }
}
