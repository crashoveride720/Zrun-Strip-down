package p368hc;

import java.io.IOException;
import p456ld.C15681b0;
import p456ld.C15697j0;
import p456ld.C15703m0;
import p754yb.AbstractC20580a;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: hc.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14213e0 extends AbstractC20580a {

    /* JADX INFO: renamed from: hc.e0$a */
    public static final class a implements AbstractC20580a.f {

        /* JADX INFO: renamed from: a */
        public final C15697j0 f78390a;

        /* JADX INFO: renamed from: b */
        public final C15681b0 f78391b = new C15681b0();

        /* JADX INFO: renamed from: c */
        public final int f78392c;

        /* JADX INFO: renamed from: d */
        public final int f78393d;

        public a(int i10, C15697j0 c15697j0, int i11) {
            this.f78392c = i10;
            this.f78390a = c15697j0;
            this.f78393d = i11;
        }

        @Override // p754yb.AbstractC20580a.f
        /* JADX INFO: renamed from: a */
        public void mo74721a() {
            this.f78391b.m80431M(C15703m0.f83827f);
        }

        @Override // p754yb.AbstractC20580a.f
        /* JADX INFO: renamed from: b */
        public AbstractC20580a.e mo803b(InterfaceC20590i interfaceC20590i, long j10) throws IOException {
            long position = interfaceC20590i.getPosition();
            int iMin = (int) Math.min(this.f78393d, interfaceC20590i.getLength() - position);
            this.f78391b.m80430L(iMin);
            interfaceC20590i.mo97096k(this.f78391b.m80439d(), 0, iMin);
            return m74722c(this.f78391b, j10, position);
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC20580a.e m74722c(C15681b0 c15681b0, long j10, long j11) {
            int iM74791a;
            int iM74791a2;
            int iM80441f = c15681b0.m80441f();
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (c15681b0.m80436a() >= 188 && (iM74791a2 = (iM74791a = C14223j0.m74791a(c15681b0.m80439d(), c15681b0.m80440e(), iM80441f)) + 188) <= iM80441f) {
                long jM74793c = C14223j0.m74793c(c15681b0, iM74791a, this.f78392c);
                if (jM74793c != -9223372036854775807L) {
                    long jM80554b = this.f78390a.m80554b(jM74793c);
                    if (jM80554b > j10) {
                        return j14 == -9223372036854775807L ? AbstractC20580a.e.m97060d(jM80554b, j11) : AbstractC20580a.e.m97061e(j11 + j13);
                    }
                    if (100000 + jM80554b > j10) {
                        return AbstractC20580a.e.m97061e(j11 + ((long) iM74791a));
                    }
                    j13 = iM74791a;
                    j14 = jM80554b;
                }
                c15681b0.m80434P(iM74791a2);
                j12 = iM74791a2;
            }
            return j14 != -9223372036854775807L ? AbstractC20580a.e.m97062f(j14, j11 + j12) : AbstractC20580a.e.f101273d;
        }
    }

    public C14213e0(C15697j0 c15697j0, long j10, long j11, int i10, int i11) {
        super(new AbstractC20580a.b(), new a(i10, c15697j0, i11), j10, 0L, j10 + 1, 0L, j11, 188L, 940);
    }
}
