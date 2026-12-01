package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import p314eo.AbstractC13433d;

/* JADX INFO: loaded from: classes4.dex */
public final class io3 extends AbstractC13433d {

    /* JADX INFO: renamed from: h */
    public Object f49995h;

    /* JADX INFO: renamed from: i */
    public long f49996i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f49997j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lo3 f49998k;

    /* JADX INFO: renamed from: l */
    public int f49999l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(interfaceC2014e);
        this.f49998k = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) {
        this.f49997j = obj;
        this.f49999l |= Integer.MIN_VALUE;
        return this.f49998k.m52381z(this);
    }
}
