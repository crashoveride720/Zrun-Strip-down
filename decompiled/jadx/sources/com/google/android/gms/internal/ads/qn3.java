package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import p314eo.AbstractC13433d;

/* JADX INFO: loaded from: classes4.dex */
public final class qn3 extends AbstractC13433d {

    /* JADX INFO: renamed from: h */
    public Object f55067h;

    /* JADX INFO: renamed from: i */
    public Object f55068i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f55069j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lo3 f55070k;

    /* JADX INFO: renamed from: l */
    public int f55071l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(interfaceC2014e);
        this.f55070k = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) {
        this.f55069j = obj;
        this.f55071l |= Integer.MIN_VALUE;
        return this.f55070k.m52372B(null, this);
    }
}
