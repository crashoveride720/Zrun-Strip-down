package p614rp;

import com.baidu.p055ar.C2923a0;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import p687vo.C19614g0;

/* JADX INFO: renamed from: rp.x */
/* JADX INFO: loaded from: classes5.dex */
public final class C18259x implements InterfaceC18262y0 {

    /* JADX INFO: renamed from: a */
    public byte f93409a;

    /* JADX INFO: renamed from: b */
    public final C18244p0 f93410b;

    /* JADX INFO: renamed from: c */
    public final Inflater f93411c;

    /* JADX INFO: renamed from: d */
    public final C18261y f93412d;

    /* JADX INFO: renamed from: e */
    public final CRC32 f93413e;

    public C18259x(InterfaceC18262y0 interfaceC18262y0) {
        interfaceC18262y0.getClass();
        C18244p0 c18244p0 = new C18244p0(interfaceC18262y0);
        this.f93410b = c18244p0;
        Inflater inflater = new Inflater(true);
        this.f93411c = inflater;
        this.f93412d = new C18261y((InterfaceC18235l) c18244p0, inflater);
        this.f93413e = new CRC32();
    }

    /* JADX INFO: renamed from: c */
    public final void m88799c(String str, int i10, int i11) throws IOException {
        if (i11 == i10) {
            return;
        }
        throw new IOException(str + ": actual 0x" + C19614g0.m93933x0(C18209b.m88529l(i11), 8, '0') + " != expected 0x" + C19614g0.m93933x0(C18209b.m88529l(i10), 8, '0'));
    }

    @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f93412d.close();
    }

    /* JADX INFO: renamed from: g */
    public final void m88800g() throws IOException {
        this.f93410b.mo88659s0(10L);
        byte bM88610F = this.f93410b.f93370b.m88610F(3L);
        boolean z10 = ((bM88610F >> 1) & 1) == 1;
        if (z10) {
            m88802k(this.f93410b.f93370b, 0L, 10L);
        }
        m88799c("ID1ID2", 8075, this.f93410b.readShort());
        this.f93410b.skip(8L);
        if (((bM88610F >> 2) & 1) == 1) {
            this.f93410b.mo88659s0(2L);
            if (z10) {
                m88802k(this.f93410b.f93370b, 0L, 2L);
            }
            long jMo88645j0 = this.f93410b.f93370b.mo88645j0() & 65535;
            this.f93410b.mo88659s0(jMo88645j0);
            if (z10) {
                m88802k(this.f93410b.f93370b, 0L, jMo88645j0);
            }
            this.f93410b.skip(jMo88645j0);
        }
        if (((bM88610F >> 3) & 1) == 1) {
            long jM88752c = this.f93410b.m88752c((byte) 0);
            if (jM88752c == -1) {
                C18221f.m88573a();
                return;
            } else {
                if (z10) {
                    m88802k(this.f93410b.f93370b, 0L, jM88752c + 1);
                }
                this.f93410b.skip(jM88752c + 1);
            }
        }
        if (((bM88610F >> 4) & 1) == 1) {
            long jM88752c2 = this.f93410b.m88752c((byte) 0);
            if (jM88752c2 == -1) {
                C18221f.m88573a();
                return;
            } else {
                if (z10) {
                    m88802k(this.f93410b.f93370b, 0L, jM88752c2 + 1);
                }
                this.f93410b.skip(jM88752c2 + 1);
            }
        }
        if (z10) {
            m88799c("FHCRC", this.f93410b.mo88645j0(), (short) this.f93413e.getValue());
            this.f93413e.reset();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m88801j() throws IOException {
        m88799c("CRC", this.f93410b.mo88646j1(), (int) this.f93413e.getValue());
        m88799c("ISIZE", this.f93410b.mo88646j1(), (int) this.f93411c.getBytesWritten());
    }

    /* JADX INFO: renamed from: k */
    public final void m88802k(C18231j c18231j, long j10, long j11) {
        C18250s0 c18250s0 = c18231j.f93333a;
        c18250s0.getClass();
        while (true) {
            int i10 = c18250s0.f93395c;
            int i11 = c18250s0.f93394b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            c18250s0 = c18250s0.f93398f;
            c18250s0.getClass();
        }
        while (j11 > 0) {
            int i12 = (int) (((long) c18250s0.f93394b) + j10);
            int iMin = (int) Math.min(c18250s0.f93395c - i12, j11);
            this.f93413e.update(c18250s0.f93393a, i12, iMin);
            j11 -= (long) iMin;
            c18250s0 = c18250s0.f93398f;
            c18250s0.getClass();
            j10 = 0;
        }
    }

    @Override // p614rp.InterfaceC18262y0
    public long read(C18231j c18231j, long j10) throws IOException {
        C18259x c18259x;
        c18231j.getClass();
        if (j10 < 0) {
            C18224g.m88587a("byteCount < 0: ", j10);
            return 0L;
        }
        if (j10 == 0) {
            return 0L;
        }
        if (this.f93409a == 0) {
            m88800g();
            this.f93409a = (byte) 1;
        }
        if (this.f93409a == 1) {
            long size = c18231j.size();
            long j11 = this.f93412d.read(c18231j, j10);
            if (j11 != -1) {
                m88802k(c18231j, size, j11);
                return j11;
            }
            c18259x = this;
            c18259x.f93409a = (byte) 2;
        } else {
            c18259x = this;
        }
        if (c18259x.f93409a == 2) {
            m88801j();
            c18259x.f93409a = (byte) 3;
            if (!c18259x.f93410b.mo88618M0()) {
                C2923a0.m12816a("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // p614rp.InterfaceC18262y0
    public C18264z0 timeout() {
        return this.f93410b.timeout();
    }
}
