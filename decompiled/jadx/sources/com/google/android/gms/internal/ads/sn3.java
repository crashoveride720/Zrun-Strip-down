package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import p314eo.AbstractC13433d;

/* JADX INFO: loaded from: classes4.dex */
public final class sn3 extends AbstractC13433d {

    /* JADX INFO: renamed from: h */
    public long f56520h;

    /* JADX INFO: renamed from: i */
    public Object f56521i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f56522j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lo3 f56523k;

    /* JADX INFO: renamed from: l */
    public int f56524l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(interfaceC2014e);
        this.f56523k = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) {
        this.f56522j = obj;
        this.f56524l |= Integer.MIN_VALUE;
        return this.f56523k.m52374b(0L, this);
    }
}
