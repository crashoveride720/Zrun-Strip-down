package p321f3;

import android.os.Handler;
import androidx.media3.common.C1072a;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import p631t2.C18598a;
import p631t2.C18643w0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: f3.j0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC13526j0 {
    /* JADX INFO: renamed from: C */
    default void mo72363C(int i10, InterfaceC13505c0.b bVar, C13499a0 c13499a0) {
    }

    /* JADX INFO: renamed from: D */
    default void mo72364D(int i10, InterfaceC13505c0.b bVar, C13556x c13556x, C13499a0 c13499a0, IOException iOException, boolean z10) {
    }

    /* JADX INFO: renamed from: K */
    default void mo72365K(int i10, InterfaceC13505c0.b bVar, C13556x c13556x, C13499a0 c13499a0, int i11) {
    }

    /* JADX INFO: renamed from: U */
    default void mo72366U(int i10, InterfaceC13505c0.b bVar, C13556x c13556x, C13499a0 c13499a0) {
    }

    /* JADX INFO: renamed from: V */
    default void mo72367V(int i10, InterfaceC13505c0.b bVar, C13556x c13556x, C13499a0 c13499a0) {
    }

    /* JADX INFO: renamed from: f3.j0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f75713a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13505c0.b f75714b;

        /* JADX INFO: renamed from: c */
        public final CopyOnWriteArrayList<C21705a> f75715c;

        /* JADX INFO: renamed from: f3.j0$a$a, reason: collision with other inner class name */
        public static final class C21705a {

            /* JADX INFO: renamed from: a */
            public Handler f75716a;

            /* JADX INFO: renamed from: b */
            public InterfaceC13526j0 f75717b;

            public C21705a(Handler handler, InterfaceC13526j0 interfaceC13526j0) {
                this.f75716a = handler;
                this.f75717b = interfaceC13526j0;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: renamed from: g */
        public void m72381g(Handler handler, InterfaceC13526j0 interfaceC13526j0) {
            C18598a.m90016e(handler);
            C18598a.m90016e(interfaceC13526j0);
            this.f75715c.add(new C21705a(handler, interfaceC13526j0));
        }

        /* JADX INFO: renamed from: h */
        public void m72382h(final InterfaceC18624n<InterfaceC13526j0> interfaceC18624n) {
            for (C21705a c21705a : this.f75715c) {
                final InterfaceC13526j0 interfaceC13526j0 = c21705a.f75717b;
                C18643w0.m90387S0(c21705a.f75716a, new Runnable() { // from class: f3.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC18624n.accept(interfaceC13526j0);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: i */
        public void m72383i(int i10, C1072a c1072a, int i11, Object obj, long j10) {
            m72384j(new C13499a0(1, i10, c1072a, i11, obj, C18643w0.m90425h1(j10), -9223372036854775807L));
        }

        /* JADX INFO: renamed from: j */
        public void m72384j(final C13499a0 c13499a0) {
            m72382h(new InterfaceC18624n() { // from class: f3.d0
                @Override // p631t2.InterfaceC18624n
                public final void accept(Object obj) {
                    InterfaceC13526j0.a aVar = this.f75607a;
                    ((InterfaceC13526j0) obj).mo72363C(aVar.f75713a, aVar.f75714b, c13499a0);
                }
            });
        }

        /* JADX INFO: renamed from: k */
        public void m72385k(C13556x c13556x, int i10, int i11, C1072a c1072a, int i12, Object obj, long j10, long j11) {
            m72386l(c13556x, new C13499a0(i10, i11, c1072a, i12, obj, C18643w0.m90425h1(j10), C18643w0.m90425h1(j11)));
        }

        /* JADX INFO: renamed from: l */
        public void m72386l(final C13556x c13556x, final C13499a0 c13499a0) {
            m72382h(new InterfaceC18624n() { // from class: f3.h0
                @Override // p631t2.InterfaceC18624n
                public final void accept(Object obj) {
                    InterfaceC13526j0.a aVar = this.f75707a;
                    ((InterfaceC13526j0) obj).mo72367V(aVar.f75713a, aVar.f75714b, c13556x, c13499a0);
                }
            });
        }

        /* JADX INFO: renamed from: m */
        public void m72387m(C13556x c13556x, int i10, int i11, C1072a c1072a, int i12, Object obj, long j10, long j11) {
            m72388n(c13556x, new C13499a0(i10, i11, c1072a, i12, obj, C18643w0.m90425h1(j10), C18643w0.m90425h1(j11)));
        }

        /* JADX INFO: renamed from: n */
        public void m72388n(final C13556x c13556x, final C13499a0 c13499a0) {
            m72382h(new InterfaceC18624n() { // from class: f3.f0
                @Override // p631t2.InterfaceC18624n
                public final void accept(Object obj) {
                    InterfaceC13526j0.a aVar = this.f75677a;
                    ((InterfaceC13526j0) obj).mo72366U(aVar.f75713a, aVar.f75714b, c13556x, c13499a0);
                }
            });
        }

        /* JADX INFO: renamed from: o */
        public void m72389o(C13556x c13556x, int i10, int i11, C1072a c1072a, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
            m72390p(c13556x, new C13499a0(i10, i11, c1072a, i12, obj, C18643w0.m90425h1(j10), C18643w0.m90425h1(j11)), iOException, z10);
        }

        /* JADX INFO: renamed from: p */
        public void m72390p(final C13556x c13556x, final C13499a0 c13499a0, final IOException iOException, final boolean z10) {
            m72382h(new InterfaceC18624n() { // from class: f3.g0
                @Override // p631t2.InterfaceC18624n
                public final void accept(Object obj) {
                    InterfaceC13526j0.a aVar = this.f75693a;
                    ((InterfaceC13526j0) obj).mo72364D(aVar.f75713a, aVar.f75714b, c13556x, c13499a0, iOException, z10);
                }
            });
        }

        /* JADX INFO: renamed from: q */
        public void m72391q(C13556x c13556x, int i10, int i11, C1072a c1072a, int i12, Object obj, long j10, long j11, int i13) {
            m72392r(c13556x, new C13499a0(i10, i11, c1072a, i12, obj, C18643w0.m90425h1(j10), C18643w0.m90425h1(j11)), i13);
        }

        /* JADX INFO: renamed from: r */
        public void m72392r(final C13556x c13556x, final C13499a0 c13499a0, final int i10) {
            m72382h(new InterfaceC18624n() { // from class: f3.e0
                @Override // p631t2.InterfaceC18624n
                public final void accept(Object obj) {
                    InterfaceC13526j0.a aVar = this.f75655a;
                    ((InterfaceC13526j0) obj).mo72365K(aVar.f75713a, aVar.f75714b, c13556x, c13499a0, i10);
                }
            });
        }

        /* JADX INFO: renamed from: s */
        public void m72393s(InterfaceC13526j0 interfaceC13526j0) {
            for (C21705a c21705a : this.f75715c) {
                if (c21705a.f75717b == interfaceC13526j0) {
                    this.f75715c.remove(c21705a);
                }
            }
        }

        /* JADX INFO: renamed from: t */
        public a m72394t(int i10, InterfaceC13505c0.b bVar) {
            return new a(this.f75715c, i10, bVar);
        }

        public a(CopyOnWriteArrayList<C21705a> copyOnWriteArrayList, int i10, InterfaceC13505c0.b bVar) {
            this.f75715c = copyOnWriteArrayList;
            this.f75713a = i10;
            this.f75714b = bVar;
        }
    }
}
