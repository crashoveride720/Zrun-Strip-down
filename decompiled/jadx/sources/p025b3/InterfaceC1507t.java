package p025b3;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import p321f3.InterfaceC13505c0;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: b3.t */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1507t {
    /* JADX INFO: renamed from: F */
    default void mo7951F(int i10, InterfaceC13505c0.b bVar) {
    }

    /* JADX INFO: renamed from: H */
    default void mo7952H(int i10, InterfaceC13505c0.b bVar) {
    }

    /* JADX INFO: renamed from: J */
    default void mo7953J(int i10, InterfaceC13505c0.b bVar) {
    }

    /* JADX INFO: renamed from: M */
    default void mo7954M(int i10, InterfaceC13505c0.b bVar) {
    }

    /* JADX INFO: renamed from: X */
    default void mo7955X(int i10, InterfaceC13505c0.b bVar, Exception exc) {
    }

    /* JADX INFO: renamed from: Y */
    default void mo7956Y(int i10, InterfaceC13505c0.b bVar, int i11) {
    }

    /* JADX INFO: renamed from: b3.t$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f6977a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13505c0.b f6978b;

        /* JADX INFO: renamed from: c */
        public final CopyOnWriteArrayList<C21436a> f6979c;

        /* JADX INFO: renamed from: b3.t$a$a, reason: collision with other inner class name */
        public static final class C21436a {

            /* JADX INFO: renamed from: a */
            public Handler f6980a;

            /* JADX INFO: renamed from: b */
            public InterfaceC1507t f6981b;

            public C21436a(Handler handler, InterfaceC1507t interfaceC1507t) {
                this.f6980a = handler;
                this.f6981b = interfaceC1507t;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: renamed from: g */
        public void m7963g(Handler handler, InterfaceC1507t interfaceC1507t) {
            C18598a.m90016e(handler);
            C18598a.m90016e(interfaceC1507t);
            this.f6979c.add(new C21436a(handler, interfaceC1507t));
        }

        /* JADX INFO: renamed from: h */
        public void m7964h() {
            for (C21436a c21436a : this.f6979c) {
                final InterfaceC1507t interfaceC1507t = c21436a.f6981b;
                C18643w0.m90387S0(c21436a.f6980a, new Runnable() { // from class: b3.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1507t.a aVar = this.f6975a;
                        interfaceC1507t.mo7954M(aVar.f6977a, aVar.f6978b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: i */
        public void m7965i() {
            for (C21436a c21436a : this.f6979c) {
                final InterfaceC1507t interfaceC1507t = c21436a.f6981b;
                C18643w0.m90387S0(c21436a.f6980a, new Runnable() { // from class: b3.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1507t.a aVar = this.f6971a;
                        interfaceC1507t.mo7951F(aVar.f6977a, aVar.f6978b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: j */
        public void m7966j() {
            for (C21436a c21436a : this.f6979c) {
                final InterfaceC1507t interfaceC1507t = c21436a.f6981b;
                C18643w0.m90387S0(c21436a.f6980a, new Runnable() { // from class: b3.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1507t.a aVar = this.f6973a;
                        interfaceC1507t.mo7952H(aVar.f6977a, aVar.f6978b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: k */
        public void m7967k(final int i10) {
            for (C21436a c21436a : this.f6979c) {
                final InterfaceC1507t interfaceC1507t = c21436a.f6981b;
                C18643w0.m90387S0(c21436a.f6980a, new Runnable() { // from class: b3.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1507t.a aVar = this.f6965a;
                        interfaceC1507t.mo7956Y(aVar.f6977a, aVar.f6978b, i10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m7968l(final Exception exc) {
            for (C21436a c21436a : this.f6979c) {
                final InterfaceC1507t interfaceC1507t = c21436a.f6981b;
                C18643w0.m90387S0(c21436a.f6980a, new Runnable() { // from class: b3.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1507t.a aVar = this.f6958a;
                        interfaceC1507t.mo7955X(aVar.f6977a, aVar.f6978b, exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m7969m() {
            for (C21436a c21436a : this.f6979c) {
                final InterfaceC1507t interfaceC1507t = c21436a.f6981b;
                C18643w0.m90387S0(c21436a.f6980a, new Runnable() { // from class: b3.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1507t.a aVar = this.f6969a;
                        interfaceC1507t.mo7953J(aVar.f6977a, aVar.f6978b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m7970n(InterfaceC1507t interfaceC1507t) {
            for (C21436a c21436a : this.f6979c) {
                if (c21436a.f6981b == interfaceC1507t) {
                    this.f6979c.remove(c21436a);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        public a m7971o(int i10, InterfaceC13505c0.b bVar) {
            return new a(this.f6979c, i10, bVar);
        }

        public a(CopyOnWriteArrayList<C21436a> copyOnWriteArrayList, int i10, InterfaceC13505c0.b bVar) {
            this.f6979c = copyOnWriteArrayList;
            this.f6977a = i10;
            this.f6978b = bVar;
        }
    }
}
