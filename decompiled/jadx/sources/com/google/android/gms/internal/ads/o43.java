package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;
import p457le.InterfaceC15718a;
import p680vd.InterfaceC19397l2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class o43 implements InterfaceC15718a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC19397l2 f53663a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ q43 f53664b;

    public o43(q43 q43Var, InterfaceC19397l2 interfaceC19397l2) {
        this.f53663a = interfaceC19397l2;
        Objects.requireNonNull(q43Var);
        this.f53664b = q43Var;
    }

    @Override // p457le.InterfaceC15718a
    /* JADX INFO: renamed from: n */
    public final void mo47628n() {
        if (this.f53664b.m54585d6() != null) {
            try {
                this.f53663a.mo93559i();
            } catch (RemoteException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m910i("#007 Could not call remote method.", e10);
            }
        }
    }
}
