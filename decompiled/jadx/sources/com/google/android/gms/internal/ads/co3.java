package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import p314eo.AbstractC13433d;

/* JADX INFO: loaded from: classes4.dex */
public final class co3 extends AbstractC13433d {

    /* JADX INFO: renamed from: h */
    public long f45433h;

    /* JADX INFO: renamed from: i */
    public Object f45434i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f45435j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lo3 f45436k;

    /* JADX INFO: renamed from: l */
    public int f45437l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(interfaceC2014e);
        this.f45436k = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) {
        this.f45435j = obj;
        this.f45437l |= Integer.MIN_VALUE;
        return this.f45436k.m52371A(this);
    }
}
