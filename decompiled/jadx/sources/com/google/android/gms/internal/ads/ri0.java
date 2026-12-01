package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;
import p049ce.InterfaceC2176d;
import p515od.C16746b;

/* JADX INFO: loaded from: classes4.dex */
public final class ri0 implements InterfaceC2176d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ci0 f55629a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ sg0 f55630b;

    public ri0(wi0 wi0Var, ci0 ci0Var, sg0 sg0Var) {
        this.f55629a = ci0Var;
        this.f55630b = sg0Var;
        Objects.requireNonNull(wi0Var);
    }

    @Override // p049ce.InterfaceC2176d
    /* JADX INFO: renamed from: a */
    public final void mo9227a(C16746b c16746b) {
        try {
            this.f55629a.mo46268a(c16746b.m83869d());
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
        }
    }
}
