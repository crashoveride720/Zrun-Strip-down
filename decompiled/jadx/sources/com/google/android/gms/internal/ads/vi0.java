package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;
import p049ce.InterfaceC2176d;
import p515od.C16746b;

/* JADX INFO: loaded from: classes4.dex */
public final class vi0 implements InterfaceC2176d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ gi0 f58497a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ sg0 f58498b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ wi0 f58499c;

    public vi0(wi0 wi0Var, gi0 gi0Var, sg0 sg0Var) {
        this.f58497a = gi0Var;
        this.f58498b = sg0Var;
        Objects.requireNonNull(wi0Var);
        this.f58499c = wi0Var;
    }

    @Override // p049ce.InterfaceC2176d
    /* JADX INFO: renamed from: a */
    public final void mo9227a(C16746b c16746b) {
        try {
            this.f58497a.mo48735a(c16746b.m83869d());
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
        }
    }
}
