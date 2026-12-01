package p633t4;

import java.io.IOException;
import p472m3.AbstractC15867e;
import p472m3.InterfaceC15891q;
import p631t2.C18615i0;
import p631t2.C18627o0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: t4.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18664h0 extends AbstractC15867e {

    /* JADX INFO: renamed from: t4.h0$a */
    public static final class a implements AbstractC15867e.f {

        /* JADX INFO: renamed from: a */
        public final C18627o0 f94662a;

        /* JADX INFO: renamed from: b */
        public final C18615i0 f94663b = new C18615i0();

        /* JADX INFO: renamed from: c */
        public final int f94664c;

        /* JADX INFO: renamed from: d */
        public final int f94665d;

        public a(int i10, C18627o0 c18627o0, int i11) {
            this.f94664c = i10;
            this.f94662a = c18627o0;
            this.f94665d = i11;
        }

        @Override // p472m3.AbstractC15867e.f
        /* JADX INFO: renamed from: a */
        public void mo81176a() {
            this.f94663b.m90108X(C18643w0.f94552f);
        }

        @Override // p472m3.AbstractC15867e.f
        /* JADX INFO: renamed from: b */
        public AbstractC15867e.e mo81177b(InterfaceC15891q interfaceC15891q, long j10) throws IOException {
            long position = interfaceC15891q.getPosition();
            int iMin = (int) Math.min(this.f94665d, interfaceC15891q.getLength() - position);
            this.f94663b.m90107W(iMin);
            interfaceC15891q.mo81226k(this.f94663b.m90119f(), 0, iMin);
            return m90548c(this.f94663b, j10, position);
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC15867e.e m90548c(C18615i0 c18615i0, long j10, long j11) {
            int iM90616a;
            int iM90616a2;
            int iM90121j = c18615i0.m90121j();
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (c18615i0.m90111a() >= 188 && (iM90616a2 = (iM90616a = C18674m0.m90616a(c18615i0.m90119f(), c18615i0.m90120g(), iM90121j)) + 188) <= iM90121j) {
                long jM90618c = C18674m0.m90618c(c18615i0, iM90616a, this.f94664c);
                if (jM90618c != -9223372036854775807L) {
                    long jM90226b = this.f94662a.m90226b(jM90618c);
                    if (jM90226b > j10) {
                        return j14 == -9223372036854775807L ? AbstractC15867e.e.m81173d(jM90226b, j11) : AbstractC15867e.e.m81174e(j11 + j13);
                    }
                    if (100000 + jM90226b > j10) {
                        return AbstractC15867e.e.m81174e(j11 + ((long) iM90616a));
                    }
                    j13 = iM90616a;
                    j14 = jM90226b;
                }
                c18615i0.m90112a0(iM90616a2);
                j12 = iM90616a2;
            }
            return j14 != -9223372036854775807L ? AbstractC15867e.e.m81175f(j14, j11 + j12) : AbstractC15867e.e.f84220d;
        }
    }

    public C18664h0(C18627o0 c18627o0, long j10, long j11, int i10, int i11) {
        super(new AbstractC15867e.b(), new a(i10, c18627o0, i11), j10, 0L, j10 + 1, 0L, j11, 188L, 940);
    }
}
