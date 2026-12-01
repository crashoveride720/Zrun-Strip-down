package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;
import p457le.InterfaceC15718a;
import p680vd.InterfaceC19473y0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class v43 implements InterfaceC15718a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC19473y0 f58326a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ w43 f58327b;

    public v43(w43 w43Var, InterfaceC19473y0 interfaceC19473y0) {
        this.f58326a = interfaceC19473y0;
        Objects.requireNonNull(w43Var);
        this.f58327b = w43Var;
    }

    @Override // p457le.InterfaceC15718a
    /* JADX INFO: renamed from: n */
    public final void mo47628n() {
        if (this.f58327b.m57245b6() != null) {
            try {
                this.f58326a.mo93619i();
            } catch (RemoteException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m910i("#007 Could not call remote method.", e10);
            }
        }
    }
}
