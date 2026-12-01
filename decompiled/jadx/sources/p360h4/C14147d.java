package p360h4;

import java.io.IOException;
import p472m3.C15876i0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18615i0;

/* JADX INFO: renamed from: h4.d */
/* JADX INFO: loaded from: classes.dex */
public class C14147d implements InterfaceC15889p {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC15898u f78142d = new InterfaceC15898u() { // from class: h4.c
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C14147d.m74511b();
        }
    };

    /* JADX INFO: renamed from: a */
    public InterfaceC15893r f78143a;

    /* JADX INFO: renamed from: b */
    public AbstractC14152i f78144b;

    /* JADX INFO: renamed from: c */
    public boolean f78145c;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m74511b() {
        return new InterfaceC15889p[]{new C14147d()};
    }

    /* JADX INFO: renamed from: c */
    public static C18615i0 m74512c(C18615i0 c18615i0) {
        c18615i0.m90112a0(0);
        return c18615i0;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        AbstractC14152i abstractC14152i = this.f78144b;
        if (abstractC14152i != null) {
            abstractC14152i.m74535m(j10, j11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m74513d(InterfaceC15891q interfaceC15891q) throws IOException {
        C14149f c14149f = new C14149f();
        if (c14149f.m74520a(interfaceC15891q, true) && (c14149f.f78152b & 2) == 2) {
            int iMin = Math.min(c14149f.f78159i, 8);
            C18615i0 c18615i0 = new C18615i0(iMin);
            interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, iMin);
            if (C14145b.m74505p(m74512c(c18615i0))) {
                this.f78144b = new C14145b();
            } else if (C14153j.m74539r(m74512c(c18615i0))) {
                this.f78144b = new C14153j();
            } else if (C14151h.m74525o(m74512c(c18615i0))) {
                this.f78144b = new C14151h();
            }
            return true;
        }
        return false;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f78143a = interfaceC15893r;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        try {
            return m74513d(interfaceC15891q);
        } catch (C17555d0 unused) {
            return false;
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        C18598a.m90020i(this.f78143a);
        if (this.f78144b == null) {
            if (!m74513d(interfaceC15891q)) {
                throw C17555d0.m85644a("Failed to determine bitstream type", null);
            }
            interfaceC15891q.mo81219d();
        }
        if (!this.f78145c) {
            InterfaceC15888o0 interfaceC15888o0Mo72503l = this.f78143a.mo72503l(0, 1);
            this.f78143a.mo72500j();
            this.f78144b.m74529d(this.f78143a, interfaceC15888o0Mo72503l);
            this.f78145c = true;
        }
        return this.f78144b.m74531g(interfaceC15891q, c15876i0);
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }
}
