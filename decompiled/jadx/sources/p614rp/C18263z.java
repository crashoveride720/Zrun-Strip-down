package p614rp;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: rp.z */
/* JADX INFO: loaded from: classes5.dex */
public class C18263z implements InterfaceC18262y0 {

    /* JADX INFO: renamed from: a */
    public final InputStream f93419a;

    /* JADX INFO: renamed from: b */
    public final C18264z0 f93420b;

    public C18263z(InputStream inputStream, C18264z0 c18264z0) {
        inputStream.getClass();
        c18264z0.getClass();
        this.f93419a = inputStream;
        this.f93420b = c18264z0;
    }

    @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f93419a.close();
    }

    @Override // p614rp.InterfaceC18262y0
    public long read(C18231j c18231j, long j10) throws IOException {
        c18231j.getClass();
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            C18224g.m88587a("byteCount < 0: ", j10);
            return 0L;
        }
        try {
            this.f93420b.throwIfReached();
            C18250s0 c18250s0M88614H0 = c18231j.m88614H0(1);
            int i10 = this.f93419a.read(c18250s0M88614H0.f93393a, c18250s0M88614H0.f93395c, (int) Math.min(j10, 8192 - c18250s0M88614H0.f93395c));
            if (i10 != -1) {
                c18250s0M88614H0.f93395c += i10;
                long j11 = i10;
                c18231j.m88666x0(c18231j.size() + j11);
                return j11;
            }
            if (c18250s0M88614H0.f93394b != c18250s0M88614H0.f93395c) {
                return -1L;
            }
            c18231j.f93333a = c18250s0M88614H0.m88782b();
            C18252t0.m88790b(c18250s0M88614H0);
            return -1L;
        } catch (AssertionError e10) {
            if (C18219e0.m88562e(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // p614rp.InterfaceC18262y0
    public C18264z0 timeout() {
        return this.f93420b;
    }

    public String toString() {
        return "source(" + this.f93419a + ')';
    }
}
