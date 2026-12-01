package p487n3;

import androidx.media3.common.C1072a;
import com.qix.library.command.CommandCode;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import p472m3.C15868e0;
import p472m3.C15875i;
import p472m3.C15876i0;
import p472m3.C15885n;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: n3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C16381b implements InterfaceC15889p {

    /* JADX INFO: renamed from: s */
    public static final InterfaceC15898u f85629s = new InterfaceC15898u() { // from class: n3.a
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C16381b.m82488b();
        }
    };

    /* JADX INFO: renamed from: t */
    public static final int[] f85630t = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: u */
    public static final int[] f85631u = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: v */
    public static final byte[] f85632v = C18643w0.m90439o0("#!AMR\n");

    /* JADX INFO: renamed from: w */
    public static final byte[] f85633w = C18643w0.m90439o0("#!AMR-WB\n");

    /* JADX INFO: renamed from: a */
    public final byte[] f85634a;

    /* JADX INFO: renamed from: b */
    public final int f85635b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15888o0 f85636c;

    /* JADX INFO: renamed from: d */
    public boolean f85637d;

    /* JADX INFO: renamed from: e */
    public long f85638e;

    /* JADX INFO: renamed from: f */
    public int f85639f;

    /* JADX INFO: renamed from: g */
    public int f85640g;

    /* JADX INFO: renamed from: h */
    public long f85641h;

    /* JADX INFO: renamed from: i */
    public int f85642i;

    /* JADX INFO: renamed from: j */
    public int f85643j;

    /* JADX INFO: renamed from: k */
    public long f85644k;

    /* JADX INFO: renamed from: l */
    public InterfaceC15893r f85645l;

    /* JADX INFO: renamed from: m */
    public InterfaceC15888o0 f85646m;

    /* JADX INFO: renamed from: n */
    public InterfaceC15888o0 f85647n;

    /* JADX INFO: renamed from: o */
    public InterfaceC15878j0 f85648o;

    /* JADX INFO: renamed from: p */
    public boolean f85649p;

    /* JADX INFO: renamed from: q */
    public long f85650q;

    /* JADX INFO: renamed from: r */
    public boolean f85651r;

    public C16381b(int i10) {
        this.f85635b = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f85634a = new byte[1];
        this.f85642i = -1;
        C15885n c15885n = new C15885n();
        this.f85636c = c15885n;
        this.f85647n = c15885n;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m82488b() {
        return new InterfaceC15889p[]{new C16381b()};
    }

    /* JADX INFO: renamed from: d */
    public static int m82489d(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m82490r(InterfaceC15891q interfaceC15891q, byte[] bArr) throws IOException {
        interfaceC15891q.mo81219d();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC15891q.mo81226k(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        this.f85638e = 0L;
        this.f85639f = 0;
        this.f85640g = 0;
        this.f85650q = j11;
        InterfaceC15878j0 interfaceC15878j0 = this.f85648o;
        if (!(interfaceC15878j0 instanceof C15868e0)) {
            if (j10 == 0 || !(interfaceC15878j0 instanceof C15875i)) {
                this.f85644k = 0L;
                return;
            } else {
                this.f85644k = ((C15875i) interfaceC15878j0).m81216g(j10);
                return;
            }
        }
        long jM81179e = ((C15868e0) interfaceC15878j0).m81179e(j10);
        this.f85644k = jM81179e;
        if (m82495m(jM81179e, this.f85650q)) {
            return;
        }
        this.f85649p = true;
        this.f85647n = this.f85636c;
    }

    /* JADX INFO: renamed from: c */
    public final void m82491c() {
        C18598a.m90020i(this.f85646m);
        C18643w0.m90423h(this.f85645l);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC15878j0 m82492e(long j10, boolean z10) {
        return new C15875i(j10, this.f85641h, m82489d(this.f85642i, 20000L), this.f85642i, z10);
    }

    /* JADX INFO: renamed from: f */
    public final int m82493f(int i10) throws C17555d0 {
        boolean zM82496n = m82496n(i10);
        boolean z10 = this.f85637d;
        if (zM82496n) {
            return z10 ? f85631u[i10] : f85630t[i10];
        }
        StringBuilder sb2 = new StringBuilder("Illegal AMR ");
        sb2.append(z10 ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw C17555d0.m85644a(sb2.toString(), null);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f85645l = interfaceC15893r;
        InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(0, 1);
        this.f85646m = interfaceC15888o0Mo72503l;
        this.f85647n = interfaceC15888o0Mo72503l;
        interfaceC15893r.mo72500j();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m82494h(int i10) {
        if (this.f85637d) {
            return false;
        }
        return i10 < 12 || i10 > 14;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        return m82501t(interfaceC15891q);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        m82491c();
        if (interfaceC15891q.getPosition() == 0 && !m82501t(interfaceC15891q)) {
            throw C17555d0.m85644a("Could not find AMR header.", null);
        }
        m82498p();
        int iM82502u = m82502u(interfaceC15891q);
        m82499q(interfaceC15891q.getLength(), iM82502u);
        if (iM82502u == -1) {
            InterfaceC15878j0 interfaceC15878j0 = this.f85648o;
            if (interfaceC15878j0 instanceof C15868e0) {
                long j10 = this.f85644k + this.f85638e;
                ((C15868e0) interfaceC15878j0).m81181i(j10);
                this.f85645l.mo72505u(this.f85648o);
                this.f85646m.m81266d(j10);
            }
        }
        return iM82502u;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m82495m(long j10, long j11) {
        return Math.abs(j11 - j10) < 20000;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m82496n(int i10) {
        if (i10 < 0 || i10 > 15) {
            return false;
        }
        return m82497o(i10) || m82494h(i10);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m82497o(int i10) {
        if (this.f85637d) {
            return i10 < 10 || i10 > 13;
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m82498p() {
        if (this.f85651r) {
            return;
        }
        this.f85651r = true;
        boolean z10 = this.f85637d;
        String str = z10 ? "audio/amr-wb" : "audio/amr";
        this.f85646m.mo72592a(new C1072a.b().m5461W(str).m5489y0(z10 ? "audio/amr-wb" : "audio/3gpp").m5479o0(z10 ? f85631u[8] : f85630t[7]).m5458T(1).m5490z0(z10 ? 16000 : 8000).m5454P());
    }

    /* JADX INFO: renamed from: q */
    public final void m82499q(long j10, int i10) {
        int i11;
        if (this.f85648o != null) {
            return;
        }
        int i12 = this.f85635b;
        if ((i12 & 4) != 0) {
            this.f85648o = new C15868e0(new long[]{this.f85641h}, new long[]{0}, -9223372036854775807L);
        } else if ((i12 & 1) == 0 || !((i11 = this.f85642i) == -1 || i11 == this.f85639f)) {
            this.f85648o = new InterfaceC15878j0.b(-9223372036854775807L);
        } else if (this.f85643j >= 20 || i10 == -1) {
            InterfaceC15878j0 interfaceC15878j0M82492e = m82492e(j10, (i12 & 2) != 0);
            this.f85648o = interfaceC15878j0M82492e;
            this.f85646m.m81266d(interfaceC15878j0M82492e.mo72506f());
        }
        InterfaceC15878j0 interfaceC15878j0 = this.f85648o;
        if (interfaceC15878j0 != null) {
            this.f85645l.mo72505u(interfaceC15878j0);
        }
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }

    /* JADX INFO: renamed from: s */
    public final int m82500s(InterfaceC15891q interfaceC15891q) throws IOException {
        interfaceC15891q.mo81219d();
        interfaceC15891q.mo81226k(this.f85634a, 0, 1);
        byte b10 = this.f85634a[0];
        if ((b10 & CommandCode.COMMAND_CON_CALL) <= 0) {
            return m82493f((b10 >> 3) & 15);
        }
        throw C17555d0.m85644a("Invalid padding bits for frame header " + ((int) b10), null);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m82501t(InterfaceC15891q interfaceC15891q) throws IOException {
        byte[] bArr = f85632v;
        if (m82490r(interfaceC15891q, bArr)) {
            this.f85637d = false;
            interfaceC15891q.mo81224i(bArr.length);
            return true;
        }
        byte[] bArr2 = f85633w;
        if (!m82490r(interfaceC15891q, bArr2)) {
            return false;
        }
        this.f85637d = true;
        interfaceC15891q.mo81224i(bArr2.length);
        return true;
    }

    /* JADX INFO: renamed from: u */
    public final int m82502u(InterfaceC15891q interfaceC15891q) throws IOException {
        if (this.f85640g == 0) {
            try {
                int iM82500s = m82500s(interfaceC15891q);
                this.f85639f = iM82500s;
                this.f85640g = iM82500s;
                if (this.f85642i == -1) {
                    this.f85641h = interfaceC15891q.getPosition();
                    this.f85642i = this.f85639f;
                }
                if (this.f85642i == this.f85639f) {
                    this.f85643j++;
                }
                InterfaceC15878j0 interfaceC15878j0 = this.f85648o;
                if (interfaceC15878j0 instanceof C15868e0) {
                    C15868e0 c15868e0 = (C15868e0) interfaceC15878j0;
                    long j10 = this.f85644k + this.f85638e + 20000;
                    long position = interfaceC15891q.getPosition() + ((long) this.f85639f);
                    if (!c15868e0.m81180g(j10, 100000L)) {
                        c15868e0.m81178a(j10, position);
                    }
                    if (this.f85649p && m82495m(j10, this.f85650q)) {
                        this.f85649p = false;
                        this.f85647n = this.f85646m;
                    }
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iM81267e = this.f85647n.m81267e(interfaceC15891q, this.f85640g, true);
        if (iM81267e == -1) {
            return -1;
        }
        int i10 = this.f85640g - iM81267e;
        this.f85640g = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f85647n.mo72593b(this.f85644k + this.f85638e, 1, this.f85639f, 0, null);
        this.f85638e += 20000;
        return 0;
    }

    public C16381b() {
        this(0);
    }
}
