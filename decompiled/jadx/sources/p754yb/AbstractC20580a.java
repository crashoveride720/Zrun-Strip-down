package p754yb;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15703m0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: yb.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC20580a {

    /* JADX INFO: renamed from: a */
    public final a f101254a;

    /* JADX INFO: renamed from: b */
    public final f f101255b;

    /* JADX INFO: renamed from: c */
    public c f101256c;

    /* JADX INFO: renamed from: d */
    public final int f101257d;

    /* JADX INFO: renamed from: yb.a$a */
    public static class a implements InterfaceC20604w {

        /* JADX INFO: renamed from: a */
        public final d f101258a;

        /* JADX INFO: renamed from: b */
        public final long f101259b;

        /* JADX INFO: renamed from: c */
        public final long f101260c;

        /* JADX INFO: renamed from: d */
        public final long f101261d;

        /* JADX INFO: renamed from: e */
        public final long f101262e;

        /* JADX INFO: renamed from: f */
        public final long f101263f;

        /* JADX INFO: renamed from: g */
        public final long f101264g;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f101258a = dVar;
            this.f101259b = j10;
            this.f101260c = j11;
            this.f101261d = j12;
            this.f101262e = j13;
            this.f101263f = j14;
            this.f101264g = j15;
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: b */
        public InterfaceC20604w.a mo9217b(long j10) {
            return new InterfaceC20604w.a(new C20605x(j10, c.m97048h(this.f101258a.mo802a(j10), this.f101260c, this.f101261d, this.f101262e, this.f101263f, this.f101264g)));
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: d */
        public boolean mo9218d() {
            return true;
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: f */
        public long mo9219f() {
            return this.f101259b;
        }

        /* JADX INFO: renamed from: k */
        public long m97040k(long j10) {
            return this.f101258a.mo802a(j10);
        }
    }

    /* JADX INFO: renamed from: yb.a$b */
    public static final class b implements d {
        @Override // p754yb.AbstractC20580a.d
        /* JADX INFO: renamed from: a */
        public long mo802a(long j10) {
            return j10;
        }
    }

    /* JADX INFO: renamed from: yb.a$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final long f101265a;

        /* JADX INFO: renamed from: b */
        public final long f101266b;

        /* JADX INFO: renamed from: c */
        public final long f101267c;

        /* JADX INFO: renamed from: d */
        public long f101268d;

        /* JADX INFO: renamed from: e */
        public long f101269e;

        /* JADX INFO: renamed from: f */
        public long f101270f;

        /* JADX INFO: renamed from: g */
        public long f101271g;

        /* JADX INFO: renamed from: h */
        public long f101272h;

        public c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f101265a = j10;
            this.f101266b = j11;
            this.f101268d = j12;
            this.f101269e = j13;
            this.f101270f = j14;
            this.f101271g = j15;
            this.f101267c = j16;
            this.f101272h = m97048h(j11, j12, j13, j14, j15, j16);
        }

        /* JADX INFO: renamed from: h */
        public static long m97048h(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return C15703m0.m80648q(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }

        /* JADX INFO: renamed from: i */
        public final long m97049i() {
            return this.f101271g;
        }

        /* JADX INFO: renamed from: j */
        public final long m97050j() {
            return this.f101270f;
        }

        /* JADX INFO: renamed from: k */
        public final long m97051k() {
            return this.f101272h;
        }

        /* JADX INFO: renamed from: l */
        public final long m97052l() {
            return this.f101265a;
        }

        /* JADX INFO: renamed from: m */
        public final long m97053m() {
            return this.f101266b;
        }

        /* JADX INFO: renamed from: n */
        public final void m97054n() {
            this.f101272h = m97048h(this.f101266b, this.f101268d, this.f101269e, this.f101270f, this.f101271g, this.f101267c);
        }

        /* JADX INFO: renamed from: o */
        public final void m97055o(long j10, long j11) {
            this.f101269e = j10;
            this.f101271g = j11;
            m97054n();
        }

        /* JADX INFO: renamed from: p */
        public final void m97056p(long j10, long j11) {
            this.f101268d = j10;
            this.f101270f = j11;
            m97054n();
        }
    }

    /* JADX INFO: renamed from: yb.a$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        long mo802a(long j10);
    }

    /* JADX INFO: renamed from: yb.a$e */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f101273d = new e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a */
        public final int f101274a;

        /* JADX INFO: renamed from: b */
        public final long f101275b;

        /* JADX INFO: renamed from: c */
        public final long f101276c;

        public e(int i10, long j10, long j11) {
            this.f101274a = i10;
            this.f101275b = j10;
            this.f101276c = j11;
        }

        /* JADX INFO: renamed from: d */
        public static e m97060d(long j10, long j11) {
            return new e(-1, j10, j11);
        }

        /* JADX INFO: renamed from: e */
        public static e m97061e(long j10) {
            return new e(0, -9223372036854775807L, j10);
        }

        /* JADX INFO: renamed from: f */
        public static e m97062f(long j10, long j11) {
            return new e(-2, j10, j11);
        }
    }

    /* JADX INFO: renamed from: yb.a$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        default void mo74721a() {
        }

        /* JADX INFO: renamed from: b */
        e mo803b(InterfaceC20590i interfaceC20590i, long j10) throws IOException;
    }

    public AbstractC20580a(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.f101255b = fVar;
        this.f101257d = i10;
        this.f101254a = new a(dVar, j10, j11, j12, j13, j14, j15);
    }

    /* JADX INFO: renamed from: a */
    public c m97026a(long j10) {
        return new c(j10, this.f101254a.m97040k(j10), this.f101254a.f101260c, this.f101254a.f101261d, this.f101254a.f101262e, this.f101254a.f101263f, this.f101254a.f101264g);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC20604w m97027b() {
        return this.f101254a;
    }

    /* JADX INFO: renamed from: c */
    public int m97028c(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        while (true) {
            c cVar = (c) C15678a.m80396h(this.f101256c);
            long jM97050j = cVar.m97050j();
            long jM97049i = cVar.m97049i();
            long jM97051k = cVar.m97051k();
            if (jM97049i - jM97050j <= this.f101257d) {
                m97030e(false, jM97050j);
                return m97032g(interfaceC20590i, jM97050j, c20603v);
            }
            if (!m97034i(interfaceC20590i, jM97051k)) {
                return m97032g(interfaceC20590i, jM97051k, c20603v);
            }
            interfaceC20590i.mo97090d();
            e eVarMo803b = this.f101255b.mo803b(interfaceC20590i, cVar.m97053m());
            int i10 = eVarMo803b.f101274a;
            if (i10 == -3) {
                m97030e(false, jM97051k);
                return m97032g(interfaceC20590i, jM97051k, c20603v);
            }
            if (i10 == -2) {
                cVar.m97056p(eVarMo803b.f101275b, eVarMo803b.f101276c);
            } else {
                if (i10 != -1) {
                    if (i10 != 0) {
                        C18248r0.m88772a("Invalid case");
                        return 0;
                    }
                    m97034i(interfaceC20590i, eVarMo803b.f101276c);
                    m97030e(true, eVarMo803b.f101276c);
                    return m97032g(interfaceC20590i, eVarMo803b.f101276c, c20603v);
                }
                cVar.m97055o(eVarMo803b.f101275b, eVarMo803b.f101276c);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m97029d() {
        return this.f101256c != null;
    }

    /* JADX INFO: renamed from: e */
    public final void m97030e(boolean z10, long j10) {
        this.f101256c = null;
        this.f101255b.mo74721a();
        m97031f(z10, j10);
    }

    /* JADX INFO: renamed from: f */
    public void m97031f(boolean z10, long j10) {
    }

    /* JADX INFO: renamed from: g */
    public final int m97032g(InterfaceC20590i interfaceC20590i, long j10, C20603v c20603v) {
        if (j10 == interfaceC20590i.getPosition()) {
            return 0;
        }
        c20603v.f101369a = j10;
        return 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m97033h(long j10) {
        c cVar = this.f101256c;
        if (cVar == null || cVar.m97052l() != j10) {
            this.f101256c = m97026a(j10);
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m97034i(InterfaceC20590i interfaceC20590i, long j10) throws IOException {
        long position = j10 - interfaceC20590i.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        interfaceC20590i.mo97094i((int) position);
        return true;
    }
}
