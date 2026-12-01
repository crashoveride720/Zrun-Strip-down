package p614rp;

import android.support.v4.media.session.PlaybackStateCompat;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.internal.C15526s;
import p490n6.C16412h0;
import p627sp.C18527a;
import p687vo.C19605c;
import p765yn.C20792l;

/* JADX INFO: renamed from: rp.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C18231j implements InterfaceC18235l, InterfaceC18233k, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a */
    public C18250s0 f93333a;

    /* JADX INFO: renamed from: b */
    public long f93334b;

    /* JADX INFO: renamed from: rp.j$a */
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a */
        public C18231j f93335a;

        /* JADX INFO: renamed from: b */
        public boolean f93336b;

        /* JADX INFO: renamed from: c */
        public C18250s0 f93337c;

        /* JADX INFO: renamed from: e */
        public byte[] f93339e;

        /* JADX INFO: renamed from: d */
        public long f93338d = -1;

        /* JADX INFO: renamed from: f */
        public int f93340f = -1;

        /* JADX INFO: renamed from: g */
        public int f93341g = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f93335a == null) {
                C18248r0.m88772a("not attached to a buffer");
                return;
            }
            this.f93335a = null;
            m88675m(null);
            this.f93338d = -1L;
            this.f93339e = null;
            this.f93340f = -1;
            this.f93341g = -1;
        }

        /* JADX INFO: renamed from: g */
        public final C18250s0 m88671g() {
            return this.f93337c;
        }

        /* JADX INFO: renamed from: j */
        public final int m88672j() {
            long j10 = this.f93338d;
            C18231j c18231j = this.f93335a;
            c18231j.getClass();
            if (j10 != c18231j.size()) {
                long j11 = this.f93338d;
                return j11 == -1 ? m88674l(0L) : m88674l(j11 + ((long) (this.f93341g - this.f93340f)));
            }
            C18248r0.m88772a("no more bytes");
            return 0;
        }

        /* JADX INFO: renamed from: k */
        public final long m88673k(long j10) {
            C18231j c18231j = this.f93335a;
            if (c18231j == null) {
                C18248r0.m88772a("not attached to a buffer");
                return 0L;
            }
            if (!this.f93336b) {
                C18248r0.m88772a("resizeBuffer() only permitted for read/write buffers");
                return 0L;
            }
            long size = c18231j.size();
            if (j10 <= size) {
                if (j10 < 0) {
                    C18224g.m88587a("newSize < 0: ", j10);
                    return 0L;
                }
                long j11 = size - j10;
                while (j11 > 0) {
                    C18250s0 c18250s0 = c18231j.f93333a;
                    c18250s0.getClass();
                    C18250s0 c18250s1 = c18250s0.f93399g;
                    c18250s1.getClass();
                    int i10 = c18250s1.f93395c;
                    long j12 = i10 - c18250s1.f93394b;
                    if (j12 > j11) {
                        c18250s1.f93395c = i10 - ((int) j11);
                        break;
                    }
                    c18231j.f93333a = c18250s1.m88782b();
                    C18252t0.m88790b(c18250s1);
                    j11 -= j12;
                }
                m88675m(null);
                this.f93338d = j10;
                this.f93339e = null;
                this.f93340f = -1;
                this.f93341g = -1;
            } else if (j10 > size) {
                long j13 = j10 - size;
                boolean z10 = true;
                while (j13 > 0) {
                    C18250s0 c18250s0M88614H0 = c18231j.m88614H0(1);
                    int iMin = (int) Math.min(j13, 8192 - c18250s0M88614H0.f93395c);
                    c18250s0M88614H0.f93395c += iMin;
                    j13 -= (long) iMin;
                    if (z10) {
                        m88675m(c18250s0M88614H0);
                        this.f93338d = size;
                        this.f93339e = c18250s0M88614H0.f93393a;
                        int i11 = c18250s0M88614H0.f93395c;
                        this.f93340f = i11 - iMin;
                        this.f93341g = i11;
                        z10 = false;
                    }
                }
            }
            c18231j.m88666x0(j10);
            return size;
        }

        /* JADX INFO: renamed from: l */
        public final int m88674l(long j10) {
            C18250s0 c18250s0M88783c;
            C18231j c18231j = this.f93335a;
            if (c18231j == null) {
                C18248r0.m88772a("not attached to a buffer");
                return 0;
            }
            if (j10 < -1 || j10 > c18231j.size()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + j10 + " > size=" + c18231j.size());
            }
            if (j10 == -1 || j10 == c18231j.size()) {
                m88675m(null);
                this.f93338d = j10;
                this.f93339e = null;
                this.f93340f = -1;
                this.f93341g = -1;
                return -1;
            }
            long size = c18231j.size();
            C18250s0 c18250s0M88671g = c18231j.f93333a;
            long j11 = 0;
            if (m88671g() != null) {
                long j12 = this.f93338d;
                int i10 = this.f93340f;
                C18250s0 c18250s0M88671g2 = m88671g();
                c18250s0M88671g2.getClass();
                long j13 = j12 - ((long) (i10 - c18250s0M88671g2.f93394b));
                if (j13 > j10) {
                    c18250s0M88783c = c18250s0M88671g;
                    c18250s0M88671g = m88671g();
                    size = j13;
                } else {
                    c18250s0M88783c = m88671g();
                    j11 = j13;
                }
            } else {
                c18250s0M88783c = c18250s0M88671g;
            }
            if (size - j10 > j10 - j11) {
                while (true) {
                    c18250s0M88783c.getClass();
                    int i11 = c18250s0M88783c.f93395c;
                    int i12 = c18250s0M88783c.f93394b;
                    if (j10 < ((long) (i11 - i12)) + j11) {
                        break;
                    }
                    j11 += (long) (i11 - i12);
                    c18250s0M88783c = c18250s0M88783c.f93398f;
                }
            } else {
                while (size > j10) {
                    c18250s0M88671g.getClass();
                    c18250s0M88671g = c18250s0M88671g.f93399g;
                    c18250s0M88671g.getClass();
                    size -= (long) (c18250s0M88671g.f93395c - c18250s0M88671g.f93394b);
                }
                j11 = size;
                c18250s0M88783c = c18250s0M88671g;
            }
            if (this.f93336b) {
                c18250s0M88783c.getClass();
                if (c18250s0M88783c.f93396d) {
                    C18250s0 c18250s0M88786f = c18250s0M88783c.m88786f();
                    if (c18231j.f93333a == c18250s0M88783c) {
                        c18231j.f93333a = c18250s0M88786f;
                    }
                    c18250s0M88783c = c18250s0M88783c.m88783c(c18250s0M88786f);
                    C18250s0 c18250s0 = c18250s0M88783c.f93399g;
                    c18250s0.getClass();
                    c18250s0.m88782b();
                }
            }
            m88675m(c18250s0M88783c);
            this.f93338d = j10;
            c18250s0M88783c.getClass();
            this.f93339e = c18250s0M88783c.f93393a;
            int i13 = c18250s0M88783c.f93394b + ((int) (j10 - j11));
            this.f93340f = i13;
            int i14 = c18250s0M88783c.f93395c;
            this.f93341g = i14;
            return i14 - i13;
        }

        /* JADX INFO: renamed from: m */
        public final void m88675m(C18250s0 c18250s0) {
            this.f93337c = c18250s0;
        }
    }

    /* JADX INFO: renamed from: E1 */
    public static /* synthetic */ C18231j m88598E1(C18231j c18231j, OutputStream outputStream, long j10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = c18231j.f93334b;
        }
        return c18231j.m88607D1(outputStream, j10);
    }

    /* JADX INFO: renamed from: i0 */
    public static /* synthetic */ a m88599i0(C18231j c18231j, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = C18209b.m88521d();
        }
        return c18231j.m88642h0(aVar);
    }

    /* JADX INFO: renamed from: A0 */
    public final C18241o m88601A0() {
        if (size() <= 2147483647L) {
            return m88609E0((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: A1, reason: merged with bridge method [inline-methods] */
    public C18231j writeShort(int i10) {
        C18250s0 c18250s0M88614H0 = m88614H0(2);
        byte[] bArr = c18250s0M88614H0.f93393a;
        int i11 = c18250s0M88614H0.f93395c;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
        c18250s0M88614H0.f93395c = i11 + 2;
        m88666x0(size() + 2);
        return this;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: B0 */
    public C18241o mo88603B0(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            C18224g.m88587a("byteCount: ", j10);
            return null;
        }
        if (size() < j10) {
            C18221f.m88573a();
            return null;
        }
        if (j10 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new C18241o(mo88640g0(j10));
        }
        C18241o c18241oM88609E0 = m88609E0((int) j10);
        skip(j10);
        return c18241oM88609E0;
    }

    /* JADX INFO: renamed from: B1 */
    public C18231j m88604B1(String str, int i10, int i11, Charset charset) {
        str.getClass();
        charset.getClass();
        if (i10 < 0) {
            C18211b1.m88531a("beginIndex < 0: ", i10);
            return null;
        }
        if (i11 < i10) {
            C18208a1.m88517a("endIndex < beginIndex: ", i11, " < ", i10);
            return null;
        }
        if (i11 > str.length()) {
            C18208a1.m88517a("endIndex > string.length: ", i11, " > ", str.length());
            return null;
        }
        if (C15526s.m79938b(charset, C19605c.f98122b)) {
            return mo88624T(str, i10, i11);
        }
        byte[] bytes = str.substring(i10, i11).getBytes(charset);
        bytes.getClass();
        return write(bytes, 0, bytes.length);
    }

    /* JADX INFO: renamed from: C1 */
    public C18231j m88605C1(String str, Charset charset) {
        str.getClass();
        charset.getClass();
        return m88604B1(str, 0, str.length(), charset);
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public C18231j mo88608E() {
        return this;
    }

    /* JADX INFO: renamed from: D1 */
    public final C18231j m88607D1(OutputStream outputStream, long j10) throws IOException {
        outputStream.getClass();
        C18209b.m88519b(this.f93334b, 0L, j10);
        C18250s0 c18250s0 = this.f93333a;
        long j11 = j10;
        while (j11 > 0) {
            c18250s0.getClass();
            int iMin = (int) Math.min(j11, c18250s0.f93395c - c18250s0.f93394b);
            outputStream.write(c18250s0.f93393a, c18250s0.f93394b, iMin);
            int i10 = c18250s0.f93394b + iMin;
            c18250s0.f93394b = i10;
            long j12 = iMin;
            this.f93334b -= j12;
            j11 -= j12;
            if (i10 == c18250s0.f93395c) {
                C18250s0 c18250s0M88782b = c18250s0.m88782b();
                this.f93333a = c18250s0M88782b;
                C18252t0.m88790b(c18250s0);
                c18250s0 = c18250s0M88782b;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: E0 */
    public final C18241o m88609E0(int i10) {
        if (i10 == 0) {
            return C18241o.f93359e;
        }
        C18209b.m88519b(size(), 0L, i10);
        C18250s0 c18250s0 = this.f93333a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            c18250s0.getClass();
            int i14 = c18250s0.f93395c;
            int i15 = c18250s0.f93394b;
            if (i14 == i15) {
                C18227h.m88594a("s.limit == s.pos");
                return null;
            }
            i12 += i14 - i15;
            i13++;
            c18250s0 = c18250s0.f93398f;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        C18250s0 c18250s1 = this.f93333a;
        int i16 = 0;
        while (i11 < i10) {
            c18250s1.getClass();
            bArr[i16] = c18250s1.f93393a;
            i11 += c18250s1.f93395c - c18250s1.f93394b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = c18250s1.f93394b;
            c18250s1.f93396d = true;
            i16++;
            c18250s1 = c18250s1.f93398f;
        }
        return new C18256v0(bArr, iArr);
    }

    /* JADX INFO: renamed from: F */
    public final byte m88610F(long j10) {
        C18209b.m88519b(size(), j10, 1L);
        C18250s0 c18250s0 = this.f93333a;
        c18250s0.getClass();
        if (size() - j10 < j10) {
            long size = size();
            while (size > j10) {
                c18250s0 = c18250s0.f93399g;
                c18250s0.getClass();
                size -= (long) (c18250s0.f93395c - c18250s0.f93394b);
            }
            return c18250s0.f93393a[(int) ((((long) c18250s0.f93394b) + j10) - size)];
        }
        long j11 = 0;
        while (true) {
            int i10 = c18250s0.f93395c;
            int i11 = c18250s0.f93394b;
            long j12 = ((long) (i10 - i11)) + j11;
            if (j12 > j10) {
                return c18250s0.f93393a[(int) ((((long) i11) + j10) - j11)];
            }
            c18250s0 = c18250s0.f93398f;
            c18250s0.getClass();
            j11 = j12;
        }
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: F1, reason: merged with bridge method [inline-methods] */
    public C18231j mo88620O(String str) {
        str.getClass();
        return mo88624T(str, 0, str.length());
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: G1, reason: merged with bridge method [inline-methods] */
    public C18231j mo88624T(String str, int i10, int i11) {
        char cCharAt;
        str.getClass();
        if (i10 < 0) {
            C18211b1.m88531a("beginIndex < 0: ", i10);
            return null;
        }
        if (i11 < i10) {
            C18208a1.m88517a("endIndex < beginIndex: ", i11, " < ", i10);
            return null;
        }
        if (i11 > str.length()) {
            C18208a1.m88517a("endIndex > string.length: ", i11, " > ", str.length());
            return null;
        }
        while (i10 < i11) {
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 < 128) {
                C18250s0 c18250s0M88614H0 = m88614H0(1);
                byte[] bArr = c18250s0M88614H0.f93393a;
                int i12 = c18250s0M88614H0.f93395c - i10;
                int iMin = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                bArr[i10 + i12] = (byte) cCharAt2;
                while (true) {
                    i10 = i13;
                    if (i10 >= iMin || (cCharAt = str.charAt(i10)) >= 128) {
                        break;
                    }
                    i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt;
                }
                int i14 = c18250s0M88614H0.f93395c;
                int i15 = (i12 + i10) - i14;
                c18250s0M88614H0.f93395c = i14 + i15;
                m88666x0(size() + ((long) i15));
            } else {
                if (cCharAt2 < 2048) {
                    C18250s0 c18250s0M88614H1 = m88614H0(2);
                    byte[] bArr2 = c18250s0M88614H1.f93393a;
                    int i16 = c18250s0M88614H1.f93395c;
                    bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c18250s0M88614H1.f93395c = i16 + 2;
                    m88666x0(size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C18250s0 c18250s0M88614H2 = m88614H0(3);
                    byte[] bArr3 = c18250s0M88614H2.f93393a;
                    int i17 = c18250s0M88614H2.f93395c;
                    bArr3[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i17 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c18250s0M88614H2.f93395c = i17 + 3;
                    m88666x0(size() + 3);
                } else {
                    int i18 = i10 + 1;
                    char cCharAt3 = i18 < i11 ? str.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        i10 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        C18250s0 c18250s0M88614H3 = m88614H0(4);
                        byte[] bArr4 = c18250s0M88614H3.f93393a;
                        int i20 = c18250s0M88614H3.f93395c;
                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                        c18250s0M88614H3.f93395c = i20 + 4;
                        m88666x0(size() + 4);
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
        return this;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: H */
    public String mo88613H(long j10) throws EOFException {
        if (j10 < 0) {
            C18224g.m88587a("limit < 0: ", j10);
            return null;
        }
        long j11 = j10 != Long.MAX_VALUE ? j10 + 1 : Long.MAX_VALUE;
        long jM88628Z = m88628Z((byte) 10, 0L, j11);
        if (jM88628Z != -1) {
            return C18527a.m89841f(this, jM88628Z);
        }
        if (j11 < size() && m88610F(j11 - 1) == 13 && m88610F(j11) == 10) {
            return C18527a.m89841f(this, j11);
        }
        C18231j c18231j = new C18231j();
        m88651m(c18231j, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j10) + " content=" + c18231j.mo88633c1().mo88735n() + (char) 8230);
    }

    /* JADX INFO: renamed from: H0 */
    public final C18250s0 m88614H0(int i10) {
        if (i10 < 1 || i10 > 8192) {
            C16412h0.m82600a("unexpected capacity");
            return null;
        }
        C18250s0 c18250s0 = this.f93333a;
        if (c18250s0 != null) {
            c18250s0.getClass();
            C18250s0 c18250s1 = c18250s0.f93399g;
            c18250s1.getClass();
            return (c18250s1.f93395c + i10 > 8192 || !c18250s1.f93397e) ? c18250s1.m88783c(C18252t0.m88791c()) : c18250s1;
        }
        C18250s0 c18250s0M88791c = C18252t0.m88791c();
        this.f93333a = c18250s0M88791c;
        c18250s0M88791c.f93399g = c18250s0M88791c;
        c18250s0M88791c.f93398f = c18250s0M88791c;
        return c18250s0M88791c;
    }

    /* JADX INFO: renamed from: H1 */
    public C18231j m88615H1(int i10) {
        if (i10 < 128) {
            writeByte(i10);
            return this;
        }
        if (i10 < 2048) {
            C18250s0 c18250s0M88614H0 = m88614H0(2);
            byte[] bArr = c18250s0M88614H0.f93393a;
            int i11 = c18250s0M88614H0.f93395c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            c18250s0M88614H0.f93395c = i11 + 2;
            m88666x0(size() + 2);
            return this;
        }
        if (55296 <= i10 && i10 < 57344) {
            writeByte(63);
            return this;
        }
        if (i10 < 65536) {
            C18250s0 c18250s0M88614H1 = m88614H0(3);
            byte[] bArr2 = c18250s0M88614H1.f93393a;
            int i12 = c18250s0M88614H1.f93395c;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            c18250s0M88614H1.f93395c = i12 + 3;
            m88666x0(size() + 3);
            return this;
        }
        if (i10 > 1114111) {
            C18229i.m88596a("Unexpected code point: 0x", C18209b.m88529l(i10));
            return null;
        }
        C18250s0 c18250s0M88614H2 = m88614H0(4);
        byte[] bArr3 = c18250s0M88614H2.f93393a;
        int i13 = c18250s0M88614H2.f93395c;
        bArr3[i13] = (byte) ((i10 >> 18) | 240);
        bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
        bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
        bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
        c18250s0M88614H2.f93395c = i13 + 4;
        m88666x0(size() + 4);
        return this;
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public C18231j mo88627Y(C18241o c18241o) {
        c18241o.getClass();
        c18241o.mo88725M(this, 0, c18241o.m88719F());
        return this;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: K0 */
    public byte[] mo88617K0() {
        return mo88640g0(size());
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: M0 */
    public boolean mo88618M0() {
        return this.f93334b == 0;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: N0 */
    public boolean mo88619N0(long j10, C18241o c18241o) {
        c18241o.getClass();
        return m88637f0(j10, c18241o, 0, c18241o.m88719F());
    }

    /* JADX INFO: renamed from: P */
    public long m88621P(byte b10, long j10) {
        return m88628Z(b10, j10, Long.MAX_VALUE);
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: Q */
    public long mo88622Q(InterfaceC18258w0 interfaceC18258w0) throws IOException {
        interfaceC18258w0.getClass();
        long size = size();
        if (size > 0) {
            interfaceC18258w0.write(this, size);
        }
        return size;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: Q0 */
    public long mo88623Q0() throws EOFException {
        long j10;
        byte b10;
        long j11 = 0;
        if (size() == 0) {
            C18221f.m88573a();
            return 0L;
        }
        int i10 = 0;
        boolean z10 = false;
        long j12 = 0;
        long j13 = -7;
        boolean z11 = false;
        loop0: while (true) {
            C18250s0 c18250s0 = this.f93333a;
            c18250s0.getClass();
            byte[] bArr = c18250s0.f93393a;
            int i11 = c18250s0.f93394b;
            int i12 = c18250s0.f93395c;
            while (true) {
                if (i11 >= i12) {
                    j10 = j11;
                    break;
                }
                b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    int i13 = 48 - b10;
                    if (j12 < -922337203685477580L) {
                        break loop0;
                    }
                    j10 = j11;
                    if (j12 == -922337203685477580L && i13 < j13) {
                        break loop0;
                    }
                    j12 = (j12 * 10) + ((long) i13);
                } else {
                    j10 = j11;
                    if (b10 != 45 || i10 != 0) {
                        z11 = true;
                        break;
                    }
                    j13--;
                    z10 = true;
                }
                i11++;
                i10++;
                j11 = j10;
            }
            if (i11 == i12) {
                this.f93333a = c18250s0.m88782b();
                C18252t0.m88790b(c18250s0);
            } else {
                c18250s0.f93394b = i11;
            }
            if (z11 || this.f93333a == null) {
                m88666x0(size() - ((long) i10));
                if (i10 >= (z10 ? 2 : 1)) {
                    return z10 ? j12 : -j12;
                }
                if (size() == j10) {
                    C18221f.m88573a();
                    return 0L;
                }
                throw new NumberFormatException((z10 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + C18209b.m88528k(m88610F(j10)));
            }
            j11 = j10;
        }
        C18231j c18231jWriteByte = new C18231j().mo88661u0(j12).writeByte(b10);
        if (!z10) {
            c18231jWriteByte.readByte();
        }
        C18218e.m88557a("Number too large: ", c18231jWriteByte.m88654p0());
        return 0L;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: X */
    public boolean mo88625X(long j10) {
        return this.f93334b >= j10;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: X0 */
    public String mo88626X0(Charset charset) {
        charset.getClass();
        return m88653o0(this.f93334b, charset);
    }

    /* JADX INFO: renamed from: Z */
    public long m88628Z(byte b10, long j10, long j11) {
        C18250s0 c18250s0;
        int i10;
        long size = 0;
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        if (j11 > size()) {
            j11 = size();
        }
        if (j10 == j11 || (c18250s0 = this.f93333a) == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                c18250s0 = c18250s0.f93399g;
                c18250s0.getClass();
                size -= (long) (c18250s0.f93395c - c18250s0.f93394b);
            }
            while (size < j11) {
                byte[] bArr = c18250s0.f93393a;
                int iMin = (int) Math.min(c18250s0.f93395c, (((long) c18250s0.f93394b) + j11) - size);
                i10 = (int) ((((long) c18250s0.f93394b) + j10) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (c18250s0.f93395c - c18250s0.f93394b);
                c18250s0 = c18250s0.f93398f;
                c18250s0.getClass();
                j10 = size;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (c18250s0.f93395c - c18250s0.f93394b)) + size;
            if (j12 > j10) {
                break;
            }
            c18250s0 = c18250s0.f93398f;
            c18250s0.getClass();
            size = j12;
        }
        while (size < j11) {
            byte[] bArr2 = c18250s0.f93393a;
            int iMin2 = (int) Math.min(c18250s0.f93395c, (((long) c18250s0.f93394b) + j11) - size);
            i10 = (int) ((((long) c18250s0.f93394b) + j10) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (c18250s0.f93395c - c18250s0.f93394b);
            c18250s0 = c18250s0.f93398f;
            c18250s0.getClass();
            j10 = size;
        }
        return -1L;
        return ((long) (i10 - c18250s0.f93394b)) + size;
    }

    /* JADX INFO: renamed from: a0 */
    public long m88630a0(C18241o c18241o, long j10) throws IOException {
        int i10;
        long j11 = j10;
        c18241o.getClass();
        if (c18241o.m88719F() <= 0) {
            C16412h0.m82600a("bytes is empty");
            return 0L;
        }
        long j12 = 0;
        if (j11 < 0) {
            C18224g.m88587a("fromIndex < 0: ", j11);
            return 0L;
        }
        C18250s0 c18250s0 = this.f93333a;
        if (c18250s0 == null) {
            return -1L;
        }
        if (size() - j11 >= j11) {
            while (true) {
                long j13 = ((long) (c18250s0.f93395c - c18250s0.f93394b)) + j12;
                if (j13 > j11) {
                    break;
                }
                c18250s0 = c18250s0.f93398f;
                c18250s0.getClass();
                j12 = j13;
            }
            byte[] bArrMo88738s = c18241o.mo88738s();
            byte b10 = bArrMo88738s[0];
            int iM88719F = c18241o.m88719F();
            long size = (size() - ((long) iM88719F)) + 1;
            while (j12 < size) {
                byte[] bArr = c18250s0.f93393a;
                long j14 = j11;
                int iMin = (int) Math.min(c18250s0.f93395c, (((long) c18250s0.f93394b) + size) - j12);
                for (int i11 = (int) ((((long) c18250s0.f93394b) + j14) - j12); i11 < iMin; i11++) {
                    if (bArr[i11] == b10 && C18527a.m89840e(c18250s0, i11 + 1, bArrMo88738s, 1, iM88719F)) {
                        return ((long) (i11 - c18250s0.f93394b)) + j12;
                    }
                }
                j12 += (long) (c18250s0.f93395c - c18250s0.f93394b);
                c18250s0 = c18250s0.f93398f;
                c18250s0.getClass();
                j11 = j12;
            }
            return -1L;
        }
        long size2 = size();
        while (size2 > j11) {
            c18250s0 = c18250s0.f93399g;
            c18250s0.getClass();
            size2 -= (long) (c18250s0.f93395c - c18250s0.f93394b);
        }
        byte[] bArrMo88738s2 = c18241o.mo88738s();
        byte b11 = bArrMo88738s2[0];
        int iM88719F2 = c18241o.m88719F();
        long size3 = (size() - ((long) iM88719F2)) + 1;
        while (size2 < size3) {
            byte[] bArr2 = c18250s0.f93393a;
            int i12 = iM88719F2;
            int iMin2 = (int) Math.min(c18250s0.f93395c, (((long) c18250s0.f93394b) + size3) - size2);
            int i13 = (int) ((((long) c18250s0.f93394b) + j11) - size2);
            while (i13 < iMin2) {
                if (bArr2[i13] == b11) {
                    i10 = i12;
                    if (C18527a.m89840e(c18250s0, i13 + 1, bArrMo88738s2, 1, i10)) {
                        return ((long) (i13 - c18250s0.f93394b)) + size2;
                    }
                } else {
                    i10 = i12;
                }
                i13++;
                i12 = i10;
            }
            size2 += (long) (c18250s0.f93395c - c18250s0.f93394b);
            c18250s0 = c18250s0.f93398f;
            c18250s0.getClass();
            j11 = size2;
            iM88719F2 = i12;
        }
        return -1L;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: b1 */
    public long mo88631b1(C18241o c18241o) {
        c18241o.getClass();
        return m88632c0(c18241o, 0L);
    }

    /* JADX INFO: renamed from: c0 */
    public long m88632c0(C18241o c18241o, long j10) {
        c18241o.getClass();
        long j11 = 0;
        if (j10 < 0) {
            C18224g.m88587a("fromIndex < 0: ", j10);
            return 0L;
        }
        C18250s0 c18250s0 = this.f93333a;
        if (c18250s0 == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            long size = size();
            while (size > j10) {
                c18250s0 = c18250s0.f93399g;
                c18250s0.getClass();
                size -= (long) (c18250s0.f93395c - c18250s0.f93394b);
            }
            if (c18241o.m88719F() == 2) {
                byte bM88730f = c18241o.m88730f(0);
                byte bM88730f2 = c18241o.m88730f(1);
                while (size < size()) {
                    byte[] bArr = c18250s0.f93393a;
                    int i10 = c18250s0.f93395c;
                    for (int i11 = (int) ((((long) c18250s0.f93394b) + j10) - size); i11 < i10; i11++) {
                        byte b10 = bArr[i11];
                        if (b10 == bM88730f || b10 == bM88730f2) {
                            return ((long) (i11 - c18250s0.f93394b)) + size;
                        }
                    }
                    size += (long) (c18250s0.f93395c - c18250s0.f93394b);
                    c18250s0 = c18250s0.f93398f;
                    c18250s0.getClass();
                    j10 = size;
                }
            } else {
                byte[] bArrMo88738s = c18241o.mo88738s();
                while (size < size()) {
                    byte[] bArr2 = c18250s0.f93393a;
                    int i12 = c18250s0.f93395c;
                    for (int i13 = (int) ((((long) c18250s0.f93394b) + j10) - size); i13 < i12; i13++) {
                        byte b11 = bArr2[i13];
                        for (byte b12 : bArrMo88738s) {
                            if (b11 == b12) {
                                return ((long) (i13 - c18250s0.f93394b)) + size;
                            }
                        }
                    }
                    size += (long) (c18250s0.f93395c - c18250s0.f93394b);
                    c18250s0 = c18250s0.f93398f;
                    c18250s0.getClass();
                    j10 = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (c18250s0.f93395c - c18250s0.f93394b)) + j11;
            if (j12 > j10) {
                break;
            }
            c18250s0 = c18250s0.f93398f;
            c18250s0.getClass();
            j11 = j12;
        }
        if (c18241o.m88719F() == 2) {
            byte bM88730f3 = c18241o.m88730f(0);
            byte bM88730f4 = c18241o.m88730f(1);
            while (j11 < size()) {
                byte[] bArr3 = c18250s0.f93393a;
                int i14 = c18250s0.f93395c;
                for (int i15 = (int) ((((long) c18250s0.f93394b) + j10) - j11); i15 < i14; i15++) {
                    byte b13 = bArr3[i15];
                    if (b13 == bM88730f3 || b13 == bM88730f4) {
                        return ((long) (i15 - c18250s0.f93394b)) + j11;
                    }
                }
                j11 += (long) (c18250s0.f93395c - c18250s0.f93394b);
                c18250s0 = c18250s0.f93398f;
                c18250s0.getClass();
                j10 = j11;
            }
        } else {
            byte[] bArrMo88738s2 = c18241o.mo88738s();
            while (j11 < size()) {
                byte[] bArr4 = c18250s0.f93393a;
                int i16 = c18250s0.f93395c;
                for (int i17 = (int) ((((long) c18250s0.f93394b) + j10) - j11); i17 < i16; i17++) {
                    byte b14 = bArr4[i17];
                    for (byte b15 : bArrMo88738s2) {
                        if (b14 == b15) {
                            return ((long) (i17 - c18250s0.f93394b)) + j11;
                        }
                    }
                }
                j11 += (long) (c18250s0.f93395c - c18250s0.f93394b);
                c18250s0 = c18250s0.f93398f;
                c18250s0.getClass();
                j10 = j11;
            }
        }
        return -1L;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: c1 */
    public C18241o mo88633c1() {
        return mo88603B0(size());
    }

    @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: d0 */
    public String mo88634d0() throws EOFException {
        return mo88613H(Long.MAX_VALUE);
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: d1 */
    public int mo88635d1(C18232j0 c18232j0) throws EOFException {
        c18232j0.getClass();
        int iM89843h = C18527a.m89843h(this, c18232j0, false, 2, null);
        if (iM89843h == -1) {
            return -1;
        }
        skip(c18232j0.m88679j()[iM89843h].m88719F());
        return iM89843h;
    }

    /* JADX INFO: renamed from: e0 */
    public OutputStream m88636e0() {
        return new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18231j)) {
            return false;
        }
        C18231j c18231j = (C18231j) obj;
        if (size() != c18231j.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        C18250s0 c18250s0 = this.f93333a;
        c18250s0.getClass();
        C18250s0 c18250s1 = c18231j.f93333a;
        c18250s1.getClass();
        int i10 = c18250s0.f93394b;
        int i11 = c18250s1.f93394b;
        long j10 = 0;
        while (j10 < size()) {
            long jMin = Math.min(c18250s0.f93395c - i10, c18250s1.f93395c - i11);
            long j11 = 0;
            while (j11 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (c18250s0.f93393a[i10] != c18250s1.f93393a[i11]) {
                    return false;
                }
                j11++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == c18250s0.f93395c) {
                c18250s0 = c18250s0.f93398f;
                c18250s0.getClass();
                i10 = c18250s0.f93394b;
            }
            if (i11 == c18250s1.f93395c) {
                c18250s1 = c18250s1.f93398f;
                c18250s1.getClass();
                i11 = c18250s1.f93394b;
            }
            j10 += jMin;
        }
        return true;
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m88637f0(long j10, C18241o c18241o, int i10, int i11) {
        c18241o.getClass();
        if (j10 < 0 || i10 < 0 || i11 < 0 || size() - j10 < i11 || c18241o.m88719F() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (m88610F(((long) i12) + j10) != c18241o.m88730f(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f1 */
    public C18231j m88638f1(InterfaceC18262y0 interfaceC18262y0, long j10) throws IOException {
        interfaceC18262y0.getClass();
        while (j10 > 0) {
            long j11 = interfaceC18262y0.read(this, j10);
            if (j11 == -1) {
                C18221f.m88573a();
                return null;
            }
            j10 -= j11;
        }
        return this;
    }

    @Override // p614rp.InterfaceC18233k, p614rp.InterfaceC18258w0, java.io.Flushable
    public void flush() {
    }

    /* JADX INFO: renamed from: g */
    public final void m88639g() throws EOFException {
        skip(size());
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: g0 */
    public byte[] mo88640g0(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            C18224g.m88587a("byteCount: ", j10);
            return null;
        }
        if (size() < j10) {
            C18221f.m88573a();
            return null;
        }
        byte[] bArr = new byte[(int) j10];
        readFully(bArr);
        return bArr;
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public C18231j write(byte[] bArr) {
        bArr.getClass();
        return write(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: h0 */
    public final a m88642h0(a aVar) {
        aVar.getClass();
        return C18527a.m89837b(this, aVar);
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public C18231j write(byte[] bArr, int i10, int i11) {
        bArr.getClass();
        long j10 = i11;
        C18209b.m88519b(bArr.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            C18250s0 c18250s0M88614H0 = m88614H0(1);
            int iMin = Math.min(i12 - i10, 8192 - c18250s0M88614H0.f93395c);
            int i13 = i10 + iMin;
            C20792l.m97617d(bArr, c18250s0M88614H0.f93393a, c18250s0M88614H0.f93395c, i10, i13);
            c18250s0M88614H0.f93395c += iMin;
            i10 = i13;
        }
        m88666x0(size() + j10);
        return this;
    }

    public int hashCode() {
        C18250s0 c18250s0 = this.f93333a;
        if (c18250s0 == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = c18250s0.f93395c;
            for (int i12 = c18250s0.f93394b; i12 < i11; i12++) {
                i10 = (i10 * 31) + c18250s0.f93393a[i12];
            }
            c18250s0 = c18250s0.f93398f;
            c18250s0.getClass();
        } while (c18250s0 != this.f93333a);
        return i10;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C18231j clone() {
        return m88649l();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: j0 */
    public short mo88645j0() throws EOFException {
        return C18209b.m88527j(readShort());
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: j1 */
    public int mo88646j1() throws EOFException {
        return C18209b.m88525h(readInt());
    }

    /* JADX INFO: renamed from: k */
    public final long m88647k() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        C18250s0 c18250s0 = this.f93333a;
        c18250s0.getClass();
        C18250s0 c18250s1 = c18250s0.f93399g;
        c18250s1.getClass();
        int i10 = c18250s1.f93395c;
        return (i10 >= 8192 || !c18250s1.f93397e) ? size : size - ((long) (i10 - c18250s1.f93394b));
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: k0 */
    public long mo88648k0(C18241o c18241o) throws IOException {
        c18241o.getClass();
        return m88630a0(c18241o, 0L);
    }

    /* JADX INFO: renamed from: l */
    public final C18231j m88649l() {
        C18231j c18231j = new C18231j();
        if (size() == 0) {
            return c18231j;
        }
        C18250s0 c18250s0 = this.f93333a;
        c18250s0.getClass();
        C18250s0 c18250s0M88784d = c18250s0.m88784d();
        c18231j.f93333a = c18250s0M88784d;
        c18250s0M88784d.f93399g = c18250s0M88784d;
        c18250s0M88784d.f93398f = c18250s0M88784d;
        for (C18250s0 c18250s1 = c18250s0.f93398f; c18250s1 != c18250s0; c18250s1 = c18250s1.f93398f) {
            C18250s0 c18250s2 = c18250s0M88784d.f93399g;
            c18250s2.getClass();
            c18250s1.getClass();
            c18250s2.m88783c(c18250s1.m88784d());
        }
        c18231j.m88666x0(size());
        return c18231j;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: l0 */
    public long mo88650l0() throws EOFException {
        return C18209b.m88526i(readLong());
    }

    /* JADX INFO: renamed from: m */
    public final C18231j m88651m(C18231j c18231j, long j10, long j11) {
        c18231j.getClass();
        long j12 = j10;
        C18209b.m88519b(size(), j12, j11);
        if (j11 != 0) {
            c18231j.m88666x0(c18231j.size() + j11);
            C18250s0 c18250s0 = this.f93333a;
            while (true) {
                c18250s0.getClass();
                int i10 = c18250s0.f93395c;
                int i11 = c18250s0.f93394b;
                if (j12 < i10 - i11) {
                    break;
                }
                j12 -= (long) (i10 - i11);
                c18250s0 = c18250s0.f93398f;
            }
            C18250s0 c18250s1 = c18250s0;
            long j13 = j11;
            while (j13 > 0) {
                c18250s1.getClass();
                C18250s0 c18250s0M88784d = c18250s1.m88784d();
                int i12 = c18250s0M88784d.f93394b + ((int) j12);
                c18250s0M88784d.f93394b = i12;
                c18250s0M88784d.f93395c = Math.min(i12 + ((int) j13), c18250s0M88784d.f93395c);
                C18250s0 c18250s2 = c18231j.f93333a;
                if (c18250s2 == null) {
                    c18250s0M88784d.f93399g = c18250s0M88784d;
                    c18250s0M88784d.f93398f = c18250s0M88784d;
                    c18231j.f93333a = c18250s0M88784d;
                } else {
                    c18250s2.getClass();
                    C18250s0 c18250s3 = c18250s2.f93399g;
                    c18250s3.getClass();
                    c18250s3.m88783c(c18250s0M88784d);
                }
                j13 -= (long) (c18250s0M88784d.f93395c - c18250s0M88784d.f93394b);
                c18250s1 = c18250s1.f93398f;
                j12 = 0;
            }
        }
        return this;
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C18231j mo88600A() {
        return this;
    }

    /* JADX INFO: renamed from: o0 */
    public String m88653o0(long j10, Charset charset) throws EOFException {
        charset.getClass();
        if (j10 < 0 || j10 > 2147483647L) {
            C18224g.m88587a("byteCount: ", j10);
            return null;
        }
        if (this.f93334b < j10) {
            C18221f.m88573a();
            return null;
        }
        if (j10 == 0) {
            return "";
        }
        C18250s0 c18250s0 = this.f93333a;
        c18250s0.getClass();
        int i10 = c18250s0.f93394b;
        if (((long) i10) + j10 > c18250s0.f93395c) {
            return new String(mo88640g0(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(c18250s0.f93393a, i10, i11, charset);
        int i12 = c18250s0.f93394b + i11;
        c18250s0.f93394b = i12;
        this.f93334b -= j10;
        if (i12 == c18250s0.f93395c) {
            this.f93333a = c18250s0.m88782b();
            C18252t0.m88790b(c18250s0);
        }
        return str;
    }

    /* JADX INFO: renamed from: p0 */
    public String m88654p0() {
        return m88653o0(this.f93334b, C19605c.f98122b);
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public C18231j writeByte(int i10) {
        C18250s0 c18250s0M88614H0 = m88614H0(1);
        byte[] bArr = c18250s0M88614H0.f93393a;
        int i11 = c18250s0M88614H0.f93395c;
        c18250s0M88614H0.f93395c = i11 + 1;
        bArr[i11] = (byte) i10;
        m88666x0(size() + 1);
        return this;
    }

    @Override // p614rp.InterfaceC18235l
    public InterfaceC18235l peek() {
        return C18219e0.m88561d(new C18240n0(this));
    }

    @Override // p614rp.InterfaceC18235l, p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: q */
    public C18231j mo88656q() {
        return this;
    }

    /* JADX INFO: renamed from: q0 */
    public int m88657q0() throws EOFException {
        int i10;
        int i11;
        int i12;
        if (size() == 0) {
            C18221f.m88573a();
            return 0;
        }
        byte bM88610F = m88610F(0L);
        if ((bM88610F & 128) == 0) {
            i10 = bM88610F & 127;
            i12 = 0;
            i11 = 1;
        } else if ((bM88610F & CommandCode.COMMAND_RET_CHATAI) == 192) {
            i10 = bM88610F & BTConstants.NOTIFY_TYPE_OTHER;
            i11 = 2;
            i12 = 128;
        } else if ((bM88610F & 240) == 224) {
            i10 = bM88610F & 15;
            i11 = 3;
            i12 = 2048;
        } else {
            if ((bM88610F & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i10 = bM88610F & 7;
            i11 = 4;
            i12 = 65536;
        }
        long j10 = i11;
        if (size() < j10) {
            throw new EOFException("size < " + i11 + ": " + size() + " (to read code point prefixed 0x" + C18209b.m88528k(bM88610F) + ')');
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte bM88610F2 = m88610F(j11);
            if ((bM88610F2 & CommandCode.COMMAND_REQ_UPDATE) != 128) {
                skip(j11);
                return 65533;
            }
            i10 = (i10 << 6) | (bM88610F2 & 63);
        }
        skip(j10);
        if (i10 > 1114111) {
            return 65533;
        }
        if ((55296 > i10 || i10 >= 57344) && i10 >= i12) {
            return i10;
        }
        return 65533;
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: r0 */
    public long mo88658r0(InterfaceC18262y0 interfaceC18262y0) throws IOException {
        interfaceC18262y0.getClass();
        long j10 = 0;
        while (true) {
            long j11 = interfaceC18262y0.read(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
        }
    }

    public int read(byte[] bArr, int i10, int i11) {
        bArr.getClass();
        C18209b.m88519b(bArr.length, i10, i11);
        C18250s0 c18250s0 = this.f93333a;
        if (c18250s0 == null) {
            return -1;
        }
        int iMin = Math.min(i11, c18250s0.f93395c - c18250s0.f93394b);
        byte[] bArr2 = c18250s0.f93393a;
        int i12 = c18250s0.f93394b;
        C20792l.m97617d(bArr2, bArr, i10, i12, i12 + iMin);
        c18250s0.f93394b += iMin;
        m88666x0(size() - ((long) iMin));
        if (c18250s0.f93394b == c18250s0.f93395c) {
            this.f93333a = c18250s0.m88782b();
            C18252t0.m88790b(c18250s0);
        }
        return iMin;
    }

    @Override // p614rp.InterfaceC18235l
    public byte readByte() throws EOFException {
        if (size() == 0) {
            C18221f.m88573a();
            return (byte) 0;
        }
        C18250s0 c18250s0 = this.f93333a;
        c18250s0.getClass();
        int i10 = c18250s0.f93394b;
        int i11 = c18250s0.f93395c;
        int i12 = i10 + 1;
        byte b10 = c18250s0.f93393a[i10];
        m88666x0(size() - 1);
        if (i12 != i11) {
            c18250s0.f93394b = i12;
            return b10;
        }
        this.f93333a = c18250s0.m88782b();
        C18252t0.m88790b(c18250s0);
        return b10;
    }

    @Override // p614rp.InterfaceC18235l
    public void readFully(byte[] bArr) throws EOFException {
        bArr.getClass();
        int i10 = 0;
        while (i10 < bArr.length) {
            int i11 = read(bArr, i10, bArr.length - i10);
            if (i11 == -1) {
                C18221f.m88573a();
                return;
            }
            i10 += i11;
        }
    }

    @Override // p614rp.InterfaceC18235l
    public int readInt() throws EOFException {
        if (size() < 4) {
            C18221f.m88573a();
            return 0;
        }
        C18250s0 c18250s0 = this.f93333a;
        c18250s0.getClass();
        int i10 = c18250s0.f93394b;
        int i11 = c18250s0.f93395c;
        if (i11 - i10 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = c18250s0.f93393a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        m88666x0(size() - 4);
        if (i14 != i11) {
            c18250s0.f93394b = i14;
            return i15;
        }
        this.f93333a = c18250s0.m88782b();
        C18252t0.m88790b(c18250s0);
        return i15;
    }

    @Override // p614rp.InterfaceC18235l
    public long readLong() throws EOFException {
        if (size() < 8) {
            C18221f.m88573a();
            return 0L;
        }
        C18250s0 c18250s0 = this.f93333a;
        c18250s0.getClass();
        int i10 = c18250s0.f93394b;
        int i11 = c18250s0.f93395c;
        if (i11 - i10 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = c18250s0.f93393a;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        m88666x0(size() - 8);
        if (i13 != i11) {
            c18250s0.f93394b = i13;
            return j11;
        }
        this.f93333a = c18250s0.m88782b();
        C18252t0.m88790b(c18250s0);
        return j11;
    }

    @Override // p614rp.InterfaceC18235l
    public short readShort() throws EOFException {
        if (size() < 2) {
            C18221f.m88573a();
            return (short) 0;
        }
        C18250s0 c18250s0 = this.f93333a;
        c18250s0.getClass();
        int i10 = c18250s0.f93394b;
        int i11 = c18250s0.f93395c;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = c18250s0.f93393a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        m88666x0(size() - 2);
        if (i14 == i11) {
            this.f93333a = c18250s0.m88782b();
            C18252t0.m88790b(c18250s0);
        } else {
            c18250s0.f93394b = i14;
        }
        return (short) i15;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: s0 */
    public void mo88659s0(long j10) throws EOFException {
        if (this.f93334b >= j10) {
            return;
        }
        C18221f.m88573a();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: s1 */
    public long mo88660s1() throws EOFException {
        int i10;
        if (size() == 0) {
            C18221f.m88573a();
            return 0L;
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            C18250s0 c18250s0 = this.f93333a;
            c18250s0.getClass();
            byte[] bArr = c18250s0.f93393a;
            int i12 = c18250s0.f93394b;
            int i13 = c18250s0.f93395c;
            while (i12 < i13) {
                byte b10 = bArr[i12];
                if (b10 >= 48 && b10 <= 57) {
                    i10 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i10 = b10 + CommandCode.COMMAND_TEST_GET_MEMORY;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        if (i11 != 0) {
                            z10 = true;
                            break;
                        }
                        C18218e.m88557a("Expected leading [0-9a-fA-F] character but was 0x", C18209b.m88528k(b10));
                        return 0L;
                    }
                    i10 = b10 - 55;
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    C18218e.m88557a("Number too large: ", new C18231j().mo88629Z0(j10).writeByte(b10).m88654p0());
                    return 0L;
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 == i13) {
                this.f93333a = c18250s0.m88782b();
                C18252t0.m88790b(c18250s0);
            } else {
                c18250s0.f93394b = i12;
            }
            if (z10) {
                break;
            }
        } while (this.f93333a != null);
        m88666x0(size() - ((long) i11));
        return j10;
    }

    public final long size() {
        return this.f93334b;
    }

    @Override // p614rp.InterfaceC18235l
    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            C18250s0 c18250s0 = this.f93333a;
            if (c18250s0 == null) {
                C18221f.m88573a();
                return;
            }
            int iMin = (int) Math.min(j10, c18250s0.f93395c - c18250s0.f93394b);
            long j11 = iMin;
            m88666x0(size() - j11);
            j10 -= j11;
            int i10 = c18250s0.f93394b + iMin;
            c18250s0.f93394b = i10;
            if (i10 == c18250s0.f93395c) {
                this.f93333a = c18250s0.m88782b();
                C18252t0.m88790b(c18250s0);
            }
        }
    }

    @Override // p614rp.InterfaceC18262y0
    public C18264z0 timeout() {
        return C18264z0.NONE;
    }

    public String toString() {
        return m88601A0().toString();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: u1 */
    public InputStream mo88662u1() {
        return new b();
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: v1 */
    public void mo88663v1(C18231j c18231j, long j10) throws EOFException {
        c18231j.getClass();
        if (size() >= j10) {
            c18231j.write(this, j10);
        } else {
            c18231j.write(this, size());
            C18221f.m88573a();
        }
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public C18231j mo88661u0(long j10) {
        boolean z10;
        if (j10 == 0) {
            return writeByte(48);
        }
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return mo88620O("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int iM89838c = C18527a.m89838c(j10);
        if (z10) {
            iM89838c++;
        }
        C18250s0 c18250s0M88614H0 = m88614H0(iM89838c);
        byte[] bArr = c18250s0M88614H0.f93393a;
        int i10 = c18250s0M88614H0.f93395c + iM89838c;
        while (j10 != 0) {
            long j11 = 10;
            i10--;
            bArr[i10] = C18527a.m89839d()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i10 - 1] = CommandCode.COMMAND_REQ_SPORT_DATA;
        }
        c18250s0M88614H0.f93395c += iM89838c;
        m88666x0(size() + ((long) iM89838c));
        return this;
    }

    @Override // p614rp.InterfaceC18258w0
    public void write(C18231j c18231j, long j10) {
        C18250s0 c18250s0;
        c18231j.getClass();
        if (c18231j == this) {
            C16412h0.m82600a("source == this");
            return;
        }
        C18209b.m88519b(c18231j.size(), 0L, j10);
        while (j10 > 0) {
            C18250s0 c18250s1 = c18231j.f93333a;
            c18250s1.getClass();
            int i10 = c18250s1.f93395c;
            C18250s0 c18250s2 = c18231j.f93333a;
            c18250s2.getClass();
            if (j10 < i10 - c18250s2.f93394b) {
                C18250s0 c18250s3 = this.f93333a;
                if (c18250s3 != null) {
                    c18250s3.getClass();
                    c18250s0 = c18250s3.f93399g;
                } else {
                    c18250s0 = null;
                }
                if (c18250s0 != null && c18250s0.f93397e) {
                    if ((((long) c18250s0.f93395c) + j10) - ((long) (c18250s0.f93396d ? 0 : c18250s0.f93394b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        C18250s0 c18250s4 = c18231j.f93333a;
                        c18250s4.getClass();
                        c18250s4.m88787g(c18250s0, (int) j10);
                        c18231j.m88666x0(c18231j.size() - j10);
                        m88666x0(size() + j10);
                        return;
                    }
                }
                C18250s0 c18250s5 = c18231j.f93333a;
                c18250s5.getClass();
                c18231j.f93333a = c18250s5.m88785e((int) j10);
            }
            C18250s0 c18250s6 = c18231j.f93333a;
            c18250s6.getClass();
            long j11 = c18250s6.f93395c - c18250s6.f93394b;
            c18231j.f93333a = c18250s6.m88782b();
            C18250s0 c18250s7 = this.f93333a;
            if (c18250s7 == null) {
                this.f93333a = c18250s6;
                c18250s6.f93399g = c18250s6;
                c18250s6.f93398f = c18250s6;
            } else {
                c18250s7.getClass();
                C18250s0 c18250s8 = c18250s7.f93399g;
                c18250s8.getClass();
                c18250s8.m88783c(c18250s6).m88781a();
            }
            c18231j.m88666x0(c18231j.size() - j11);
            m88666x0(size() + j11);
            j10 -= j11;
        }
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: x */
    public C18231j mo88665x() {
        return this;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m88666x0(long j10) {
        this.f93334b = j10;
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    public C18231j mo88629Z0(long j10) {
        if (j10 == 0) {
            return writeByte(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        C18250s0 c18250s0M88614H0 = m88614H0(i10);
        byte[] bArr = c18250s0M88614H0.f93393a;
        int i11 = c18250s0M88614H0.f93395c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = C18527a.m89839d()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        c18250s0M88614H0.f93395c += i10;
        m88666x0(size() + ((long) i10));
        return this;
    }

    @Override // p614rp.InterfaceC18235l
    /* JADX INFO: renamed from: y0 */
    public String mo88668y0(long j10) throws EOFException {
        return m88653o0(j10, C19605c.f98122b);
    }

    @Override // p614rp.InterfaceC18233k
    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public C18231j writeInt(int i10) {
        C18250s0 c18250s0M88614H0 = m88614H0(4);
        byte[] bArr = c18250s0M88614H0.f93393a;
        int i11 = c18250s0M88614H0.f93395c;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        c18250s0M88614H0.f93395c = i11 + 4;
        m88666x0(size() + 4);
        return this;
    }

    /* JADX INFO: renamed from: z1 */
    public C18231j m88670z1(long j10) {
        C18250s0 c18250s0M88614H0 = m88614H0(8);
        byte[] bArr = c18250s0M88614H0.f93393a;
        int i10 = c18250s0M88614H0.f93395c;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (j10 & 255);
        c18250s0M88614H0.f93395c = i10 + 8;
        m88666x0(size() + 8);
        return this;
    }

    /* JADX INFO: renamed from: rp.j$c */
    public static final class c extends OutputStream {
        public c() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return C18231j.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            C18231j.this.write(bArr, i10, i11);
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            C18231j.this.writeByte(i10);
        }
    }

    /* JADX INFO: renamed from: rp.j$b */
    public static final class b extends InputStream {
        public b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C18231j.this.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (C18231j.this.size() > 0) {
                return C18231j.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C18231j.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            return C18231j.this.read(bArr, i10, i11);
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        byteBuffer.getClass();
        C18250s0 c18250s0 = this.f93333a;
        if (c18250s0 == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c18250s0.f93395c - c18250s0.f93394b);
        byteBuffer.put(c18250s0.f93393a, c18250s0.f93394b, iMin);
        int i10 = c18250s0.f93394b + iMin;
        c18250s0.f93394b = i10;
        this.f93334b -= (long) iMin;
        if (i10 == c18250s0.f93395c) {
            this.f93333a = c18250s0.m88782b();
            C18252t0.m88790b(c18250s0);
        }
        return iMin;
    }

    @Override // p614rp.InterfaceC18262y0
    public long read(C18231j c18231j, long j10) {
        c18231j.getClass();
        if (j10 < 0) {
            C18224g.m88587a("byteCount < 0: ", j10);
            return 0L;
        }
        if (size() == 0) {
            return -1L;
        }
        if (j10 > size()) {
            j10 = size();
        }
        c18231j.write(this, j10);
        return j10;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            C18250s0 c18250s0M88614H0 = m88614H0(1);
            int iMin = Math.min(i10, 8192 - c18250s0M88614H0.f93395c);
            byteBuffer.get(c18250s0M88614H0.f93393a, c18250s0M88614H0.f93395c, iMin);
            i10 -= iMin;
            c18250s0M88614H0.f93395c += iMin;
        }
        this.f93334b += (long) iRemaining;
        return iRemaining;
    }
}
