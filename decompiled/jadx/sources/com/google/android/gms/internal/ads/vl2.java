package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.ArrayList;
import p680vd.AbstractBinderC19419p0;
import p680vd.C19408n1;
import p680vd.InterfaceC19371h0;
import p680vd.InterfaceC19407n0;

/* JADX INFO: loaded from: classes4.dex */
public final class vl2 extends AbstractBinderC19419p0 {

    /* JADX INFO: renamed from: a */
    public final Context f58556a;

    /* JADX INFO: renamed from: b */
    public final ly0 f58557b;

    /* JADX INFO: renamed from: c */
    public final s53 f58558c;

    /* JADX INFO: renamed from: d */
    public final ps1 f58559d;

    /* JADX INFO: renamed from: e */
    public InterfaceC19371h0 f58560e;

    public vl2(ly0 ly0Var, Context context, String str) {
        s53 s53Var = new s53();
        this.f58558c = s53Var;
        this.f58559d = new ps1();
        this.f58557b = ly0Var;
        s53Var.m55459J(str);
        this.f58556a = context;
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: A1 */
    public final void mo56999A1(b90 b90Var, zzr zzrVar) {
        this.f58559d.m54373d(b90Var);
        this.f58558c.m55455F(zzrVar);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: D5 */
    public final void mo57000D5(InterfaceC19371h0 interfaceC19371h0) {
        this.f58560e = interfaceC19371h0;
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: Q1 */
    public final void mo57001Q1(e90 e90Var) {
        this.f58559d.m54372c(e90Var);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: T5 */
    public final void mo57002T5(C19408n1 c19408n1) {
        this.f58558c.m55452C(c19408n1);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: W3 */
    public final void mo57003W3(o80 o80Var) {
        this.f58559d.m54371b(o80Var);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: Y4 */
    public final void mo57004Y4(zzbmv zzbmvVar) {
        this.f58558c.m55467R(zzbmvVar);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: Z1 */
    public final void mo57005Z1(qd0 qd0Var) {
        this.f58559d.m54374e(qd0Var);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: d2 */
    public final void mo57006d2(String str, x80 x80Var, u80 u80Var) {
        this.f58559d.m54375f(str, x80Var, u80Var);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: e5 */
    public final void mo57007e5(zzbtf zzbtfVar) {
        this.f58558c.m55469T(zzbtfVar);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: f2 */
    public final void mo57008f2(PublisherAdViewOptions publisherAdViewOptions) {
        this.f58558c.m55470U(publisherAdViewOptions);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: i */
    public final InterfaceC19407n0 mo57009i() {
        qs1 qs1VarM54376g = this.f58559d.m54376g();
        ArrayList arrayListM54832h = qs1VarM54376g.m54832h();
        s53 s53Var = this.f58558c;
        s53Var.m55465P(arrayListM54832h);
        s53Var.m55466Q(qs1VarM54376g.m54833i());
        if (s53Var.m55458I() == null) {
            s53Var.m55455F(zzr.zzb());
        }
        return new wl2(this.f58556a, this.f58557b, s53Var, qs1VarM54376g, this.f58560e);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: l2 */
    public final void mo57010l2(r80 r80Var) {
        this.f58559d.m54370a(r80Var);
    }

    @Override // p680vd.InterfaceC19425q0
    /* JADX INFO: renamed from: y4 */
    public final void mo57011y4(AdManagerAdViewOptions adManagerAdViewOptions) {
        this.f58558c.m55471V(adManagerAdViewOptions);
    }
}
