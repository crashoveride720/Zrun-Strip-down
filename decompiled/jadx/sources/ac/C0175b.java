package ac;

import java.io.IOException;
import java.util.Objects;
import p754yb.AbstractC20580a;
import p754yb.C20595n;
import p754yb.C20598q;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: ac.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C0175b extends AbstractC20580a {

    /* JADX INFO: renamed from: ac.b$b */
    public static final class b implements AbstractC20580a.f {

        /* JADX INFO: renamed from: a */
        public final C20598q f679a;

        /* JADX INFO: renamed from: b */
        public final int f680b;

        /* JADX INFO: renamed from: c */
        public final C20595n.a f681c;

        public b(C20598q c20598q, int i10) {
            this.f679a = c20598q;
            this.f680b = i10;
            this.f681c = new C20595n.a();
        }

        @Override // p754yb.AbstractC20580a.f
        /* JADX INFO: renamed from: b */
        public AbstractC20580a.e mo803b(InterfaceC20590i interfaceC20590i, long j10) throws IOException {
            long position = interfaceC20590i.getPosition();
            long jM804c = m804c(interfaceC20590i);
            long jMo9212f = interfaceC20590i.mo9212f();
            interfaceC20590i.mo97092g(Math.max(6, this.f679a.f101348c));
            long jM804c2 = m804c(interfaceC20590i);
            long jMo9212f2 = interfaceC20590i.mo9212f();
            if (jM804c > j10 || jM804c2 <= j10) {
                return jM804c2 <= j10 ? AbstractC20580a.e.m97062f(jM804c2, jMo9212f2) : AbstractC20580a.e.m97060d(jM804c, position);
            }
            return AbstractC20580a.e.m97061e(jMo9212f);
        }

        /* JADX INFO: renamed from: c */
        public final long m804c(InterfaceC20590i interfaceC20590i) throws IOException {
            while (interfaceC20590i.mo9212f() < interfaceC20590i.getLength() - 6 && !C20595n.m97121h(interfaceC20590i, this.f679a, this.f680b, this.f681c)) {
                interfaceC20590i.mo97092g(1);
            }
            if (interfaceC20590i.mo9212f() < interfaceC20590i.getLength() - 6) {
                return this.f681c.f101342a;
            }
            interfaceC20590i.mo97092g((int) (interfaceC20590i.getLength() - interfaceC20590i.mo9212f()));
            return this.f679a.f101355j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0175b(final C20598q c20598q, int i10, long j10, long j11) {
        super(new AbstractC20580a.d() { // from class: ac.a
            @Override // p754yb.AbstractC20580a.d
            /* JADX INFO: renamed from: a */
            public final long mo802a(long j12) {
                return c20598q.m97144i(j12);
            }
        }, new b(c20598q, i10), c20598q.m97141f(), 0L, c20598q.f101355j, j10, j11, c20598q.m97140d(), Math.max(6, c20598q.f101348c));
        Objects.requireNonNull(c20598q);
    }
}
