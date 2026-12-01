package com.google.android.exoplayer2.drm;

import android.os.Handler;
import com.google.android.exoplayer2.drm.InterfaceC8539e;
import java.util.concurrent.CopyOnWriteArrayList;
import p456ld.C15678a;
import p456ld.C15703m0;
import p603rc.InterfaceC18082r;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.e */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8539e {
    /* JADX INFO: renamed from: B */
    default void mo45158B(int i10, InterfaceC18082r.b bVar) {
    }

    @Deprecated
    /* JADX INFO: renamed from: D */
    default void m45159D(int i10, InterfaceC18082r.b bVar) {
    }

    /* JADX INFO: renamed from: H */
    default void mo45160H(int i10, InterfaceC18082r.b bVar) {
    }

    /* JADX INFO: renamed from: q */
    default void mo45161q(int i10, InterfaceC18082r.b bVar) {
    }

    /* JADX INFO: renamed from: w */
    default void mo45162w(int i10, InterfaceC18082r.b bVar, Exception exc) {
    }

    /* JADX INFO: renamed from: y */
    default void mo45163y(int i10, InterfaceC18082r.b bVar, int i11) {
    }

    /* JADX INFO: renamed from: z */
    default void mo45164z(int i10, InterfaceC18082r.b bVar) {
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f41843a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18082r.b f41844b;

        /* JADX INFO: renamed from: c */
        public final CopyOnWriteArrayList<C21557a> f41845c;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.e$a$a, reason: collision with other inner class name */
        public static final class C21557a {

            /* JADX INFO: renamed from: a */
            public Handler f41846a;

            /* JADX INFO: renamed from: b */
            public InterfaceC8539e f41847b;

            public C21557a(Handler handler, InterfaceC8539e interfaceC8539e) {
                this.f41846a = handler;
                this.f41847b = interfaceC8539e;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m45168d(a aVar, InterfaceC8539e interfaceC8539e, int i10) {
            interfaceC8539e.m45159D(aVar.f41843a, aVar.f41844b);
            interfaceC8539e.mo45163y(aVar.f41843a, aVar.f41844b, i10);
        }

        /* JADX INFO: renamed from: g */
        public void m45171g(Handler handler, InterfaceC8539e interfaceC8539e) {
            C15678a.m80393e(handler);
            C15678a.m80393e(interfaceC8539e);
            this.f41845c.add(new C21557a(handler, interfaceC8539e));
        }

        /* JADX INFO: renamed from: h */
        public void m45172h() {
            for (C21557a c21557a : this.f41845c) {
                final InterfaceC8539e interfaceC8539e = c21557a.f41847b;
                C15703m0.m80578B0(c21557a.f41846a, new Runnable() { // from class: xb.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC8539e.a aVar = this.f99738a;
                        interfaceC8539e.mo45160H(aVar.f41843a, aVar.f41844b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: i */
        public void m45173i() {
            for (C21557a c21557a : this.f41845c) {
                final InterfaceC8539e interfaceC8539e = c21557a.f41847b;
                C15703m0.m80578B0(c21557a.f41846a, new Runnable() { // from class: xb.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC8539e.a aVar = this.f99731a;
                        interfaceC8539e.mo45164z(aVar.f41843a, aVar.f41844b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: j */
        public void m45174j() {
            for (C21557a c21557a : this.f41845c) {
                final InterfaceC8539e interfaceC8539e = c21557a.f41847b;
                C15703m0.m80578B0(c21557a.f41846a, new Runnable() { // from class: xb.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC8539e.a aVar = this.f99733a;
                        interfaceC8539e.mo45158B(aVar.f41843a, aVar.f41844b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: k */
        public void m45175k(final int i10) {
            for (C21557a c21557a : this.f41845c) {
                final InterfaceC8539e interfaceC8539e = c21557a.f41847b;
                C15703m0.m80578B0(c21557a.f41846a, new Runnable() { // from class: xb.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC8539e.a.m45168d(this.f99728a, interfaceC8539e, i10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m45176l(final Exception exc) {
            for (C21557a c21557a : this.f41845c) {
                final InterfaceC8539e interfaceC8539e = c21557a.f41847b;
                C15703m0.m80578B0(c21557a.f41846a, new Runnable() { // from class: xb.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC8539e.a aVar = this.f99735a;
                        interfaceC8539e.mo45162w(aVar.f41843a, aVar.f41844b, exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m45177m() {
            for (C21557a c21557a : this.f41845c) {
                final InterfaceC8539e interfaceC8539e = c21557a.f41847b;
                C15703m0.m80578B0(c21557a.f41846a, new Runnable() { // from class: xb.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC8539e.a aVar = this.f99726a;
                        interfaceC8539e.mo45161q(aVar.f41843a, aVar.f41844b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m45178n(InterfaceC8539e interfaceC8539e) {
            for (C21557a c21557a : this.f41845c) {
                if (c21557a.f41847b == interfaceC8539e) {
                    this.f41845c.remove(c21557a);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        public a m45179o(int i10, InterfaceC18082r.b bVar) {
            return new a(this.f41845c, i10, bVar);
        }

        public a(CopyOnWriteArrayList<C21557a> copyOnWriteArrayList, int i10, InterfaceC18082r.b bVar) {
            this.f41845c = copyOnWriteArrayList;
            this.f41843a = i10;
            this.f41844b = bVar;
        }
    }
}
