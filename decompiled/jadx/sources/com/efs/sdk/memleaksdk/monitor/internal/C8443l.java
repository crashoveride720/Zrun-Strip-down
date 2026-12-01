package com.efs.sdk.memleaksdk.monitor.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import aq.C1332b;
import com.baidu.p055ar.C3050d0;
import com.qix.library.command.CommandCode;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import p490n6.C16412h0;
import p614rp.C18221f;
import p614rp.C18227h;
import p614rp.C18246q0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C8443l implements InterfaceC8444m, InterfaceC8445n, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: c */
    private static final byte[] f41131c = {48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_REQ_UNBIND, 99, 100, 101, 102};

    /* JADX INFO: renamed from: a */
    C8449r f41132a;

    /* JADX INFO: renamed from: b */
    long f41133b;

    /* JADX INFO: renamed from: a */
    public long m44662a(byte b10, long j10, long j11) {
        C8449r c8449r;
        long j12 = 0;
        if (j10 < 0 || j11 < j10) {
            C3050d0.m13405a("size=%s fromIndex=%s toIndex=%s", new Object[]{Long.valueOf(this.f41133b), Long.valueOf(j10), Long.valueOf(j11)});
            return 0L;
        }
        long j13 = this.f41133b;
        long j14 = j11 > j13 ? j13 : j11;
        if (j10 == j14 || (c8449r = this.f41132a) == null) {
            return -1L;
        }
        if (j13 - j10 < j10) {
            while (j13 > j10) {
                c8449r = c8449r.f41151g;
                j13 -= (long) (c8449r.f41147c - c8449r.f41146b);
            }
        } else {
            while (true) {
                long j15 = ((long) (c8449r.f41147c - c8449r.f41146b)) + j12;
                if (j15 >= j10) {
                    break;
                }
                c8449r = c8449r.f41150f;
                j12 = j15;
            }
            j13 = j12;
        }
        long j16 = j10;
        while (j13 < j14) {
            byte[] bArr = c8449r.f41145a;
            int iMin = (int) Math.min(c8449r.f41147c, (((long) c8449r.f41146b) + j14) - j13);
            for (int i10 = (int) ((((long) c8449r.f41146b) + j16) - j13); i10 < iMin; i10++) {
                if (bArr[i10] == b10) {
                    return ((long) (i10 - c8449r.f41146b)) + j13;
                }
            }
            j13 += (long) (c8449r.f41147c - c8449r.f41146b);
            c8449r = c8449r.f41150f;
            j16 = j13;
        }
        return -1L;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8453v
    /* JADX INFO: renamed from: b */
    public long mo44668b(C8443l c8443l, long j10) {
        if (c8443l == null) {
            C16412h0.m82600a("sink == null");
            return 0L;
        }
        if (j10 < 0) {
            C1332b.m7157a("byteCount < 0: ", j10);
            return 0L;
        }
        long j11 = this.f41133b;
        if (j11 == 0) {
            return -1L;
        }
        if (j10 > j11) {
            j10 = j11;
        }
        c8443l.m44666a(this, j10);
        return j10;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: c */
    public void mo44673c(long j10) throws EOFException {
        while (j10 > 0) {
            C8449r c8449r = this.f41132a;
            if (c8449r == null) {
                C18221f.m88573a();
                return;
            }
            int iMin = (int) Math.min(j10, c8449r.f41147c - c8449r.f41146b);
            long j11 = iMin;
            this.f41133b -= j11;
            j10 -= j11;
            C8449r c8449r2 = this.f41132a;
            int i10 = c8449r2.f41146b + iMin;
            c8449r2.f41146b = i10;
            if (i10 == c8449r2.f41147c) {
                this.f41132a = c8449r2.m44703b();
                C8450s.m44706a(c8449r2);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8453v
    public void close() {
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: d */
    public short mo44674d() {
        long j10 = this.f41133b;
        if (j10 < 2) {
            throw new IllegalStateException("size < 2: " + this.f41133b);
        }
        C8449r c8449r = this.f41132a;
        int i10 = c8449r.f41146b;
        int i11 = c8449r.f41147c;
        if (i11 - i10 < 2) {
            return (short) (((mo44672c() & 255) << 8) | (mo44672c() & 255));
        }
        byte[] bArr = c8449r.f41145a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        this.f41133b = j10 - 2;
        if (i14 == i11) {
            this.f41132a = c8449r.m44703b();
            C8450s.m44706a(c8449r);
        } else {
            c8449r.f41146b = i14;
        }
        return (short) i15;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: e */
    public int mo44675e() {
        long j10 = this.f41133b;
        if (j10 < 4) {
            throw new IllegalStateException("size < 4: " + this.f41133b);
        }
        C8449r c8449r = this.f41132a;
        int i10 = c8449r.f41146b;
        int i11 = c8449r.f41147c;
        if (i11 - i10 < 4) {
            return ((mo44672c() & 255) << 24) | ((mo44672c() & 255) << 16) | ((mo44672c() & 255) << 8) | (mo44672c() & 255);
        }
        byte[] bArr = c8449r.f41145a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        this.f41133b = j10 - 4;
        if (i14 != i11) {
            c8449r.f41146b = i14;
            return i15;
        }
        this.f41132a = c8449r.m44703b();
        C8450s.m44706a(c8449r);
        return i15;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8443l)) {
            return false;
        }
        C8443l c8443l = (C8443l) obj;
        long j10 = this.f41133b;
        if (j10 != c8443l.f41133b) {
            return false;
        }
        long j11 = 0;
        if (j10 == 0) {
            return true;
        }
        C8449r c8449r = this.f41132a;
        C8449r c8449r2 = c8443l.f41132a;
        int i10 = c8449r.f41146b;
        int i11 = c8449r2.f41146b;
        while (j11 < this.f41133b) {
            long jMin = Math.min(c8449r.f41147c - i10, c8449r2.f41147c - i11);
            int i12 = 0;
            while (i12 < jMin) {
                int i13 = i10 + 1;
                int i14 = i11 + 1;
                if (c8449r.f41145a[i10] != c8449r2.f41145a[i11]) {
                    return false;
                }
                i12++;
                i10 = i13;
                i11 = i14;
            }
            if (i10 == c8449r.f41147c) {
                c8449r = c8449r.f41150f;
                i10 = c8449r.f41146b;
            }
            if (i11 == c8449r2.f41147c) {
                c8449r2 = c8449r2.f41150f;
                i11 = c8449r2.f41146b;
            }
            j11 += jMin;
        }
        return true;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: f */
    public long mo44676f() {
        long j10 = this.f41133b;
        if (j10 < 8) {
            throw new IllegalStateException("size < 8: " + this.f41133b);
        }
        C8449r c8449r = this.f41132a;
        int i10 = c8449r.f41146b;
        int i11 = c8449r.f41147c;
        if (i11 - i10 < 8) {
            return ((((long) mo44675e()) & 4294967295L) << 32) | (4294967295L & ((long) mo44675e()));
        }
        byte[] bArr = c8449r.f41145a;
        int i12 = i10 + 7;
        long j11 = ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j12 = j11 | (((long) bArr[i12]) & 255);
        this.f41133b = j10 - 8;
        if (i13 != i11) {
            c8449r.f41146b = i13;
            return j12;
        }
        this.f41132a = c8449r.m44703b();
        C8450s.m44706a(c8449r);
        return j12;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    /* JADX INFO: renamed from: g */
    public void m44677g() {
        try {
            mo44673c(this.f41133b);
        } catch (EOFException e10) {
            C18227h.m88594a(e10);
        }
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C8443l clone() {
        C8443l c8443l = new C8443l();
        if (this.f41133b == 0) {
            return c8443l;
        }
        C8449r c8449rM44699a = this.f41132a.m44699a();
        c8443l.f41132a = c8449rM44699a;
        c8449rM44699a.f41151g = c8449rM44699a;
        c8449rM44699a.f41150f = c8449rM44699a;
        C8449r c8449r = this.f41132a;
        while (true) {
            c8449r = c8449r.f41150f;
            if (c8449r == this.f41132a) {
                c8443l.f41133b = this.f41133b;
                return c8443l;
            }
            c8443l.f41132a.f41151g.m44701a(c8449r.m44699a());
        }
    }

    public int hashCode() {
        C8449r c8449r = this.f41132a;
        if (c8449r == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = c8449r.f41147c;
            for (int i12 = c8449r.f41146b; i12 < i11; i12++) {
                i10 = (i10 * 31) + c8449r.f41145a[i12];
            }
            c8449r = c8449r.f41150f;
        } while (c8449r != this.f41132a);
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public C8446o m44679i() {
        long j10 = this.f41133b;
        if (j10 <= 2147483647L) {
            return m44669b((int) j10);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f41133b);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C8449r c8449r = this.f41132a;
        if (c8449r == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c8449r.f41147c - c8449r.f41146b);
        byteBuffer.put(c8449r.f41145a, c8449r.f41146b, iMin);
        int i10 = c8449r.f41146b + iMin;
        c8449r.f41146b = i10;
        this.f41133b -= (long) iMin;
        if (i10 == c8449r.f41147c) {
            this.f41132a = c8449r.m44703b();
            C8450s.m44706a(c8449r);
        }
        return iMin;
    }

    public String toString() {
        return m44679i().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            C16412h0.m82600a("source == null");
            return 0;
        }
        int iRemaining = byteBuffer.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            C8449r c8449rM44663a = m44663a(1);
            int iMin = Math.min(i10, 8192 - c8449rM44663a.f41147c);
            byteBuffer.get(c8449rM44663a.f41145a, c8449rM44663a.f41147c, iMin);
            i10 -= iMin;
            c8449rM44663a.f41147c += iMin;
        }
        this.f41133b += (long) iRemaining;
        return iRemaining;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: b */
    public byte[] mo44671b(long j10) throws EOFException {
        C8455x.m44710a(this.f41133b, 0L, j10);
        if (j10 <= 2147483647L) {
            byte[] bArr = new byte[(int) j10];
            m44667a(bArr);
            return bArr;
        }
        C1332b.m7157a("byteCount > Integer.MAX_VALUE: ", j10);
        return null;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: b */
    public boolean mo44670b() {
        return this.f41133b == 0;
    }

    /* JADX INFO: renamed from: b */
    public C8446o m44669b(int i10) {
        if (i10 == 0) {
            return C8446o.f41135b;
        }
        return new C8451t(this, i10);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: c */
    public byte mo44672c() {
        long j10 = this.f41133b;
        if (j10 != 0) {
            C8449r c8449r = this.f41132a;
            int i10 = c8449r.f41146b;
            int i11 = c8449r.f41147c;
            int i12 = i10 + 1;
            byte b10 = c8449r.f41145a[i10];
            this.f41133b = j10 - 1;
            if (i12 == i11) {
                this.f41132a = c8449r.m44703b();
                C8450s.m44706a(c8449r);
                return b10;
            }
            c8449r.f41146b = i12;
            return b10;
        }
        C18248r0.m88772a("size == 0");
        return (byte) 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: a */
    public String mo44664a(long j10) throws EOFException {
        return mo44665a(j10, C8455x.f41159a);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: a */
    public String mo44665a(long j10, Charset charset) throws EOFException {
        C8455x.m44710a(this.f41133b, 0L, j10);
        if (charset == null) {
            C16412h0.m82600a("charset == null");
            return null;
        }
        if (j10 > 2147483647L) {
            C1332b.m7157a("byteCount > Integer.MAX_VALUE: ", j10);
            return null;
        }
        if (j10 == 0) {
            return "";
        }
        C8449r c8449r = this.f41132a;
        int i10 = c8449r.f41146b;
        if (((long) i10) + j10 > c8449r.f41147c) {
            return new String(mo44671b(j10), charset);
        }
        String str = new String(c8449r.f41145a, i10, (int) j10, charset);
        int i11 = (int) (((long) c8449r.f41146b) + j10);
        c8449r.f41146b = i11;
        this.f41133b -= j10;
        if (i11 == c8449r.f41147c) {
            this.f41132a = c8449r.m44703b();
            C8450s.m44706a(c8449r);
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public void m44667a(byte[] bArr) throws EOFException {
        int i10 = 0;
        while (i10 < bArr.length) {
            int iM44659a = m44659a(bArr, i10, bArr.length - i10);
            if (iM44659a == -1) {
                C18221f.m88573a();
                return;
            }
            i10 += iM44659a;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m44659a(byte[] bArr, int i10, int i11) {
        C8455x.m44710a(bArr.length, i10, i11);
        C8449r c8449r = this.f41132a;
        if (c8449r == null) {
            return -1;
        }
        int iMin = Math.min(i11, c8449r.f41147c - c8449r.f41146b);
        System.arraycopy(c8449r.f41145a, c8449r.f41146b, bArr, i10, iMin);
        int i12 = c8449r.f41146b + iMin;
        c8449r.f41146b = i12;
        this.f41133b -= (long) iMin;
        if (i12 == c8449r.f41147c) {
            this.f41132a = c8449r.m44703b();
            C8450s.m44706a(c8449r);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: a */
    public C8449r m44663a(int i10) {
        if (i10 >= 1 && i10 <= 8192) {
            C8449r c8449r = this.f41132a;
            if (c8449r == null) {
                C8449r c8449rM44705a = C8450s.m44705a();
                this.f41132a = c8449rM44705a;
                c8449rM44705a.f41151g = c8449rM44705a;
                c8449rM44705a.f41150f = c8449rM44705a;
                return c8449rM44705a;
            }
            C8449r c8449r2 = c8449r.f41151g;
            return (c8449r2.f41147c + i10 > 8192 || !c8449r2.f41149e) ? c8449r2.m44701a(C8450s.m44705a()) : c8449r2;
        }
        C18246q0.m88765a();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m44666a(C8443l c8443l, long j10) {
        if (c8443l == null) {
            C16412h0.m82600a("source == null");
            return;
        }
        if (c8443l != this) {
            C8455x.m44710a(c8443l.f41133b, 0L, j10);
            while (j10 > 0) {
                C8449r c8449r = c8443l.f41132a;
                if (j10 < c8449r.f41147c - c8449r.f41146b) {
                    C8449r c8449r2 = this.f41132a;
                    C8449r c8449r3 = c8449r2 != null ? c8449r2.f41151g : null;
                    if (c8449r3 != null && c8449r3.f41149e) {
                        if ((((long) c8449r3.f41147c) + j10) - ((long) (c8449r3.f41148d ? 0 : c8449r3.f41146b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            c8449r.m44702a(c8449r3, (int) j10);
                            c8443l.f41133b -= j10;
                            this.f41133b += j10;
                            return;
                        }
                    }
                    c8443l.f41132a = c8449r.m44700a((int) j10);
                }
                C8449r c8449r4 = c8443l.f41132a;
                long j11 = c8449r4.f41147c - c8449r4.f41146b;
                c8443l.f41132a = c8449r4.m44703b();
                C8449r c8449r5 = this.f41132a;
                if (c8449r5 == null) {
                    this.f41132a = c8449r4;
                    c8449r4.f41151g = c8449r4;
                    c8449r4.f41150f = c8449r4;
                } else {
                    c8449r5.f41151g.m44701a(c8449r4).m44704c();
                }
                c8443l.f41133b -= j11;
                this.f41133b += j11;
                j10 -= j11;
            }
            return;
        }
        C16412h0.m82600a("source == this");
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8445n
    /* JADX INFO: renamed from: a */
    public long mo44661a(byte b10) {
        return m44662a(b10, 0L, Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public long m44660a() {
        return this.f41133b;
    }
}
