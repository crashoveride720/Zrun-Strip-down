package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import p515od.C16768u;
import p680vd.InterfaceC19337b3;
import p680vd.InterfaceC19475y2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class zx1 extends C16768u.a {

    /* JADX INFO: renamed from: a */
    public final gs1 f61344a;

    public zx1(gs1 gs1Var) {
        this.f61344a = gs1Var;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC19337b3 m58823f(gs1 gs1Var) {
        InterfaceC19475y2 interfaceC19475y2M49917l0 = gs1Var.m49917l0();
        if (interfaceC19475y2M49917l0 == null) {
            return null;
        }
        try {
            return interfaceC19475y2M49917l0.mo46981P0();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // p515od.C16768u.a
    /* JADX INFO: renamed from: a */
    public final void mo58824a() {
        InterfaceC19337b3 interfaceC19337b3M58823f = m58823f(this.f61344a);
        if (interfaceC19337b3M58823f == null) {
            return;
        }
        try {
            interfaceC19337b3M58823f.mo93469H0();
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Unable to call onVideoEnd()", e10);
        }
    }

    @Override // p515od.C16768u.a
    /* JADX INFO: renamed from: c */
    public final void mo58825c() {
        InterfaceC19337b3 interfaceC19337b3M58823f = m58823f(this.f61344a);
        if (interfaceC19337b3M58823f == null) {
            return;
        }
        try {
            interfaceC19337b3M58823f.mo93470e();
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Unable to call onVideoEnd()", e10);
        }
    }

    @Override // p515od.C16768u.a
    /* JADX INFO: renamed from: e */
    public final void mo58826e() {
        InterfaceC19337b3 interfaceC19337b3M58823f = m58823f(this.f61344a);
        if (interfaceC19337b3M58823f == null) {
            return;
        }
        try {
            interfaceC19337b3M58823f.mo93471i();
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Unable to call onVideoEnd()", e10);
        }
    }
}
