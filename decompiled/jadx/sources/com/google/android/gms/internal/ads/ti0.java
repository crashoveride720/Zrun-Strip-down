package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;
import p049ce.InterfaceC2176d;
import p515od.C16746b;

/* JADX INFO: loaded from: classes4.dex */
public final class ti0 implements InterfaceC2176d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ th0 f57035a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ sg0 f57036b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ wi0 f57037c;

    public ti0(wi0 wi0Var, th0 th0Var, sg0 sg0Var) {
        this.f57035a = th0Var;
        this.f57036b = sg0Var;
        Objects.requireNonNull(wi0Var);
        this.f57037c = wi0Var;
    }

    @Override // p049ce.InterfaceC2176d
    /* JADX INFO: renamed from: a */
    public final void mo9227a(C16746b c16746b) {
        try {
            this.f57035a.mo55119a(c16746b.m83869d());
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
        }
    }
}
