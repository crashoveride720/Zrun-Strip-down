package p368hc;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.qix.library.command.CommandCode;
import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p456ld.C15697j0;
import p640tb.C18798j2;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: hc.a0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14205a0 implements InterfaceC20589h {

    /* JADX INFO: renamed from: l */
    public static final InterfaceC20594m f78342l = new InterfaceC20594m() { // from class: hc.z
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C14205a0.m74698b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final C15697j0 f78343a;

    /* JADX INFO: renamed from: b */
    public final SparseArray<a> f78344b;

    /* JADX INFO: renamed from: c */
    public final C15681b0 f78345c;

    /* JADX INFO: renamed from: d */
    public final C14239y f78346d;

    /* JADX INFO: renamed from: e */
    public boolean f78347e;

    /* JADX INFO: renamed from: f */
    public boolean f78348f;

    /* JADX INFO: renamed from: g */
    public boolean f78349g;

    /* JADX INFO: renamed from: h */
    public long f78350h;

    /* JADX INFO: renamed from: i */
    public C14238x f78351i;

    /* JADX INFO: renamed from: j */
    public InterfaceC20591j f78352j;

    /* JADX INFO: renamed from: k */
    public boolean f78353k;

    /* JADX INFO: renamed from: hc.a0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC14227m f78354a;

        /* JADX INFO: renamed from: b */
        public final C15697j0 f78355b;

        /* JADX INFO: renamed from: c */
        public final C15679a0 f78356c = new C15679a0(new byte[64]);

        /* JADX INFO: renamed from: d */
        public boolean f78357d;

        /* JADX INFO: renamed from: e */
        public boolean f78358e;

        /* JADX INFO: renamed from: f */
        public boolean f78359f;

        /* JADX INFO: renamed from: g */
        public int f78360g;

        /* JADX INFO: renamed from: h */
        public long f78361h;

        public a(InterfaceC14227m interfaceC14227m, C15697j0 c15697j0) {
            this.f78354a = interfaceC14227m;
            this.f78355b = c15697j0;
        }

        /* JADX INFO: renamed from: a */
        public void m74700a(C15681b0 c15681b0) throws C18798j2 {
            c15681b0.m80445j(this.f78356c.f83766a, 0, 3);
            this.f78356c.m80413p(0);
            m74701b();
            c15681b0.m80445j(this.f78356c.f83766a, 0, this.f78360g);
            this.f78356c.m80413p(0);
            m74702c();
            this.f78354a.mo74710d(this.f78361h, 4);
            this.f78354a.mo74709c(c15681b0);
            this.f78354a.mo74711e();
        }

        /* JADX INFO: renamed from: b */
        public final void m74701b() {
            this.f78356c.m80415r(8);
            this.f78357d = this.f78356c.m80404g();
            this.f78358e = this.f78356c.m80404g();
            this.f78356c.m80415r(6);
            this.f78360g = this.f78356c.m80405h(8);
        }

        /* JADX INFO: renamed from: c */
        public final void m74702c() {
            this.f78361h = 0L;
            if (this.f78357d) {
                this.f78356c.m80415r(4);
                long jM80405h = ((long) this.f78356c.m80405h(3)) << 30;
                this.f78356c.m80415r(1);
                long jM80405h2 = jM80405h | ((long) (this.f78356c.m80405h(15) << 15));
                this.f78356c.m80415r(1);
                long jM80405h3 = jM80405h2 | ((long) this.f78356c.m80405h(15));
                this.f78356c.m80415r(1);
                if (!this.f78359f && this.f78358e) {
                    this.f78356c.m80415r(4);
                    long jM80405h4 = ((long) this.f78356c.m80405h(3)) << 30;
                    this.f78356c.m80415r(1);
                    long jM80405h5 = jM80405h4 | ((long) (this.f78356c.m80405h(15) << 15));
                    this.f78356c.m80415r(1);
                    long jM80405h6 = jM80405h5 | ((long) this.f78356c.m80405h(15));
                    this.f78356c.m80415r(1);
                    this.f78355b.m80554b(jM80405h6);
                    this.f78359f = true;
                }
                this.f78361h = this.f78355b.m80554b(jM80405h3);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m74703d() {
            this.f78359f = false;
            this.f78354a.mo74707a();
        }
    }

    public C14205a0(C15697j0 c15697j0) {
        this.f78343a = c15697j0;
        this.f78345c = new C15681b0(4096);
        this.f78344b = new SparseArray<>();
        this.f78346d = new C14239y();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m74698b() {
        return new InterfaceC20589h[]{new C14205a0()};
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        boolean z10 = this.f78343a.m80557e() == -9223372036854775807L;
        if (!z10) {
            long jM80555c = this.f78343a.m80555c();
            z10 = (jM80555c == -9223372036854775807L || jM80555c == 0 || jM80555c == j11) ? false : true;
        }
        if (z10) {
            this.f78343a.m80558g(j11);
        }
        C14238x c14238x = this.f78351i;
        if (c14238x != null) {
            c14238x.m97033h(j11);
        }
        for (int i10 = 0; i10 < this.f78344b.size(); i10++) {
            this.f78344b.valueAt(i10).m74703d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m74699c(long j10) {
        if (this.f78353k) {
            return;
        }
        this.f78353k = true;
        if (this.f78346d.m74874c() == -9223372036854775807L) {
            this.f78352j.mo9216u(new InterfaceC20604w.b(this.f78346d.m74874c()));
            return;
        }
        C14238x c14238x = new C14238x(this.f78346d.m74875d(), this.f78346d.m74874c(), j10);
        this.f78351i = c14238x;
        this.f78352j.mo9216u(c14238x.m97027b());
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f78352j = interfaceC20591j;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        InterfaceC14227m c14228n;
        C15678a.m80396h(this.f78352j);
        long length = interfaceC20590i.getLength();
        if (length != -1 && !this.f78346d.m74876e()) {
            return this.f78346d.m74878g(interfaceC20590i, c20603v);
        }
        m74699c(length);
        C14238x c14238x = this.f78351i;
        if (c14238x != null && c14238x.m97029d()) {
            return this.f78351i.m97028c(interfaceC20590i, c20603v);
        }
        interfaceC20590i.mo97090d();
        long jMo9212f = length != -1 ? length - interfaceC20590i.mo9212f() : -1L;
        if ((jMo9212f != -1 && jMo9212f < 4) || !interfaceC20590i.mo97089b(this.f78345c.m80439d(), 0, 4, true)) {
            return -1;
        }
        this.f78345c.m80434P(0);
        int iM80449n = this.f78345c.m80449n();
        if (iM80449n == 441) {
            return -1;
        }
        if (iM80449n == 442) {
            interfaceC20590i.mo97096k(this.f78345c.m80439d(), 0, 10);
            this.f78345c.m80434P(9);
            interfaceC20590i.mo97094i((this.f78345c.m80422D() & 7) + 14);
            return 0;
        }
        if (iM80449n == 443) {
            interfaceC20590i.mo97096k(this.f78345c.m80439d(), 0, 2);
            this.f78345c.m80434P(0);
            interfaceC20590i.mo97094i(this.f78345c.m80428J() + 6);
            return 0;
        }
        if (((iM80449n & (-256)) >> 8) != 1) {
            interfaceC20590i.mo97094i(1);
            return 0;
        }
        int i10 = iM80449n & 255;
        a aVar = this.f78344b.get(i10);
        if (!this.f78347e) {
            if (aVar == null) {
                if (i10 == 189) {
                    c14228n = new C14208c();
                    this.f78348f = true;
                    this.f78350h = interfaceC20590i.getPosition();
                } else if ((iM80449n & 224) == 192) {
                    c14228n = new C14234t();
                    this.f78348f = true;
                    this.f78350h = interfaceC20590i.getPosition();
                } else if ((iM80449n & 240) == 224) {
                    c14228n = new C14228n();
                    this.f78349g = true;
                    this.f78350h = interfaceC20590i.getPosition();
                } else {
                    c14228n = null;
                }
                if (c14228n != null) {
                    c14228n.mo74712f(this.f78352j, new InterfaceC14221i0.d(i10, 256));
                    aVar = new a(c14228n, this.f78343a);
                    this.f78344b.put(i10, aVar);
                }
            }
            if (interfaceC20590i.getPosition() > ((this.f78348f && this.f78349g) ? this.f78350h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f78347e = true;
                this.f78352j.mo9214j();
            }
        }
        interfaceC20590i.mo97096k(this.f78345c.m80439d(), 0, 2);
        this.f78345c.m80434P(0);
        int iM80428J = this.f78345c.m80428J() + 6;
        if (aVar == null) {
            interfaceC20590i.mo97094i(iM80428J);
        } else {
            this.f78345c.m80430L(iM80428J);
            interfaceC20590i.readFully(this.f78345c.m80439d(), 0, iM80428J);
            this.f78345c.m80434P(6);
            aVar.m74700a(this.f78345c);
            C15681b0 c15681b0 = this.f78345c;
            c15681b0.m80433O(c15681b0.m80437b());
        }
        return 0;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        byte[] bArr = new byte[14];
        interfaceC20590i.mo97096k(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & CommandCode.COMMAND_REQ_UPDATE_CON) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC20590i.mo97092g(bArr[13] & 7);
        interfaceC20590i.mo97096k(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }

    public C14205a0() {
        this(new C15697j0(0L));
    }
}
