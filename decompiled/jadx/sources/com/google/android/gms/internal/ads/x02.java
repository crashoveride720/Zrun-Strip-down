package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import p680vd.InterfaceC19326a;

/* JADX INFO: loaded from: classes4.dex */
public final class x02 implements ai1, gg1, ue1, lf1, InterfaceC19326a, nk1 {

    /* JADX INFO: renamed from: a */
    public final C9396qz f59457a;

    /* JADX INFO: renamed from: b */
    public boolean f59458b = false;

    public x02(C9396qz c9396qz, s23 s23Var) {
        this.f59457a = c9396qz;
        c9396qz.m54892c(2);
        if (s23Var != null) {
            c9396qz.m54892c(1101);
        }
    }

    @Override // p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final synchronized void mo45060B() {
        boolean z10 = this.f59458b;
        C9396qz c9396qz = this.f59457a;
        if (z10) {
            c9396qz.m54892c(8);
        } else {
            c9396qz.m54892c(7);
            this.f59458b = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final synchronized void mo46223F() {
        this.f59457a.m54892c(6);
    }

    @Override // com.google.android.gms.internal.ads.nk1
    /* JADX INFO: renamed from: K */
    public final void mo52329K(boolean z10) {
        this.f59457a.m54892c(true != z10 ? 1106 : 1105);
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: M */
    public final void mo46269M(zzcch zzcchVar) {
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: N */
    public final void mo46270N(final l53 l53Var) {
        this.f59457a.m54891b(new InterfaceC9359pz() { // from class: com.google.android.gms.internal.ads.w02
            @Override // com.google.android.gms.internal.ads.InterfaceC9359pz
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46920a(y20 y20Var) {
                C9694yz c9694yzM52203Q = y20Var.m58077E().m52203Q();
                m20 m20VarM52203Q = y20Var.m58077E().m58851l0().m52203Q();
                m20VarM52203Q.m52572A(l53Var.f51866b.f51171b.f45117b);
                c9694yzM52203Q.m58440B(m20VarM52203Q);
                y20Var.m58078F(c9694yzM52203Q);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.nk1
    /* JADX INFO: renamed from: P0 */
    public final void mo52330P0() {
        this.f59457a.m54892c(1109);
    }

    @Override // com.google.android.gms.internal.ads.nk1
    /* JADX INFO: renamed from: Q */
    public final void mo52331Q(boolean z10) {
        this.f59457a.m54892c(true != z10 ? 1108 : 1107);
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final void mo46416e() {
        this.f59457a.m54892c(3);
    }

    @Override // com.google.android.gms.internal.ads.nk1
    /* JADX INFO: renamed from: j */
    public final void mo52332j(final t10 t10Var) {
        InterfaceC9359pz interfaceC9359pz = new InterfaceC9359pz() { // from class: com.google.android.gms.internal.ads.u02
            @Override // com.google.android.gms.internal.ads.InterfaceC9359pz
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46920a(y20 y20Var) {
                y20Var.m58081I(t10Var);
            }
        };
        C9396qz c9396qz = this.f59457a;
        c9396qz.m54891b(interfaceC9359pz);
        c9396qz.m54892c(1102);
    }

    @Override // com.google.android.gms.internal.ads.nk1
    /* JADX INFO: renamed from: n */
    public final void mo52333n(final t10 t10Var) {
        InterfaceC9359pz interfaceC9359pz = new InterfaceC9359pz() { // from class: com.google.android.gms.internal.ads.v02
            @Override // com.google.android.gms.internal.ads.InterfaceC9359pz
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46920a(y20 y20Var) {
                y20Var.m58081I(t10Var);
            }
        };
        C9396qz c9396qz = this.f59457a;
        c9396qz.m54891b(interfaceC9359pz);
        c9396qz.m54892c(1104);
    }

    @Override // com.google.android.gms.internal.ads.ue1
    /* JADX INFO: renamed from: q */
    public final void mo47630q(zze zzeVar) {
        switch (zzeVar.zza) {
            case 1:
                this.f59457a.m54892c(101);
                break;
            case 2:
                this.f59457a.m54892c(102);
                break;
            case 3:
                this.f59457a.m54892c(5);
                break;
            case 4:
                this.f59457a.m54892c(103);
                break;
            case 5:
                this.f59457a.m54892c(104);
                break;
            case 6:
                this.f59457a.m54892c(105);
                break;
            case 7:
                this.f59457a.m54892c(106);
                break;
            default:
                this.f59457a.m54892c(4);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.nk1
    /* JADX INFO: renamed from: v0 */
    public final void mo52334v0(final t10 t10Var) {
        InterfaceC9359pz interfaceC9359pz = new InterfaceC9359pz() { // from class: com.google.android.gms.internal.ads.t02
            @Override // com.google.android.gms.internal.ads.InterfaceC9359pz
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46920a(y20 y20Var) {
                y20Var.m58081I(t10Var);
            }
        };
        C9396qz c9396qz = this.f59457a;
        c9396qz.m54891b(interfaceC9359pz);
        c9396qz.m54892c(1103);
    }
}
