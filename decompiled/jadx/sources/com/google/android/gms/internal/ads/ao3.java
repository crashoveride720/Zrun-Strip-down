package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import p314eo.AbstractC13433d;

/* JADX INFO: loaded from: classes4.dex */
public final class ao3 extends AbstractC13433d {

    /* JADX INFO: renamed from: h */
    public Object f42898h;

    /* JADX INFO: renamed from: i */
    public long f42899i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f42900j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lo3 f42901k;

    /* JADX INFO: renamed from: l */
    public int f42902l;

    /* JADX INFO: renamed from: m */
    public String f42903m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(interfaceC2014e);
        this.f42901k = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) {
        this.f42900j = obj;
        this.f42902l |= Integer.MIN_VALUE;
        return this.f42901k.m52377v(null, this);
    }
}
