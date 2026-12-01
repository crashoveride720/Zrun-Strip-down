package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class vg2 extends wm0 implements cg1 {

    /* JADX INFO: renamed from: a */
    public xm0 f58471a;

    /* JADX INFO: renamed from: b */
    public bg1 f58472b;

    /* JADX INFO: renamed from: c */
    public rn1 f58473c;

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: F0 */
    public final synchronized void mo46298F0(InterfaceC19071a interfaceC19071a, int i10) throws RemoteException {
        rn1 rn1Var = this.f58473c;
        if (rn1Var != null) {
            String str = ((yj2) rn1Var).f60300c.f49242a;
            int i11 = C21183m1.f102850b;
            C0195o.m907f("Fail to initialize adapter ".concat(String.valueOf(str)));
        }
    }

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: G */
    public final synchronized void mo46299G(InterfaceC19071a interfaceC19071a) throws RemoteException {
        rn1 rn1Var = this.f58473c;
        if (rn1Var != null) {
            final hf2 hf2Var = ((yj2) rn1Var).f60300c;
            final z43 z43Var = ((yj2) rn1Var).f60299b;
            final l53 l53Var = ((yj2) rn1Var).f60298a;
            final yj2 yj2Var = (yj2) rn1Var;
            ((yj2) rn1Var).f60301d.m47033c().execute(new Runnable(yj2Var, l53Var, z43Var, hf2Var) { // from class: com.google.android.gms.internal.ads.xj2

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ l53 f59754a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ z43 f59755b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ hf2 f59756c;

                {
                    this.f59754a = l53Var;
                    this.f59755b = z43Var;
                    this.f59756c = hf2Var;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    bk2.m47030e(this.f59754a, this.f59755b, this.f59756c);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: J5 */
    public final synchronized void mo46300J5(InterfaceC19071a interfaceC19071a) throws RemoteException {
        xm0 xm0Var = this.f58471a;
        if (xm0Var != null) {
            ((ak2) xm0Var).f42812b.mo45060B();
        }
    }

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: L1 */
    public final synchronized void mo46301L1(InterfaceC19071a interfaceC19071a) throws RemoteException {
        xm0 xm0Var = this.f58471a;
        if (xm0Var != null) {
            ((ak2) xm0Var).f42814d.mo47391t(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: T */
    public final synchronized void mo46302T(InterfaceC19071a interfaceC19071a) throws RemoteException {
        xm0 xm0Var = this.f58471a;
        if (xm0Var != null) {
            ((ak2) xm0Var).f42811a.mo46410H0();
        }
    }

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: W */
    public final synchronized void mo46303W(InterfaceC19071a interfaceC19071a) throws RemoteException {
        xm0 xm0Var = this.f58471a;
        if (xm0Var != null) {
            xm0Var.mo46303W(interfaceC19071a);
        }
    }

    /* JADX INFO: renamed from: b6 */
    public final synchronized void m56964b6(xm0 xm0Var) {
        this.f58471a = xm0Var;
    }

    /* JADX INFO: renamed from: c6 */
    public final synchronized void m56965c6(rn1 rn1Var) {
        this.f58473c = rn1Var;
    }

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: d0 */
    public final synchronized void mo46304d0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        xm0 xm0Var = this.f58471a;
        if (xm0Var != null) {
            ((ak2) xm0Var).f42813c.m58692R0();
        }
    }

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: g0 */
    public final synchronized void mo46305g0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        xm0 xm0Var = this.f58471a;
        if (xm0Var != null) {
            ((ak2) xm0Var).f42813c.m58691G0();
        }
    }

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: h5 */
    public final synchronized void mo46306h5(InterfaceC19071a interfaceC19071a, zzcdf zzcdfVar) throws RemoteException {
        xm0 xm0Var = this.f58471a;
        if (xm0Var != null) {
            ((ak2) xm0Var).f42814d.mo47391t(zzcdfVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: q4 */
    public final synchronized void mo46307q4(InterfaceC19071a interfaceC19071a) throws RemoteException {
        bg1 bg1Var = this.f58472b;
        if (bg1Var != null) {
            bg1Var.mo46957k();
        }
    }

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: w4 */
    public final synchronized void mo46308w4(InterfaceC19071a interfaceC19071a, int i10) throws RemoteException {
        bg1 bg1Var = this.f58472b;
        if (bg1Var != null) {
            bg1Var.mo46955b(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.cg1
    /* JADX INFO: renamed from: w5 */
    public final synchronized void mo47777w5(bg1 bg1Var) {
        this.f58472b = bg1Var;
    }

    @Override // com.google.android.gms.internal.ads.xm0
    /* JADX INFO: renamed from: x0 */
    public final synchronized void mo46309x0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        xm0 xm0Var = this.f58471a;
        if (xm0Var != null) {
            ((ak2) xm0Var).f42814d.mo47390k();
        }
    }
}
