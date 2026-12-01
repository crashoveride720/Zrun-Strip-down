package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import p314eo.AbstractC13433d;

/* JADX INFO: loaded from: classes4.dex */
public final class ko3 extends AbstractC13433d {

    /* JADX INFO: renamed from: h */
    public Object f51501h;

    /* JADX INFO: renamed from: i */
    public long f51502i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f51503j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lo3 f51504k;

    /* JADX INFO: renamed from: l */
    public int f51505l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(interfaceC2014e);
        this.f51504k = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) {
        this.f51503j = obj;
        this.f51505l |= Integer.MIN_VALUE;
        return this.f51504k.m52379x(this);
    }
}
