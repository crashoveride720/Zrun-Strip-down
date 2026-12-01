package p603rc;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.C18822o1;

/* JADX INFO: renamed from: rc.x */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC18089x {
    /* JADX INFO: renamed from: A */
    default void mo88097A(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o) {
    }

    /* JADX INFO: renamed from: C */
    default void mo88098C(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o) {
    }

    /* JADX INFO: renamed from: E */
    default void mo88099E(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o, IOException iOException, boolean z10) {
    }

    /* JADX INFO: renamed from: r */
    default void mo88101r(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o) {
    }

    /* JADX INFO: renamed from: s */
    default void mo88102s(int i10, InterfaceC18082r.b bVar, C18076o c18076o) {
    }

    /* JADX INFO: renamed from: rc.x$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f92993a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18082r.b f92994b;

        /* JADX INFO: renamed from: c */
        public final CopyOnWriteArrayList<C21769a> f92995c;

        /* JADX INFO: renamed from: d */
        public final long f92996d;

        /* JADX INFO: renamed from: rc.x$a$a, reason: collision with other inner class name */
        public static final class C21769a {

            /* JADX INFO: renamed from: a */
            public Handler f92997a;

            /* JADX INFO: renamed from: b */
            public InterfaceC18089x f92998b;

            public C21769a(Handler handler, InterfaceC18089x interfaceC18089x) {
                this.f92997a = handler;
                this.f92998b = interfaceC18089x;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        /* JADX INFO: renamed from: f */
        public void m88235f(Handler handler, InterfaceC18089x interfaceC18089x) {
            C15678a.m80393e(handler);
            C15678a.m80393e(interfaceC18089x);
            this.f92995c.add(new C21769a(handler, interfaceC18089x));
        }

        /* JADX INFO: renamed from: g */
        public final long m88236g(long j10) {
            long jM80602N0 = C15703m0.m80602N0(j10);
            if (jM80602N0 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f92996d + jM80602N0;
        }

        /* JADX INFO: renamed from: h */
        public void m88237h(int i10, C18822o1 c18822o1, int i11, Object obj, long j10) {
            m88238i(new C18076o(1, i10, c18822o1, i11, obj, m88236g(j10), -9223372036854775807L));
        }

        /* JADX INFO: renamed from: i */
        public void m88238i(final C18076o c18076o) {
            for (C21769a c21769a : this.f92995c) {
                final InterfaceC18089x interfaceC18089x = c21769a.f92998b;
                C15703m0.m80578B0(c21769a.f92997a, new Runnable() { // from class: rc.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC18089x.a aVar = this.f92976a;
                        interfaceC18089x.mo88102s(aVar.f92993a, aVar.f92994b, c18076o);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: j */
        public void m88239j(C18070l c18070l, int i10, int i11, C18822o1 c18822o1, int i12, Object obj, long j10, long j11) {
            m88240k(c18070l, new C18076o(i10, i11, c18822o1, i12, obj, m88236g(j10), m88236g(j11)));
        }

        /* JADX INFO: renamed from: k */
        public void m88240k(final C18070l c18070l, final C18076o c18076o) {
            for (C21769a c21769a : this.f92995c) {
                final InterfaceC18089x interfaceC18089x = c21769a.f92998b;
                C15703m0.m80578B0(c21769a.f92997a, new Runnable() { // from class: rc.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC18089x.a aVar = this.f92989a;
                        interfaceC18089x.mo88098C(aVar.f92993a, aVar.f92994b, c18070l, c18076o);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m88241l(C18070l c18070l, int i10, int i11, C18822o1 c18822o1, int i12, Object obj, long j10, long j11) {
            m88242m(c18070l, new C18076o(i10, i11, c18822o1, i12, obj, m88236g(j10), m88236g(j11)));
        }

        /* JADX INFO: renamed from: m */
        public void m88242m(final C18070l c18070l, final C18076o c18076o) {
            for (C21769a c21769a : this.f92995c) {
                final InterfaceC18089x interfaceC18089x = c21769a.f92998b;
                C15703m0.m80578B0(c21769a.f92997a, new Runnable() { // from class: rc.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC18089x.a aVar = this.f92979a;
                        interfaceC18089x.mo88101r(aVar.f92993a, aVar.f92994b, c18070l, c18076o);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m88243n(C18070l c18070l, int i10, int i11, C18822o1 c18822o1, int i12, Object obj, long j10, long j11, IOException iOException, boolean z10) {
            m88244o(c18070l, new C18076o(i10, i11, c18822o1, i12, obj, m88236g(j10), m88236g(j11)), iOException, z10);
        }

        /* JADX INFO: renamed from: o */
        public void m88244o(final C18070l c18070l, final C18076o c18076o, final IOException iOException, final boolean z10) {
            for (C21769a c21769a : this.f92995c) {
                final InterfaceC18089x interfaceC18089x = c21769a.f92998b;
                C15703m0.m80578B0(c21769a.f92997a, new Runnable() { // from class: rc.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC18089x.a aVar = this.f92983a;
                        interfaceC18089x.mo88099E(aVar.f92993a, aVar.f92994b, c18070l, c18076o, iOException, z10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m88245p(C18070l c18070l, int i10, int i11, C18822o1 c18822o1, int i12, Object obj, long j10, long j11) {
            m88246q(c18070l, new C18076o(i10, i11, c18822o1, i12, obj, m88236g(j10), m88236g(j11)));
        }

        /* JADX INFO: renamed from: q */
        public void m88246q(final C18070l c18070l, final C18076o c18076o) {
            for (C21769a c21769a : this.f92995c) {
                final InterfaceC18089x interfaceC18089x = c21769a.f92998b;
                C15703m0.m80578B0(c21769a.f92997a, new Runnable() { // from class: rc.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC18089x.a aVar = this.f92972a;
                        interfaceC18089x.mo88097A(aVar.f92993a, aVar.f92994b, c18070l, c18076o);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: r */
        public void m88247r(InterfaceC18089x interfaceC18089x) {
            for (C21769a c21769a : this.f92995c) {
                if (c21769a.f92998b == interfaceC18089x) {
                    this.f92995c.remove(c21769a);
                }
            }
        }

        /* JADX INFO: renamed from: s */
        public a m88248s(int i10, InterfaceC18082r.b bVar, long j10) {
            return new a(this.f92995c, i10, bVar, j10);
        }

        public a(CopyOnWriteArrayList<C21769a> copyOnWriteArrayList, int i10, InterfaceC18082r.b bVar, long j10) {
            this.f92995c = copyOnWriteArrayList;
            this.f92993a = i10;
            this.f92994b = bVar;
            this.f92996d = j10;
        }
    }
}
