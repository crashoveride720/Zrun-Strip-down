package p633t4;

import java.io.IOException;
import p472m3.C15861b;
import p472m3.C15876i0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p631t2.C18615i0;

/* JADX INFO: renamed from: t4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C18651b implements InterfaceC15889p {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC15898u f94581d = new InterfaceC15898u() { // from class: t4.a
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C18651b.m90512b();
        }
    };

    /* JADX INFO: renamed from: a */
    public final C18653c f94582a = new C18653c("audio/ac3");

    /* JADX INFO: renamed from: b */
    public final C18615i0 f94583b = new C18615i0(2786);

    /* JADX INFO: renamed from: c */
    public boolean f94584c;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m90512b() {
        return new InterfaceC15889p[]{new C18651b()};
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        this.f94584c = false;
        this.f94582a.mo90513a();
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f94582a.mo90518f(interfaceC15893r, new InterfaceC18672l0.d(0, 1));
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
            interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, 6);
            c18615i0.m90112a0(0);
            if (c18615i0.m90104T() != 2935) {
                interfaceC15891q.mo81219d();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC15891q.mo81222g(i12);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iM81112g = C15861b.m81112g(c18615i0.m90119f());
                if (iM81112g == -1) {
                    return false;
                }
                interfaceC15891q.mo81222g(iM81112g - 6);
            }
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        int i10 = interfaceC15891q.read(this.f94583b.m90119f(), 0, 2786);
        if (i10 == -1) {
            return -1;
        }
        this.f94583b.m90112a0(0);
        this.f94583b.m90110Z(i10);
        if (!this.f94584c) {
            this.f94582a.mo90516d(0L, 4);
            this.f94584c = true;
        }
        this.f94582a.mo90515c(this.f94583b);
        return 0;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }
}
