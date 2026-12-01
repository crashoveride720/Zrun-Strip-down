package p614rp;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: rp.o0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18242o0 implements InterfaceC18233k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18258w0 f93363a;

    /* JADX INFO: renamed from: b */
    public final C18231j f93364b;

    /* JADX INFO: renamed from: c */
    public boolean f93365c;

    public C18242o0(InterfaceC18258w0 interfaceC18258w0) {
        interfaceC18258w0.getClass();
        this.f93363a = interfaceC18258w0;
        this.f93364b = new C18231j();
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: A */
    public InterfaceC18233k mo88600A() throws IOException {
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return null;
        }
        long size = this.f93364b.size();
        if (size > 0) {
            this.f93363a.write(this.f93364b, size);
        }
        return this;
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: E */
    public InterfaceC18233k mo88608E() throws IOException {
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return null;
        }
        long jM88647k = this.f93364b.m88647k();
        if (jM88647k > 0) {
            this.f93363a.write(this.f93364b, jM88647k);
        }
        return this;
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: O */
    public InterfaceC18233k mo88620O(String str) {
        str.getClass();
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return null;
        }
        this.f93364b.mo88620O(str);
        return mo88608E();
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: T */
    public InterfaceC18233k mo88624T(String str, int i10, int i11) {
        str.getClass();
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return null;
        }
        this.f93364b.mo88624T(str, i10, i11);
        return mo88608E();
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: Y */
    public InterfaceC18233k mo88627Y(C18241o c18241o) {
        c18241o.getClass();
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return null;
        }
        this.f93364b.mo88627Y(c18241o);
        return mo88608E();
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: Z0 */
    public InterfaceC18233k mo88629Z0(long j10) {
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return null;
        }
        this.f93364b.mo88629Z0(j10);
        return mo88608E();
    }

    @Override // p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f93365c) {
            return;
        }
        if (this.f93364b.size() > 0) {
            InterfaceC18258w0 interfaceC18258w0 = this.f93363a;
            C18231j c18231j = this.f93364b;
            interfaceC18258w0.write(c18231j, c18231j.size());
        }
        th = null;
        try {
            this.f93363a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f93365c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p614rp.InterfaceC18233k, p614rp.InterfaceC18258w0, java.io.Flushable
    public void flush() throws IOException {
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return;
        }
        if (this.f93364b.size() > 0) {
            InterfaceC18258w0 interfaceC18258w0 = this.f93363a;
            C18231j c18231j = this.f93364b;
            interfaceC18258w0.write(c18231j, c18231j.size());
        }
        this.f93363a.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f93365c;
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: q */
    public C18231j mo88656q() {
        return this.f93364b;
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: r0 */
    public long mo88658r0(InterfaceC18262y0 interfaceC18262y0) throws IOException {
        interfaceC18262y0.getClass();
        long j10 = 0;
        while (true) {
            long j11 = interfaceC18262y0.read(this.f93364b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
            mo88608E();
        }
    }

    @Override // p614rp.InterfaceC18258w0
    public C18264z0 timeout() {
        return this.f93363a.timeout();
    }

    public String toString() {
        return "buffer(" + this.f93363a + ')';
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: u0 */
    public InterfaceC18233k mo88661u0(long j10) {
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return null;
        }
        this.f93364b.mo88661u0(j10);
        return mo88608E();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        byteBuffer.getClass();
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return 0;
        }
        int iWrite = this.f93364b.write(byteBuffer);
        mo88608E();
        return iWrite;
    }

    @Override // p614rp.InterfaceC18233k
    public InterfaceC18233k writeByte(int i10) {
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return null;
        }
        this.f93364b.writeByte(i10);
        return mo88608E();
    }

    @Override // p614rp.InterfaceC18233k
    public InterfaceC18233k writeInt(int i10) {
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return null;
        }
        this.f93364b.writeInt(i10);
        return mo88608E();
    }

    @Override // p614rp.InterfaceC18233k
    public InterfaceC18233k writeShort(int i10) {
        if (this.f93365c) {
            C18248r0.m88772a("closed");
            return null;
        }
        this.f93364b.writeShort(i10);
        return mo88608E();
    }

    @Override // p614rp.InterfaceC18258w0
    public void write(C18231j c18231j, long j10) throws IOException {
        c18231j.getClass();
        if (!this.f93365c) {
            this.f93364b.write(c18231j, j10);
            mo88608E();
        } else {
            C18248r0.m88772a("closed");
        }
    }

    @Override // p614rp.InterfaceC18233k
    public InterfaceC18233k write(byte[] bArr) {
        bArr.getClass();
        if (!this.f93365c) {
            this.f93364b.write(bArr);
            return mo88608E();
        }
        C18248r0.m88772a("closed");
        return null;
    }

    @Override // p614rp.InterfaceC18233k
    public InterfaceC18233k write(byte[] bArr, int i10, int i11) {
        bArr.getClass();
        if (!this.f93365c) {
            this.f93364b.write(bArr, i10, i11);
            return mo88608E();
        }
        C18248r0.m88772a("closed");
        return null;
    }
}
