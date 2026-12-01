package p032bc;

import androidx.recyclerview.widget.C1167l;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15681b0;
import p754yb.C20602u;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: bc.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C1580c implements InterfaceC20589h {

    /* JADX INFO: renamed from: q */
    public static final InterfaceC20594m f7216q = new InterfaceC20594m() { // from class: bc.b
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C1580c.m8242b();
        }
    };

    /* JADX INFO: renamed from: f */
    public InterfaceC20591j f7222f;

    /* JADX INFO: renamed from: h */
    public boolean f7224h;

    /* JADX INFO: renamed from: i */
    public long f7225i;

    /* JADX INFO: renamed from: j */
    public int f7226j;

    /* JADX INFO: renamed from: k */
    public int f7227k;

    /* JADX INFO: renamed from: l */
    public int f7228l;

    /* JADX INFO: renamed from: m */
    public long f7229m;

    /* JADX INFO: renamed from: n */
    public boolean f7230n;

    /* JADX INFO: renamed from: o */
    public C1578a f7231o;

    /* JADX INFO: renamed from: p */
    public C1583f f7232p;

    /* JADX INFO: renamed from: a */
    public final C15681b0 f7217a = new C15681b0(4);

    /* JADX INFO: renamed from: b */
    public final C15681b0 f7218b = new C15681b0(9);

    /* JADX INFO: renamed from: c */
    public final C15681b0 f7219c = new C15681b0(11);

    /* JADX INFO: renamed from: d */
    public final C15681b0 f7220d = new C15681b0();

    /* JADX INFO: renamed from: e */
    public final C1581d f7221e = new C1581d();

    /* JADX INFO: renamed from: g */
    public int f7223g = 1;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m8242b() {
        return new InterfaceC20589h[]{new C1580c()};
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        if (j10 == 0) {
            this.f7223g = 1;
            this.f7224h = false;
        } else {
            this.f7223g = 3;
        }
        this.f7226j = 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m8243c() {
        if (this.f7230n) {
            return;
        }
        this.f7222f.mo9216u(new InterfaceC20604w.b(-9223372036854775807L));
        this.f7230n = true;
    }

    /* JADX INFO: renamed from: d */
    public final long m8244d() {
        if (this.f7224h) {
            return this.f7225i + this.f7229m;
        }
        if (this.f7221e.m8259d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f7229m;
    }

    /* JADX INFO: renamed from: e */
    public final C15681b0 m8245e(InterfaceC20590i interfaceC20590i) throws IOException {
        int i10 = this.f7228l;
        int iM80437b = this.f7220d.m80437b();
        C15681b0 c15681b0 = this.f7220d;
        if (i10 > iM80437b) {
            c15681b0.m80432N(new byte[Math.max(c15681b0.m80437b() * 2, this.f7228l)], 0);
        } else {
            c15681b0.m80434P(0);
        }
        this.f7220d.m80433O(this.f7228l);
        interfaceC20590i.readFully(this.f7220d.m80439d(), 0, this.f7228l);
        return this.f7220d;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m8246f(InterfaceC20590i interfaceC20590i) throws IOException {
        if (!interfaceC20590i.mo97091e(this.f7218b.m80439d(), 0, 9, true)) {
            return false;
        }
        this.f7218b.m80434P(0);
        this.f7218b.m80435Q(4);
        int iM80422D = this.f7218b.m80422D();
        boolean z10 = (iM80422D & 4) != 0;
        boolean z11 = (iM80422D & 1) != 0;
        if (z10 && this.f7231o == null) {
            this.f7231o = new C1578a(this.f7222f.mo9215l(8, 1));
        }
        if (z11 && this.f7232p == null) {
            this.f7232p = new C1583f(this.f7222f.mo9215l(9, 2));
        }
        this.f7222f.mo9214j();
        this.f7226j = this.f7218b.m80449n() - 5;
        this.f7223g = 2;
        return true;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f7222f = interfaceC20591j;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        C15678a.m80396h(this.f7222f);
        while (true) {
            int i10 = this.f7223g;
            if (i10 != 1) {
                if (i10 == 2) {
                    m8249l(interfaceC20590i);
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        C11759a0.m64510a();
                        return 0;
                    }
                    if (m8247j(interfaceC20590i)) {
                        return 0;
                    }
                } else if (!m8248k(interfaceC20590i)) {
                    return -1;
                }
            } else if (!m8246f(interfaceC20590i)) {
                return -1;
            }
        }
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        interfaceC20590i.mo97096k(this.f7217a.m80439d(), 0, 3);
        this.f7217a.m80434P(0);
        if (this.f7217a.m80425G() != 4607062) {
            return false;
        }
        interfaceC20590i.mo97096k(this.f7217a.m80439d(), 0, 2);
        this.f7217a.m80434P(0);
        if ((this.f7217a.m80428J() & C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION) != 0) {
            return false;
        }
        interfaceC20590i.mo97096k(this.f7217a.m80439d(), 0, 4);
        this.f7217a.m80434P(0);
        int iM80449n = this.f7217a.m80449n();
        interfaceC20590i.mo97090d();
        interfaceC20590i.mo97092g(iM80449n);
        interfaceC20590i.mo97096k(this.f7217a.m80439d(), 0, 4);
        this.f7217a.m80434P(0);
        return this.f7217a.m80449n() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX INFO: renamed from: j */
    public final boolean m8247j(InterfaceC20590i interfaceC20590i) throws IOException {
        boolean zM8262a;
        boolean z10;
        long j10;
        long jM8244d = m8244d();
        int i10 = this.f7227k;
        if (i10 == 8 && this.f7231o != null) {
            m8243c();
            zM8262a = this.f7231o.m8262a(m8245e(interfaceC20590i), jM8244d);
        } else {
            if (i10 != 9 || this.f7232p == null) {
                if (i10 != 18 || this.f7230n) {
                    interfaceC20590i.mo97094i(this.f7228l);
                    zM8262a = false;
                    z10 = false;
                } else {
                    zM8262a = this.f7221e.m8262a(m8245e(interfaceC20590i), jM8244d);
                    long jM8259d = this.f7221e.m8259d();
                    if (jM8259d != -9223372036854775807L) {
                        this.f7222f.mo9216u(new C20602u(this.f7221e.m8260e(), this.f7221e.m8261f(), jM8259d));
                        this.f7230n = true;
                    }
                }
                if (!this.f7224h && zM8262a) {
                    this.f7224h = true;
                    if (this.f7221e.m8259d() == -9223372036854775807L) {
                        j10 = -this.f7229m;
                    } else {
                        j10 = 0;
                    }
                    this.f7225i = j10;
                }
                this.f7226j = 4;
                this.f7223g = 2;
                return z10;
            }
            m8243c();
            zM8262a = this.f7232p.m8262a(m8245e(interfaceC20590i), jM8244d);
        }
        z10 = true;
        if (!this.f7224h) {
            this.f7224h = true;
            if (this.f7221e.m8259d() == -9223372036854775807L) {
                j10 = -this.f7229m;
            } else {
                j10 = 0;
            }
            this.f7225i = j10;
        }
        this.f7226j = 4;
        this.f7223g = 2;
        return z10;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m8248k(InterfaceC20590i interfaceC20590i) throws IOException {
        if (!interfaceC20590i.mo97091e(this.f7219c.m80439d(), 0, 11, true)) {
            return false;
        }
        this.f7219c.m80434P(0);
        this.f7227k = this.f7219c.m80422D();
        this.f7228l = this.f7219c.m80425G();
        this.f7229m = this.f7219c.m80425G();
        this.f7229m = (((long) (this.f7219c.m80422D() << 24)) | this.f7229m) * 1000;
        this.f7219c.m80435Q(3);
        this.f7223g = 4;
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final void m8249l(InterfaceC20590i interfaceC20590i) throws IOException {
        interfaceC20590i.mo97094i(this.f7226j);
        this.f7226j = 0;
        this.f7223g = 3;
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }
}
