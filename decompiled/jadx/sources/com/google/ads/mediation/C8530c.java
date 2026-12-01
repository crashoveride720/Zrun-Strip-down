package com.google.ads.mediation;

import be.AbstractC1586a;
import be.AbstractC1587b;
import p049ce.InterfaceC2184l;
import p515od.C16761n;

/* JADX INFO: renamed from: com.google.ads.mediation.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8530c extends AbstractC1587b {

    /* JADX INFO: renamed from: a */
    public final AbstractAdViewAdapter f41758a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2184l f41759b;

    public C8530c(AbstractAdViewAdapter abstractAdViewAdapter, InterfaceC2184l interfaceC2184l) {
        this.f41758a = abstractAdViewAdapter;
        this.f41759b = interfaceC2184l;
    }

    @Override // p515od.AbstractC16752e
    /* JADX INFO: renamed from: a */
    public final void mo9348a(C16761n c16761n) {
        this.f41759b.mo9239n(this.f41758a, c16761n);
    }

    @Override // p515od.AbstractC16752e
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo9349b(AbstractC1586a abstractC1586a) {
        AbstractAdViewAdapter abstractAdViewAdapter = this.f41758a;
        AbstractC1586a abstractC1586a2 = abstractC1586a;
        abstractAdViewAdapter.mInterstitialAd = abstractC1586a2;
        InterfaceC2184l interfaceC2184l = this.f41759b;
        abstractC1586a2.mo8275c(new C8531d(abstractAdViewAdapter, interfaceC2184l));
        interfaceC2184l.mo9240p(abstractAdViewAdapter);
    }
}
