package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import p314eo.AbstractC13433d;

/* JADX INFO: loaded from: classes4.dex */
public final class eo3 extends AbstractC13433d {

    /* JADX INFO: renamed from: h */
    public Object f47057h;

    /* JADX INFO: renamed from: i */
    public long f47058i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f47059j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lo3 f47060k;

    /* JADX INFO: renamed from: l */
    public int f47061l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(interfaceC2014e);
        this.f47060k = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) {
        this.f47059j = obj;
        this.f47061l |= Integer.MIN_VALUE;
        return this.f47060k.m52380y(this);
    }
}
