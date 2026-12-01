package com.google.ads.mediation;

import p049ce.InterfaceC2181i;
import p515od.AbstractC16750d;
import p515od.C16761n;
import p559pd.InterfaceC17454d;
import p680vd.InterfaceC19326a;

/* JADX INFO: renamed from: com.google.ads.mediation.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8529b extends AbstractC16750d implements InterfaceC17454d, InterfaceC19326a {

    /* JADX INFO: renamed from: a */
    public final AbstractAdViewAdapter f41756a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2181i f41757b;

    public C8529b(AbstractAdViewAdapter abstractAdViewAdapter, InterfaceC2181i interfaceC2181i) {
        this.f41756a = abstractAdViewAdapter;
        this.f41757b = interfaceC2181i;
    }

    @Override // p515od.AbstractC16750d, p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final void mo45060B() {
        this.f41757b.mo9232c(this.f41756a);
    }

    @Override // p515od.AbstractC16750d
    /* JADX INFO: renamed from: h */
    public final void mo45061h() {
        this.f41757b.mo9236k(this.f41756a);
    }

    @Override // p515od.AbstractC16750d
    /* JADX INFO: renamed from: i */
    public final void mo45062i(C16761n c16761n) {
        this.f41757b.mo9234g(this.f41756a, c16761n);
    }

    @Override // p559pd.InterfaceC17454d
    /* JADX INFO: renamed from: j */
    public final void mo45063j(String str, String str2) {
        this.f41757b.mo9237m(this.f41756a, str, str2);
    }

    @Override // p515od.AbstractC16750d
    /* JADX INFO: renamed from: n */
    public final void mo45064n() {
        this.f41757b.mo9233f(this.f41756a);
    }

    @Override // p515od.AbstractC16750d
    /* JADX INFO: renamed from: o */
    public final void mo45065o() {
        this.f41757b.mo9235i(this.f41756a);
    }
}
