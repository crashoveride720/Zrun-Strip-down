package p594r3;

import java.io.IOException;
import java.util.Objects;
import p472m3.AbstractC15867e;
import p472m3.C15899v;
import p472m3.C15902y;
import p472m3.InterfaceC15891q;

/* JADX INFO: renamed from: r3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C17991b extends AbstractC15867e {

    /* JADX INFO: renamed from: r3.b$b */
    public static final class b implements AbstractC15867e.f {

        /* JADX INFO: renamed from: a */
        public final C15902y f92340a;

        /* JADX INFO: renamed from: b */
        public final int f92341b;

        /* JADX INFO: renamed from: c */
        public final C15899v.a f92342c;

        public b(C15902y c15902y, int i10) {
            this.f92340a = c15902y;
            this.f92341b = i10;
            this.f92342c = new C15899v.a();
        }

        @Override // p472m3.AbstractC15867e.f
        /* JADX INFO: renamed from: b */
        public AbstractC15867e.e mo81177b(InterfaceC15891q interfaceC15891q, long j10) throws IOException {
            long position = interfaceC15891q.getPosition();
            long jM87725c = m87725c(interfaceC15891q);
            long jMo81221f = interfaceC15891q.mo81221f();
            interfaceC15891q.mo81222g(Math.max(6, this.f92340a.f84358c));
            long jM87725c2 = m87725c(interfaceC15891q);
            long jMo81221f2 = interfaceC15891q.mo81221f();
            if (jM87725c > j10 || jM87725c2 <= j10) {
                return jM87725c2 <= j10 ? AbstractC15867e.e.m81175f(jM87725c2, jMo81221f2) : AbstractC15867e.e.m81173d(jM87725c, position);
            }
            return AbstractC15867e.e.m81174e(jMo81221f);
        }

        /* JADX INFO: renamed from: c */
        public final long m87725c(InterfaceC15891q interfaceC15891q) throws IOException {
            while (interfaceC15891q.mo81221f() < interfaceC15891q.getLength() - 6 && !C15899v.m81309h(interfaceC15891q, this.f92340a, this.f92341b, this.f92342c)) {
                interfaceC15891q.mo81222g(1);
            }
            if (interfaceC15891q.mo81221f() < interfaceC15891q.getLength() - 6) {
                return this.f92342c.f84352a;
            }
            interfaceC15891q.mo81222g((int) (interfaceC15891q.getLength() - interfaceC15891q.mo81221f()));
            return this.f92340a.f84365j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17991b(final C15902y c15902y, int i10, long j10, long j11) {
        super(new AbstractC15867e.d() { // from class: r3.a
            @Override // p472m3.AbstractC15867e.d
            /* JADX INFO: renamed from: a */
            public final long mo81153a(long j12) {
                return c15902y.m81332i(j12);
            }
        }, new b(c15902y, i10), c15902y.m81329f(), 0L, c15902y.f84365j, j10, j11, c15902y.m81328d(), Math.max(6, c15902y.f84358c));
        Objects.requireNonNull(c15902y);
    }
}
