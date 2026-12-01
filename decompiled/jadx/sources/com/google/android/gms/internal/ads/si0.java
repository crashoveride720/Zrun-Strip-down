package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;
import p049ce.InterfaceC2176d;
import p515od.C16746b;

/* JADX INFO: loaded from: classes4.dex */
public final class si0 implements InterfaceC2176d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ci0 f56452a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ sg0 f56453b;

    public si0(wi0 wi0Var, ci0 ci0Var, sg0 sg0Var) {
        this.f56452a = ci0Var;
        this.f56453b = sg0Var;
        Objects.requireNonNull(wi0Var);
    }

    @Override // p049ce.InterfaceC2176d
    /* JADX INFO: renamed from: a */
    public final void mo9227a(C16746b c16746b) {
        try {
            this.f56452a.mo46268a(c16746b.m83869d());
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
        }
    }
}
