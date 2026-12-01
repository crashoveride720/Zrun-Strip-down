package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import p680vd.AbstractBinderC19401m0;
import p680vd.InterfaceC19371h0;

/* JADX INFO: loaded from: classes4.dex */
public final class wl2 extends AbstractBinderC19401m0 {

    /* JADX INFO: renamed from: a */
    public final gn2 f59167a;

    public wl2(Context context, ly0 ly0Var, s53 s53Var, qs1 qs1Var, InterfaceC19371h0 interfaceC19371h0) {
        jn2 jn2Var = new jn2(qs1Var, ly0Var.mo46768e());
        jn2Var.m51436a(interfaceC19371h0);
        this.f59167a = new gn2(new tn2(ly0Var, context, jn2Var, s53Var), s53Var.m55460K());
    }

    @Override // p680vd.InterfaceC19407n0
    /* JADX INFO: renamed from: G0 */
    public final synchronized String mo57477G0() {
        return this.f59167a.m49797c();
    }

    @Override // p680vd.InterfaceC19407n0
    /* JADX INFO: renamed from: H0 */
    public final synchronized String mo57478H0() {
        return this.f59167a.m49798d();
    }

    @Override // p680vd.InterfaceC19407n0
    /* JADX INFO: renamed from: e */
    public final synchronized boolean mo57479e() throws RemoteException {
        return this.f59167a.m49795a();
    }

    @Override // p680vd.InterfaceC19407n0
    /* JADX INFO: renamed from: g4 */
    public final synchronized void mo57480g4(zzm zzmVar, int i10) throws RemoteException {
        this.f59167a.m49796b(zzmVar, i10);
    }

    @Override // p680vd.InterfaceC19407n0
    /* JADX INFO: renamed from: l4 */
    public final void mo57481l4(zzm zzmVar) throws RemoteException {
        this.f59167a.m49796b(zzmVar, 1);
    }
}
