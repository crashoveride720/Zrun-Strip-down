package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzt;
import java.util.concurrent.atomic.AtomicReference;
import p457le.InterfaceC15718a;
import p680vd.InterfaceC19415o2;

/* JADX INFO: loaded from: classes4.dex */
public final class c43 implements InterfaceC15718a, gg1, ue1, re1, hf1, kh1, l23, gn1 {

    /* JADX INFO: renamed from: a */
    public final f73 f45096a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference f45097b = new AtomicReference();

    /* JADX INFO: renamed from: c */
    public final AtomicReference f45098c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    public final AtomicReference f45099d = new AtomicReference();

    /* JADX INFO: renamed from: e */
    public final AtomicReference f45100e = new AtomicReference();

    /* JADX INFO: renamed from: f */
    public final AtomicReference f45101f = new AtomicReference();

    /* JADX INFO: renamed from: g */
    public final AtomicReference f45102g = new AtomicReference();

    /* JADX INFO: renamed from: h */
    public final AtomicReference f45103h = new AtomicReference();

    /* JADX INFO: renamed from: i */
    public final AtomicReference f45104i = new AtomicReference();

    /* JADX INFO: renamed from: j */
    public c43 f45105j = null;

    public c43(f73 f73Var) {
        this.f45096a = f73Var;
    }

