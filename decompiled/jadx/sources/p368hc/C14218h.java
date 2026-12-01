package p368hc;

import java.io.EOFException;
import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p640tb.C18798j2;
import p754yb.C20585d;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: hc.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C14218h implements InterfaceC20589h {

    /* JADX INFO: renamed from: m */
    public static final InterfaceC20594m f78416m = new InterfaceC20594m() { // from class: hc.g
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C14218h.m74735b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f78417a;

    /* JADX INFO: renamed from: b */
    public final C14220i f78418b;

    /* JADX INFO: renamed from: c */
    public final C15681b0 f78419c;

    /* JADX INFO: renamed from: d */
    public final C15681b0 f78420d;

    /* JADX INFO: renamed from: e */
    public final C15679a0 f78421e;

    /* JADX INFO: renamed from: f */
    public InterfaceC20591j f78422f;

    /* JADX INFO: renamed from: g */
    public long f78423g;

    /* JADX INFO: renamed from: h */
    public long f78424h;

    /* JADX INFO: renamed from: i */
    public int f78425i;

    /* JADX INFO: renamed from: j */
    public boolean f78426j;

    /* JADX INFO: renamed from: k */
    public boolean f78427k;

    /* JADX INFO: renamed from: l */
    public boolean f78428l;

    public C14218h(int i10) {
        this.f78417a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f78418b = new C14220i(true);
        this.f78419c = new C15681b0(2048);
        this.f78425i = -1;
        this.f78424h = -1L;
        C15681b0 c15681b0 = new C15681b0(10);
        this.f78420d = c15681b0;
        this.f78421e = new C15679a0(c15681b0.m80439d());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m74735b() {
        return new InterfaceC20589h[]{new C14218h()};
    }

    /* JADX INFO: renamed from: d */
    private static int m74736d(int i10, long j10) {
        return (int) ((((long) (i10 * 8)) * 1000000) / j10);
    }

    /* JADX INFO: renamed from: e */
    private InterfaceC20604w m74737e(long j10, boolean z10) {
        return new C20585d(j10, this.f78424h, m74736d(this.f78425i, this.f78418b.m74769k()), this.f78425i, z10);
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        this.f78427k = false;
        this.f78418b.mo74707a();
        this.f78423g = j11;
    }

    /* JADX INFO: renamed from: c */
    public final void m74738c(InterfaceC20590i interfaceC20590i) throws IOException {
        if (this.f78426j) {
            return;
        }
        this.f78425i = -1;
        interfaceC20590i.mo97090d();
        long j10 = 0;
        if (interfaceC20590i.getPosition() == 0) {
            m74740j(interfaceC20590i);
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                if (interfaceC20590i.mo97089b(this.f78420d.m80439d(), 0, 2, true)) {
                    this.f78420d.m80434P(0);
                    if (!C14220i.m74764m(this.f78420d.m80428J())) {
                        break;
                    }
                    if (interfaceC20590i.mo97089b(this.f78420d.m80439d(), 0, 4, true)) {
                        this.f78421e.m80413p(14);
                        int iM80405h = this.f78421e.m80405h(13);
                        if (iM80405h <= 6) {
                            this.f78426j = true;
                            throw C18798j2.m91184a("Malformed ADTS stream", null);
                        }
                        j10 += (long) iM80405h;
                        i11++;
                        if (i11 != 1000 && interfaceC20590i.mo97095j(iM80405h - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i10 = i11;
            break;
        }
        interfaceC20590i.mo97090d();
        if (i10 > 0) {
            this.f78425i = (int) (j10 / ((long) i10));
        } else {
            this.f78425i = -1;
        }
        this.f78426j = true;
    }

    /* JADX INFO: renamed from: f */
    public final void m74739f(long j10, boolean z10) {
        if (this.f78428l) {
            return;
        }
        boolean z11 = (this.f78417a & 1) != 0 && this.f78425i > 0;
        if (z11 && this.f78418b.m74769k() == -9223372036854775807L && !z10) {
            return;
        }
        if (!z11 || this.f78418b.m74769k() == -9223372036854775807L) {
            this.f78422f.mo9216u(new InterfaceC20604w.b(-9223372036854775807L));
        } else {
            this.f78422f.mo9216u(m74737e(j10, (this.f78417a & 2) != 0));
        }
        this.f78428l = true;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f78422f = interfaceC20591j;
        this.f78418b.mo74712f(interfaceC20591j, new InterfaceC14221i0.d(0, 1));
        interfaceC20591j.mo9214j();
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        C15678a.m80396h(this.f78422f);
        long length = interfaceC20590i.getLength();
        int i10 = this.f78417a;
        if ((i10 & 2) != 0 || ((i10 & 1) != 0 && length != -1)) {
            m74738c(interfaceC20590i);
        }
        int i11 = interfaceC20590i.read(this.f78419c.m80439d(), 0, 2048);
        boolean z10 = i11 == -1;
        m74739f(length, z10);
        if (z10) {
            return -1;
        }
        this.f78419c.m80434P(0);
        this.f78419c.m80433O(i11);
        if (!this.f78427k) {
            this.f78418b.mo74710d(this.f78423g, 4);
            this.f78427k = true;
        }
        this.f78418b.mo74709c(this.f78419c);
        return 0;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        int iM74740j = m74740j(interfaceC20590i);
        int i10 = iM74740j;
        int i11 = 0;
        int i12 = 0;
        do {
            interfaceC20590i.mo97096k(this.f78420d.m80439d(), 0, 2);
            this.f78420d.m80434P(0);
            if (C14220i.m74764m(this.f78420d.m80428J())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                interfaceC20590i.mo97096k(this.f78420d.m80439d(), 0, 4);
                this.f78421e.m80413p(14);
                int iM80405h = this.f78421e.m80405h(13);
                if (iM80405h <= 6) {
                    i10++;
                    interfaceC20590i.mo97090d();
                    interfaceC20590i.mo97092g(i10);
                } else {
                    interfaceC20590i.mo97092g(iM80405h - 6);
                    i12 += iM80405h;
                }
            } else {
                i10++;
                interfaceC20590i.mo97090d();
                interfaceC20590i.mo97092g(i10);
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - iM74740j < 8192);
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final int m74740j(InterfaceC20590i interfaceC20590i) throws IOException {
        int i10 = 0;
        while (true) {
            interfaceC20590i.mo97096k(this.f78420d.m80439d(), 0, 10);
            this.f78420d.m80434P(0);
            if (this.f78420d.m80425G() != 4801587) {
                break;
            }
            this.f78420d.m80435Q(3);
            int iM80421C = this.f78420d.m80421C();
            i10 += iM80421C + 10;
            interfaceC20590i.mo97092g(iM80421C);
        }
        interfaceC20590i.mo97090d();
        interfaceC20590i.mo97092g(i10);
        if (this.f78424h == -1) {
            this.f78424h = i10;
        }
        return i10;
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }

    public C14218h() {
        this(0);
    }
}
