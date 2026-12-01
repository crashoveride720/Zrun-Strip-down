package p614rp;

import java.io.IOException;
import java.util.zip.Deflater;
import p627sp.C18546t;

/* JADX INFO: renamed from: rp.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C18243p implements InterfaceC18258w0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18233k f93366a;

    /* JADX INFO: renamed from: b */
    public final Deflater f93367b;

    /* JADX INFO: renamed from: c */
    public boolean f93368c;

    public C18243p(InterfaceC18233k interfaceC18233k, Deflater deflater) {
        interfaceC18233k.getClass();
        deflater.getClass();
        this.f93366a = interfaceC18233k;
        this.f93367b = deflater;
    }

    /* JADX INFO: renamed from: c */
    public final void m88750c(boolean z10) throws IOException {
        C18250s0 c18250s0M88614H0;
        int iDeflate;
        C18231j c18231jMo88656q = this.f93366a.mo88656q();
        while (true) {
            c18250s0M88614H0 = c18231jMo88656q.m88614H0(1);
            Deflater deflater = this.f93367b;
            if (z10) {
                try {
                    byte[] bArr = c18250s0M88614H0.f93393a;
                    int i10 = c18250s0M88614H0.f93395c;
                    iDeflate = deflater.deflate(bArr, i10, 8192 - i10, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                byte[] bArr2 = c18250s0M88614H0.f93393a;
                int i11 = c18250s0M88614H0.f93395c;
                iDeflate = deflater.deflate(bArr2, i11, 8192 - i11);
            }
            if (iDeflate > 0) {
                c18250s0M88614H0.f93395c += iDeflate;
                c18231jMo88656q.m88666x0(c18231jMo88656q.size() + ((long) iDeflate));
                this.f93366a.mo88608E();
            } else if (this.f93367b.needsInput()) {
                break;
            }
        }
        if (c18250s0M88614H0.f93394b == c18250s0M88614H0.f93395c) {
            c18231jMo88656q.f93333a = c18250s0M88614H0.m88782b();
            C18252t0.m88790b(c18250s0M88614H0);
        }
    }

    @Override // p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f93368c) {
            return;
        }
        m88751g();
        th = null;
        try {
            this.f93367b.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f93366a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f93368c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p614rp.InterfaceC18258w0, java.io.Flushable
    public void flush() throws IOException {
        m88750c(true);
        this.f93366a.flush();
    }

    /* JADX INFO: renamed from: g */
    public final void m88751g() throws IOException {
        this.f93367b.finish();
        m88750c(false);
    }

    @Override // p614rp.InterfaceC18258w0
    public C18264z0 timeout() {
        return this.f93366a.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.f93366a + ')';
    }

    @Override // p614rp.InterfaceC18258w0
    public void write(C18231j c18231j, long j10) throws IOException {
        c18231j.getClass();
        C18209b.m88519b(c18231j.size(), 0L, j10);
        while (j10 > 0) {
            C18250s0 c18250s0 = c18231j.f93333a;
            c18250s0.getClass();
            int iMin = (int) Math.min(j10, c18250s0.f93395c - c18250s0.f93394b);
            this.f93367b.setInput(c18250s0.f93393a, c18250s0.f93394b, iMin);
            m88750c(false);
            long j11 = iMin;
            c18231j.m88666x0(c18231j.size() - j11);
            int i10 = c18250s0.f93394b + iMin;
            c18250s0.f93394b = i10;
            if (i10 == c18250s0.f93395c) {
                c18231j.f93333a = c18250s0.m88782b();
                C18252t0.m88790b(c18250s0);
            }
            j10 -= j11;
        }
        this.f93367b.setInput(C18546t.m89922b(), 0, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C18243p(InterfaceC18258w0 interfaceC18258w0, Deflater deflater) {
        this(C18219e0.m88560c(interfaceC18258w0), deflater);
        interfaceC18258w0.getClass();
        deflater.getClass();
    }
}
