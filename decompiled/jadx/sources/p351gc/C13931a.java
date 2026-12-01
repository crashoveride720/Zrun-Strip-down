package p351gc;

import com.baidu.p055ar.C2923a0;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15703m0;
import p614rp.C18221f;
import p754yb.C20592k;
import p754yb.C20605x;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: gc.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C13931a implements InterfaceC13937g {

    /* JADX INFO: renamed from: a */
    public final C13936f f77271a;

    /* JADX INFO: renamed from: b */
    public final long f77272b;

    /* JADX INFO: renamed from: c */
    public final long f77273c;

    /* JADX INFO: renamed from: d */
    public final AbstractC13939i f77274d;

    /* JADX INFO: renamed from: e */
    public int f77275e;

    /* JADX INFO: renamed from: f */
    public long f77276f;

    /* JADX INFO: renamed from: g */
    public long f77277g;

    /* JADX INFO: renamed from: h */
    public long f77278h;

    /* JADX INFO: renamed from: i */
    public long f77279i;

    /* JADX INFO: renamed from: j */
    public long f77280j;

    /* JADX INFO: renamed from: k */
    public long f77281k;

    /* JADX INFO: renamed from: l */
    public long f77282l;

    /* JADX INFO: renamed from: gc.a$b */
    public final class b implements InterfaceC20604w {
        public b() {
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: b */
        public InterfaceC20604w.a mo9217b(long j10) {
            return new InterfaceC20604w.a(new C20605x(j10, C15703m0.m80648q((C13931a.this.f77272b + ((C13931a.this.f77274d.m73747c(j10) * (C13931a.this.f77273c - C13931a.this.f77272b)) / C13931a.this.f77276f)) - 30000, C13931a.this.f77272b, C13931a.this.f77273c - 1)));
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: d */
        public boolean mo9218d() {
            return true;
        }

        @Override // p754yb.InterfaceC20604w
        /* JADX INFO: renamed from: f */
        public long mo9219f() {
            return C13931a.this.f77274d.m73746b(C13931a.this.f77276f);
        }
    }

    public C13931a(AbstractC13939i abstractC13939i, long j10, long j11, long j12, long j13, boolean z10) {
        C15678a.m80389a(j10 >= 0 && j11 > j10);
        this.f77274d = abstractC13939i;
        this.f77272b = j10;
        this.f77273c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f77276f = j13;
            this.f77275e = 4;
        } else {
            this.f77275e = 0;
        }
        this.f77271a = new C13936f();
    }

    @Override // p351gc.InterfaceC13937g
    /* JADX INFO: renamed from: a */
    public long mo73715a(InterfaceC20590i interfaceC20590i) throws IOException {
        int i10 = this.f77275e;
        if (i10 == 0) {
            long position = interfaceC20590i.getPosition();
            this.f77277g = position;
            this.f77275e = 1;
            long j10 = this.f77273c - 65307;
            if (j10 > position) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long jM73719i = m73719i(interfaceC20590i);
                if (jM73719i != -1) {
                    return jM73719i;
                }
                this.f77275e = 3;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return -1L;
                }
                C11759a0.m64510a();
                return 0L;
            }
            m73721k(interfaceC20590i);
            this.f77275e = 4;
            return -(this.f77281k + 2);
        }
        this.f77276f = m73720j(interfaceC20590i);
        this.f77275e = 4;
        return this.f77277g;
    }

    @Override // p351gc.InterfaceC13937g
    /* JADX INFO: renamed from: c */
    public void mo73717c(long j10) {
        this.f77278h = C15703m0.m80648q(j10, 0L, this.f77276f - 1);
        this.f77275e = 2;
        this.f77279i = this.f77272b;
        this.f77280j = this.f77273c;
        this.f77281k = 0L;
        this.f77282l = this.f77276f;
    }

    @Override // p351gc.InterfaceC13937g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b mo73716b() {
        if (this.f77276f != 0) {
            return new b();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final long m73719i(InterfaceC20590i interfaceC20590i) throws IOException {
        if (this.f77279i == this.f77280j) {
            return -1L;
        }
        long position = interfaceC20590i.getPosition();
        if (!this.f77271a.m73741d(interfaceC20590i, this.f77280j)) {
            long j10 = this.f77279i;
            if (j10 != position) {
                return j10;
            }
            C2923a0.m12816a("No ogg page can be found.");
            return 0L;
        }
        this.f77271a.m73738a(interfaceC20590i, false);
        interfaceC20590i.mo97090d();
        long j11 = this.f77278h;
        C13936f c13936f = this.f77271a;
        long j12 = c13936f.f77301c;
        long j13 = j11 - j12;
        int i10 = c13936f.f77306h + c13936f.f77307i;
        if (0 <= j13 && j13 < 72000) {
            return -1L;
        }
        if (j13 < 0) {
            this.f77280j = position;
            this.f77282l = j12;
        } else {
            this.f77279i = interfaceC20590i.getPosition() + ((long) i10);
            this.f77281k = this.f77271a.f77301c;
        }
        long j14 = this.f77280j;
        long j15 = this.f77279i;
        if (j14 - j15 < 100000) {
            this.f77280j = j15;
            return j15;
        }
        long position2 = interfaceC20590i.getPosition() - (((long) i10) * (j13 <= 0 ? 2L : 1L));
        long j16 = this.f77280j;
        long j17 = this.f77279i;
        return C15703m0.m80648q(position2 + ((j13 * (j16 - j17)) / (this.f77282l - this.f77281k)), j17, j16 - 1);
    }

    /* JADX INFO: renamed from: j */
    public long m73720j(InterfaceC20590i interfaceC20590i) throws IOException {
        this.f77271a.m73739b();
        if (!this.f77271a.m73740c(interfaceC20590i)) {
            C18221f.m88573a();
            return 0L;
        }
        this.f77271a.m73738a(interfaceC20590i, false);
        C13936f c13936f = this.f77271a;
        interfaceC20590i.mo97094i(c13936f.f77306h + c13936f.f77307i);
        long j10 = this.f77271a.f77301c;
        while (true) {
            C13936f c13936f2 = this.f77271a;
            if ((c13936f2.f77300b & 4) == 4 || !c13936f2.m73740c(interfaceC20590i) || interfaceC20590i.getPosition() >= this.f77273c || !this.f77271a.m73738a(interfaceC20590i, true)) {
                break;
            }
            C13936f c13936f3 = this.f77271a;
            if (!C20592k.m97112e(interfaceC20590i, c13936f3.f77306h + c13936f3.f77307i)) {
                break;
            }
            j10 = this.f77271a.f77301c;
        }
        return j10;
    }

    /* JADX INFO: renamed from: k */
    public final void m73721k(InterfaceC20590i interfaceC20590i) throws IOException {
        while (true) {
            this.f77271a.m73740c(interfaceC20590i);
            this.f77271a.m73738a(interfaceC20590i, false);
            C13936f c13936f = this.f77271a;
            if (c13936f.f77301c > this.f77278h) {
                interfaceC20590i.mo97090d();
                return;
            } else {
                interfaceC20590i.mo97094i(c13936f.f77306h + c13936f.f77307i);
                this.f77279i = interfaceC20590i.getPosition();
                this.f77281k = this.f77271a.f77301c;
            }
        }
    }
}
