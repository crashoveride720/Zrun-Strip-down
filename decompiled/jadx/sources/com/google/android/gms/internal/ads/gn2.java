package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import p680vd.InterfaceC19457v2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class gn2 {

    /* JADX INFO: renamed from: a */
    public final mn2 f48421a;

    /* JADX INFO: renamed from: b */
    public final String f48422b;

    /* JADX INFO: renamed from: c */
    public InterfaceC19457v2 f48423c;

    public gn2(mn2 mn2Var, String str) {
        this.f48421a = mn2Var;
        this.f48422b = str;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m49795a() throws RemoteException {
        return this.f48421a.mo46004p();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m49796b(zzm zzmVar, int i10) throws RemoteException {
        this.f48423c = null;
        nn2 nn2Var = new nn2(i10);
        fn2 fn2Var = new fn2(this);
        this.f48421a.mo45996a(zzmVar, this.f48422b, nn2Var, fn2Var);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized String m49797c() {
        InterfaceC19457v2 interfaceC19457v2;
        try {
            interfaceC19457v2 = this.f48423c;
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m910i("#007 Could not call remote method.", e10);
            return null;
        }
        return interfaceC19457v2 != null ? interfaceC19457v2.mo51281i() : null;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized String m49798d() {
        InterfaceC19457v2 interfaceC19457v2;
        try {
            interfaceC19457v2 = this.f48423c;
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m910i("#007 Could not call remote method.", e10);
            return null;
        }
        return interfaceC19457v2 != null ? interfaceC19457v2.mo51281i() : null;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m49799e(InterfaceC19457v2 interfaceC19457v2) {
        this.f48423c = interfaceC19457v2;
    }
}
