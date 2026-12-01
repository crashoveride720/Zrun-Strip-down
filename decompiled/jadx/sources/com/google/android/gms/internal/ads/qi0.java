package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;
import p049ce.InterfaceC2176d;
import p515od.C16746b;

/* JADX INFO: loaded from: classes4.dex */
public final class qi0 implements InterfaceC2176d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zh0 f55000a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ sg0 f55001b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ wi0 f55002c;

    public qi0(wi0 wi0Var, zh0 zh0Var, sg0 sg0Var) {
        this.f55000a = zh0Var;
        this.f55001b = sg0Var;
        Objects.requireNonNull(wi0Var);
        this.f55002c = wi0Var;
    }

    @Override // p049ce.InterfaceC2176d
    /* JADX INFO: renamed from: a */
    public final void mo9227a(C16746b c16746b) {
        try {
            this.f55000a.mo50740a(c16746b.m83869d());
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
        }
    }
}
