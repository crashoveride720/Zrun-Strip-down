package p368hc;

import java.io.IOException;
import p456ld.C15681b0;
import p456ld.C15697j0;
import p456ld.C15703m0;
import p754yb.AbstractC20580a;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: hc.x */
/* JADX INFO: loaded from: classes3.dex */
public final class C14238x extends AbstractC20580a {

    /* JADX INFO: renamed from: hc.x$b */
    public static final class b implements AbstractC20580a.f {

        /* JADX INFO: renamed from: a */
        public final C15697j0 f78694a;

        /* JADX INFO: renamed from: b */
        public final C15681b0 f78695b;

        public b(C15697j0 c15697j0) {
            this.f78694a = c15697j0;
            this.f78695b = new C15681b0();
        }

        /* JADX INFO: renamed from: d */
        public static void m74868d(C15681b0 c15681b0) {
            int iM74867k;
            int iM80441f = c15681b0.m80441f();
            if (c15681b0.m80436a() < 10) {
                c15681b0.m80434P(iM80441f);
                return;
            }
            c15681b0.m80435Q(9);
            int iM80422D = c15681b0.m80422D() & 7;
            if (c15681b0.m80436a() < iM80422D) {
                c15681b0.m80434P(iM80441f);
                return;
            }
            c15681b0.m80435Q(iM80422D);
            if (c15681b0.m80436a() < 4) {
                c15681b0.m80434P(iM80441f);
                return;
            }
            if (C14238x.m74867k(c15681b0.m80439d(), c15681b0.m80440e()) == 443) {
                c15681b0.m80435Q(4);
                int iM80428J = c15681b0.m80428J();
                if (c15681b0.m80436a() < iM80428J) {
                    c15681b0.m80434P(iM80441f);
                    return;
                }
                c15681b0.m80435Q(iM80428J);
            }
            while (c15681b0.m80436a() >= 4 && (iM74867k = C14238x.m74867k(c15681b0.m80439d(), c15681b0.m80440e())) != 442 && iM74867k != 441 && (iM74867k >>> 8) == 1) {
                c15681b0.m80435Q(4);
                if (c15681b0.m80436a() < 2) {
                    c15681b0.m80434P(iM80441f);
                    return;
                }
                c15681b0.m80434P(Math.min(c15681b0.m80441f(), c15681b0.m80440e() + c15681b0.m80428J()));
            }
        }

        @Override // p754yb.AbstractC20580a.f
        /* JADX INFO: renamed from: a */
        public void mo74721a() {
            this.f78695b.m80431M(C15703m0.f83827f);
        }

        @Override // p754yb.AbstractC20580a.f
        /* JADX INFO: renamed from: b */
        public AbstractC20580a.e mo803b(InterfaceC20590i interfaceC20590i, long j10) throws IOException {
            long position = interfaceC20590i.getPosition();
            int iMin = (int) Math.min(20000L, interfaceC20590i.getLength() - position);
            this.f78695b.m80430L(iMin);
            interfaceC20590i.mo97096k(this.f78695b.m80439d(), 0, iMin);
            return m74869c(this.f78695b, j10, position);
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC20580a.e m74869c(C15681b0 c15681b0, long j10, long j11) {
            int iM80440e = -1;
            int iM80440e2 = -1;
            long j12 = -9223372036854775807L;
            while (c15681b0.m80436a() >= 4) {
                if (C14238x.m74867k(c15681b0.m80439d(), c15681b0.m80440e()) != 442) {
                    c15681b0.m80435Q(1);
                } else {
                    c15681b0.m80435Q(4);
                    long jM74871l = C14239y.m74871l(c15681b0);
                    if (jM74871l != -9223372036854775807L) {
                        long jM80554b = this.f78694a.m80554b(jM74871l);
                        if (jM80554b > j10) {
                            return j12 == -9223372036854775807L ? AbstractC20580a.e.m97060d(jM80554b, j11) : AbstractC20580a.e.m97061e(j11 + ((long) iM80440e2));
                        }
                        if (100000 + jM80554b > j10) {
                            return AbstractC20580a.e.m97061e(j11 + ((long) c15681b0.m80440e()));
                        }
                        iM80440e2 = c15681b0.m80440e();
                        j12 = jM80554b;
                    }
                    m74868d(c15681b0);
                    iM80440e = c15681b0.m80440e();
                }
            }
            return j12 != -9223372036854775807L ? AbstractC20580a.e.m97062f(j12, j11 + ((long) iM80440e)) : AbstractC20580a.e.f101273d;
        }
    }

    public C14238x(C15697j0 c15697j0, long j10, long j11) {
        super(new AbstractC20580a.b(), new b(c15697j0), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    /* JADX INFO: renamed from: k */
    public static int m74867k(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
