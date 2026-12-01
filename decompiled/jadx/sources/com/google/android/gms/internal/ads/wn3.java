package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import p314eo.AbstractC13433d;

/* JADX INFO: loaded from: classes4.dex */
public final class wn3 extends AbstractC13433d {

    /* JADX INFO: renamed from: h */
    public Object f59181h;

    /* JADX INFO: renamed from: i */
    public long f59182i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f59183j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lo3 f59184k;

    /* JADX INFO: renamed from: l */
    public int f59185l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(interfaceC2014e);
        this.f59184k = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) {
        this.f59183j = obj;
        this.f59185l |= Integer.MIN_VALUE;
        return this.f59184k.m52378w(this);
    }
}
