package p351gc;

import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15681b0;
import p640tb.C18798j2;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: gc.d */
/* JADX INFO: loaded from: classes3.dex */
public class C13934d implements InterfaceC20589h {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20594m f77290d = new InterfaceC20594m() { // from class: gc.c
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C13934d.m73729b();
        }
    };

    /* JADX INFO: renamed from: a */
    public InterfaceC20591j f77291a;

    /* JADX INFO: renamed from: b */
    public AbstractC13939i f77292b;

    /* JADX INFO: renamed from: c */
    public boolean f77293c;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m73729b() {
        return new InterfaceC20589h[]{new C13934d()};
    }

    /* JADX INFO: renamed from: c */
    public static C15681b0 m73730c(C15681b0 c15681b0) {
        c15681b0.m80434P(0);
        return c15681b0;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        AbstractC13939i abstractC13939i = this.f77292b;
        if (abstractC13939i != null) {
            abstractC13939i.m73754m(j10, j11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m73731d(InterfaceC20590i interfaceC20590i) throws IOException {
        C13936f c13936f = new C13936f();
        if (c13936f.m73738a(interfaceC20590i, true) && (c13936f.f77300b & 2) == 2) {
            int iMin = Math.min(c13936f.f77307i, 8);
            C15681b0 c15681b0 = new C15681b0(iMin);
            interfaceC20590i.mo97096k(c15681b0.m80439d(), 0, iMin);
            if (C13932b.m73723p(m73730c(c15681b0))) {
                this.f77292b = new C13932b();
            } else if (C13940j.m73758r(m73730c(c15681b0))) {
                this.f77292b = new C13940j();
            } else if (C13938h.m73743p(m73730c(c15681b0))) {
                this.f77292b = new C13938h();
            }
            return true;
        }
        return false;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f77291a = interfaceC20591j;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        C15678a.m80396h(this.f77291a);
        if (this.f77292b == null) {
            if (!m73731d(interfaceC20590i)) {
                throw C18798j2.m91184a("Failed to determine bitstream type", null);
            }
            interfaceC20590i.mo97090d();
        }
        if (!this.f77293c) {
            InterfaceC20606y interfaceC20606yMo9215l = this.f77291a.mo9215l(0, 1);
            this.f77291a.mo9214j();
            this.f77292b.m73748d(this.f77291a, interfaceC20606yMo9215l);
            this.f77293c = true;
        }
        return this.f77292b.m73750g(interfaceC20590i, c20603v);
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        try {
            return m73731d(interfaceC20590i);
        } catch (C18798j2 unused) {
            return false;
        }
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }
}
