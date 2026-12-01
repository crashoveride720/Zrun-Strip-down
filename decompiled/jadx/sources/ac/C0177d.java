package ac;

import com.google.android.exoplayer2.metadata.Metadata;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p754yb.C20595n;
import p754yb.C20596o;
import p754yb.C20597p;
import p754yb.C20598q;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20604w;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: ac.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C0177d implements InterfaceC20589h {

    /* JADX INFO: renamed from: o */
    public static final InterfaceC20594m f682o = new InterfaceC20594m() { // from class: ac.c
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C0177d.m806b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final byte[] f683a;

    /* JADX INFO: renamed from: b */
    public final C15681b0 f684b;

    /* JADX INFO: renamed from: c */
    public final boolean f685c;

    /* JADX INFO: renamed from: d */
    public final C20595n.a f686d;

    /* JADX INFO: renamed from: e */
    public InterfaceC20591j f687e;

    /* JADX INFO: renamed from: f */
    public InterfaceC20606y f688f;

    /* JADX INFO: renamed from: g */
    public int f689g;

    /* JADX INFO: renamed from: h */
    public Metadata f690h;

    /* JADX INFO: renamed from: i */
    public C20598q f691i;

    /* JADX INFO: renamed from: j */
    public int f692j;

    /* JADX INFO: renamed from: k */
    public int f693k;

    /* JADX INFO: renamed from: l */
    public C0175b f694l;

    /* JADX INFO: renamed from: m */
    public int f695m;

    /* JADX INFO: renamed from: n */
    public long f696n;

    public C0177d(int i10) {
        this.f683a = new byte[42];
        this.f684b = new C15681b0(new byte[32768], 0);
        this.f685c = (i10 & 1) != 0;
        this.f686d = new C20595n.a();
        this.f689g = 0;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m806b() {
        return new InterfaceC20589h[]{new C0177d()};
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        if (j10 == 0) {
            this.f689g = 0;
        } else {
            C0175b c0175b = this.f694l;
            if (c0175b != null) {
                c0175b.m97033h(j11);
            }
        }
        this.f696n = j11 != 0 ? -1L : 0L;
        this.f695m = 0;
        this.f684b.m80430L(0);
    }

    /* JADX INFO: renamed from: c */
    public final long m808c(C15681b0 c15681b0, boolean z10) {
        boolean zM97117d;
        C15678a.m80393e(this.f691i);
        int iM80440e = c15681b0.m80440e();
        while (iM80440e <= c15681b0.m80441f() - 16) {
            c15681b0.m80434P(iM80440e);
            if (C20595n.m97117d(c15681b0, this.f691i, this.f693k, this.f686d)) {
                c15681b0.m80434P(iM80440e);
                return this.f686d.f101342a;
            }
            iM80440e++;
        }
        if (!z10) {
            c15681b0.m80434P(iM80440e);
            return -1L;
        }
        while (iM80440e <= c15681b0.m80441f() - this.f692j) {
            c15681b0.m80434P(iM80440e);
            try {
                zM97117d = C20595n.m97117d(c15681b0, this.f691i, this.f693k, this.f686d);
            } catch (IndexOutOfBoundsException unused) {
                zM97117d = false;
            }
            if (c15681b0.m80440e() <= c15681b0.m80441f() ? zM97117d : false) {
                c15681b0.m80434P(iM80440e);
                return this.f686d.f101342a;
            }
            iM80440e++;
        }
        c15681b0.m80434P(c15681b0.m80441f());
        return -1L;
    }

    /* JADX INFO: renamed from: d */
    public final void m809d(InterfaceC20590i interfaceC20590i) throws IOException {
        this.f693k = C20596o.m97125b(interfaceC20590i);
        ((InterfaceC20591j) C15703m0.m80634j(this.f687e)).mo9216u(m810e(interfaceC20590i.getPosition(), interfaceC20590i.getLength()));
        this.f689g = 5;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC20604w m810e(long j10, long j11) {
        C15678a.m80393e(this.f691i);
        C20598q c20598q = this.f691i;
        if (c20598q.f101356k != null) {
            return new C20597p(c20598q, j10);
        }
        if (j11 == -1 || c20598q.f101355j <= 0) {
            return new InterfaceC20604w.b(c20598q.m97141f());
        }
        C0175b c0175b = new C0175b(c20598q, this.f693k, j10, j11);
        this.f694l = c0175b;
        return c0175b.m97027b();
    }

    /* JADX INFO: renamed from: f */
    public final void m811f(InterfaceC20590i interfaceC20590i) throws IOException {
        byte[] bArr = this.f683a;
        interfaceC20590i.mo97096k(bArr, 0, bArr.length);
        interfaceC20590i.mo97090d();
        this.f689g = 2;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f687e = interfaceC20591j;
        this.f688f = interfaceC20591j.mo9215l(0, 1);
        interfaceC20591j.mo9214j();
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        int i10 = this.f689g;
        if (i10 == 0) {
            m817l(interfaceC20590i);
            return 0;
        }
        if (i10 == 1) {
            m811f(interfaceC20590i);
            return 0;
        }
        if (i10 == 2) {
            m819n(interfaceC20590i);
            return 0;
        }
        if (i10 == 3) {
            m818m(interfaceC20590i);
            return 0;
        }
        if (i10 == 4) {
            m809d(interfaceC20590i);
            return 0;
        }
        if (i10 == 5) {
            return m816k(interfaceC20590i, c20603v);
        }
        C11759a0.m64510a();
        return 0;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws Throwable {
        C20596o.m97126c(interfaceC20590i, false);
        return C20596o.m97124a(interfaceC20590i);
    }

    /* JADX INFO: renamed from: j */
    public final void m815j() {
        ((InterfaceC20606y) C15703m0.m80634j(this.f688f)).mo88146b((this.f696n * 1000000) / ((long) ((C20598q) C15703m0.m80634j(this.f691i)).f101350e), 1, this.f695m, 0, null);
    }

    /* JADX INFO: renamed from: k */
    public final int m816k(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        boolean z10;
        C15678a.m80393e(this.f688f);
        C15678a.m80393e(this.f691i);
        C0175b c0175b = this.f694l;
        if (c0175b != null && c0175b.m97029d()) {
            return this.f694l.m97028c(interfaceC20590i, c20603v);
        }
        if (this.f696n == -1) {
            this.f696n = C20595n.m97122i(interfaceC20590i, this.f691i);
            return 0;
        }
        int iM80441f = this.f684b.m80441f();
        if (iM80441f < 32768) {
            int i10 = interfaceC20590i.read(this.f684b.m80439d(), iM80441f, 32768 - iM80441f);
            z10 = i10 == -1;
            C15681b0 c15681b0 = this.f684b;
            if (!z10) {
                c15681b0.m80433O(iM80441f + i10);
            } else if (c15681b0.m80436a() == 0) {
                m815j();
                return -1;
            }
        } else {
            z10 = false;
        }
        int iM80440e = this.f684b.m80440e();
        int i11 = this.f695m;
        int i12 = this.f692j;
        if (i11 < i12) {
            C15681b0 c15681b1 = this.f684b;
            c15681b1.m80435Q(Math.min(i12 - i11, c15681b1.m80436a()));
        }
        long jM808c = m808c(this.f684b, z10);
        int iM80440e2 = this.f684b.m80440e() - iM80440e;
        this.f684b.m80434P(iM80440e);
        this.f688f.m97150a(this.f684b, iM80440e2);
        this.f695m += iM80440e2;
        if (jM808c != -1) {
            m815j();
            this.f695m = 0;
            this.f696n = jM808c;
        }
        if (this.f684b.m80436a() < 16) {
            int iM80436a = this.f684b.m80436a();
            System.arraycopy(this.f684b.m80439d(), this.f684b.m80440e(), this.f684b.m80439d(), 0, iM80436a);
            this.f684b.m80434P(0);
            this.f684b.m80433O(iM80436a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m817l(InterfaceC20590i interfaceC20590i) throws IOException {
        this.f690h = C20596o.m97127d(interfaceC20590i, !this.f685c);
        this.f689g = 1;
    }

    /* JADX INFO: renamed from: m */
    public final void m818m(InterfaceC20590i interfaceC20590i) throws IOException {
        C20596o.a aVar = new C20596o.a(this.f691i);
        boolean zM97128e = false;
        while (!zM97128e) {
            zM97128e = C20596o.m97128e(interfaceC20590i, aVar);
            this.f691i = (C20598q) C15703m0.m80634j(aVar.f101343a);
        }
        C15678a.m80393e(this.f691i);
        this.f692j = Math.max(this.f691i.f101348c, 6);
        ((InterfaceC20606y) C15703m0.m80634j(this.f688f)).mo88149e(this.f691i.m97142g(this.f683a, this.f690h));
        this.f689g = 4;
    }

    /* JADX INFO: renamed from: n */
    public final void m819n(InterfaceC20590i interfaceC20590i) throws IOException {
        C20596o.m97132i(interfaceC20590i);
        this.f689g = 3;
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }

    public C0177d() {
        this(0);
    }
}
