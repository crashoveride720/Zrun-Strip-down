package p633t4;

import java.io.EOFException;
import java.io.IOException;
import p472m3.C15875i;
import p472m3.C15876i0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;

/* JADX INFO: renamed from: t4.h */
/* JADX INFO: loaded from: classes.dex */
public final class C18663h implements InterfaceC15889p {

    /* JADX INFO: renamed from: m */
    public static final InterfaceC15898u f94649m = new InterfaceC15898u() { // from class: t4.g
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C18663h.m90542b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f94650a;

    /* JADX INFO: renamed from: b */
    public final C18665i f94651b;

    /* JADX INFO: renamed from: c */
    public final C18615i0 f94652c;

    /* JADX INFO: renamed from: d */
    public final C18615i0 f94653d;

    /* JADX INFO: renamed from: e */
    public final C18613h0 f94654e;

    /* JADX INFO: renamed from: f */
    public InterfaceC15893r f94655f;

    /* JADX INFO: renamed from: g */
    public long f94656g;

    /* JADX INFO: renamed from: h */
    public long f94657h;

    /* JADX INFO: renamed from: i */
    public int f94658i;

    /* JADX INFO: renamed from: j */
    public boolean f94659j;

    /* JADX INFO: renamed from: k */
    public boolean f94660k;

    /* JADX INFO: renamed from: l */
    public boolean f94661l;

    public C18663h(int i10) {
        this.f94650a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f94651b = new C18665i(true, "audio/mp4a-latm");
        this.f94652c = new C18615i0(2048);
        this.f94658i = -1;
        this.f94657h = -1L;
        C18615i0 c18615i0 = new C18615i0(10);
        this.f94653d = c18615i0;
        this.f94654e = new C18613h0(c18615i0.m90119f());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m90542b() {
        return new InterfaceC15889p[]{new C18663h()};
    }

    /* JADX INFO: renamed from: d */
    private static int m90543d(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    /* JADX INFO: renamed from: e */
    private InterfaceC15878j0 m90544e(long j10, boolean z10) {
        return new C15875i(j10, this.f94657h, m90543d(this.f94658i, this.f94651b.m90555k()), this.f94658i, z10);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        this.f94660k = false;
        this.f94651b.mo90513a();
        this.f94656g = j11;
    }

    /* JADX INFO: renamed from: c */
    public final void m90545c(InterfaceC15891q interfaceC15891q) throws IOException {
        if (this.f94659j) {
            return;
        }
        this.f94658i = -1;
        interfaceC15891q.mo81219d();
        long j10 = 0;
        if (interfaceC15891q.getPosition() == 0) {
            m90547h(interfaceC15891q);
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                if (interfaceC15891q.mo81218b(this.f94653d.m90119f(), 0, 2, true)) {
                    this.f94653d.m90112a0(0);
                    if (!C18665i.m90550m(this.f94653d.m90104T())) {
                        break;
                    }
                    if (interfaceC15891q.mo81218b(this.f94653d.m90119f(), 0, 4, true)) {
                        this.f94654e.m90073p(14);
                        int iM90065h = this.f94654e.m90065h(13);
                        if (iM90065h <= 6) {
                            this.f94659j = true;
                            throw C17555d0.m85644a("Malformed ADTS stream", null);
                        }
                        j10 += (long) iM90065h;
                        i11++;
                        if (i11 != 1000 && interfaceC15891q.mo81225j(iM90065h - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i10 = i11;
            break;
        }
        interfaceC15891q.mo81219d();
        if (i10 > 0) {
            this.f94658i = (int) (j10 / ((long) i10));
        } else {
            this.f94658i = -1;
        }
        this.f94659j = true;
    }

    /* JADX INFO: renamed from: f */
    public final void m90546f(long j10, boolean z10) {
        if (this.f94661l) {
            return;
        }
        boolean z11 = (this.f94650a & 1) != 0 && this.f94658i > 0;
        if (z11 && this.f94651b.m90555k() == -9223372036854775807L && !z10) {
            return;
        }
        if (!z11 || this.f94651b.m90555k() == -9223372036854775807L) {
            this.f94655f.mo72505u(new InterfaceC15878j0.b(-9223372036854775807L));
        } else {
            this.f94655f.mo72505u(m90544e(j10, (this.f94650a & 2) != 0));
        }
        this.f94661l = true;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f94655f = interfaceC15893r;
        this.f94651b.mo90518f(interfaceC15893r, new InterfaceC18672l0.d(0, 1));
        interfaceC15893r.mo72500j();
    }

    /* JADX INFO: renamed from: h */
    public final int m90547h(InterfaceC15891q interfaceC15891q) throws IOException {
        int i10 = 0;
        while (true) {
            interfaceC15891q.mo81226k(this.f94653d.m90119f(), 0, 10);
            this.f94653d.m90112a0(0);
            if (this.f94653d.m90099O() != 4801587) {
                break;
            }
            this.f94653d.m90114b0(3);
            int iM90095K = this.f94653d.m90095K();
            i10 += iM90095K + 10;
            interfaceC15891q.mo81222g(iM90095K);
        }
        interfaceC15891q.mo81219d();
        interfaceC15891q.mo81222g(i10);
        if (this.f94657h == -1) {
            this.f94657h = i10;
        }
        return i10;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        int iM90547h = m90547h(interfaceC15891q);
        int i10 = iM90547h;
        int i11 = 0;
        int i12 = 0;
        do {
            interfaceC15891q.mo81226k(this.f94653d.m90119f(), 0, 2);
            this.f94653d.m90112a0(0);
            if (C18665i.m90550m(this.f94653d.m90104T())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                interfaceC15891q.mo81226k(this.f94653d.m90119f(), 0, 4);
                this.f94654e.m90073p(14);
                int iM90065h = this.f94654e.m90065h(13);
                if (iM90065h <= 6) {
                    i10++;
                    interfaceC15891q.mo81219d();
                    interfaceC15891q.mo81222g(i10);
                } else {
                    interfaceC15891q.mo81222g(iM90065h - 6);
                    i12 += iM90065h;
                }
            } else {
                i10++;
                interfaceC15891q.mo81219d();
                interfaceC15891q.mo81222g(i10);
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - iM90547h < 8192);
        return false;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        C18598a.m90020i(this.f94655f);
        long length = interfaceC15891q.getLength();
        int i10 = this.f94650a;
        if ((i10 & 2) != 0 || ((i10 & 1) != 0 && length != -1)) {
            m90545c(interfaceC15891q);
        }
        int i11 = interfaceC15891q.read(this.f94652c.m90119f(), 0, 2048);
        boolean z10 = i11 == -1;
        m90546f(length, z10);
        if (z10) {
            return -1;
        }
        this.f94652c.m90112a0(0);
        this.f94652c.m90110Z(i11);
        if (!this.f94660k) {
            this.f94651b.mo90516d(this.f94656g, 4);
            this.f94660k = true;
        }
        this.f94651b.mo90515c(this.f94652c);
        return 0;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }

    public C18663h() {
        this(0);
    }
}
