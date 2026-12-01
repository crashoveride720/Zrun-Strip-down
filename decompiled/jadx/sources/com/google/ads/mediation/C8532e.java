package com.google.ads.mediation;

import com.google.android.gms.internal.ads.l80;
import p049ce.InterfaceC2186n;
import p515od.AbstractC16750d;
import p515od.C16761n;
import p604rd.AbstractC18096e;
import p604rd.InterfaceC18100i;
import p604rd.InterfaceC18101j;
import p604rd.InterfaceC18103l;

/* JADX INFO: renamed from: com.google.ads.mediation.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C8532e extends AbstractC16750d implements InterfaceC18103l, InterfaceC18101j, InterfaceC18100i {

    /* JADX INFO: renamed from: a */
    public final AbstractAdViewAdapter f41762a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2186n f41763b;

    public C8532e(AbstractAdViewAdapter abstractAdViewAdapter, InterfaceC2186n interfaceC2186n) {
        this.f41762a = abstractAdViewAdapter;
        this.f41763b = interfaceC2186n;
    }

    @Override // p515od.AbstractC16750d, p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final void mo45060B() {
        this.f41763b.mo9248l(this.f41762a);
    }

    @Override // p604rd.InterfaceC18101j
    /* JADX INFO: renamed from: a */
    public final void mo45066a(l80 l80Var) {
        this.f41763b.mo9245e(this.f41762a, l80Var);
    }

    @Override // p604rd.InterfaceC18103l
    /* JADX INFO: renamed from: e */
    public final void mo45067e(AbstractC18096e abstractC18096e) {
        this.f41763b.mo9250r(this.f41762a, new C8528a(abstractC18096e));
    }

    @Override // p604rd.InterfaceC18100i
    /* JADX INFO: renamed from: g */
    public final void mo45068g(l80 l80Var, String str) {
        this.f41763b.mo9246h(this.f41762a, l80Var, str);
    }

    @Override // p515od.AbstractC16750d
    /* JADX INFO: renamed from: h */
    public final void mo45061h() {
        this.f41763b.mo9244d(this.f41762a);
    }

    @Override // p515od.AbstractC16750d
    /* JADX INFO: renamed from: i */
    public final void mo45062i(C16761n c16761n) {
        this.f41763b.mo9249o(this.f41762a, c16761n);
    }

    @Override // p515od.AbstractC16750d
    /* JADX INFO: renamed from: k */
    public final void mo45069k() {
        this.f41763b.mo9247j(this.f41762a);
    }

    @Override // p515od.AbstractC16750d
    /* JADX INFO: renamed from: n */
    public final void mo45064n() {
    }

    @Override // p515od.AbstractC16750d
    /* JADX INFO: renamed from: o */
    public final void mo45065o() {
        this.f41763b.mo9243a(this.f41762a);
    }
}
