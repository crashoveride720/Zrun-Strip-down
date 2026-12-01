package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.util.SparseArray;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class aq5 implements un5 {

    /* JADX INFO: renamed from: a */
    public final zp1 f42921a;

    /* JADX INFO: renamed from: b */
    public final C9539ut f42922b;

    /* JADX INFO: renamed from: c */
    public final C9615wu f42923c;

    /* JADX INFO: renamed from: d */
    public final zp5 f42924d;

    /* JADX INFO: renamed from: e */
    public final SparseArray f42925e;

    /* JADX INFO: renamed from: f */
    public s72 f42926f;

    /* JADX INFO: renamed from: g */
    public InterfaceC9425rr f42927g;

    /* JADX INFO: renamed from: h */
    public m12 f42928h;

    /* JADX INFO: renamed from: i */
    public boolean f42929i;

    public aq5(zp1 zp1Var) {
        zp1Var.getClass();
        this.f42921a = zp1Var;
        this.f42926f = new s72(m93.m52685F().getThread());
        C9539ut c9539ut = new C9539ut();
        this.f42922b = c9539ut;
        this.f42923c = new C9615wu();
        this.f42924d = new zp5(c9539ut);
        this.f42925e = new SparseArray();
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: A */
    public final void mo46426A(final InterfaceC9425rr interfaceC9425rr, Looper looper) {
        boolean z10 = true;
        if (this.f42927g != null && !this.f42924d.m58775i().isEmpty()) {
            z10 = false;
        }
        g64.m49637h(z10);
        interfaceC9425rr.getClass();
        this.f42927g = interfaceC9425rr;
        zp1 zp1Var = this.f42921a;
        this.f42928h = zp1Var.mo49555a(looper, null);
        this.f42926f = this.f42926f.m55554a(looper, zp1Var, new o32() { // from class: com.google.android.gms.internal.ads.yp5
            @Override // com.google.android.gms.internal.ads.o32
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo48767a(Object obj, fs5 fs5Var) {
                this.f60425a.m46464f0(interfaceC9425rr, (xn5) obj, fs5Var);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: B */
    public final void mo46427B(final int i10) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 4, new n22() { // from class: com.google.android.gms.internal.ads.dp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((xn5) obj).mo46613a(vn5VarM46460d0, i10);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: C */
    public final void mo46428C(final boolean z10) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 23, new n22(vn5VarM46472j0, z10) { // from class: com.google.android.gms.internal.ads.np5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: D */
    public final void mo46429D(final int i10) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 21, new n22(vn5VarM46472j0, i10) { // from class: com.google.android.gms.internal.ads.op5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: E */
    public final void mo46430E(final df0 df0Var) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 25, new n22() { // from class: com.google.android.gms.internal.ads.pp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                vn5 vn5Var = vn5VarM46472j0;
                df0 df0Var2 = df0Var;
                ((xn5) obj).mo46628q(vn5Var, df0Var2);
                int i10 = df0Var2.f45925a;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: F */
    public final void mo46431F(final C8972fl c8972fl) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 12, new n22(vn5VarM46460d0, c8972fl) { // from class: com.google.android.gms.internal.ads.lp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: G */
    public final void mo46432G(final C8933ek c8933ek) {
        final vn5 vn5VarM46476l0 = m46476l0(c8933ek);
        m46458c0(vn5VarM46476l0, 10, new n22(vn5VarM46476l0, c8933ek) { // from class: com.google.android.gms.internal.ads.jp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: H */
    public final void mo46433H(final C8933ek c8933ek) {
        final vn5 vn5VarM46476l0 = m46476l0(c8933ek);
        m46458c0(vn5VarM46476l0, 10, new n22() { // from class: com.google.android.gms.internal.ads.ip5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((xn5) obj).mo46620g(vn5VarM46476l0, c8933ek);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: I */
    public final void mo46434I(final boolean z10) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 3, new n22(vn5VarM46460d0, z10) { // from class: com.google.android.gms.internal.ads.ap5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: J */
    public final void mo46435J(final int i10, final int i11) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 24, new n22(vn5VarM46472j0, i10, i11) { // from class: com.google.android.gms.internal.ads.qo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: K */
    public final void mo46436K(final C9447sc c9447sc) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 14, new n22(vn5VarM46460d0, c9447sc) { // from class: com.google.android.gms.internal.ads.mp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: L */
    public final void mo46437L(final boolean z10) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 7, new n22(vn5VarM46460d0, z10) { // from class: com.google.android.gms.internal.ads.hp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: M */
    public final void mo46438M(final boolean z10, final int i10) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 5, new n22(vn5VarM46460d0, z10, i10) { // from class: com.google.android.gms.internal.ads.ep5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: N */
    public final void mo46439N(final boolean z10, final int i10) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, -1, new n22(vn5VarM46460d0, z10, i10) { // from class: com.google.android.gms.internal.ads.cp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: O */
    public final void mo46440O(InterfaceC9425rr interfaceC9425rr, C9123jo c9123jo) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: P */
    public final void mo46441P(final C9049hn c9049hn) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 13, new n22(vn5VarM46460d0, c9049hn) { // from class: com.google.android.gms.internal.ads.bp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: Q */
    public final void mo46442Q(final m70 m70Var) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 2, new n22(vn5VarM46460d0, m70Var) { // from class: com.google.android.gms.internal.ads.zo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: R */
    public final void mo46443R(AbstractC9653xv abstractC9653xv, final int i10) {
        InterfaceC9425rr interfaceC9425rr = this.f42927g;
        interfaceC9425rr.getClass();
        this.f42924d.m58773g(interfaceC9425rr);
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 0, new n22(vn5VarM46460d0, i10) { // from class: com.google.android.gms.internal.ads.xo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: S */
    public final void mo46444S(final C9237mq c9237mq, final C9237mq c9237mq2, final int i10) {
        if (i10 == 1) {
            this.f42929i = false;
            i10 = 1;
        }
        zp5 zp5Var = this.f42924d;
        InterfaceC9425rr interfaceC9425rr = this.f42927g;
        interfaceC9425rr.getClass();
        zp5Var.m58772f(interfaceC9425rr);
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 11, new n22() { // from class: com.google.android.gms.internal.ads.kp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((xn5) obj).mo51900c(vn5VarM46460d0, c9237mq, c9237mq2, i10);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: S0 */
    public final void mo46445S0(final int i10) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 6, new n22(vn5VarM46460d0, i10) { // from class: com.google.android.gms.internal.ads.fp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: T */
    public final void mo46446T(final cj5 cj5Var) {
        final vn5 vn5VarM46470i0 = m46470i0();
        m46458c0(vn5VarM46470i0, ARPMessageType.MSG_TYPE_MUSIC_RESET_RES, new n22(vn5VarM46470i0, cj5Var) { // from class: com.google.android.gms.internal.ads.xp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: U */
    public final void mo46447U(final lv5 lv5Var, final dj5 dj5Var) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1009, new n22() { // from class: com.google.android.gms.internal.ads.tp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((xn5) obj).mo46619f(vn5VarM46472j0, lv5Var, dj5Var);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8840c1
    /* JADX INFO: renamed from: V */
    public final void mo46448V(final int i10, final long j10, final long j11) {
        final vn5 vn5VarM46468h0 = m46468h0(this.f42924d.m58770d());
        m46458c0(vn5VarM46468h0, 1006, new n22() { // from class: com.google.android.gms.internal.ads.rp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((xn5) obj).mo51899b(vn5VarM46468h0, i10, j10, j11);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: W */
    public final void mo46449W(final int i10, final long j10, final long j11) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1011, new n22(vn5VarM46472j0, i10, j10, j11) { // from class: com.google.android.gms.internal.ads.vp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: X */
    public final void mo46450X(final float f10) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 22, new n22(vn5VarM46472j0, f10) { // from class: com.google.android.gms.internal.ads.eo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: Y */
    public final void mo46451Y(final String str, final long j10, final long j11) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1016, new n22(vn5VarM46472j0, str, j11, j10) { // from class: com.google.android.gms.internal.ads.go5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: Z */
    public final void mo46452Z(int i10, iy5 iy5Var, final zx5 zx5Var, final ey5 ey5Var, final IOException iOException, final boolean z10) {
        final vn5 vn5VarM46474k0 = m46474k0(i10, iy5Var);
        m46458c0(vn5VarM46474k0, 1003, new n22() { // from class: com.google.android.gms.internal.ads.uo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((xn5) obj).mo46622j(vn5VarM46474k0, zx5Var, ey5Var, iOException, z10);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: a */
    public final void mo46453a(final Exception exc) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1029, new n22(vn5VarM46472j0, exc) { // from class: com.google.android.gms.internal.ads.bo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: a0 */
    public final void mo46454a0(final String str) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, ARPMessageType.MSG_TYPE_MUSIC_RESET, new n22(vn5VarM46472j0, str) { // from class: com.google.android.gms.internal.ads.wp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: b */
    public final void mo46455b(final int i10, final long j10) {
        final vn5 vn5VarM46470i0 = m46470i0();
        m46458c0(vn5VarM46470i0, 1018, new n22() { // from class: com.google.android.gms.internal.ads.io5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((xn5) obj).mo46617d(vn5VarM46470i0, i10, j10);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9161kp
    /* JADX INFO: renamed from: b0 */
    public final void mo46456b0(final C9332p9 c9332p9, final int i10) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 1, new n22(vn5VarM46460d0, c9332p9, i10) { // from class: com.google.android.gms.internal.ads.yo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: c */
    public final void mo46457c(final Exception exc) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1014, new n22(vn5VarM46472j0, exc) { // from class: com.google.android.gms.internal.ads.zn5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    /* JADX INFO: renamed from: c0 */
    public final void m46458c0(vn5 vn5Var, int i10, n22 n22Var) {
        this.f42925e.put(i10, vn5Var);
        s72 s72Var = this.f42926f;
        s72Var.m55558e(i10, n22Var);
        s72Var.m55559f();
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: d */
    public final void mo46459d(final cj5 cj5Var) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1007, new n22(vn5VarM46472j0, cj5Var) { // from class: com.google.android.gms.internal.ads.gp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    /* JADX INFO: renamed from: d0 */
    public final vn5 m46460d0() {
        return m46468h0(this.f42924d.m58767a());
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: e */
    public final void mo46461e(int i10, iy5 iy5Var, final zx5 zx5Var, final ey5 ey5Var) {
        final vn5 vn5VarM46474k0 = m46474k0(i10, iy5Var);
        m46458c0(vn5VarM46474k0, 1001, new n22(vn5VarM46474k0, zx5Var, ey5Var) { // from class: com.google.android.gms.internal.ads.so5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    /* JADX INFO: renamed from: e0 */
    public final vn5 m46462e0(AbstractC9653xv abstractC9653xv, int i10, iy5 iy5Var) {
        iy5 iy5Var2 = true == abstractC9653xv.m57992g() ? null : iy5Var;
        long jMo49557p = this.f42921a.mo49557p();
        boolean z10 = abstractC9653xv.equals(this.f42927g.mo52883N0()) && i10 == this.f42927g.mo52906f();
        long jM52698S = 0;
        if (iy5Var2 == null || !iy5Var2.m50982b()) {
            if (z10) {
                jM52698S = this.f42927g.mo52927u();
            } else if (!abstractC9653xv.m57992g()) {
                long j10 = abstractC9653xv.mo47403b(i10, this.f42923c, 0L).f59363k;
                jM52698S = m93.m52698S(0L);
            }
        } else if (z10 && this.f42927g.mo52926t() == iy5Var2.f50141b && this.f42927g.mo52923q() == iy5Var2.f50142c) {
            jM52698S = this.f42927g.mo52919m();
        }
        return new vn5(jMo49557p, abstractC9653xv, i10, iy5Var2, jM52698S, this.f42927g.mo52883N0(), this.f42927g.mo52906f(), this.f42924d.m58767a(), this.f42927g.mo52919m(), this.f42927g.mo52929w());
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: f */
    public final void mo46463f(xn5 xn5Var) {
        this.f42926f.m55557d(xn5Var);
    }

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ void m46464f0(InterfaceC9425rr interfaceC9425rr, xn5 xn5Var, fs5 fs5Var) {
        xn5Var.mo51901e(interfaceC9425rr, new wn5(fs5Var, this.f42925e));
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: g */
    public final void mo46465g(List list, iy5 iy5Var) {
        InterfaceC9425rr interfaceC9425rr = this.f42927g;
        interfaceC9425rr.getClass();
        this.f42924d.m58774h(list, iy5Var, interfaceC9425rr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m46466g0() {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 1028, new n22(vn5VarM46460d0) { // from class: com.google.android.gms.internal.ads.sp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
        this.f42926f.m55560g();
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: h */
    public final void mo46467h(int i10, iy5 iy5Var, final zx5 zx5Var, final ey5 ey5Var) {
        final vn5 vn5VarM46474k0 = m46474k0(i10, iy5Var);
        m46458c0(vn5VarM46474k0, 1002, new n22(vn5VarM46474k0, zx5Var, ey5Var) { // from class: com.google.android.gms.internal.ads.to5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    /* JADX INFO: renamed from: h0 */
    public final vn5 m46468h0(iy5 iy5Var) {
        this.f42927g.getClass();
        AbstractC9653xv abstractC9653xvM58771e = iy5Var == null ? null : this.f42924d.m58771e(iy5Var);
        if (iy5Var != null && abstractC9653xvM58771e != null) {
            return m46462e0(abstractC9653xvM58771e, abstractC9653xvM58771e.mo57868o(iy5Var.f50140a, this.f42922b).f58076c, iy5Var);
        }
        int iMo52906f = this.f42927g.mo52906f();
        AbstractC9653xv abstractC9653xvMo52883N0 = this.f42927g.mo52883N0();
        if (iMo52906f >= abstractC9653xvMo52883N0.mo47985a()) {
            abstractC9653xvMo52883N0 = AbstractC9653xv.f59903a;
        }
        return m46462e0(abstractC9653xvMo52883N0, iMo52906f, null);
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: i */
    public final void mo46469i(xn5 xn5Var) {
        this.f42926f.m55556c(xn5Var);
    }

    /* JADX INFO: renamed from: i0 */
    public final vn5 m46470i0() {
        return m46468h0(this.f42924d.m58768b());
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: j */
    public final void mo46471j(final ms5 ms5Var) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1032, new n22(vn5VarM46472j0, ms5Var) { // from class: com.google.android.gms.internal.ads.do5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    /* JADX INFO: renamed from: j0 */
    public final vn5 m46472j0() {
        return m46468h0(this.f42924d.m58769c());
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: k */
    public final void mo46473k(final Object obj, final long j10) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 26, new n22() { // from class: com.google.android.gms.internal.ads.mo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj2) {
                ((xn5) obj2).mo46623l(vn5VarM46472j0, obj, j10);
            }
        });
    }

    /* JADX INFO: renamed from: k0 */
    public final vn5 m46474k0(int i10, iy5 iy5Var) {
        InterfaceC9425rr interfaceC9425rr = this.f42927g;
        interfaceC9425rr.getClass();
        if (iy5Var != null) {
            return this.f42924d.m58771e(iy5Var) != null ? m46468h0(iy5Var) : m46462e0(AbstractC9653xv.f59903a, i10, iy5Var);
        }
        AbstractC9653xv abstractC9653xvMo52883N0 = interfaceC9425rr.mo52883N0();
        if (i10 >= abstractC9653xvMo52883N0.mo47985a()) {
            abstractC9653xvMo52883N0 = AbstractC9653xv.f59903a;
        }
        return m46462e0(abstractC9653xvMo52883N0, i10, null);
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: l */
    public final void mo46475l(final ms5 ms5Var) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, ARPMessageType.MSG_TYPE_VIDEO_PLAY_INFO_UPDATE, new n22(vn5VarM46472j0, ms5Var) { // from class: com.google.android.gms.internal.ads.co5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    public final vn5 m46476l0(C8933ek c8933ek) {
        iy5 iy5Var;
        return (!(c8933ek instanceof lj5) || (iy5Var = ((lj5) c8933ek).f52044h) == null) ? m46460d0() : m46468h0(iy5Var);
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: m */
    public final void mo46477m(final Exception exc) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1030, new n22(vn5VarM46472j0, exc) { // from class: com.google.android.gms.internal.ads.oo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: n */
    public final void mo46478n(final long j10, final int i10) {
        final vn5 vn5VarM46470i0 = m46470i0();
        m46458c0(vn5VarM46470i0, 1021, new n22(vn5VarM46470i0, j10, i10) { // from class: com.google.android.gms.internal.ads.no5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: o */
    public final void mo46479o(final cj5 cj5Var) {
        final vn5 vn5VarM46470i0 = m46470i0();
        m46458c0(vn5VarM46470i0, 1020, new n22() { // from class: com.google.android.gms.internal.ads.lo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((xn5) obj).mo51904k(vn5VarM46470i0, cj5Var);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: p */
    public final void mo46480p(final lv5 lv5Var, final dj5 dj5Var) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1017, new n22() { // from class: com.google.android.gms.internal.ads.ho5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((xn5) obj).mo46625n(vn5VarM46472j0, lv5Var, dj5Var);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: q */
    public final void mo46481q(final String str, final long j10, final long j11) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1008, new n22(vn5VarM46472j0, str, j11, j10) { // from class: com.google.android.gms.internal.ads.qp5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: r */
    public final void mo46482r(final long j10) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1010, new n22(vn5VarM46472j0, j10) { // from class: com.google.android.gms.internal.ads.up5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: s */
    public final void mo46483s(final int i10) {
        final vn5 vn5VarM46460d0 = m46460d0();
        m46458c0(vn5VarM46460d0, 1034, new n22(vn5VarM46460d0, i10) { // from class: com.google.android.gms.internal.ads.po5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: t */
    public final void mo46484t() {
        m12 m12Var = this.f42928h;
        m12Var.getClass();
        m12Var.mo50593i(new Runnable() { // from class: com.google.android.gms.internal.ads.yn5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f60379a.m46466g0();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: u */
    public final void mo46485u() {
        if (this.f42929i) {
            return;
        }
        final vn5 vn5VarM46460d0 = m46460d0();
        this.f42929i = true;
        m46458c0(vn5VarM46460d0, -1, new n22(vn5VarM46460d0) { // from class: com.google.android.gms.internal.ads.ko5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: v */
    public final void mo46486v(final String str) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1019, new n22(vn5VarM46472j0, str) { // from class: com.google.android.gms.internal.ads.jo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: w */
    public final void mo46487w(int i10, iy5 iy5Var, final zx5 zx5Var, final ey5 ey5Var, final int i11) {
        final vn5 vn5VarM46474k0 = m46474k0(i10, iy5Var);
        m46458c0(vn5VarM46474k0, 1000, new n22(vn5VarM46474k0, zx5Var, ey5Var, i11) { // from class: com.google.android.gms.internal.ads.ro5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.uy5
    /* JADX INFO: renamed from: x */
    public final void mo46488x(int i10, iy5 iy5Var, final ey5 ey5Var) {
        final vn5 vn5VarM46474k0 = m46474k0(i10, iy5Var);
        m46458c0(vn5VarM46474k0, 1004, new n22() { // from class: com.google.android.gms.internal.ads.wo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
                ((xn5) obj).mo51903i(vn5VarM46474k0, ey5Var);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: y */
    public final void mo46489y(final cj5 cj5Var) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1015, new n22(vn5VarM46472j0, cj5Var) { // from class: com.google.android.gms.internal.ads.fo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.un5
    /* JADX INFO: renamed from: z */
    public final void mo46490z(final int i10, final int i11, final boolean z10) {
        final vn5 vn5VarM46472j0 = m46472j0();
        m46458c0(vn5VarM46472j0, 1033, new n22(vn5VarM46472j0, i10, i11, z10) { // from class: com.google.android.gms.internal.ads.vo5
            @Override // com.google.android.gms.internal.ads.n22
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46321a(Object obj) {
            }
        });
    }
}
