package ec;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import java.io.EOFException;
import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p514oc.C16743b;
import p614rp.C18221f;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p679vb.C19293e0;
import p754yb.C20588g;
import p754yb.C20600s;
import p754yb.C20601t;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: ec.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C13330f implements InterfaceC20589h {

    /* JADX INFO: renamed from: u */
    public static final InterfaceC20594m f75107u = new InterfaceC20594m() { // from class: ec.d
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C13330f.m71729b();
        }
    };

    /* JADX INFO: renamed from: v */
    public static final C16743b.a f75108v = new C16743b.a() { // from class: ec.e
        @Override // p514oc.C16743b.a
        /* JADX INFO: renamed from: a */
        public final boolean mo71728a(int i10, int i11, int i12, int i13, int i14) {
            return C13330f.m71730c(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f75109a;

    /* JADX INFO: renamed from: b */
    public final long f75110b;

    /* JADX INFO: renamed from: c */
    public final C15681b0 f75111c;

    /* JADX INFO: renamed from: d */
    public final C19293e0.a f75112d;

    /* JADX INFO: renamed from: e */
    public final C20600s f75113e;

    /* JADX INFO: renamed from: f */
    public final C20601t f75114f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC20606y f75115g;

    /* JADX INFO: renamed from: h */
    public InterfaceC20591j f75116h;

    /* JADX INFO: renamed from: i */
    public InterfaceC20606y f75117i;

    /* JADX INFO: renamed from: j */
    public InterfaceC20606y f75118j;

    /* JADX INFO: renamed from: k */
    public int f75119k;

    /* JADX INFO: renamed from: l */
    public Metadata f75120l;

    /* JADX INFO: renamed from: m */
    public long f75121m;

    /* JADX INFO: renamed from: n */
    public long f75122n;

    /* JADX INFO: renamed from: o */
    public long f75123o;

    /* JADX INFO: renamed from: p */
    public int f75124p;

    /* JADX INFO: renamed from: q */
    public InterfaceC13331g f75125q;

    /* JADX INFO: renamed from: r */
    public boolean f75126r;

    /* JADX INFO: renamed from: s */
    public boolean f75127s;

    /* JADX INFO: renamed from: t */
    public long f75128t;

    public C13330f(int i10, long j10) {
        this.f75109a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f75110b = j10;
        this.f75111c = new C15681b0(10);
        this.f75112d = new C19293e0.a();
        this.f75113e = new C20600s();
        this.f75121m = -9223372036854775807L;
        this.f75114f = new C20601t();
        C20588g c20588g = new C20588g();
        this.f75115g = c20588g;
        this.f75118j = c20588g;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m71729b() {
        return new InterfaceC20589h[]{new C13330f()};
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m71730c(int i10, int i11, int i12, int i13, int i14) {
        if (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) {
            return true;
        }
        if (i11 == 77 && i12 == 76 && i13 == 76) {
            return i14 == 84 || i10 == 2;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private void m71731d() {
        C15678a.m80396h(this.f75117i);
        C15703m0.m80634j(this.f75116h);
    }

    /* JADX INFO: renamed from: l */
    public static long m71732l(Metadata metadata) {
        if (metadata == null) {
            return -9223372036854775807L;
        }
        int length = metadata.length();
        for (int i10 = 0; i10 < length; i10++) {
            Metadata.Entry entry = metadata.get(i10);
            if (entry instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entry;
                if (textInformationFrame.f41881id.equals("TLEN")) {
                    return C15703m0.m80659v0(Long.parseLong(textInformationFrame.value));
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: m */
    public static int m71733m(C15681b0 c15681b0, int i10) {
        if (c15681b0.m80441f() >= i10 + 4) {
            c15681b0.m80434P(i10);
            int iM80449n = c15681b0.m80449n();
            if (iM80449n == 1483304551 || iM80449n == 1231971951) {
                return iM80449n;
            }
        }
        if (c15681b0.m80441f() < 40) {
            return 0;
        }
        c15681b0.m80434P(36);
        return c15681b0.m80449n() == 1447187017 ? 1447187017 : 0;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m71734n(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    /* JADX INFO: renamed from: o */
    public static C13327c m71735o(Metadata metadata, long j10) {
        if (metadata == null) {
            return null;
        }
        int length = metadata.length();
        for (int i10 = 0; i10 < length; i10++) {
            Metadata.Entry entry = metadata.get(i10);
            if (entry instanceof MlltFrame) {
                return C13327c.m71726a(j10, (MlltFrame) entry, m71732l(metadata));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    private int m71736s(InterfaceC20590i interfaceC20590i) throws IOException {
        if (this.f75124p == 0) {
            interfaceC20590i.mo97090d();
            if (m71742q(interfaceC20590i)) {
                return -1;
            }
            this.f75111c.m80434P(0);
            int iM80449n = this.f75111c.m80449n();
            if (!m71734n(iM80449n, this.f75119k) || C19293e0.m93219j(iM80449n) == -1) {
                interfaceC20590i.mo97094i(1);
                this.f75119k = 0;
                return 0;
            }
            this.f75112d.m93223a(iM80449n);
            if (this.f75121m == -9223372036854775807L) {
                this.f75121m = this.f75125q.mo71722e(interfaceC20590i.getPosition());
                if (this.f75110b != -9223372036854775807L) {
                    this.f75121m += this.f75110b - this.f75125q.mo71722e(0L);
                }
            }
            C19293e0.a aVar = this.f75112d;
            this.f75124p = aVar.f97486c;
            InterfaceC13331g interfaceC13331g = this.f75125q;
            if (interfaceC13331g instanceof C13326b) {
                C13326b c13326b = (C13326b) interfaceC13331g;
                c13326b.m71724g(m71738f(this.f75122n + ((long) aVar.f97490g)), interfaceC20590i.getPosition() + ((long) this.f75112d.f97486c));
                if (this.f75127s && c13326b.m71723a(this.f75128t)) {
                    this.f75127s = false;
                    this.f75118j = this.f75117i;
                }
            }
        }
        int iM97151f = this.f75118j.m97151f(interfaceC20590i, this.f75124p, true);
        if (iM97151f == -1) {
            return -1;
        }
        int i10 = this.f75124p - iM97151f;
        this.f75124p = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f75118j.mo88146b(m71738f(this.f75122n), 1, this.f75112d.f97486c, 0, null);
        this.f75122n += (long) this.f75112d.f97490g;
        this.f75124p = 0;
        return 0;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        this.f75119k = 0;
        this.f75121m = -9223372036854775807L;
        this.f75122n = 0L;
        this.f75124p = 0;
        this.f75128t = j11;
        InterfaceC13331g interfaceC13331g = this.f75125q;
        if (!(interfaceC13331g instanceof C13326b) || ((C13326b) interfaceC13331g).m71723a(j11)) {
            return;
        }
        this.f75127s = true;
        this.f75118j = this.f75115g;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC13331g m71737e(InterfaceC20590i interfaceC20590i) throws IOException {
        long jM71732l;
        long jMo71721c;
        InterfaceC13331g interfaceC13331gM71741p = m71741p(interfaceC20590i);
        C13327c c13327cM71735o = m71735o(this.f75120l, interfaceC20590i.getPosition());
        if (this.f75126r) {
            return new InterfaceC13331g.a();
        }
        if ((this.f75109a & 4) != 0) {
            if (c13327cM71735o != null) {
                jM71732l = c13327cM71735o.mo9219f();
                jMo71721c = c13327cM71735o.mo71721c();
            } else if (interfaceC13331gM71741p != null) {
                jM71732l = interfaceC13331gM71741p.mo9219f();
                jMo71721c = interfaceC13331gM71741p.mo71721c();
            } else {
                jM71732l = m71732l(this.f75120l);
                jMo71721c = -1;
            }
            interfaceC13331gM71741p = new C13326b(jM71732l, interfaceC20590i.getPosition(), jMo71721c);
        } else if (c13327cM71735o != null) {
            interfaceC13331gM71741p = c13327cM71735o;
        } else if (interfaceC13331gM71741p == null) {
            interfaceC13331gM71741p = null;
        }
        if (interfaceC13331gM71741p == null || !(interfaceC13331gM71741p.mo9218d() || (this.f75109a & 1) == 0)) {
            return m71740k(interfaceC20590i, (this.f75109a & 2) != 0);
        }
        return interfaceC13331gM71741p;
    }

    /* JADX INFO: renamed from: f */
    public final long m71738f(long j10) {
        return this.f75121m + ((j10 * 1000000) / ((long) this.f75112d.f97487d));
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f75116h = interfaceC20591j;
        InterfaceC20606y interfaceC20606yMo9215l = interfaceC20591j.mo9215l(0, 1);
        this.f75117i = interfaceC20606yMo9215l;
        this.f75118j = interfaceC20606yMo9215l;
        this.f75116h.mo9214j();
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws Throwable {
        m71731d();
        int iM71743r = m71743r(interfaceC20590i);
        if (iM71743r == -1 && (this.f75125q instanceof C13326b)) {
            long jM71738f = m71738f(this.f75122n);
            if (this.f75125q.mo9219f() != jM71738f) {
                ((C13326b) this.f75125q).m71725h(jM71738f);
                this.f75116h.mo9216u(this.f75125q);
            }
        }
        return iM71743r;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        return m71744t(interfaceC20590i, true);
    }

    /* JADX INFO: renamed from: j */
    public void m71739j() {
        this.f75126r = true;
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC13331g m71740k(InterfaceC20590i interfaceC20590i, boolean z10) throws IOException {
        interfaceC20590i.mo97096k(this.f75111c.m80439d(), 0, 4);
        this.f75111c.m80434P(0);
        this.f75112d.m93223a(this.f75111c.m80449n());
        return new C13325a(interfaceC20590i.getLength(), interfaceC20590i.getPosition(), this.f75112d, z10);
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC13331g m71741p(InterfaceC20590i interfaceC20590i) throws IOException {
        C15681b0 c15681b0 = new C15681b0(this.f75112d.f97486c);
        interfaceC20590i.mo97096k(c15681b0.m80439d(), 0, this.f75112d.f97486c);
        C19293e0.a aVar = this.f75112d;
        int i10 = 21;
        if ((aVar.f97484a & 1) != 0) {
            if (aVar.f97488e != 1) {
                i10 = 36;
            }
        } else if (aVar.f97488e == 1) {
            i10 = 13;
        }
        int i11 = i10;
        int iM71733m = m71733m(c15681b0, i11);
        if (iM71733m != 1483304551 && iM71733m != 1231971951) {
            if (iM71733m != 1447187017) {
                interfaceC20590i.mo97090d();
                return null;
            }
            C13332h c13332hM71745a = C13332h.m71745a(interfaceC20590i.getLength(), interfaceC20590i.getPosition(), this.f75112d, c15681b0);
            interfaceC20590i.mo97094i(this.f75112d.f97486c);
            return c13332hM71745a;
        }
        C13333i c13333iM71746a = C13333i.m71746a(interfaceC20590i.getLength(), interfaceC20590i.getPosition(), this.f75112d, c15681b0);
        if (c13333iM71746a != null && !this.f75113e.m97145a()) {
            interfaceC20590i.mo97090d();
            interfaceC20590i.mo97092g(i11 + 141);
            interfaceC20590i.mo97096k(this.f75111c.m80439d(), 0, 3);
            this.f75111c.m80434P(0);
            this.f75113e.m97148d(this.f75111c.m80425G());
        }
        interfaceC20590i.mo97094i(this.f75112d.f97486c);
        return (c13333iM71746a == null || c13333iM71746a.mo9218d() || iM71733m != 1231971951) ? c13333iM71746a : m71740k(interfaceC20590i, false);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m71742q(InterfaceC20590i interfaceC20590i) throws IOException {
        InterfaceC13331g interfaceC13331g = this.f75125q;
        if (interfaceC13331g != null) {
            long jMo71721c = interfaceC13331g.mo71721c();
            if (jMo71721c != -1 && interfaceC20590i.mo9212f() > jMo71721c - 4) {
                return true;
            }
        }
        try {
            return !interfaceC20590i.mo97089b(this.f75111c.m80439d(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: r */
    public final int m71743r(InterfaceC20590i interfaceC20590i) throws Throwable {
        if (this.f75119k == 0) {
            try {
                m71744t(interfaceC20590i, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f75125q == null) {
            InterfaceC13331g interfaceC13331gM71737e = m71737e(interfaceC20590i);
            this.f75125q = interfaceC13331gM71737e;
            this.f75116h.mo9216u(interfaceC13331gM71737e);
            this.f75118j.mo88149e(new C18822o1.b().m91474e0(this.f75112d.f97485b).m91466W(4096).m91451H(this.f75112d.f97488e).m91475f0(this.f75112d.f97487d).m91457N(this.f75113e.f101362a).m91458O(this.f75113e.f101363b).m91467X((this.f75109a & 8) != 0 ? null : this.f75120l).m91448E());
            this.f75123o = interfaceC20590i.getPosition();
        } else if (this.f75123o != 0) {
            long position = interfaceC20590i.getPosition();
            long j10 = this.f75123o;
            if (position < j10) {
                interfaceC20590i.mo97094i((int) (j10 - position));
            }
        }
        return m71736s(interfaceC20590i);
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }

    /* JADX INFO: renamed from: t */
    public final boolean m71744t(InterfaceC20590i interfaceC20590i, boolean z10) throws Throwable {
        int iMo9212f;
        int i10;
        int iM93219j;
        int i11 = z10 ? 32768 : 131072;
        interfaceC20590i.mo97090d();
        if (interfaceC20590i.getPosition() == 0) {
            Metadata metadataM97149a = this.f75114f.m97149a(interfaceC20590i, (this.f75109a & 8) == 0 ? null : f75108v);
            this.f75120l = metadataM97149a;
            if (metadataM97149a != null) {
                this.f75113e.m97147c(metadataM97149a);
            }
            iMo9212f = (int) interfaceC20590i.mo9212f();
            if (!z10) {
                interfaceC20590i.mo97094i(iMo9212f);
            }
            i10 = 0;
        } else {
            iMo9212f = 0;
            i10 = 0;
        }
        int i12 = i10;
        int i13 = i12;
        while (true) {
            if (m71742q(interfaceC20590i)) {
                if (i12 > 0) {
                    break;
                }
                C18221f.m88573a();
                return false;
            }
            this.f75111c.m80434P(0);
            int iM80449n = this.f75111c.m80449n();
            if ((i10 == 0 || m71734n(iM80449n, i10)) && (iM93219j = C19293e0.m93219j(iM80449n)) != -1) {
                i12++;
                if (i12 != 1) {
                    if (i12 == 4) {
                        break;
                    }
                } else {
                    this.f75112d.m93223a(iM80449n);
                    i10 = iM80449n;
                }
                interfaceC20590i.mo97092g(iM93219j - 4);
            } else {
                int i14 = i13 + 1;
                if (i13 == i11) {
                    if (z10) {
                        return false;
                    }
                    throw C18798j2.m91184a("Searched too many bytes.", null);
                }
                if (z10) {
                    interfaceC20590i.mo97090d();
                    interfaceC20590i.mo97092g(iMo9212f + i14);
                } else {
                    interfaceC20590i.mo97094i(1);
                }
                i12 = 0;
                i13 = i14;
                i10 = 0;
            }
        }
        if (z10) {
            interfaceC20590i.mo97094i(iMo9212f + i13);
        } else {
            interfaceC20590i.mo97090d();
        }
        this.f75119k = i10;
        return true;
    }

    public C13330f(int i10) {
        this(i10, -9223372036854775807L);
    }

    public C13330f() {
        this(0);
    }
}
