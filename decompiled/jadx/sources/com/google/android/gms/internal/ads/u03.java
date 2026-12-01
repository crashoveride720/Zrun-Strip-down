package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzt;
import java.util.concurrent.atomic.AtomicReference;
import p680vd.InterfaceC19415o2;
import p756yd.InterfaceC20626c0;

/* JADX INFO: loaded from: classes4.dex */
public final class u03 implements ue1, sg1, l23, InterfaceC20626c0, kh1, hf1, gn1 {

    /* JADX INFO: renamed from: a */
    public final f73 f57722a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference f57723b = new AtomicReference();

    /* JADX INFO: renamed from: c */
    public final AtomicReference f57724c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    public final AtomicReference f57725d = new AtomicReference();

    /* JADX INFO: renamed from: e */
    public final AtomicReference f57726e = new AtomicReference();

    /* JADX INFO: renamed from: f */
    public final AtomicReference f57727f = new AtomicReference();

    /* JADX INFO: renamed from: g */
    public final AtomicReference f57728g = new AtomicReference();

    /* JADX INFO: renamed from: h */
    public final AtomicReference f57729h = new AtomicReference();

    /* JADX INFO: renamed from: i */
    public u03 f57730i = null;

    public u03(f73 f73Var) {
        this.f57722a = f73Var;
    }

    /* JADX INFO: renamed from: e */
    public static u03 m56388e(u03 u03Var) {
        u03 u03Var2 = new u03(u03Var.f57722a);
        u03Var2.f57730i = u03Var;
        return u03Var2;
    }

