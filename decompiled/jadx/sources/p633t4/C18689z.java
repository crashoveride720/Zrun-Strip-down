package p633t4;

import java.io.IOException;
import p472m3.AbstractC15867e;
import p472m3.InterfaceC15891q;
import p631t2.C18615i0;
import p631t2.C18627o0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: t4.z */
/* JADX INFO: loaded from: classes.dex */
public final class C18689z extends AbstractC15867e {

    /* JADX INFO: renamed from: t4.z$b */
    public static final class b implements AbstractC15867e.f {

        /* JADX INFO: renamed from: a */
        public final C18627o0 f94994a;

        /* JADX INFO: renamed from: b */
        public final C18615i0 f94995b;

        public b(C18627o0 c18627o0) {
            this.f94994a = c18627o0;
            this.f94995b = new C18615i0();
        }

        /* JADX INFO: renamed from: d */
        public static void m90713d(C18615i0 c18615i0) {
            int iM90712k;
            int iM90121j = c18615i0.m90121j();
            if (c18615i0.m90111a() < 10) {
                c18615i0.m90112a0(iM90121j);
                return;
            }
            c18615i0.m90114b0(9);
            int iM90096L = c18615i0.m90096L() & 7;
            if (c18615i0.m90111a() < iM90096L) {
                c18615i0.m90112a0(iM90121j);
                return;
            }
            c18615i0.m90114b0(iM90096L);
            if (c18615i0.m90111a() < 4) {
                c18615i0.m90112a0(iM90121j);
                return;
            }
            if (C18689z.m90712k(c18615i0.m90119f(), c18615i0.m90120g()) == 443) {
                c18615i0.m90114b0(4);
                int iM90104T = c18615i0.m90104T();
                if (c18615i0.m90111a() < iM90104T) {
                    c18615i0.m90112a0(iM90121j);
                    return;
                }
                c18615i0.m90114b0(iM90104T);
            }
            while (c18615i0.m90111a() >= 4 && (iM90712k = C18689z.m90712k(c18615i0.m90119f(), c18615i0.m90120g())) != 442 && iM90712k != 441 && (iM90712k >>> 8) == 1) {
                c18615i0.m90114b0(4);
                if (c18615i0.m90111a() < 2) {
                    c18615i0.m90112a0(iM90121j);
                    return;
                }
                c18615i0.m90112a0(Math.min(c18615i0.m90121j(), c18615i0.m90120g() + c18615i0.m90104T()));
            }
        }

        @Override // p472m3.AbstractC15867e.f
        /* JADX INFO: renamed from: a */
        public void mo81176a() {
            this.f94995b.m90108X(C18643w0.f94552f);
        }

        @Override // p472m3.AbstractC15867e.f
        /* JADX INFO: renamed from: b */
        public AbstractC15867e.e mo81177b(InterfaceC15891q interfaceC15891q, long j10) throws IOException {
            long position = interfaceC15891q.getPosition();
            int iMin = (int) Math.min(20000L, interfaceC15891q.getLength() - position);
            this.f94995b.m90107W(iMin);
            interfaceC15891q.mo81226k(this.f94995b.m90119f(), 0, iMin);
            return m90714c(this.f94995b, j10, position);
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC15867e.e m90714c(C18615i0 c18615i0, long j10, long j11) {
            int iM90120g = -1;
            int iM90120g2 = -1;
            long j12 = -9223372036854775807L;
            while (c18615i0.m90111a() >= 4) {
                if (C18689z.m90712k(c18615i0.m90119f(), c18615i0.m90120g()) != 442) {
                    c18615i0.m90114b0(1);
                } else {
                    c18615i0.m90114b0(4);
                    long jM90500l = C18650a0.m90500l(c18615i0);
                    if (jM90500l != -9223372036854775807L) {
                        long jM90226b = this.f94994a.m90226b(jM90500l);
                        if (jM90226b > j10) {
                            return j12 == -9223372036854775807L ? AbstractC15867e.e.m81173d(jM90226b, j11) : AbstractC15867e.e.m81174e(j11 + ((long) iM90120g2));
                        }
                        if (100000 + jM90226b > j10) {
                            return AbstractC15867e.e.m81174e(j11 + ((long) c18615i0.m90120g()));
                        }
                        iM90120g2 = c18615i0.m90120g();
                        j12 = jM90226b;
                    }
                    m90713d(c18615i0);
                    iM90120g = c18615i0.m90120g();
                }
            }
            return j12 != -9223372036854775807L ? AbstractC15867e.e.m81175f(j12, j11 + ((long) iM90120g)) : AbstractC15867e.e.f84220d;
        }
    }

    public C18689z(C18627o0 c18627o0, long j10, long j11) {
        super(new AbstractC15867e.b(), new b(c18627o0), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    /* JADX INFO: renamed from: k */
    public static int m90712k(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
