package p614rp;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: rp.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C18261y implements InterfaceC18262y0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18235l f93415a;

    /* JADX INFO: renamed from: b */
    public final Inflater f93416b;

    /* JADX INFO: renamed from: c */
    public int f93417c;

    /* JADX INFO: renamed from: d */
    public boolean f93418d;

    public C18261y(InterfaceC18235l interfaceC18235l, Inflater inflater) {
        interfaceC18235l.getClass();
        inflater.getClass();
        this.f93415a = interfaceC18235l;
        this.f93416b = inflater;
    }

    /* JADX INFO: renamed from: c */
    public final long m88803c(C18231j c18231j, long j10) throws IOException {
        c18231j.getClass();
        if (j10 < 0) {
            C18224g.m88587a("byteCount < 0: ", j10);
            return 0L;
        }
        if (this.f93418d) {
            C18248r0.m88772a("closed");
            return 0L;
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            C18250s0 c18250s0M88614H0 = c18231j.m88614H0(1);
            int iMin = (int) Math.min(j10, 8192 - c18250s0M88614H0.f93395c);
            m88804g();
            int iInflate = this.f93416b.inflate(c18250s0M88614H0.f93393a, c18250s0M88614H0.f93395c, iMin);
            m88805j();
            if (iInflate > 0) {
                c18250s0M88614H0.f93395c += iInflate;
                long j11 = iInflate;
                c18231j.m88666x0(c18231j.size() + j11);
                return j11;
            }
            if (c18250s0M88614H0.f93394b == c18250s0M88614H0.f93395c) {
                c18231j.f93333a = c18250s0M88614H0.m88782b();
                C18252t0.m88790b(c18250s0M88614H0);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f93418d) {
            return;
        }
        this.f93416b.end();
        this.f93418d = true;
        this.f93415a.close();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m88804g() throws IOException {
        if (!this.f93416b.needsInput()) {
            return false;
        }
        if (this.f93415a.mo88618M0()) {
            return true;
        }
        C18250s0 c18250s0 = this.f93415a.mo88656q().f93333a;
        c18250s0.getClass();
        int i10 = c18250s0.f93395c;
        int i11 = c18250s0.f93394b;
        int i12 = i10 - i11;
        this.f93417c = i12;
        this.f93416b.setInput(c18250s0.f93393a, i11, i12);
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m88805j() throws IOException {
        int i10 = this.f93417c;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f93416b.getRemaining();
        this.f93417c -= remaining;
        this.f93415a.skip(remaining);
    }

    @Override // p614rp.InterfaceC18262y0
    public long read(C18231j c18231j, long j10) throws IOException {
        c18231j.getClass();
        do {
            long jM88803c = m88803c(c18231j, j10);
            if (jM88803c > 0) {
                return jM88803c;
            }
            if (this.f93416b.finished() || this.f93416b.needsDictionary()) {
                return -1L;
            }
        } while (!this.f93415a.mo88618M0());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // p614rp.InterfaceC18262y0
    public C18264z0 timeout() {
        return this.f93415a.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C18261y(InterfaceC18262y0 interfaceC18262y0, Inflater inflater) {
        this(C18219e0.m88561d(interfaceC18262y0), inflater);
        interfaceC18262y0.getClass();
        inflater.getClass();
    }
}
