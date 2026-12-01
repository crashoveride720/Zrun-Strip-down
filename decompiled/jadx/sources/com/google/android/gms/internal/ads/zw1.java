package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Collections;
import java.util.List;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.InterfaceC19336b2;
import p680vd.InterfaceC19355e2;
import p680vd.InterfaceC19415o2;
import p680vd.InterfaceC19457v2;
import p680vd.InterfaceC19475y2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class zw1 extends i90 {

    /* JADX INFO: renamed from: a */
    public final String f61331a;

    /* JADX INFO: renamed from: b */
    public final as1 f61332b;

    /* JADX INFO: renamed from: c */
    public final gs1 f61333c;

    /* JADX INFO: renamed from: d */
    public final j22 f61334d;

    public zw1(String str, as1 as1Var, gs1 gs1Var, j22 j22Var) {
        this.f61331a = str;
        this.f61332b = as1Var;
        this.f61333c = gs1Var;
        this.f61334d = j22Var;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: C */
    public final InterfaceC19457v2 mo50252C() throws RemoteException {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43715V7)).booleanValue()) {
            return this.f61332b.m49146d();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: G0 */
    public final List mo50253G0() throws RemoteException {
        return this.f61333c.m49898c();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: H0 */
    public final t70 mo50254H0() throws RemoteException {
        return this.f61333c.m49922p();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: I0 */
    public final String mo50255I0() throws RemoteException {
        return this.f61333c.m49923q();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: J0 */
    public final double mo50256J0() throws RemoteException {
        return this.f61333c.m49921o();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: K0 */
    public final String mo50257K0() throws RemoteException {
        return this.f61333c.m49918m();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: L0 */
    public final String mo50258L0() throws RemoteException {
        return this.f61333c.m49910i();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: M0 */
    public final String mo50259M0() throws RemoteException {
        return this.f61333c.m49920n();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: N0 */
    public final l70 mo50260N0() throws RemoteException {
        return this.f61333c.m49919m0();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: O0 */
    public final InterfaceC19475y2 mo50261O0() throws RemoteException {
        return this.f61333c.m49917l0();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: P0 */
    public final String mo51186P0() throws RemoteException {
        return this.f61331a;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: P4 */
    public final void mo51187P4(Bundle bundle) throws RemoteException {
        this.f61332b.m46529Y(bundle);
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: Z2 */
    public final void mo51188Z2(InterfaceC19415o2 interfaceC19415o2) throws RemoteException {
        try {
            if (!interfaceC19415o2.mo93556G0()) {
                this.f61334d.m51084b();
            }
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m903b("Error in making CSI ping for reporting paid event callback", e10);
        }
        this.f61332b.m46505A(interfaceC19415o2);
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: a4 */
    public final void mo51189a4(InterfaceC19336b2 interfaceC19336b2) throws RemoteException {
        this.f61332b.m46543l(interfaceC19336b2);
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: b3 */
    public final void mo51190b3(InterfaceC19355e2 interfaceC19355e2) throws RemoteException {
        this.f61332b.m46542k(interfaceC19355e2);
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: e */
    public final String mo50262e() throws RemoteException {
        return this.f61333c.m49906g();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: e0 */
    public final boolean mo51191e0() {
        return this.f61332b.m46547p();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: g */
    public final void mo51192g() throws RemoteException {
        this.f61332b.mo46531a();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: h4 */
    public final void mo51193h4(long j10) {
        as1 as1Var = this.f61332b;
        if (as1Var == null || as1Var.m49147e() == null) {
            return;
        }
        as1Var.m49147e().m51778b(j10);
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: i */
    public final String mo50263i() throws RemoteException {
        return this.f61333c.m49896b();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: j5 */
    public final boolean mo51194j5(Bundle bundle) throws RemoteException {
        return this.f61332b.m46528X(bundle);
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: m */
    public final InterfaceC19071a mo50264m() throws RemoteException {
        return BinderC19072b.m92462n1(this.f61332b);
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: m3 */
    public final void mo51195m3(g90 g90Var) throws RemoteException {
        this.f61332b.m46540h0(g90Var);
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: q */
    public final List mo50265q() throws RemoteException {
        return mo51198u() ? this.f61333c.m49902e() : Collections.EMPTY_LIST;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: r */
    public final long mo51196r() {
        as1 as1Var = this.f61332b;
        if (as1Var == null || as1Var.m49147e() == null) {
            return 0L;
        }
        return as1Var.m49147e().m51777a();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: t */
    public final void mo51197t() throws RemoteException {
        this.f61332b.m46541i0();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: u */
    public final boolean mo51198u() throws RemoteException {
        gs1 gs1Var = this.f61333c;
        return (gs1Var.m49902e().isEmpty() || gs1Var.m49904f() == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: v */
    public final q70 mo51199v() throws RemoteException {
        return this.f61332b.m46556z().m48343a();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: v5 */
    public final void mo51200v5(Bundle bundle) throws RemoteException {
        this.f61332b.m46527W(bundle);
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: w */
    public final Bundle mo51201w() throws RemoteException {
        return this.f61333c.m49908h();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: w2 */
    public final void mo50266w2(Bundle bundle) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43844cf)).booleanValue()) {
            this.f61332b.m46506B(bundle);
        }
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: x */
    public final void mo51202x() {
        this.f61332b.m46544m();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: y */
    public final void mo51203y() {
        this.f61332b.m46545n();
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: z */
    public final InterfaceC19071a mo50267z() throws RemoteException {
        return this.f61333c.m49916l();
    }
}
