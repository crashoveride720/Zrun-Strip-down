package p614rp;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: rp.k0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18234k0 implements InterfaceC18258w0 {

    /* JADX INFO: renamed from: a */
    public final OutputStream f93347a;

    /* JADX INFO: renamed from: b */
    public final C18264z0 f93348b;

    public C18234k0(OutputStream outputStream, C18264z0 c18264z0) {
        outputStream.getClass();
        c18264z0.getClass();
        this.f93347a = outputStream;
        this.f93348b = c18264z0;
    }

    @Override // p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f93347a.close();
    }

    @Override // p614rp.InterfaceC18258w0, java.io.Flushable
    public void flush() throws IOException {
        this.f93347a.flush();
    }

    @Override // p614rp.InterfaceC18258w0
    public C18264z0 timeout() {
        return this.f93348b;
    }

    public String toString() {
        return "sink(" + this.f93347a + ')';
    }

    @Override // p614rp.InterfaceC18258w0
    public void write(C18231j c18231j, long j10) throws IOException {
        c18231j.getClass();
        C18209b.m88519b(c18231j.size(), 0L, j10);
        while (j10 > 0) {
            this.f93348b.throwIfReached();
            C18250s0 c18250s0 = c18231j.f93333a;
            c18250s0.getClass();
            int iMin = (int) Math.min(j10, c18250s0.f93395c - c18250s0.f93394b);
            this.f93347a.write(c18250s0.f93393a, c18250s0.f93394b, iMin);
            c18250s0.f93394b += iMin;
            long j11 = iMin;
            j10 -= j11;
            c18231j.m88666x0(c18231j.size() - j11);
            if (c18250s0.f93394b == c18250s0.f93395c) {
                c18231j.f93333a = c18250s0.m88782b();
                C18252t0.m88790b(c18250s0);
            }
        }
    }
}
