package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import p314eo.AbstractC13433d;

/* JADX INFO: loaded from: classes4.dex */
public final class go3 extends AbstractC13433d {

    /* JADX INFO: renamed from: h */
    public Object f48437h;

    /* JADX INFO: renamed from: i */
    public /* synthetic */ Object f48438i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ lo3 f48439j;

    /* JADX INFO: renamed from: k */
    public int f48440k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(interfaceC2014e);
        this.f48439j = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) {
        this.f48438i = obj;
        this.f48440k |= Integer.MIN_VALUE;
        return this.f48439j.m52376u(this);
    }
}
