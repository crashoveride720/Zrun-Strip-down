package p619s3;

import androidx.recyclerview.widget.C1167l;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import p472m3.C15868e0;
import p472m3.C15876i0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p631t2.C18598a;
import p631t2.C18615i0;

/* JADX INFO: renamed from: s3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C18350c implements InterfaceC15889p {

    /* JADX INFO: renamed from: q */
    public static final InterfaceC15898u f93677q = new InterfaceC15898u() { // from class: s3.b
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C18350c.m89040b();
        }
    };

    /* JADX INFO: renamed from: f */
    public InterfaceC15893r f93683f;

    /* JADX INFO: renamed from: h */
    public boolean f93685h;

    /* JADX INFO: renamed from: i */
    public long f93686i;

    /* JADX INFO: renamed from: j */
    public int f93687j;

    /* JADX INFO: renamed from: k */
    public int f93688k;

    /* JADX INFO: renamed from: l */
    public int f93689l;

    /* JADX INFO: renamed from: m */
    public long f93690m;

    /* JADX INFO: renamed from: n */
    public boolean f93691n;

    /* JADX INFO: renamed from: o */
    public C18348a f93692o;

    /* JADX INFO: renamed from: p */
    public C18353f f93693p;

    /* JADX INFO: renamed from: a */
    public final C18615i0 f93678a = new C18615i0(4);

    /* JADX INFO: renamed from: b */
    public final C18615i0 f93679b = new C18615i0(9);

    /* JADX INFO: renamed from: c */
    public final C18615i0 f93680c = new C18615i0(11);

    /* JADX INFO: renamed from: d */
    public final C18615i0 f93681d = new C18615i0();

    /* JADX INFO: renamed from: e */
    public final C18351d f93682e = new C18351d();

    /* JADX INFO: renamed from: g */
    public int f93684g = 1;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m89040b() {
        return new InterfaceC15889p[]{new C18350c()};
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        if (j10 == 0) {
            this.f93684g = 1;
            this.f93685h = false;
        } else {
            this.f93684g = 3;
        }
        this.f93687j = 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m89041c() {
        if (this.f93691n) {
            return;
        }
        this.f93683f.mo72505u(new InterfaceC15878j0.b(-9223372036854775807L));
        this.f93691n = true;
    }

    /* JADX INFO: renamed from: d */
    public final long m89042d() {
        if (this.f93685h) {
            return this.f93686i + this.f93690m;
        }
        if (this.f93682e.m89057d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f93690m;
    }

    /* JADX INFO: renamed from: e */
    public final C18615i0 m89043e(InterfaceC15891q interfaceC15891q) throws IOException {
        int i10 = this.f93689l;
        int iM90113b = this.f93681d.m90113b();
        C18615i0 c18615i0 = this.f93681d;
        if (i10 > iM90113b) {
            c18615i0.m90109Y(new byte[Math.max(c18615i0.m90113b() * 2, this.f93689l)], 0);
        } else {
            c18615i0.m90112a0(0);
        }
        this.f93681d.m90110Z(this.f93689l);
        interfaceC15891q.readFully(this.f93681d.m90119f(), 0, this.f93689l);
        return this.f93681d;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m89044f(InterfaceC15891q interfaceC15891q) throws IOException {
        if (!interfaceC15891q.mo81220e(this.f93679b.m90119f(), 0, 9, true)) {
            return false;
        }
        this.f93679b.m90112a0(0);
        this.f93679b.m90114b0(4);
        int iM90096L = this.f93679b.m90096L();
        boolean z10 = (iM90096L & 4) != 0;
        boolean z11 = (iM90096L & 1) != 0;
        if (z10 && this.f93692o == null) {
            this.f93692o = new C18348a(this.f93683f.mo72503l(8, 1));
        }
        if (z11 && this.f93693p == null) {
            this.f93693p = new C18353f(this.f93683f.mo72503l(9, 2));
        }
        this.f93683f.mo72500j();
        this.f93687j = this.f93679b.m90132u() - 5;
        this.f93684g = 2;
        return true;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f93683f = interfaceC15893r;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX INFO: renamed from: h */
    public final boolean m89045h(InterfaceC15891q interfaceC15891q) throws IOException {
        boolean zM89060a;
        boolean z10;
        long j10;
        long jM89042d = m89042d();
        int i10 = this.f93688k;
        if (i10 == 8 && this.f93692o != null) {
            m89041c();
            zM89060a = this.f93692o.m89060a(m89043e(interfaceC15891q), jM89042d);
        } else {
            if (i10 != 9 || this.f93693p == null) {
                if (i10 != 18 || this.f93691n) {
                    interfaceC15891q.mo81224i(this.f93689l);
                    zM89060a = false;
                    z10 = false;
                } else {
                    zM89060a = this.f93682e.m89060a(m89043e(interfaceC15891q), jM89042d);
                    long jM89057d = this.f93682e.m89057d();
                    if (jM89057d != -9223372036854775807L) {
                        this.f93683f.mo72505u(new C15868e0(this.f93682e.m89058e(), this.f93682e.m89059f(), jM89057d));
                        this.f93691n = true;
                    }
                }
                if (!this.f93685h && zM89060a) {
                    this.f93685h = true;
                    if (this.f93682e.m89057d() == -9223372036854775807L) {
                        j10 = -this.f93690m;
                    } else {
                        j10 = 0;
                    }
                    this.f93686i = j10;
                }
                this.f93687j = 4;
                this.f93684g = 2;
                return z10;
            }
            m89041c();
            zM89060a = this.f93693p.m89060a(m89043e(interfaceC15891q), jM89042d);
        }
        z10 = true;
        if (!this.f93685h) {
            this.f93685h = true;
            if (this.f93682e.m89057d() == -9223372036854775807L) {
                j10 = -this.f93690m;
            } else {
                j10 = 0;
            }
            this.f93686i = j10;
        }
        this.f93687j = 4;
        this.f93684g = 2;
        return z10;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        interfaceC15891q.mo81226k(this.f93678a.m90119f(), 0, 3);
        this.f93678a.m90112a0(0);
        if (this.f93678a.m90099O() != 4607062) {
            return false;
        }
        interfaceC15891q.mo81226k(this.f93678a.m90119f(), 0, 2);
        this.f93678a.m90112a0(0);
        if ((this.f93678a.m90104T() & C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION) != 0) {
            return false;
        }
        interfaceC15891q.mo81226k(this.f93678a.m90119f(), 0, 4);
        this.f93678a.m90112a0(0);
        int iM90132u = this.f93678a.m90132u();
        interfaceC15891q.mo81219d();
        interfaceC15891q.mo81222g(iM90132u);
        interfaceC15891q.mo81226k(this.f93678a.m90119f(), 0, 4);
        this.f93678a.m90112a0(0);
        return this.f93678a.m90132u() == 0;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        C18598a.m90020i(this.f93683f);
        while (true) {
            int i10 = this.f93684g;
            if (i10 != 1) {
                if (i10 == 2) {
                    m89047n(interfaceC15891q);
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        C11759a0.m64510a();
                        return 0;
                    }
                    if (m89045h(interfaceC15891q)) {
                        return 0;
                    }
                } else if (!m89046m(interfaceC15891q)) {
                    return -1;
                }
            } else if (!m89044f(interfaceC15891q)) {
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m89046m(InterfaceC15891q interfaceC15891q) throws IOException {
        if (!interfaceC15891q.mo81220e(this.f93680c.m90119f(), 0, 11, true)) {
            return false;
        }
        this.f93680c.m90112a0(0);
        this.f93688k = this.f93680c.m90096L();
        this.f93689l = this.f93680c.m90099O();
        this.f93690m = this.f93680c.m90099O();
        this.f93690m = (((long) (this.f93680c.m90096L() << 24)) | this.f93690m) * 1000;
        this.f93680c.m90114b0(3);
        this.f93684g = 4;
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final void m89047n(InterfaceC15891q interfaceC15891q) throws IOException {
        interfaceC15891q.mo81224i(this.f93687j);
        this.f93687j = 0;
        this.f93684g = 3;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }
}
