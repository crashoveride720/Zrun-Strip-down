package p365h9;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: renamed from: h9.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C14189d extends InputStream {

    /* JADX INFO: renamed from: c */
    public static final Queue<C14189d> f78302c = C14197l.m74664g(0);

    /* JADX INFO: renamed from: a */
    public InputStream f78303a;

    /* JADX INFO: renamed from: b */
    public IOException f78304b;

    /* JADX INFO: renamed from: j */
    public static C14189d m74632j(InputStream inputStream) {
        C14189d c14189dPoll;
        Queue<C14189d> queue = f78302c;
        synchronized (queue) {
            c14189dPoll = queue.poll();
        }
        if (c14189dPoll == null) {
            c14189dPoll = new C14189d();
        }
        c14189dPoll.m74635l(inputStream);
        return c14189dPoll;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f78303a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f78303a.close();
    }

    /* JADX INFO: renamed from: g */
    public IOException m74633g() {
        return this.f78304b;
    }

    /* JADX INFO: renamed from: k */
    public void m74634k() {
        this.f78304b = null;
        this.f78303a = null;
        Queue<C14189d> queue = f78302c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m74635l(InputStream inputStream) {
        this.f78303a = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f78303a.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f78303a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f78303a.read();
        } catch (IOException e10) {
            this.f78304b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f78303a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        try {
            return this.f78303a.skip(j10);
        } catch (IOException e10) {
            this.f78304b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f78303a.read(bArr);
        } catch (IOException e10) {
            this.f78304b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f78303a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f78304b = e10;
            throw e10;
        }
    }
}
