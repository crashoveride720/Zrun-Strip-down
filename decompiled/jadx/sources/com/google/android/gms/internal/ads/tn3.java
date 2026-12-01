package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import p314eo.AbstractC13433d;

/* JADX INFO: loaded from: classes4.dex */
public final class tn3 extends AbstractC13433d {

    /* JADX INFO: renamed from: h */
    public Object f57093h;

    /* JADX INFO: renamed from: i */
    public /* synthetic */ Object f57094i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ lo3 f57095j;

    /* JADX INFO: renamed from: k */
    public int f57096k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(interfaceC2014e);
        this.f57095j = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) {
        this.f57094i = obj;
        this.f57096k |= Integer.MIN_VALUE;
        return this.f57095j.m52373a(this);
    }
}
