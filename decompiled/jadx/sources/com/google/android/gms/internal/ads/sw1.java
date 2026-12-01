package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class sw1 extends e80 {

    /* JADX INFO: renamed from: a */
    public final String f56665a;

    /* JADX INFO: renamed from: b */
    public final as1 f56666b;

    /* JADX INFO: renamed from: c */
    public final gs1 f56667c;

    public sw1(String str, as1 as1Var, gs1 gs1Var) {
        this.f56665a = str;
        this.f56666b = as1Var;
        this.f56667c = gs1Var;
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: G0 */
    public final String mo49115G0() throws RemoteException {
        return this.f56667c.m49910i();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: H0 */
    public final String mo49116H0() throws RemoteException {
        return this.f56667c.m49918m();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: I0 */
    public final Bundle mo49117I0() throws RemoteException {
        return this.f56667c.m49908h();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: J0 */
    public final void mo49118J0() throws RemoteException {
        this.f56666b.mo46531a();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: K0 */
    public final InterfaceC19475y2 mo49119K0() throws RemoteException {
        return this.f56667c.m49917l0();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: L0 */
    public final String mo49120L0() throws RemoteException {
        return this.f56667c.m49920n();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: N0 */
    public final InterfaceC19071a mo49121N0() throws RemoteException {
        return this.f56667c.m49916l();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: e */
    public final double mo49122e() throws RemoteException {
        return this.f56667c.m49921o();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: g */
    public final l70 mo49123g() throws RemoteException {
        return this.f56667c.m49919m0();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: i */
    public final t70 mo49124i() throws RemoteException {
        return this.f56667c.m49922p();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: i0 */
    public final boolean mo49125i0(Bundle bundle) throws RemoteException {
        return this.f56666b.m46528X(bundle);
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: j */
    public final String mo49126j() throws RemoteException {
        return this.f56667c.m49906g();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: k */
    public final InterfaceC19071a mo49127k() throws RemoteException {
        return BinderC19072b.m92462n1(this.f56666b);
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: k0 */
    public final void mo49128k0(Bundle bundle) throws RemoteException {
        this.f56666b.m46527W(bundle);
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: l */
    public final String mo49129l() throws RemoteException {
        return this.f56665a;
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: p */
    public final String mo49130p() throws RemoteException {
        return this.f56667c.m49896b();
    }

    @Override // com.google.android.gms.internal.ads.f80
    /* JADX INFO: renamed from: y1 */
    public final void mo49131y1(Bundle bundle) throws RemoteException {
        this.f56666b.m46529Y(bundle);
    }

    @Override // com.google.android.gms.internal.ads.f80
    public final List zzc() throws RemoteException {
        return this.f56667c.m49898c();
    }
}
