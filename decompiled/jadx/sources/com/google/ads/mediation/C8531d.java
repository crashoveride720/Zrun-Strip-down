package com.google.ads.mediation;

import p049ce.InterfaceC2184l;
import p515od.AbstractC16760m;

/* JADX INFO: renamed from: com.google.ads.mediation.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C8531d extends AbstractC16760m {

    /* JADX INFO: renamed from: a */
    public final AbstractAdViewAdapter f41760a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2184l f41761b;

    public C8531d(AbstractAdViewAdapter abstractAdViewAdapter, InterfaceC2184l interfaceC2184l) {
        this.f41760a = abstractAdViewAdapter;
        this.f41761b = interfaceC2184l;
    }

    @Override // p515od.AbstractC16760m
    /* JADX INFO: renamed from: b */
    public final void mo9351b() {
        this.f41761b.mo9241q(this.f41760a);
    }

    @Override // p515od.AbstractC16760m
    /* JADX INFO: renamed from: e */
    public final void mo9353e() {
        this.f41761b.mo9242s(this.f41760a);
    }
}