    /* JADX INFO: renamed from: B */
    public final void m56389B() {
        u03 u03Var = this.f57730i;
        if (u03Var != null) {
            u03Var.m56389B();
            return;
        }
        this.f57722a.m49091b();
        c23.m47563a(this.f57724c, new b23() { // from class: com.google.android.gms.internal.ads.o03
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC9358py) obj).m54480k();
            }
        });
        c23.m47563a(this.f57725d, new b23() { // from class: com.google.android.gms.internal.ads.s03
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC9469sy) obj).zzc();
            }
        });
        c23.m47563a(this.f57729h, new b23() { // from class: com.google.android.gms.internal.ads.t03
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) {
                ((ke3) obj).m51786a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: E */
    public final void mo47612E() {
        u03 u03Var = this.f57730i;
        if (u03Var != null) {
            u03Var.mo47612E();
        } else {
            c23.m47563a(this.f57725d, new b23() { // from class: com.google.android.gms.internal.ads.r03
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((InterfaceC9469sy) obj).mo50966G0();
                }
            });
        }
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: H0 */
    public final void mo46410H0() {
        u03 u03Var = this.f57730i;
        if (u03Var != null) {
            u03Var.mo46410H0();
            return;
        }
        c23.m47563a(this.f57727f, new b23() { // from class: com.google.android.gms.internal.ads.h03
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) {
                ((InterfaceC20626c0) obj).mo46410H0();
            }
        });
        AtomicReference atomicReference = this.f57725d;
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.p03
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC9469sy) obj).mo50970p();
            }
        });
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.q03
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC9469sy) obj).mo50969i();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.sg1
    /* JADX INFO: renamed from: K0 */
    public final void mo50738K0() {
        u03 u03Var = this.f57730i;
        if (u03Var != null) {
            u03Var.mo50738K0();
        } else {
            c23.m47563a(this.f57726e, new b23() { // from class: com.google.android.gms.internal.ads.d03
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) {
                    ((sg1) obj).mo50738K0();
                }
            });
        }
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: K4 */
    public final void mo46411K4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Q3 */
    public final void mo46412Q3() {
        u03 u03Var = this.f57730i;
        if (u03Var != null) {
            u03Var.mo46412Q3();
        } else {
            c23.m47563a(this.f57727f, new b23() { // from class: com.google.android.gms.internal.ads.f03
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) {
                    ((InterfaceC20626c0) obj).mo46412Q3();
                }
            });
        }
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: R1 */
    public final void mo46413R1() {
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: T */
    public final void mo47621T() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: U3 */
    public final void mo46414U3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Z4 */
    public final void mo46415Z4(final int i10) {
        u03 u03Var = this.f57730i;
        if (u03Var != null) {
            u03Var.mo46415Z4(i10);
        } else {
            c23.m47563a(this.f57727f, new b23() { // from class: com.google.android.gms.internal.ads.l03
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) {
                    ((InterfaceC20626c0) obj).mo46415Z4(i10);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.l23
    /* JADX INFO: renamed from: a */
    public final void mo47622a(l23 l23Var) {
        this.f57730i = (u03) l23Var;
    }

    @Override // com.google.android.gms.internal.ads.kh1
    /* JADX INFO: renamed from: g */
    public final void mo47623g(final zzt zztVar) {
        u03 u03Var = this.f57730i;
        if (u03Var != null) {
            u03Var.mo47623g(zztVar);
        } else {
            c23.m47563a(this.f57728g, new b23() { // from class: com.google.android.gms.internal.ads.n03
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((InterfaceC19415o2) obj).mo93557p5(zztVar);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.hf1
    /* JADX INFO: renamed from: h */
    public final void mo47624h(final zze zzeVar) {
        u03 u03Var = this.f57730i;
        if (u03Var != null) {
            u03Var.mo47624h(zzeVar);
        } else {
            c23.m47563a(this.f57725d, new b23() { // from class: com.google.android.gms.internal.ads.m03
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((InterfaceC9469sy) obj).mo50968h0(zzeVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m56390i(InterfaceC9320oy interfaceC9320oy) {
        this.f57723b.set(interfaceC9320oy);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: i4 */
    public final void mo46417i4() {
    }

    /* JADX INFO: renamed from: j */
    public final void m56391j(InterfaceC9469sy interfaceC9469sy) {
        this.f57725d.set(interfaceC9469sy);
    }

    /* JADX INFO: renamed from: k */
    public final void m56392k(InterfaceC20626c0 interfaceC20626c0) {
        this.f57727f.set(interfaceC20626c0);
    }

    /* JADX INFO: renamed from: n */
    public final void m56393n(InterfaceC19415o2 interfaceC19415o2) {
        this.f57728g.set(interfaceC19415o2);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: n1 */
    public final void mo46418n1() {
    }

    /* JADX INFO: renamed from: o */
    public final void m56394o(ke3 ke3Var) {
        this.f57729h.set(ke3Var);
    }

    @Override // com.google.android.gms.internal.ads.ue1
    /* JADX INFO: renamed from: q */
    public final void mo47630q(final zze zzeVar) {
        u03 u03Var = this.f57730i;
        if (u03Var != null) {
            u03Var.mo47630q(zzeVar);
            return;
        }
        AtomicReference atomicReference = this.f57723b;
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.j03
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC9320oy) obj).mo49698Z(zzeVar);
            }
        });
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.k03
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC9320oy) obj).mo49699b(zzeVar.zza);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public final void m56395t(final InterfaceC9208ly interfaceC9208ly) {
        u03 u03Var = this.f57730i;
        if (u03Var != null) {
            u03Var.m56395t(interfaceC9208ly);
        } else {
            c23.m47563a(this.f57723b, new b23() { // from class: com.google.android.gms.internal.ads.i03
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((InterfaceC9320oy) obj).mo49700z1(interfaceC9208ly);
                }
            });
        }
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v3 */
    public final void mo46419v3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v4 */
    public final void mo46420v4() {
        u03 u03Var = this.f57730i;
        if (u03Var != null) {
            u03Var.mo46420v4();
        } else {
            c23.m47563a(this.f57727f, new b23() { // from class: com.google.android.gms.internal.ads.g03
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) {
                    ((InterfaceC20626c0) obj).mo46420v4();
                }
            });
        }
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: z0 */
    public final void mo46421z0() {
    }
}
