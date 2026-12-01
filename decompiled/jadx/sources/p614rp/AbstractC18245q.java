package p614rp;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;
import p739xn.C20221e0;

/* JADX INFO: renamed from: rp.q */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC18245q implements Closeable {

    /* JADX INFO: renamed from: a */
    public final boolean f93373a;

    /* JADX INFO: renamed from: b */
    public boolean f93374b;

    /* JADX INFO: renamed from: c */
    public int f93375c;

    /* JADX INFO: renamed from: d */
    public final ReentrantLock f93376d = C18226g1.m88592b();

    /* JADX INFO: renamed from: rp.q$a */
    public static final class a implements InterfaceC18262y0 {

        /* JADX INFO: renamed from: a */
        public final AbstractC18245q f93377a;

        /* JADX INFO: renamed from: b */
        public long f93378b;

        /* JADX INFO: renamed from: c */
        public boolean f93379c;

        public a(AbstractC18245q abstractC18245q, long j10) {
            abstractC18245q.getClass();
            this.f93377a = abstractC18245q;
            this.f93378b = j10;
        }

        @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f93379c) {
                return;
            }
            this.f93379c = true;
            ReentrantLock reentrantLockM88763j = this.f93377a.m88763j();
            reentrantLockM88763j.lock();
            try {
                this.f93377a.f93375c--;
                if (this.f93377a.f93375c == 0 && this.f93377a.f93374b) {
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    reentrantLockM88763j.unlock();
                    this.f93377a.mo88514k();
                    return;
                }
                reentrantLockM88763j.unlock();
            } catch (Throwable th2) {
                reentrantLockM88763j.unlock();
                throw th2;
            }
        }

        @Override // p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            if (this.f93379c) {
                C18248r0.m88772a("closed");
                return 0L;
            }
            long jM88761D = this.f93377a.m88761D(this.f93378b, c18231j, j10);
            if (jM88761D != -1) {
                this.f93378b += jM88761D;
            }
            return jM88761D;
        }

        @Override // p614rp.InterfaceC18262y0
        public C18264z0 timeout() {
            return C18264z0.NONE;
        }
    }

    public AbstractC18245q(boolean z10) {
        this.f93373a = z10;
    }

    /* JADX INFO: renamed from: D */
    public final long m88761D(long j10, C18231j c18231j, long j11) throws IOException {
        if (j11 < 0) {
            C18224g.m88587a("byteCount < 0: ", j11);
            return 0L;
        }
        long j12 = j11 + j10;
        long j13 = j10;
        while (j13 < j12) {
            C18250s0 c18250s0M88614H0 = c18231j.m88614H0(1);
            byte[] bArr = c18250s0M88614H0.f93393a;
            int i10 = c18250s0M88614H0.f93395c;
            int iMo88515l = mo88515l(j13, bArr, i10, (int) Math.min(j12 - j13, 8192 - i10));
            if (iMo88515l == -1) {
                if (c18250s0M88614H0.f93394b == c18250s0M88614H0.f93395c) {
                    c18231j.f93333a = c18250s0M88614H0.m88782b();
                    C18252t0.m88790b(c18250s0M88614H0);
                }
                if (j10 != j13) {
                    break;
                }
                return -1L;
            }
            c18250s0M88614H0.f93395c += iMo88515l;
            long j14 = iMo88515l;
            j13 += j14;
            c18231j.m88666x0(c18231j.size() + j14);
        }
        return j13 - j10;
    }

    /* JADX INFO: renamed from: F */
    public final InterfaceC18262y0 m88762F(long j10) throws IOException {
        ReentrantLock reentrantLock = this.f93376d;
        reentrantLock.lock();
        try {
            if (this.f93374b) {
                throw new IllegalStateException("closed");
            }
            this.f93375c++;
            reentrantLock.unlock();
            return new a(this, j10);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ReentrantLock reentrantLock = this.f93376d;
        reentrantLock.lock();
        try {
            if (this.f93374b) {
                reentrantLock.unlock();
                return;
            }
            this.f93374b = true;
            if (this.f93375c != 0) {
                reentrantLock.unlock();
                return;
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
            reentrantLock.unlock();
            mo88514k();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public final ReentrantLock m88763j() {
        return this.f93376d;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo88514k() throws IOException;

    /* JADX INFO: renamed from: l */
    public abstract int mo88515l(long j10, byte[] bArr, int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: m */
    public abstract long mo88516m() throws IOException;

    /* JADX INFO: renamed from: n */
    public final int m88764n(long j10, byte[] bArr, int i10, int i11) throws IOException {
        bArr.getClass();
        ReentrantLock reentrantLock = this.f93376d;
        reentrantLock.lock();
        try {
            if (this.f93374b) {
                throw new IllegalStateException("closed");
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
            reentrantLock.unlock();
            return mo88515l(j10, bArr, i10, i11);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long size() throws IOException {
        ReentrantLock reentrantLock = this.f93376d;
        reentrantLock.lock();
        try {
            if (this.f93374b) {
                throw new IllegalStateException("closed");
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
            reentrantLock.unlock();
            return mo88516m();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
