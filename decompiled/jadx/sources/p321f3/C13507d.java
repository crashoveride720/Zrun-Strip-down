package p321f3;

import androidx.media3.common.C1072a;
import java.io.IOException;
import p359h3.InterfaceC14142y;
import p567q2.C17549a0;
import p631t2.C18598a;
import p631t2.C18643w0;
import p692w2.C19652f;
import p745y2.C20397c4;
import p745y2.C20507v2;
import p745y2.C20522y2;

/* JADX INFO: renamed from: f3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C13507d implements InterfaceC13502b0, InterfaceC13502b0.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13502b0 f75597a;

    /* JADX INFO: renamed from: b */
    public InterfaceC13502b0.a f75598b;

    /* JADX INFO: renamed from: c */
    public a[] f75599c = new a[0];

    /* JADX INFO: renamed from: d */
    public long f75600d;

    /* JADX INFO: renamed from: e */
    public long f75601e;

    /* JADX INFO: renamed from: f */
    public long f75602f;

    /* JADX INFO: renamed from: g */
    public C13510e.d f75603g;

    /* JADX INFO: renamed from: f3.d$a */
    public final class a implements InterfaceC13561z0 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13561z0 f75604a;

        /* JADX INFO: renamed from: b */
        public boolean f75605b;

        public a(InterfaceC13561z0 interfaceC13561z0) {
            this.f75604a = interfaceC13561z0;
        }

        /* JADX INFO: renamed from: a */
        public void m72310a() {
            this.f75605b = false;
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: c */
        public boolean mo72311c() {
            return !C13507d.this.m72306q() && this.f75604a.mo72311c();
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: d */
        public void mo72312d() throws IOException {
            this.f75604a.mo72312d();
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: e */
        public int mo72313e(long j10) {
            if (C13507d.this.m72306q()) {
                return -3;
            }
            return this.f75604a.mo72313e(j10);
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: f */
        public int mo72314f(C20507v2 c20507v2, C19652f c19652f, int i10) {
            if (C13507d.this.m72306q()) {
                return -3;
            }
            if (this.f75605b) {
                c19652f.m94049r(4);
                return -4;
            }
            long jMo72253c = C13507d.this.mo72253c();
            int iMo72314f = this.f75604a.mo72314f(c20507v2, c19652f, i10);
            if (iMo72314f == -5) {
                C1072a c1072a = (C1072a) C18598a.m90016e(c20507v2.f101089b);
                int i11 = c1072a.f4682J;
                if (i11 != 0 || c1072a.f4683K != 0) {
                    C13507d c13507d = C13507d.this;
                    if (c13507d.f75601e != 0) {
                        i11 = 0;
                    }
                    c20507v2.f101089b = c1072a.m5405b().m5468d0(i11).m5469e0(c13507d.f75602f == Long.MIN_VALUE ? c1072a.f4683K : 0).m5454P();
                }
                return -5;
            }
            long j10 = C13507d.this.f75602f;
            if (j10 == Long.MIN_VALUE || ((iMo72314f != -4 || c19652f.f98247f < j10) && !(iMo72314f == -3 && jMo72253c == Long.MIN_VALUE && !c19652f.f98246e))) {
                return iMo72314f;
            }
            c19652f.mo9047f();
            c19652f.m94049r(4);
            this.f75605b = true;
            return -4;
        }
    }

    public C13507d(InterfaceC13502b0 interfaceC13502b0, boolean z10, long j10, long j11) {
        this.f75597a = interfaceC13502b0;
        this.f75600d = z10 ? j10 : -9223372036854775807L;
        this.f75601e = j10;
        this.f75602f = j11;
    }

    /* JADX INFO: renamed from: n */
    public static long m72303n(long j10, long j11, long j12) {
        long jMax = Math.max(j10, j11);
        return j12 != Long.MIN_VALUE ? Math.min(jMax, j12) : jMax;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m72304t(long j10, long j11, InterfaceC14142y[] interfaceC14142yArr) {
        if (j10 < j11) {
            return true;
        }
        if (j10 != 0) {
            for (InterfaceC14142y interfaceC14142y : interfaceC14142yArr) {
                if (interfaceC14142y != null) {
                    C1072a c1072aMo72416k = interfaceC14142y.mo72416k();
                    if (!C17549a0.m85612a(c1072aMo72416k.f4704o, c1072aMo72416k.f4700k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: a */
    public long mo72251a() {
        long jMo72251a = this.f75597a.mo72251a();
        if (jMo72251a != Long.MIN_VALUE) {
            long j10 = this.f75602f;
            if (j10 == Long.MIN_VALUE || jMo72251a < j10) {
                return jMo72251a;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: b */
    public boolean mo72252b() {
        return this.f75597a.mo72252b();
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: c */
    public long mo72253c() {
        long jMo72253c = this.f75597a.mo72253c();
        if (jMo72253c != Long.MIN_VALUE) {
            long j10 = this.f75602f;
            if (j10 == Long.MIN_VALUE || jMo72253c < j10) {
                return jMo72253c;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: d */
    public void mo72254d(long j10) {
        this.f75597a.mo72254d(j10);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: e */
    public long mo72257e(long j10) {
        this.f75600d = -9223372036854775807L;
        for (a aVar : this.f75599c) {
            if (aVar != null) {
                aVar.m72310a();
            }
        }
        return m72303n(this.f75597a.mo72257e(j10), this.f75601e, this.f75602f);
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: f */
    public boolean mo72255f(C20522y2 c20522y2) {
        return this.f75597a.mo72255f(c20522y2);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: g */
    public long mo72258g() {
        if (m72306q()) {
            long j10 = this.f75600d;
            this.f75600d = -9223372036854775807L;
            long jMo72258g = mo72258g();
            return jMo72258g != -9223372036854775807L ? jMo72258g : j10;
        }
        long jMo72258g2 = this.f75597a.mo72258g();
        if (jMo72258g2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return m72303n(jMo72258g2, this.f75601e, this.f75602f);
    }

    @Override // p321f3.InterfaceC13502b0.a
    /* JADX INFO: renamed from: h */
    public void mo72265h(InterfaceC13502b0 interfaceC13502b0) {
        if (this.f75603g != null) {
            return;
        }
        ((InterfaceC13502b0.a) C18598a.m90016e(this.f75598b)).mo72265h(this);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: i */
    public void mo72259i() throws IOException {
        C13510e.d dVar = this.f75603g;
        if (dVar != null) {
            throw dVar;
        }
        this.f75597a.mo72259i();
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: k */
    public C13527j1 mo72260k() {
        return this.f75597a.mo72260k();
    }

    /* JADX INFO: renamed from: l */
    public final C20397c4 m72305l(long j10, C20397c4 c20397c4) {
        long jM90438o = C18643w0.m90438o(c20397c4.f100597a, 0L, j10 - this.f75601e);
        long j11 = c20397c4.f100598b;
        long j12 = this.f75602f;
        long jM90438o2 = C18643w0.m90438o(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        return (jM90438o == c20397c4.f100597a && jM90438o2 == c20397c4.f100598b) ? c20397c4 : new C20397c4(jM90438o, jM90438o2);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: m */
    public void mo72261m(long j10, boolean z10) {
        this.f75597a.mo72261m(j10, z10);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: o */
    public long mo72262o(long j10, C20397c4 c20397c4) {
        long j11 = this.f75601e;
        if (j10 == j11) {
            return j11;
        }
        return this.f75597a.mo72262o(j10, m72305l(j10, c20397c4));
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: p */
    public long mo72263p(InterfaceC14142y[] interfaceC14142yArr, boolean[] zArr, InterfaceC13561z0[] interfaceC13561z0Arr, boolean[] zArr2, long j10) {
        this.f75599c = new a[interfaceC13561z0Arr.length];
        InterfaceC13561z0[] interfaceC13561z0Arr2 = new InterfaceC13561z0[interfaceC13561z0Arr.length];
        int i10 = 0;
        while (true) {
            InterfaceC13561z0 interfaceC13561z0 = null;
            if (i10 >= interfaceC13561z0Arr.length) {
                break;
            }
            a[] aVarArr = this.f75599c;
            a aVar = (a) interfaceC13561z0Arr[i10];
            aVarArr[i10] = aVar;
            if (aVar != null) {
                interfaceC13561z0 = aVar.f75604a;
            }
            interfaceC13561z0Arr2[i10] = interfaceC13561z0;
            i10++;
        }
        long jMo72263p = this.f75597a.mo72263p(interfaceC14142yArr, zArr, interfaceC13561z0Arr2, zArr2, j10);
        long jM72303n = m72303n(jMo72263p, j10, this.f75602f);
        this.f75600d = (m72306q() && m72304t(jMo72263p, j10, interfaceC14142yArr)) ? jM72303n : -9223372036854775807L;
        for (int i11 = 0; i11 < interfaceC13561z0Arr.length; i11++) {
            InterfaceC13561z0 interfaceC13561z1 = interfaceC13561z0Arr2[i11];
            a[] aVarArr2 = this.f75599c;
            if (interfaceC13561z1 == null) {
                aVarArr2[i11] = null;
            } else {
                a aVar2 = aVarArr2[i11];
                if (aVar2 == null || aVar2.f75604a != interfaceC13561z1) {
                    aVarArr2[i11] = new a(interfaceC13561z1);
                }
            }
            interfaceC13561z0Arr[i11] = this.f75599c[i11];
        }
        return jM72303n;
    }

    /* JADX INFO: renamed from: q */
    public boolean m72306q() {
        return this.f75600d != -9223372036854775807L;
    }

    @Override // p321f3.InterfaceC13500a1.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void mo72256j(InterfaceC13502b0 interfaceC13502b0) {
        ((InterfaceC13502b0.a) C18598a.m90016e(this.f75598b)).mo72256j(this);
    }

    /* JADX INFO: renamed from: s */
    public void m72308s(C13510e.d dVar) {
        this.f75603g = dVar;
    }

    /* JADX INFO: renamed from: u */
    public void m72309u(long j10, long j11) {
        this.f75601e = j10;
        this.f75602f = j11;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: v */
    public void mo72264v(InterfaceC13502b0.a aVar, long j10) {
        this.f75598b = aVar;
        this.f75597a.mo72264v(this, j10);
    }
}
