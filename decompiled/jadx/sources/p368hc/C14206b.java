package p368hc;

import java.io.IOException;
import p456ld.C15681b0;
import p679vb.C19286b;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: hc.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C14206b implements InterfaceC20589h {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20594m f78362d = new InterfaceC20594m() { // from class: hc.a
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C14206b.m74704b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final C14208c f78363a = new C14208c();

    /* JADX INFO: renamed from: b */
    public final C15681b0 f78364b = new C15681b0(2786);

    /* JADX INFO: renamed from: c */
    public boolean f78365c;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m74704b() {
        return new InterfaceC20589h[]{new C14206b()};
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        this.f78365c = false;
        this.f78363a.mo74707a();
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f78363a.mo74712f(interfaceC20591j, new InterfaceC14221i0.d(0, 1));
        interfaceC20591j.mo9214j();
        interfaceC20591j.mo9216u(new InterfaceC20604w.b(-9223372036854775807L));
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        int i10 = interfaceC20590i.read(this.f78364b.m80439d(), 0, 2786);
        if (i10 == -1) {
            return -1;
        }
        this.f78364b.m80434P(0);
        this.f78364b.m80433O(i10);
        if (!this.f78365c) {
            this.f78363a.mo74710d(0L, 4);
            this.f78365c = true;
        }
        this.f78363a.mo74709c(this.f78364b);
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
            interfaceC20590i.mo97096k(c15681b0.m80439d(), 0, 6);
            c15681b0.m80434P(0);
            if (c15681b0.m80428J() != 2935) {
                interfaceC20590i.mo97090d();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC20590i.mo97092g(i12);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iM93163f = C19286b.m93163f(c15681b0.m80439d());
                if (iM93163f == -1) {
                    return false;
                }
                interfaceC20590i.mo97092g(iM93163f - 6);
            }
        }
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }
}
