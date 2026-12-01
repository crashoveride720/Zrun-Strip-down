package p633t4;

import com.qix.library.command.CommandCode;
import java.io.IOException;
import p472m3.C15876i0;
import p472m3.InterfaceC15891q;
import p631t2.C18615i0;
import p631t2.C18627o0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: t4.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18650a0 {

    /* JADX INFO: renamed from: c */
    public boolean f94575c;

    /* JADX INFO: renamed from: d */
    public boolean f94576d;

    /* JADX INFO: renamed from: e */
    public boolean f94577e;

    /* JADX INFO: renamed from: a */
    public final C18627o0 f94573a = new C18627o0(0);

    /* JADX INFO: renamed from: f */
    public long f94578f = -9223372036854775807L;

    /* JADX INFO: renamed from: g */
    public long f94579g = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    public long f94580h = -9223372036854775807L;

    /* JADX INFO: renamed from: b */
    public final C18615i0 f94574b = new C18615i0();

    /* JADX INFO: renamed from: a */
    public static boolean m90499a(byte[] bArr) {
        return (bArr[0] & CommandCode.COMMAND_REQ_UPDATE_CON) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* JADX INFO: renamed from: l */
    public static long m90500l(C18615i0 c18615i0) {
        int iM90120g = c18615i0.m90120g();
        if (c18615i0.m90111a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c18615i0.m90128q(bArr, 0, 9);
        c18615i0.m90112a0(iM90120g);
        if (m90499a(bArr)) {
            return m90501m(bArr);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: m */
    public static long m90501m(byte[] bArr) {
        byte b10 = bArr[0];
        long j10 = (((((long) b10) & 56) >> 3) << 30) | ((((long) b10) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b11 = bArr[2];
        return j10 | (((((long) b11) & 248) >> 3) << 15) | ((((long) b11) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    /* JADX INFO: renamed from: b */
    public final int m90502b(InterfaceC15891q interfaceC15891q) {
        this.f94574b.m90108X(C18643w0.f94552f);
        this.f94575c = true;
        interfaceC15891q.mo81219d();
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public long m90503c() {
        return this.f94580h;
    }

    /* JADX INFO: renamed from: d */
    public C18627o0 m90504d() {
        return this.f94573a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m90505e() {
        return this.f94575c;
    }

    /* JADX INFO: renamed from: f */
    public final int m90506f(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: g */
    public int m90507g(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        if (!this.f94577e) {
            return m90510j(interfaceC15891q, c15876i0);
        }
        if (this.f94579g == -9223372036854775807L) {
            return m90502b(interfaceC15891q);
        }
        if (!this.f94576d) {
            return m90508h(interfaceC15891q, c15876i0);
        }
        long j10 = this.f94578f;
        if (j10 == -9223372036854775807L) {
            return m90502b(interfaceC15891q);
        }
        this.f94580h = this.f94573a.m90227c(this.f94579g) - this.f94573a.m90226b(j10);
        return m90502b(interfaceC15891q);
    }

    /* JADX INFO: renamed from: h */
    public final int m90508h(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        int iMin = (int) Math.min(20000L, interfaceC15891q.getLength());
        long j10 = 0;
        if (interfaceC15891q.getPosition() != j10) {
            c15876i0.f84255a = j10;
            return 1;
        }
        this.f94574b.m90107W(iMin);
        interfaceC15891q.mo81219d();
        interfaceC15891q.mo81226k(this.f94574b.m90119f(), 0, iMin);
        this.f94578f = m90509i(this.f94574b);
        this.f94576d = true;
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public final long m90509i(C18615i0 c18615i0) {
        int iM90121j = c18615i0.m90121j();
        for (int iM90120g = c18615i0.m90120g(); iM90120g < iM90121j - 3; iM90120g++) {
            if (m90506f(c18615i0.m90119f(), iM90120g) == 442) {
                c18615i0.m90112a0(iM90120g + 4);
                long jM90500l = m90500l(c18615i0);
                if (jM90500l != -9223372036854775807L) {
                    return jM90500l;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: j */
    public final int m90510j(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        long length = interfaceC15891q.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j10 = length - ((long) iMin);
        if (interfaceC15891q.getPosition() != j10) {
            c15876i0.f84255a = j10;
            return 1;
        }
        this.f94574b.m90107W(iMin);
        interfaceC15891q.mo81219d();
        interfaceC15891q.mo81226k(this.f94574b.m90119f(), 0, iMin);
        this.f94579g = m90511k(this.f94574b);
        this.f94577e = true;
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public final long m90511k(C18615i0 c18615i0) {
        int iM90120g = c18615i0.m90120g();
        for (int iM90121j = c18615i0.m90121j() - 4; iM90121j >= iM90120g; iM90121j--) {
            if (m90506f(c18615i0.m90119f(), iM90121j) == 442) {
                c18615i0.m90112a0(iM90121j + 4);
                long jM90500l = m90500l(c18615i0);
                if (jM90500l != -9223372036854775807L) {
                    return jM90500l;
                }
            }
        }
        return -9223372036854775807L;
    }
}
