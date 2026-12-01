package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class uw1 extends g80 {

    /* JADX INFO: renamed from: a */
    public final String f58145a;

    /* JADX INFO: renamed from: b */
    public final as1 f58146b;

    /* JADX INFO: renamed from: c */
    public final gs1 f58147c;

    public uw1(String str, as1 as1Var, gs1 gs1Var) {
        this.f58145a = str;
        this.f58146b = as1Var;
        this.f58147c = gs1Var;
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: G0 */
    public final String mo50215G0() throws RemoteException {
        return this.f58147c.m49910i();
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: H0 */
    public final Bundle mo50216H0() throws RemoteException {
        return this.f58147c.m49908h();
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: I0 */
    public final InterfaceC19475y2 mo50217I0() throws RemoteException {
        return this.f58147c.m49917l0();
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: L0 */
    public final void mo50218L0() throws RemoteException {
        this.f58146b.mo46531a();
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: O0 */
    public final l70 mo50219O0() throws RemoteException {
        return this.f58147c.m49919m0();
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: P0 */
    public final InterfaceC19071a mo50220P0() throws RemoteException {
        return this.f58147c.m49916l();
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: e */
    public final String mo50221e() throws RemoteException {
        return this.f58147c.m49923q();
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: g */
    public final String mo50222g() throws RemoteException {
        return this.f58145a;
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: i */
    public final t70 mo50223i() throws RemoteException {
        return this.f58147c.m49924r();
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: j */
    public final String mo50224j() throws RemoteException {
        return this.f58147c.m49906g();
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: k */
    public final InterfaceC19071a mo50225k() throws RemoteException {
        return BinderC19072b.m92462n1(this.f58146b);
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: k0 */
    public final void mo50226k0(Bundle bundle) throws RemoteException {
        this.f58146b.m46529Y(bundle);
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: p */
    public final String mo50227p() throws RemoteException {
        return this.f58147c.m49896b();
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: p0 */
    public final void mo50228p0(Bundle bundle) throws RemoteException {
        this.f58146b.m46527W(bundle);
    }

    @Override // com.google.android.gms.internal.ads.h80
    /* JADX INFO: renamed from: t2 */
    public final boolean mo50229t2(Bundle bundle) throws RemoteException {
        return this.f58146b.m46528X(bundle);
    }

    @Override // com.google.android.gms.internal.ads.h80
    public final List zzc() throws RemoteException {
        return this.f58147c.m49898c();
    }
}
