package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p049ce.AbstractC2191s;
import p604rd.AbstractC18094c;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class qh0 extends zg0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC2191s f54983a;

    public qh0(AbstractC2191s abstractC2191s) {
        this.f54983a = abstractC2191s;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: A */
    public final void mo46239A() {
        this.f54983a.m9269a();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: C5 */
    public final void mo46240C5(InterfaceC19071a interfaceC19071a, InterfaceC19071a interfaceC19071a2, InterfaceC19071a interfaceC19071a3) {
        HashMap map = (HashMap) BinderC19072b.m92463z0(interfaceC19071a2);
        HashMap map2 = (HashMap) BinderC19072b.m92463z0(interfaceC19071a3);
        this.f54983a.mo9262F((View) BinderC19072b.m92463z0(interfaceC19071a), map, map2);
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: G0 */
    public final List mo46241G0() {
        List<AbstractC18094c> listM9279k = this.f54983a.m9279k();
        ArrayList arrayList = new ArrayList();
        if (listM9279k != null) {
            for (AbstractC18094c abstractC18094c : listM9279k) {
                arrayList.add(new e70(abstractC18094c.mo56429a(), abstractC18094c.mo56431c(), abstractC18094c.mo56430b(), abstractC18094c.mo56432d(), abstractC18094c.mo56433e(), null));
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: G4 */
    public final void mo46242G4(InterfaceC19071a interfaceC19071a) {
        this.f54983a.m9263G((View) BinderC19072b.m92463z0(interfaceC19071a));
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: H0 */
    public final t70 mo46243H0() {
        AbstractC18094c abstractC18094cM9278j = this.f54983a.m9278j();
        if (abstractC18094cM9278j != null) {
            return new e70(abstractC18094cM9278j.mo56429a(), abstractC18094cM9278j.mo56431c(), abstractC18094cM9278j.mo56430b(), abstractC18094cM9278j.mo56432d(), abstractC18094cM9278j.mo56433e(), null);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: I */
    public final float mo46244I() {
        return this.f54983a.m9274f();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: I0 */
    public final String mo46245I0() {
        return this.f54983a.m9271c();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: J0 */
    public final double mo46246J0() {
        AbstractC2191s abstractC2191s = this.f54983a;
        if (abstractC2191s.m9284p() != null) {
            return abstractC2191s.m9284p().doubleValue();
        }
        return -1.0d;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: K0 */
    public final String mo46247K0() {
        return this.f54983a.m9285q();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: L0 */
    public final String mo46248L0() {
        return this.f54983a.m9273e();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: M0 */
    public final String mo46249M0() {
        return this.f54983a.m9283o();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: N0 */
    public final InterfaceC19071a mo46250N0() {
        View viewM9267K = this.f54983a.m9267K();
        if (viewM9267K == null) {
            return null;
        }
        return BinderC19072b.m92462n1(viewM9267K);
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: O0 */
    public final InterfaceC19475y2 mo46251O0() {
        AbstractC2191s abstractC2191s = this.f54983a;
        if (abstractC2191s.m9266J() != null) {
            return abstractC2191s.m9266J().m83937c();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: P0 */
    public final l70 mo46252P0() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: Q0 */
    public final boolean mo46253Q0() {
        return this.f54983a.m9282n();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: e */
    public final String mo46254e() {
        return this.f54983a.m9272d();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: f */
    public final Bundle mo46255f() {
        return this.f54983a.m9276h();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: g */
    public final InterfaceC19071a mo46256g() {
        View viewM9270b = this.f54983a.m9270b();
        if (viewM9270b == null) {
            return null;
        }
        return BinderC19072b.m92462n1(viewM9270b);
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: i */
    public final String mo46257i() {
        return this.f54983a.m9277i();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: l */
    public final InterfaceC19071a mo46258l() {
        Object objM9268L = this.f54983a.m9268L();
        if (objM9268L == null) {
            return null;
        }
        return BinderC19072b.m92462n1(objM9268L);
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: m */
    public final boolean mo46259m() {
        return this.f54983a.m9281m();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: q */
    public final float mo46260q() {
        return this.f54983a.m9280l();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: u */
    public final float mo46261u() {
        return this.f54983a.m9275g();
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: v0 */
    public final void mo46262v0(InterfaceC19071a interfaceC19071a) {
        this.f54983a.m9286r((View) BinderC19072b.m92463z0(interfaceC19071a));
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: z */
    public final void mo46263z() {
        this.f54983a.m9288t();
    }
}
