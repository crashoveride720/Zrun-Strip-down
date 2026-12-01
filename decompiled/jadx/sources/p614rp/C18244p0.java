package p614rp;

import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.p055ar.C2923a0;
import com.baidu.p057b.p058a.C3531m;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p627sp.C18527a;
import p687vo.C19601a;

/* JADX INFO: renamed from: rp.p0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18244p0 implements InterfaceC18235l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18262y0 f93369a;

    /* JADX INFO: renamed from: b */
    public final C18231j f93370b;

    /* JADX INFO: renamed from: c */
    public boolean f93371c;

    public C18244p0(InterfaceC18262y0 interfaceC18262y0) {
        interfaceC18262y0.getClass();
        this.f93369a = interfaceC18262y0;
        this.f93370b = new C18231j();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: B0 */
    public C18241o mo88603B0(long j10) throws EOFException {
        mo88659s0(j10);
        return this.f93370b.mo88603B0(j10);
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: H */
    public String mo88613H(long j10) throws EOFException {
        if (j10 < 0) {
            C18224g.m88587a("limit < 0: ", j10);
            return null;
        }
        long j11 = j10 == Long.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
        long jM88753d = m88753d((byte) 10, 0L, j11);
        if (jM88753d != -1) {
            return C18527a.m89841f(this.f93370b, jM88753d);
        }
        if (j11 < Long.MAX_VALUE && mo88625X(j11) && this.f93370b.m88610F(j11 - 1) == 13 && mo88625X(j11 + 1) && this.f93370b.m88610F(j11) == 10) {
            return C18527a.m89841f(this.f93370b, j11);
        }
        C18231j c18231j = new C18231j();
        C18231j c18231j2 = this.f93370b;
        c18231j2.m88651m(c18231j, 0L, Math.min(32, c18231j2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f93370b.size(), j10) + " content=" + c18231j.mo88633c1().mo88735n() + (char) 8230);
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: K0 */
    public byte[] mo88617K0() throws IOException {
        this.f93370b.mo88658r0(this.f93369a);
        return this.f93370b.mo88617K0();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: M0 */
    public boolean mo88618M0() {
        if (!this.f93371c) {
            return this.f93370b.mo88618M0() && this.f93369a.read(this.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
        }
        C18248r0.m88772a("closed");
        return false;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: N0 */
    public boolean mo88619N0(long j10, C18241o c18241o) {
        c18241o.getClass();
        return m88756j(j10, c18241o, 0, c18241o.m88719F());
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: Q */
    public long mo88622Q(InterfaceC18258w0 interfaceC18258w0) throws IOException {
        C18231j c18231j;
        interfaceC18258w0.getClass();
        long j10 = 0;
        while (true) {
            long j11 = this.f93369a.read(this.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            c18231j = this.f93370b;
            if (j11 == -1) {
                break;
            }
            long jM88647k = c18231j.m88647k();
            if (jM88647k > 0) {
                j10 += jM88647k;
                interfaceC18258w0.write(this.f93370b, jM88647k);
            }
        }
        if (c18231j.size() <= 0) {
            return j10;
        }
        long size = j10 + this.f93370b.size();
        C18231j c18231j2 = this.f93370b;
        interfaceC18258w0.write(c18231j2, c18231j2.size());
        return size;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: Q0 */
    public long mo88623Q0() throws EOFException {
        mo88659s0(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!mo88625X(j11)) {
                break;
            }
            byte bM88610F = this.f93370b.m88610F(j10);
            if ((bM88610F < 48 || bM88610F > 57) && !(j10 == 0 && bM88610F == 45)) {
                if (j10 != 0) {
                    break;
                }
                String string = Integer.toString(bM88610F, C19601a.m93794a(16));
                string.getClass();
                C18218e.m88557a("Expected a digit or '-' but was 0x", string);
                return 0L;
            }
            j10 = j11;
        }
        return this.f93370b.mo88623Q0();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: X */
    public boolean mo88625X(long j10) {
        if (j10 < 0) {
            C18224g.m88587a("byteCount < 0: ", j10);
            return false;
        }
        if (this.f93371c) {
            C18248r0.m88772a("closed");
            return false;
        }
        while (this.f93370b.size() < j10) {
            if (this.f93369a.read(this.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: X0 */
    public String mo88626X0(Charset charset) throws IOException {
        charset.getClass();
        this.f93370b.mo88658r0(this.f93369a);
        return this.f93370b.mo88626X0(charset);
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: b1 */
    public long mo88631b1(C18241o c18241o) {
        c18241o.getClass();
        return m88755g(c18241o, 0L);
    }

    /* JADX INFO: renamed from: c */
    public long m88752c(byte b10) {
        return m88753d(b10, 0L, Long.MAX_VALUE);
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: c1 */
    public C18241o mo88633c1() throws IOException {
        this.f93370b.mo88658r0(this.f93369a);
        return this.f93370b.mo88633c1();
    }

    @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f93371c) {
            return;
        }
        this.f93371c = true;
        this.f93369a.close();
        this.f93370b.m88639g();
    }

    /* JADX INFO: renamed from: d */
    public long m88753d(byte b10, long j10, long j11) {
        if (this.f93371c) {
            C18248r0.m88772a("closed");
            return 0L;
        }
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        long jMax = j10;
        while (jMax < j11) {
            byte b11 = b10;
            long j12 = j11;
            long jM88628Z = this.f93370b.m88628Z(b11, jMax, j12);
            if (jM88628Z != -1) {
                return jM88628Z;
            }
            long size = this.f93370b.size();
            if (size >= j12 || this.f93369a.read(this.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b10 = b11;
            j11 = j12;
        }
        return -1L;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: d0 */
    public String mo88634d0() {
        return mo88613H(Long.MAX_VALUE);
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: d1 */
    public int mo88635d1(C18232j0 c18232j0) throws EOFException {
        c18232j0.getClass();
        if (this.f93371c) {
            C18248r0.m88772a("closed");
            return 0;
        }
        do {
            int iM89842g = C18527a.m89842g(this.f93370b, c18232j0, true);
            if (iM89842g != -2) {
                if (iM89842g == -1) {
                    return -1;
                }
                this.f93370b.skip(c18232j0.m88679j()[iM89842g].m88719F());
                return iM89842g;
            }
        } while (this.f93369a.read(this.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public long m88754e(C18241o c18241o, long j10) throws IOException {
        c18241o.getClass();
        if (this.f93371c) {
            C18248r0.m88772a("closed");
            return 0L;
        }
        while (true) {
            long jM88630a0 = this.f93370b.m88630a0(c18241o, j10);
            if (jM88630a0 != -1) {
                return jM88630a0;
            }
            long size = this.f93370b.size();
            if (this.f93369a.read(this.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, (size - ((long) c18241o.m88719F())) + 1);
        }
    }

    /* JADX INFO: renamed from: g */
    public long m88755g(C18241o c18241o, long j10) {
        c18241o.getClass();
        if (this.f93371c) {
            C18248r0.m88772a("closed");
            return 0L;
        }
        while (true) {
            long jM88632c0 = this.f93370b.m88632c0(c18241o, j10);
            if (jM88632c0 != -1) {
                return jM88632c0;
            }
            long size = this.f93370b.size();
            if (this.f93369a.read(this.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, size);
        }
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: g0 */
    public byte[] mo88640g0(long j10) throws EOFException {
        mo88659s0(j10);
        return this.f93370b.mo88640g0(j10);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f93371c;
    }

    /* JADX INFO: renamed from: j */
    public boolean m88756j(long j10, C18241o c18241o, int i10, int i11) {
        c18241o.getClass();
        if (this.f93371c) {
            C18248r0.m88772a("closed");
            return false;
        }
        if (j10 < 0 || i10 < 0 || i11 < 0 || c18241o.m88719F() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            long j11 = ((long) i12) + j10;
            if (!mo88625X(1 + j11) || this.f93370b.m88610F(j11) != c18241o.m88730f(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: j0 */
    public short mo88645j0() throws EOFException {
        mo88659s0(2L);
        return this.f93370b.mo88645j0();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: j1 */
    public int mo88646j1() throws EOFException {
        mo88659s0(4L);
        return this.f93370b.mo88646j1();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: k0 */
    public long mo88648k0(C18241o c18241o) {
        c18241o.getClass();
        return m88754e(c18241o, 0L);
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: l0 */
    public long mo88650l0() throws EOFException {
        mo88659s0(8L);
        return this.f93370b.mo88650l0();
    }

    @Override // p614rp.InterfaceC18235l
    public InterfaceC18235l peek() {
        return C18219e0.m88561d(new C18240n0(this));
    }

    @Override // p614rp.InterfaceC18235l, p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: q */
    public C18231j mo88656q() {
        return this.f93370b;
    }

    @Override // p614rp.InterfaceC18262y0
    public long read(C18231j c18231j, long j10) {
        c18231j.getClass();
        if (j10 < 0) {
            C18224g.m88587a("byteCount < 0: ", j10);
            return 0L;
        }
        if (this.f93371c) {
            C18248r0.m88772a("closed");
            return 0L;
        }
        if (this.f93370b.size() == 0) {
            if (j10 == 0) {
                return 0L;
            }
            if (this.f93369a.read(this.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
        }
        return this.f93370b.read(c18231j, Math.min(j10, this.f93370b.size()));
    }

    @Override // p614rp.InterfaceC18235l
    public byte readByte() throws EOFException {
        mo88659s0(1L);
        return this.f93370b.readByte();
    }

    @Override // p614rp.InterfaceC18235l
    public void readFully(byte[] bArr) throws EOFException {
        bArr.getClass();
        try {
            mo88659s0(bArr.length);
            this.f93370b.readFully(bArr);
        } catch (EOFException e10) {
            int i10 = 0;
            while (this.f93370b.size() > 0) {
                C18231j c18231j = this.f93370b;
                int i11 = c18231j.read(bArr, i10, (int) c18231j.size());
                if (i11 == -1) {
                    C3531m.m15300a();
                    return;
                }
                i10 += i11;
            }
            throw e10;
        }
    }

    @Override // p614rp.InterfaceC18235l
    public int readInt() throws EOFException {
        mo88659s0(4L);
        return this.f93370b.readInt();
    }

    @Override // p614rp.InterfaceC18235l
    public long readLong() throws EOFException {
        mo88659s0(8L);
        return this.f93370b.readLong();
    }

    @Override // p614rp.InterfaceC18235l
    public short readShort() throws EOFException {
        mo88659s0(2L);
        return this.f93370b.readShort();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: s0 */
    public void mo88659s0(long j10) throws EOFException {
        if (mo88625X(j10)) {
            return;
        }
        C18221f.m88573a();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: s1 */
    public long mo88660s1() throws EOFException {
        mo88659s0(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!mo88625X(i11)) {
                break;
            }
            byte bM88610F = this.f93370b.m88610F(i10);
            if ((bM88610F < 48 || bM88610F > 57) && ((bM88610F < 97 || bM88610F > 102) && (bM88610F < 65 || bM88610F > 70))) {
                if (i10 != 0) {
                    break;
                }
                String string = Integer.toString(bM88610F, C19601a.m93794a(16));
                string.getClass();
                C18218e.m88557a("Expected leading [0-9a-fA-F] character but was 0x", string);
                return 0L;
            }
            i10 = i11;
        }
        return this.f93370b.mo88660s1();
    }

    @Override // p614rp.InterfaceC18235l
    public void skip(long j10) throws EOFException {
        if (this.f93371c) {
            C18248r0.m88772a("closed");
            return;
        }
        while (j10 > 0) {
            if (this.f93370b.size() == 0 && this.f93369a.read(this.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                C18221f.m88573a();
                return;
            } else {
                long jMin = Math.min(j10, this.f93370b.size());
                this.f93370b.skip(jMin);
                j10 -= jMin;
            }
        }
    }

    @Override // p614rp.InterfaceC18262y0
    public C18264z0 timeout() {
        return this.f93369a.timeout();
    }

    public String toString() {
        return "buffer(" + this.f93369a + ')';
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: u1 */
    public InputStream mo88662u1() {
        return new a();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: v1 */
    public void mo88663v1(C18231j c18231j, long j10) throws IOException {
        c18231j.getClass();
        try {
            mo88659s0(j10);
            this.f93370b.mo88663v1(c18231j, j10);
        } catch (EOFException e10) {
            c18231j.mo88658r0(this.f93370b);
            throw e10;
        }
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: x */
    public C18231j mo88665x() {
        return this.f93370b;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: y0 */
    public String mo88668y0(long j10) throws EOFException {
        mo88659s0(j10);
        return this.f93370b.mo88668y0(j10);
    }

    /* JADX INFO: renamed from: rp.p0$a */
    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            C18244p0 c18244p0 = C18244p0.this;
            if (!c18244p0.f93371c) {
                return (int) Math.min(c18244p0.f93370b.size(), Integer.MAX_VALUE);
            }
            C2923a0.m12816a("closed");
            return 0;
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C18244p0.this.close();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            bArr.getClass();
            if (C18244p0.this.f93371c) {
                C2923a0.m12816a("closed");
                return 0;
            }
            C18209b.m88519b(bArr.length, i10, i11);
            if (C18244p0.this.f93370b.size() == 0) {
                C18244p0 c18244p0 = C18244p0.this;
                if (c18244p0.f93369a.read(c18244p0.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
            }
            return C18244p0.this.f93370b.read(bArr, i10, i11);
        }

        public String toString() {
            return C18244p0.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public long transferTo(OutputStream outputStream) throws IOException {
            outputStream.getClass();
            if (C18244p0.this.f93371c) {
                C2923a0.m12816a("closed");
                return 0L;
            }
            long size = 0;
            while (true) {
                if (C18244p0.this.f93370b.size() == 0) {
                    C18244p0 c18244p0 = C18244p0.this;
                    if (c18244p0.f93369a.read(c18244p0.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return size;
                    }
                }
                size += C18244p0.this.f93370b.size();
                C18231j.m88598E1(C18244p0.this.f93370b, outputStream, 0L, 2, null);
            }
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            C18244p0 c18244p0 = C18244p0.this;
            if (!c18244p0.f93371c) {
                if (c18244p0.f93370b.size() == 0) {
                    C18244p0 c18244p1 = C18244p0.this;
                    if (c18244p1.f93369a.read(c18244p1.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                }
                return C18244p0.this.f93370b.readByte() & 255;
            }
            C2923a0.m12816a("closed");
            return 0;
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.f93370b.size() == 0 && this.f93369a.read(this.f93370b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.f93370b.read(byteBuffer);
    }
}
