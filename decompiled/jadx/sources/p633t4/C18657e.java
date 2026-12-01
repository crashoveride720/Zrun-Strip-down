package p633t4;

import java.io.IOException;
import p472m3.C15863c;
import p472m3.C15876i0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p631t2.C18615i0;

/* JADX INFO: renamed from: t4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C18657e implements InterfaceC15889p {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC15898u f94619d = new InterfaceC15898u() { // from class: t4.d
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C18657e.m90529b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final C18659f f94620a = new C18659f("audio/ac4");

    /* JADX INFO: renamed from: b */
    public final C18615i0 f94621b = new C18615i0(16384);

    /* JADX INFO: renamed from: c */
    public boolean f94622c;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m90529b() {
        return new InterfaceC15889p[]{new C18657e()};
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        this.f94622c = false;
        this.f94620a.mo90513a();
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f94620a.mo90518f(interfaceC15893r, new InterfaceC18672l0.d(0, 1));
        interfaceC15893r.mo72500j();
        interfaceC15893r.mo72505u(new InterfaceC15878j0.b(-9223372036854775807L));
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        C18615i0 c18615i0 = new C18615i0(10);
        int i10 = 0;
        while (true) {
            interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, 10);
            c18615i0.m90112a0(0);
            if (c18615i0.m90099O() != 4801587) {
                break;
            }
            c18615i0.m90114b0(3);
            int iM90095K = c18615i0.m90095K();
            i10 += iM90095K + 10;
            interfaceC15891q.mo81222g(iM90095K);
        }
        interfaceC15891q.mo81219d();
        interfaceC15891q.mo81222g(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, 7);
            c18615i0.m90112a0(0);
            int iM90104T = c18615i0.m90104T();
            if (iM90104T == 44096 || iM90104T == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iM81126h = C15863c.m81126h(c18615i0.m90119f(), iM90104T);
                if (iM81126h == -1) {
                    return false;
                }
                interfaceC15891q.mo81222g(iM81126h - 7);
            } else {
                interfaceC15891q.mo81219d();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC15891q.mo81222g(i12);
                i11 = 0;
            }
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        int i10 = interfaceC15891q.read(this.f94621b.m90119f(), 0, 16384);
        if (i10 == -1) {
            return -1;
        }
        this.f94621b.m90112a0(0);
        this.f94621b.m90110Z(i10);
        if (!this.f94622c) {
            this.f94620a.mo90516d(0L, 4);
            this.f94622c = true;
        }
        this.f94620a.mo90515c(this.f94621b);
        return 0;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }
}