    /* JADX INFO: renamed from: B */
    public final void m47611B(hn0 hn0Var) {
        this.f45099d.set(hn0Var);
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: E */
    public final void mo47612E() {
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo47612E();
        } else {
            c23.m47563a(this.f45099d, new b23() { // from class: com.google.android.gms.internal.ads.r33
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((hn0) obj).mo49389J0();
                }
            });
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m47613F(InterfaceC15718a interfaceC15718a) {
        this.f45097b.set(interfaceC15718a);
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: G0 */
    public final void mo47614G0() {
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo47614G0();
        } else {
            c23.m47563a(this.f45100e, new b23() { // from class: com.google.android.gms.internal.ads.y33
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((sm0) obj).mo54748K0();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: H */
    public final void mo47615H(final mm0 mm0Var, final String str, final String str2) {
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo47615H(mm0Var, str, str2);
            return;
        }
        c23.m47563a(this.f45099d, new b23() { // from class: com.google.android.gms.internal.ads.g33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                mm0 mm0Var2 = mm0Var;
                ((hn0) obj).mo49393r4(new un0(mm0Var2.mo51404k(), mm0Var2.mo51405p()));
            }
        });
        c23.m47563a(this.f45101f, new b23() { // from class: com.google.android.gms.internal.ads.i33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                mm0 mm0Var2 = mm0Var;
                ((mn0) obj).m52980R1(new un0(mm0Var2.mo51404k(), mm0Var2.mo51405p()), str, str2);
            }
        });
        c23.m47563a(this.f45100e, new b23() { // from class: com.google.android.gms.internal.ads.j33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((sm0) obj).mo54749Q4(mm0Var);
            }
        });
        c23.m47563a(this.f45102g, new b23() { // from class: com.google.android.gms.internal.ads.k33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((nm0) obj).m53515R1(mm0Var, str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: J */
    public final void m47616J(InterfaceC19415o2 interfaceC19415o2) {
        this.f45103h.set(interfaceC19415o2);
    }

    @Deprecated
    /* JADX INFO: renamed from: K */
    public final void m47617K(sm0 sm0Var) {
        this.f45100e.set(sm0Var);
    }

    /* JADX INFO: renamed from: M */
    public final void m47618M(ke3 ke3Var) {
        this.f45104i.set(ke3Var);
    }

    /* JADX INFO: renamed from: N */
    public final void m47619N(mn0 mn0Var) {
        this.f45101f.set(mn0Var);
    }

    @Deprecated
    /* JADX INFO: renamed from: O */
    public final void m47620O(nm0 nm0Var) {
        this.f45102g.set(nm0Var);
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: T */
    public final void mo47621T() {
    }

    @Override // com.google.android.gms.internal.ads.l23
    /* JADX INFO: renamed from: a */
    public final void mo47622a(l23 l23Var) {
        this.f45105j = (c43) l23Var;
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final void mo46416e() {
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo46416e();
        } else {
            c23.m47563a(this.f45098c, new b23() { // from class: com.google.android.gms.internal.ads.t33
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((ln0) obj).mo50165i();
                }
            });
            c23.m47563a(this.f45100e, new b23() { // from class: com.google.android.gms.internal.ads.z33
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((sm0) obj).mo54752i();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.kh1
    /* JADX INFO: renamed from: g */
    public final void mo47623g(final zzt zztVar) {
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo47623g(zztVar);
        } else {
            c23.m47563a(this.f45103h, new b23() { // from class: com.google.android.gms.internal.ads.n33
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
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo47624h(zzeVar);
            return;
        }
        AtomicReference atomicReference = this.f45099d;
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.l33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((hn0) obj).mo49391e3(zzeVar);
            }
        });
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.m33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((hn0) obj).mo49390d(zzeVar.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: i */
    public final void mo47625i() {
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo47625i();
        } else {
            c23.m47563a(this.f45100e, new b23() { // from class: com.google.android.gms.internal.ads.x33
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((sm0) obj).mo54751e();
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m47626j(ln0 ln0Var) {
        this.f45098c.set(ln0Var);
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: k */
    public final void mo47627k() {
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo47627k();
        } else {
            c23.m47563a(this.f45100e, new b23() { // from class: com.google.android.gms.internal.ads.w33
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                    ((sm0) obj).mo54747I0();
                }
            });
        }
    }

    @Override // p457le.InterfaceC15718a
    /* JADX INFO: renamed from: n */
    public final void mo47628n() {
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo47628n();
        } else {
            c23.m47563a(this.f45097b, new b23() { // from class: com.google.android.gms.internal.ads.b43
                @Override // com.google.android.gms.internal.ads.b23
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46018a(Object obj) {
                    ((InterfaceC15718a) obj).mo47628n();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: o */
    public final void mo47629o() {
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo47629o();
            return;
        }
        AtomicReference atomicReference = this.f45099d;
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.s33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((hn0) obj).mo49392i();
            }
        });
        c23.m47563a(this.f45100e, new b23() { // from class: com.google.android.gms.internal.ads.u33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((sm0) obj).mo54745G0();
            }
        });
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.p33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((hn0) obj).mo49388I0();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ue1
    /* JADX INFO: renamed from: q */
    public final void mo47630q(final zze zzeVar) {
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo47630q(zzeVar);
            return;
        }
        final int i10 = zzeVar.zza;
        AtomicReference atomicReference = this.f45098c;
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.o33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((ln0) obj).mo50163a(zzeVar);
            }
        });
        c23.m47563a(atomicReference, new b23() { // from class: com.google.android.gms.internal.ads.e33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((ln0) obj).mo50164c(i10);
            }
        });
        c23.m47563a(this.f45100e, new b23() { // from class: com.google.android.gms.internal.ads.f33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((sm0) obj).mo54750S0(i10);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.re1
    /* JADX INFO: renamed from: t */
    public final void mo47631t() {
        c43 c43Var = this.f45105j;
        if (c43Var != null) {
            c43Var.mo47631t();
            return;
        }
        this.f45096a.m49091b();
        c23.m47563a(this.f45099d, new b23() { // from class: com.google.android.gms.internal.ads.q33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((hn0) obj).mo49387G0();
            }
        });
        c23.m47563a(this.f45100e, new b23() { // from class: com.google.android.gms.internal.ads.v33
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((sm0) obj).mo54746H0();
            }
        });
        c23.m47563a(this.f45104i, new b23() { // from class: com.google.android.gms.internal.ads.a43
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) {
                ((ke3) obj).m51786a();
            }
        });
    }
}
