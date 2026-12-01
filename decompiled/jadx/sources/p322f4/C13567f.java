package p322f4;

import androidx.media3.common.C1072a;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import mg.C15988d;
import ng.C16475f;
import p005a4.C0131h;
import p005a4.C0135l;
import p005a4.C0137n;
import p472m3.C15862b0;
import p472m3.C15866d0;
import p472m3.C15870f0;
import p472m3.C15876i0;
import p472m3.C15885n;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17593z;
import p614rp.C18221f;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: f4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C13567f implements InterfaceC15889p {

    /* JADX INFO: renamed from: v */
    public static final InterfaceC15898u f76001v = new InterfaceC15898u() { // from class: f4.d
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C13567f.m72634b();
        }
    };

    /* JADX INFO: renamed from: w */
    public static final C0131h.a f76002w = new C0131h.a() { // from class: f4.e
        @Override // p005a4.C0131h.a
        /* JADX INFO: renamed from: a */
        public final boolean mo661a(int i10, int i11, int i12, int i13, int i14) {
            return C13567f.m72635c(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f76003a;

    /* JADX INFO: renamed from: b */
    public final long f76004b;

    /* JADX INFO: renamed from: c */
    public final C18615i0 f76005c;

    /* JADX INFO: renamed from: d */
    public final C15870f0.a f76006d;

    /* JADX INFO: renamed from: e */
    public final C15862b0 f76007e;

    /* JADX INFO: renamed from: f */
    public final C15866d0 f76008f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC15888o0 f76009g;

    /* JADX INFO: renamed from: h */
    public InterfaceC15893r f76010h;

    /* JADX INFO: renamed from: i */
    public InterfaceC15888o0 f76011i;

    /* JADX INFO: renamed from: j */
    public InterfaceC15888o0 f76012j;

    /* JADX INFO: renamed from: k */
    public int f76013k;

    /* JADX INFO: renamed from: l */
    public C17593z f76014l;

    /* JADX INFO: renamed from: m */
    public long f76015m;

    /* JADX INFO: renamed from: n */
    public long f76016n;

    /* JADX INFO: renamed from: o */
    public long f76017o;

    /* JADX INFO: renamed from: p */
    public long f76018p;

    /* JADX INFO: renamed from: q */
    public int f76019q;

    /* JADX INFO: renamed from: r */
    public InterfaceC13568g f76020r;

    /* JADX INFO: renamed from: s */
    public boolean f76021s;

    /* JADX INFO: renamed from: t */
    public boolean f76022t;

    /* JADX INFO: renamed from: u */
    public long f76023u;

    public C13567f(int i10, long j10) {
        this.f76003a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f76004b = j10;
        this.f76005c = new C18615i0(10);
        this.f76006d = new C15870f0.a();
        this.f76007e = new C15862b0();
        this.f76015m = -9223372036854775807L;
        this.f76008f = new C15866d0();
        C15885n c15885n = new C15885n();
        this.f76009g = c15885n;
        this.f76012j = c15885n;
        this.f76018p = -1L;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m72634b() {
        return new InterfaceC15889p[]{new C13567f()};
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m72635c(int i10, int i11, int i12, int i13, int i14) {
        if (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) {
            return true;
        }
        if (i11 == 77 && i12 == 76 && i13 == 76) {
            return i14 == 84 || i10 == 2;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private void m72636d() {
        C18598a.m90020i(this.f76011i);
        C18643w0.m90423h(this.f76010h);
    }

    /* JADX INFO: renamed from: o */
    public static long m72637o(C17593z c17593z) {
        if (c17593z == null) {
            return -9223372036854775807L;
        }
        int iM85987e = c17593z.m85987e();
        for (int i10 = 0; i10 < iM85987e; i10++) {
            C17593z.a aVarM85986d = c17593z.m85986d(i10);
            if (aVarM85986d instanceof C0137n) {
                C0137n c0137n = (C0137n) aVarM85986d;
                if (c0137n.f537a.equals("TLEN")) {
                    return C18643w0.m90371K0(Long.parseLong(c0137n.f551d.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: p */
    public static int m72638p(C18615i0 c18615i0, int i10) {
        if (c18615i0.m90121j() >= i10 + 4) {
            c18615i0.m90112a0(i10);
            int iM90132u = c18615i0.m90132u();
            if (iM90132u == 1483304551 || iM90132u == 1231971951) {
                return iM90132u;
            }
        }
        if (c18615i0.m90121j() < 40) {
            return 0;
        }
        c18615i0.m90112a0(36);
        return c18615i0.m90132u() == 1447187017 ? 1447187017 : 0;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m72639q(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    /* JADX INFO: renamed from: r */
    public static C13564c m72640r(C17593z c17593z, long j10) {
        if (c17593z == null) {
            return null;
        }
        int iM85987e = c17593z.m85987e();
        for (int i10 = 0; i10 < iM85987e; i10++) {
            C17593z.a aVarM85986d = c17593z.m85986d(i10);
            if (aVarM85986d instanceof C0135l) {
                return C13564c.m72632a(j10, (C0135l) aVarM85986d, m72637o(c17593z));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    private int m72641w(InterfaceC15891q interfaceC15891q) throws IOException {
        if (this.f76019q == 0) {
            interfaceC15891q.mo81219d();
            if (m72649u(interfaceC15891q)) {
                return -1;
            }
            this.f76005c.m90112a0(0);
            int iM90132u = this.f76005c.m90132u();
            if (!m72639q(iM90132u, this.f76013k) || C15870f0.m81194j(iM90132u) == -1) {
                interfaceC15891q.mo81224i(1);
                this.f76013k = 0;
                return 0;
            }
            this.f76006d.m81198a(iM90132u);
            if (this.f76015m == -9223372036854775807L) {
                this.f76015m = this.f76020r.mo72623e(interfaceC15891q.getPosition());
                if (this.f76004b != -9223372036854775807L) {
                    this.f76015m += this.f76004b - this.f76020r.mo72623e(0L);
                }
            }
            this.f76019q = this.f76006d.f84236c;
            long position = interfaceC15891q.getPosition();
            C15870f0.a aVar = this.f76006d;
            this.f76018p = position + ((long) aVar.f84236c);
            InterfaceC13568g interfaceC13568g = this.f76020r;
            if (interfaceC13568g instanceof C13563b) {
                C13563b c13563b = (C13563b) interfaceC13568g;
                c13563b.m72630g(m72643f(this.f76016n + ((long) aVar.f84240g)), this.f76018p);
                if (this.f76022t && c13563b.m72627a(this.f76023u)) {
                    this.f76022t = false;
                    this.f76012j = this.f76011i;
                }
            }
        }
        int iM81267e = this.f76012j.m81267e(interfaceC15891q, this.f76019q, true);
        if (iM81267e == -1) {
            return -1;
        }
        int i10 = this.f76019q - iM81267e;
        this.f76019q = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f76012j.mo72593b(m72643f(this.f76016n), 1, this.f76006d.f84236c, 0, null);
        this.f76016n += (long) this.f76006d.f84240g;
        this.f76019q = 0;
        return 0;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        this.f76013k = 0;
        this.f76015m = -9223372036854775807L;
        this.f76016n = 0L;
        this.f76019q = 0;
        this.f76023u = j11;
        InterfaceC13568g interfaceC13568g = this.f76020r;
        if (!(interfaceC13568g instanceof C13563b) || ((C13563b) interfaceC13568g).m72627a(j11)) {
            return;
        }
        this.f76022t = true;
        this.f76012j = this.f76009g;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC13568g m72642e(InterfaceC15891q interfaceC15891q) throws IOException {
        long jM72637o;
        long j10;
        long jMo72622c;
        InterfaceC13568g interfaceC13568gM72647s = m72647s(interfaceC15891q);
        C13564c c13564cM72640r = m72640r(this.f76014l, interfaceC15891q.getPosition());
        if (this.f76021s) {
            return new InterfaceC13568g.a();
        }
        if ((this.f76003a & 4) != 0) {
            if (c13564cM72640r != null) {
                jM72637o = c13564cM72640r.mo72506f();
                jMo72622c = c13564cM72640r.mo72622c();
            } else {
                if (interfaceC13568gM72647s != null) {
                    jM72637o = interfaceC13568gM72647s.mo72506f();
                    jMo72622c = interfaceC13568gM72647s.mo72622c();
                } else {
                    jM72637o = m72637o(this.f76014l);
                    j10 = -1;
                }
                interfaceC13568gM72647s = new C13563b(jM72637o, interfaceC15891q.getPosition(), j10);
            }
            j10 = jMo72622c;
            interfaceC13568gM72647s = new C13563b(jM72637o, interfaceC15891q.getPosition(), j10);
        } else if (c13564cM72640r != null) {
            interfaceC13568gM72647s = c13564cM72640r;
        } else if (interfaceC13568gM72647s == null) {
            interfaceC13568gM72647s = null;
        }
        if (interfaceC13568gM72647s != null && m72651x(interfaceC13568gM72647s) && interfaceC13568gM72647s.mo72506f() != -9223372036854775807L && (interfaceC13568gM72647s.mo72622c() != -1 || interfaceC15891q.getLength() != -1)) {
            long jMo72624h = interfaceC13568gM72647s.mo72624h() != -1 ? interfaceC13568gM72647s.mo72624h() : 0L;
            long jMo72622c2 = interfaceC13568gM72647s.mo72622c() != -1 ? interfaceC13568gM72647s.mo72622c() : interfaceC15891q.getLength();
            interfaceC13568gM72647s = new C13562a(jMo72622c2, jMo72624h, C16475f.m82790m(C18643w0.m90397X0(jMo72622c2 - jMo72624h, 8000000L, interfaceC13568gM72647s.mo72506f(), RoundingMode.HALF_UP)), -1, false);
        } else if (interfaceC13568gM72647s == null || m72651x(interfaceC13568gM72647s)) {
            interfaceC13568gM72647s = m72646n(interfaceC15891q, (this.f76003a & 2) != 0);
        }
        this.f76011i.m81266d(interfaceC13568gM72647s.mo72506f());
        return interfaceC13568gM72647s;
    }

    /* JADX INFO: renamed from: f */
    public final long m72643f(long j10) {
        return this.f76015m + ((j10 * 1000000) / ((long) this.f76006d.f84237d));
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f76010h = interfaceC15893r;
        InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(0, 1);
        this.f76011i = interfaceC15888o0Mo72503l;
        this.f76012j = interfaceC15888o0Mo72503l;
        this.f76010h.mo72500j();
    }

    /* JADX INFO: renamed from: h */
    public void m72644h() {
        this.f76021s = true;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        return m72652y(interfaceC15891q, true);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws Throwable {
        m72636d();
        int iM72650v = m72650v(interfaceC15891q);
        if (iM72650v == -1 && (this.f76020r instanceof C13563b)) {
            long jM72643f = m72643f(this.f76016n);
            if (this.f76020r.mo72506f() != jM72643f) {
                ((C13563b) this.f76020r).m72631i(jM72643f);
                this.f76010h.mo72505u(this.f76020r);
                this.f76011i.m81266d(this.f76020r.mo72506f());
            }
        }
        return iM72650v;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC13568g m72645m(long j10, C13570i c13570i, long j11) {
        long j12;
        long j13;
        long jM72655a = c13570i.m72655a();
        if (jM72655a == -9223372036854775807L) {
            return null;
        }
        long j14 = c13570i.f76032c;
        if (j14 != -1) {
            long j15 = j10 + j14;
            j12 = j14 - ((long) c13570i.f76030a.f84236c);
            j13 = j15;
        } else {
            if (j11 == -1) {
                return null;
            }
            j12 = (j11 - j10) - ((long) c13570i.f76030a.f84236c);
            j13 = j11;
        }
        long j16 = j12;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new C13562a(j13, j10 + ((long) c13570i.f76030a.f84236c), C16475f.m82782e(C18643w0.m90397X0(j16, 8000000L, jM72655a, roundingMode)), C16475f.m82782e(C15988d.m81619b(j16, c13570i.f76031b, roundingMode)), false);
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC13568g m72646n(InterfaceC15891q interfaceC15891q, boolean z10) throws IOException {
        interfaceC15891q.mo81226k(this.f76005c.m90119f(), 0, 4);
        this.f76005c.m90112a0(0);
        this.f76006d.m81198a(this.f76005c.m90132u());
        return new C13562a(interfaceC15891q.getLength(), interfaceC15891q.getPosition(), this.f76006d, z10);
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC13568g m72647s(InterfaceC15891q interfaceC15891q) throws IOException {
        int i10;
        int i11;
        C18615i0 c18615i0 = new C18615i0(this.f76006d.f84236c);
        interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, this.f76006d.f84236c);
        C15870f0.a aVar = this.f76006d;
        int i12 = 21;
        if ((aVar.f84234a & 1) != 0) {
            if (aVar.f84238e != 1) {
                i12 = 36;
            }
        } else if (aVar.f84238e == 1) {
            i12 = 13;
        }
        int iM72638p = m72638p(c18615i0, i12);
        if (iM72638p != 1231971951) {
            if (iM72638p == 1447187017) {
                C13569h c13569hM72653a = C13569h.m72653a(interfaceC15891q.getLength(), interfaceC15891q.getPosition(), this.f76006d, c18615i0);
                interfaceC15891q.mo81224i(this.f76006d.f84236c);
                return c13569hM72653a;
            }
            if (iM72638p != 1483304551) {
                interfaceC15891q.mo81219d();
                return null;
            }
        }
        C13570i c13570iM72654b = C13570i.m72654b(this.f76006d, c18615i0);
        if (!this.f76007e.m81116a() && (i10 = c13570iM72654b.f76033d) != -1 && (i11 = c13570iM72654b.f76034e) != -1) {
            C15862b0 c15862b0 = this.f76007e;
            c15862b0.f84156a = i10;
            c15862b0.f84157b = i11;
        }
        long position = interfaceC15891q.getPosition();
        if (interfaceC15891q.getLength() != -1 && c13570iM72654b.f76032c != -1 && interfaceC15891q.getLength() != c13570iM72654b.f76032c + position) {
            C18642w.m90342g("Mp3Extractor", "Data size mismatch between stream (" + interfaceC15891q.getLength() + ") and Xing frame (" + (c13570iM72654b.f76032c + position) + "), using Xing value.");
        }
        interfaceC15891q.mo81224i(this.f76006d.f84236c);
        return iM72638p == 1483304551 ? C13571j.m72656a(c13570iM72654b, position) : m72645m(position, c13570iM72654b, interfaceC15891q.getLength());
    }

    /* JADX INFO: renamed from: t */
    public final void m72648t() {
        InterfaceC13568g interfaceC13568g = this.f76020r;
        if ((interfaceC13568g instanceof C13562a) && interfaceC13568g.mo72629d()) {
            long j10 = this.f76018p;
            if (j10 == -1 || j10 == this.f76020r.mo72622c()) {
                return;
            }
            this.f76020r = ((C13562a) this.f76020r).m72625j(this.f76018p);
            ((InterfaceC15893r) C18598a.m90016e(this.f76010h)).mo72505u(this.f76020r);
            ((InterfaceC15888o0) C18598a.m90016e(this.f76011i)).m81266d(this.f76020r.mo72506f());
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m72649u(InterfaceC15891q interfaceC15891q) throws IOException {
        InterfaceC13568g interfaceC13568g = this.f76020r;
        if (interfaceC13568g != null) {
            long jMo72622c = interfaceC13568g.mo72622c();
            if (jMo72622c != -1 && interfaceC15891q.mo81221f() > jMo72622c - 4) {
                return true;
            }
        }
        try {
            return !interfaceC15891q.mo81218b(this.f76005c.m90119f(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: v */
    public final int m72650v(InterfaceC15891q interfaceC15891q) throws Throwable {
        if (this.f76013k == 0) {
            try {
                m72652y(interfaceC15891q, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f76020r == null) {
            InterfaceC13568g interfaceC13568gM72642e = m72642e(interfaceC15891q);
            this.f76020r = interfaceC13568gM72642e;
            this.f76010h.mo72505u(interfaceC13568gM72642e);
            C1072a.b bVarM5482r0 = new C1072a.b().m5461W("audio/mpeg").m5489y0(this.f76006d.f84235b).m5479o0(4096).m5458T(this.f76006d.f84238e).m5490z0(this.f76006d.f84237d).m5468d0(this.f76007e.f84156a).m5469e0(this.f76007e.f84157b).m5482r0((this.f76003a & 8) != 0 ? null : this.f76014l);
            if (this.f76020r.mo72626m() != -2147483647) {
                bVarM5482r0.m5457S(this.f76020r.mo72626m());
            }
            this.f76012j.mo72592a(bVarM5482r0.m5454P());
            this.f76017o = interfaceC15891q.getPosition();
        } else if (this.f76017o != 0) {
            long position = interfaceC15891q.getPosition();
            long j10 = this.f76017o;
            if (position < j10) {
                interfaceC15891q.mo81224i((int) (j10 - position));
            }
        }
        return m72641w(interfaceC15891q);
    }

    /* JADX INFO: renamed from: x */
    public final boolean m72651x(InterfaceC13568g interfaceC13568g) {
        return (interfaceC13568g.mo72629d() || (this.f76003a & 1) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m72652y(InterfaceC15891q interfaceC15891q, boolean z10) throws Throwable {
        int iMo81221f;
        int i10;
        int iM81194j;
        int i11 = z10 ? 32768 : 131072;
        interfaceC15891q.mo81219d();
        if (interfaceC15891q.getPosition() == 0) {
            C17593z c17593zM81137a = this.f76008f.m81137a(interfaceC15891q, (this.f76003a & 8) == 0 ? null : f76002w);
            this.f76014l = c17593zM81137a;
            if (c17593zM81137a != null) {
                this.f76007e.m81118c(c17593zM81137a);
            }
            iMo81221f = (int) interfaceC15891q.mo81221f();
            if (!z10) {
                interfaceC15891q.mo81224i(iMo81221f);
            }
            i10 = 0;
        } else {
            iMo81221f = 0;
            i10 = 0;
        }
        int i12 = i10;
        int i13 = i12;
        while (true) {
            if (m72649u(interfaceC15891q)) {
                if (i12 > 0) {
                    break;
                }
                m72648t();
                C18221f.m88573a();
                return false;
            }
            this.f76005c.m90112a0(0);
            int iM90132u = this.f76005c.m90132u();
            if ((i10 == 0 || m72639q(iM90132u, i10)) && (iM81194j = C15870f0.m81194j(iM90132u)) != -1) {
                i12++;
                if (i12 != 1) {
                    if (i12 == 4) {
                        break;
                    }
                } else {
                    this.f76006d.m81198a(iM90132u);
                    i10 = iM90132u;
                }
                interfaceC15891q.mo81222g(iM81194j - 4);
            } else {
                int i14 = i13 + 1;
                if (i13 == i11) {
                    if (z10) {
                        return false;
                    }
                    m72648t();
                    C18221f.m88573a();
                    return false;
                }
                if (z10) {
                    interfaceC15891q.mo81219d();
                    interfaceC15891q.mo81222g(iMo81221f + i14);
                } else {
                    interfaceC15891q.mo81224i(1);
                }
                i12 = 0;
                i13 = i14;
                i10 = 0;
            }
        }
        if (z10) {
            interfaceC15891q.mo81224i(iMo81221f + i13);
        } else {
            interfaceC15891q.mo81219d();
        }
        this.f76013k = i10;
        return true;
    }

    public C13567f(int i10) {
        this(i10, -9223372036854775807L);
    }

    public C13567f() {
        this(0);
    }
}
