package p368hc;

import java.io.IOException;
import p456ld.C15681b0;
import p679vb.C19288c;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: hc.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C14212e implements InterfaceC20589h {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20594m f78386d = new InterfaceC20594m() { // from class: hc.d
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C14212e.m74720b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final C14214f f78387a = new C14214f();

    /* JADX INFO: renamed from: b */
    public final C15681b0 f78388b = new C15681b0(16384);

    /* JADX INFO: renamed from: c */
    public boolean f78389c;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m74720b() {
        return new InterfaceC20589h[]{new C14212e()};
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        this.f78389c = false;
        this.f78387a.mo74707a();
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f78387a.mo74712f(interfaceC20591j, new InterfaceC14221i0.d(0, 1));
        interfaceC20591j.mo9214j();
        interfaceC20591j.mo9216u(new InterfaceC20604w.b(-9223372036854775807L));
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        int i10 = interfaceC20590i.read(this.f78388b.m80439d(), 0, 16384);
        if (i10 == -1) {
            return -1;
        }
        this.f78388b.m80434P(0);
        this.f78388b.m80433O(i10);
        if (!this.f78389c) {
            this.f78387a.mo74710d(0L, 4);
            this.f78389c = true;
        }
        this.f78387a.mo74709c(this.f78388b);
        return 0;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        C15681b0 c15681b0 = new C15681b0(10);
        int i10 = 0;
        while (true) {
            interfaceC20590i.mo97096k(c15681b0.m80439d(), 0, 10);
            c15681b0.m80434P(0);
            if (c15681b0.m80425G() != 4801587) {
                break;
            }
            c15681b0.m80435Q(3);
            int iM80421C = c15681b0.m80421C();
            i10 += iM80421C + 10;
            interfaceC20590i.mo97092g(iM80421C);
        }
        interfaceC20590i.mo97090d();
        interfaceC20590i.mo97092g(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            interfaceC20590i.mo97096k(c15681b0.m80439d(), 0, 7);
            c15681b0.m80434P(0);
            int iM80428J = c15681b0.m80428J();
            if (iM80428J == 44096 || iM80428J == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iM93178e = C19288c.m93178e(c15681b0.m80439d(), iM80428J);
                if (iM93178e == -1) {
                    return false;
                }
                interfaceC20590i.mo97092g(iM93178e - 7);
            } else {
                interfaceC20590i.mo97090d();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC20590i.mo97092g(i12);
                i11 = 0;
            }
        }
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }
}
