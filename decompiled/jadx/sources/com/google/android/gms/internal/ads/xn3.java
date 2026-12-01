package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import p314eo.AbstractC13433d;

/* JADX INFO: loaded from: classes4.dex */
public final class xn3 extends AbstractC13433d {

    /* JADX INFO: renamed from: h */
    public Object f59818h;

    /* JADX INFO: renamed from: i */
    public Object f59819i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f59820j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lo3 f59821k;

    /* JADX INFO: renamed from: l */
    public int f59822l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(interfaceC2014e);
        this.f59821k = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) {
        this.f59820j = obj;
        this.f59822l |= Integer.MIN_VALUE;
        return this.f59821k.m52375c(this);
    }
}
