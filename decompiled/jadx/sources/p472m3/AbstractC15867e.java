package p472m3;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import p614rp.C18248r0;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: m3.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC15867e {

    /* JADX INFO: renamed from: a */
    public final a f84201a;

    /* JADX INFO: renamed from: b */
    public final f f84202b;

    /* JADX INFO: renamed from: c */
    public c f84203c;

    /* JADX INFO: renamed from: d */
    public final int f84204d;

    /* JADX INFO: renamed from: m3.e$a */
    public static class a implements InterfaceC15878j0 {

        /* JADX INFO: renamed from: a */
        public final d f84205a;

        /* JADX INFO: renamed from: b */
        public final long f84206b;

        /* JADX INFO: renamed from: c */
        public final long f84207c;

        /* JADX INFO: renamed from: d */
        public final long f84208d;

        /* JADX INFO: renamed from: e */
        public final long f84209e;

        /* JADX INFO: renamed from: f */
        public final long f84210f;

        /* JADX INFO: renamed from: g */
        public final long f84211g;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f84205a = dVar;
            this.f84206b = j10;
            this.f84207c = j11;
            this.f84208d = j12;
            this.f84209e = j13;
            this.f84210f = j14;
            this.f84211g = j15;
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: b */
        public InterfaceC15878j0.a mo72628b(long j10) {
            return new InterfaceC15878j0.a(new C15880k0(j10, c.m81161h(this.f84205a.mo81153a(j10), this.f84207c, this.f84208d, this.f84209e, this.f84210f, this.f84211g)));
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: d */
        public boolean mo72629d() {
            return true;
        }

        @Override // p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: f */
        public long mo72506f() {
            return this.f84206b;
        }

        /* JADX INFO: renamed from: l */
        public long m81152l(long j10) {
            return this.f84205a.mo81153a(j10);
        }
    }

    /* JADX INFO: renamed from: m3.e$b */
    public static final class b implements d {
        @Override // p472m3.AbstractC15867e.d
        /* JADX INFO: renamed from: a */
        public long mo81153a(long j10) {
            return j10;
        }
    }

    /* JADX INFO: renamed from: m3.e$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final long f84212a;

        /* JADX INFO: renamed from: b */
        public final long f84213b;

        /* JADX INFO: renamed from: c */
        public final long f84214c;

        /* JADX INFO: renamed from: d */
        public long f84215d;

        /* JADX INFO: renamed from: e */
        public long f84216e;

        /* JADX INFO: renamed from: f */
        public long f84217f;

        /* JADX INFO: renamed from: g */
        public long f84218g;

        /* JADX INFO: renamed from: h */
        public long f84219h;

        public c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f84212a = j10;
            this.f84213b = j11;
            this.f84215d = j12;
            this.f84216e = j13;
            this.f84217f = j14;
            this.f84218g = j15;
            this.f84214c = j16;
            this.f84219h = m81161h(j11, j12, j13, j14, j15, j16);
        }

        /* JADX INFO: renamed from: h */
        public static long m81161h(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return C18643w0.m90438o(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }

        /* JADX INFO: renamed from: i */
        public final long m81162i() {
            return this.f84218g;
        }

        /* JADX INFO: renamed from: j */
        public final long m81163j() {
            return this.f84217f;
        }

        /* JADX INFO: renamed from: k */
        public final long m81164k() {
            return this.f84219h;
        }

        /* JADX INFO: renamed from: l */
        public final long m81165l() {
            return this.f84212a;
        }

        /* JADX INFO: renamed from: m */
        public final long m81166m() {
            return this.f84213b;
        }

        /* JADX INFO: renamed from: n */
        public final void m81167n() {
            this.f84219h = m81161h(this.f84213b, this.f84215d, this.f84216e, this.f84217f, this.f84218g, this.f84214c);
        }

        /* JADX INFO: renamed from: o */
        public final void m81168o(long j10, long j11) {
            this.f84216e = j10;
            this.f84218g = j11;
            m81167n();
        }

        /* JADX INFO: renamed from: p */
        public final void m81169p(long j10, long j11) {
            this.f84215d = j10;
            this.f84217f = j11;
            m81167n();
        }
    }

    /* JADX INFO: renamed from: m3.e$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        long mo81153a(long j10);
    }

    /* JADX INFO: renamed from: m3.e$e */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f84220d = new e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a */
        public final int f84221a;

        /* JADX INFO: renamed from: b */
        public final long f84222b;

        /* JADX INFO: renamed from: c */
        public final long f84223c;

        public e(int i10, long j10, long j11) {
            this.f84221a = i10;
            this.f84222b = j10;
            this.f84223c = j11;
        }

        /* JADX INFO: renamed from: d */
        public static e m81173d(long j10, long j11) {
            return new e(-1, j10, j11);
        }

        /* JADX INFO: renamed from: e */
        public static e m81174e(long j10) {
            return new e(0, -9223372036854775807L, j10);
        }

        /* JADX INFO: renamed from: f */
        public static e m81175f(long j10, long j11) {
            return new e(-2, j10, j11);
        }
    }

    /* JADX INFO: renamed from: m3.e$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        default void mo81176a() {
        }

        /* JADX INFO: renamed from: b */
        e mo81177b(InterfaceC15891q interfaceC15891q, long j10) throws IOException;
    }

    public AbstractC15867e(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.f84202b = fVar;
        this.f84204d = i10;
        this.f84201a = new a(dVar, j10, j11, j12, j13, j14, j15);
    }

    /* JADX INFO: renamed from: a */
    public c m81138a(long j10) {
        return new c(j10, this.f84201a.m81152l(j10), this.f84201a.f84207c, this.f84201a.f84208d, this.f84201a.f84209e, this.f84201a.f84210f, this.f84201a.f84211g);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC15878j0 m81139b() {
        return this.f84201a;
    }

    /* JADX INFO: renamed from: c */
    public int m81140c(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        while (true) {
            c cVar = (c) C18598a.m90020i(this.f84203c);
            long jM81163j = cVar.m81163j();
            long jM81162i = cVar.m81162i();
            long jM81164k = cVar.m81164k();
            if (jM81162i - jM81163j <= this.f84204d) {
                m81142e(false, jM81163j);
                return m81144g(interfaceC15891q, jM81163j, c15876i0);
            }
            if (!m81146i(interfaceC15891q, jM81164k)) {
                return m81144g(interfaceC15891q, jM81164k, c15876i0);
            }
            interfaceC15891q.mo81219d();
            e eVarMo81177b = this.f84202b.mo81177b(interfaceC15891q, cVar.m81166m());
            int i10 = eVarMo81177b.f84221a;
            if (i10 == -3) {
                m81142e(false, jM81164k);
                return m81144g(interfaceC15891q, jM81164k, c15876i0);
            }
            if (i10 == -2) {
                cVar.m81169p(eVarMo81177b.f84222b, eVarMo81177b.f84223c);
            } else {
                if (i10 != -1) {
                    if (i10 != 0) {
                        C18248r0.m88772a("Invalid case");
                        return 0;
                    }
                    m81146i(interfaceC15891q, eVarMo81177b.f84223c);
                    m81142e(true, eVarMo81177b.f84223c);
                    return m81144g(interfaceC15891q, eVarMo81177b.f84223c, c15876i0);
                }
                cVar.m81168o(eVarMo81177b.f84222b, eVarMo81177b.f84223c);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m81141d() {
        return this.f84203c != null;
    }

    /* JADX INFO: renamed from: e */
    public final void m81142e(boolean z10, long j10) {
        this.f84203c = null;
        this.f84202b.mo81176a();
        m81143f(z10, j10);
    }

    /* JADX INFO: renamed from: f */
    public void m81143f(boolean z10, long j10) {
    }

    /* JADX INFO: renamed from: g */
    public final int m81144g(InterfaceC15891q interfaceC15891q, long j10, C15876i0 c15876i0) {
        if (j10 == interfaceC15891q.getPosition()) {
            return 0;
        }
        c15876i0.f84255a = j10;
        return 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m81145h(long j10) {
        c cVar = this.f84203c;
        if (cVar == null || cVar.m81165l() != j10) {
            this.f84203c = m81138a(j10);
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m81146i(InterfaceC15891q interfaceC15891q, long j10) throws IOException {
        long position = j10 - interfaceC15891q.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        interfaceC15891q.mo81224i((int) position);
        return true;
    }
}
