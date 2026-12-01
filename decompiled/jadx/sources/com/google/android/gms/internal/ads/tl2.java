package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzee;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.common.internal.C8690k;
import java.util.Collections;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19443t0;
import p680vd.C19327a0;
import p680vd.C19408n1;
import p680vd.InterfaceC19353e0;
import p680vd.InterfaceC19371h0;
import p680vd.InterfaceC19384j1;
import p680vd.InterfaceC19389k0;
import p680vd.InterfaceC19415o2;
import p680vd.InterfaceC19426q1;
import p680vd.InterfaceC19457v2;
import p680vd.InterfaceC19473y0;
import p680vd.InterfaceC19475y2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class tl2 extends AbstractBinderC19443t0 {

    /* JADX INFO: renamed from: a */
    public final Context f57062a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19371h0 f57063b;

    /* JADX INFO: renamed from: c */
    public final t53 f57064c;

    /* JADX INFO: renamed from: d */
    public final v61 f57065d;

    /* JADX INFO: renamed from: e */
    public final ViewGroup f57066e;

    /* JADX INFO: renamed from: f */
    public final j22 f57067f;

    public tl2(Context context, InterfaceC19371h0 interfaceC19371h0, t53 t53Var, v61 v61Var, j22 j22Var) {
        this.f57062a = context;
        this.f57063b = interfaceC19371h0;
        this.f57064c = t53Var;
        this.f57065d = v61Var;
        this.f57067f = j22Var;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.removeAllViews();
        View viewMo56849k = v61Var.mo56849k();
        C19070s.m92441g();
        frameLayout.addView(viewMo56849k, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setMinimumHeight(mo47515M0().zzc);
        frameLayout.setMinimumWidth(mo47515M0().zzf);
        this.f57066e = frameLayout;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: B4 */
    public final void mo47505B4(sm0 sm0Var) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: C4 */
    public final void mo47506C4(zzm zzmVar, InterfaceC19389k0 interfaceC19389k0) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: E2 */
    public final boolean mo47507E2(zzm zzmVar) throws RemoteException {
        int i10 = C21183m1.f102850b;
        C0195o.m906e("loadAd is not supported for an Ad Manager AdView returned from AdLoader.");
        return false;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: G0 */
    public final void mo47508G0() throws RemoteException {
        C8690k.m45793e("destroy must be called on the main UI thread.");
        this.f57065d.m49145c().m55112t1(null);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I0 */
    public final Bundle mo47509I0() throws RemoteException {
        int i10 = C21183m1.f102850b;
        C0195o.m906e("getAdMetadata is not supported in Ad Manager AdView returned by AdLoader.");
        return new Bundle();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I3 */
    public final void mo47510I3(boolean z10) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I4 */
    public final void mo47511I4(InterfaceC19473y0 interfaceC19473y0) throws RemoteException {
        int i10 = C21183m1.f102850b;
        C0195o.m906e("setAdMetadataListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: J0 */
    public final void mo47512J0() throws RemoteException {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: K0 */
    public final void mo47513K0() throws RemoteException {
        this.f57065d.mo56856r();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: K2 */
    public final void mo47514K2(zzx zzxVar) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: M0 */
    public final zzr mo47515M0() {
        C8690k.m45793e("getAdSize must be called on the main UI thread.");
        return z53.m58525a(this.f57062a, Collections.singletonList(this.f57065d.mo56852n()));
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: M2 */
    public final void mo47516M2(mk0 mk0Var) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: N0 */
    public final String mo47517N0() throws RemoteException {
        v61 v61Var = this.f57065d;
        if (v61Var.m49146d() != null) {
            return v61Var.m49146d().mo51281i();
        }
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Q0 */
    public final String mo47518Q0() throws RemoteException {
        return this.f57064c.f56830g;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: R2 */
    public final void mo47519R2(InterfaceC19071a interfaceC19071a) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: V0 */
    public final void mo47520V0(pk0 pk0Var, String str) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: X0 */
    public final void mo47521X0(long j10) {
        v61 v61Var = this.f57065d;
        if (v61Var.m49147e() != null) {
            v61Var.m49147e().m51778b(j10);
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Z3 */
    public final void mo47522Z3(InterfaceC19426q1 interfaceC19426q1) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: a0 */
    public final long mo47523a0() {
        v61 v61Var = this.f57065d;
        if (v61Var == null || v61Var.m49147e() == null) {
            return 0L;
        }
        return v61Var.m49147e().m51777a();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: a3 */
    public final void mo47524a3(C19408n1 c19408n1) throws RemoteException {
        int i10 = C21183m1.f102850b;
        C0195o.m906e("setCorrelationIdProvider is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: f */
    public final InterfaceC19457v2 mo47530f() {
        return this.f57065d.m49146d();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: h1 */
    public final void mo47532h1(InterfaceC19353e0 interfaceC19353e0) throws RemoteException {
        int i10 = C21183m1.f102850b;
        C0195o.m906e("setAdClickListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: h2 */
    public final void mo47533h2(x40 x40Var) throws RemoteException {
        int i10 = C21183m1.f102850b;
        C0195o.m906e("setOnCustomRenderedAdLoadedListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: i */
    public final void mo47534i() throws RemoteException {
        C8690k.m45793e("destroy must be called on the main UI thread.");
        this.f57065d.m49145c().m55111R0(null);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: j4 */
    public final void mo47535j4(zzfw zzfwVar) throws RemoteException {
        int i10 = C21183m1.f102850b;
        C0195o.m906e("setVideoOptions is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k */
    public final InterfaceC19071a mo47536k() throws RemoteException {
        return BinderC19072b.m92462n1(this.f57066e);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k2 */
    public final void mo47537k2(InterfaceC9320oy interfaceC9320oy) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: l */
    public final String mo47538l() throws RemoteException {
        v61 v61Var = this.f57065d;
        if (v61Var.m49146d() != null) {
            return v61Var.m49146d().mo51281i();
        }
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m */
    public final InterfaceC19384j1 mo47539m() throws RemoteException {
        return this.f57064c.f56838o;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m0 */
    public final void mo47540m0(boolean z10) throws RemoteException {
        int i10 = C21183m1.f102850b;
        C0195o.m906e("setManualImpressionsEnabled is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m5 */
    public final void mo47541m5(String str) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: n5 */
    public final void mo47542n5(InterfaceC19371h0 interfaceC19371h0) throws RemoteException {
        int i10 = C21183m1.f102850b;
        C0195o.m906e("setAdListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: p */
    public final void mo47543p() throws RemoteException {
        C8690k.m45793e("destroy must be called on the main UI thread.");
        this.f57065d.mo46531a();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: p4 */
    public final void mo47544p4(String str) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: q */
    public final boolean mo47545q() throws RemoteException {
        v61 v61Var = this.f57065d;
        return v61Var != null && v61Var.m49151i();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: s3 */
    public final void mo47547s3(zzr zzrVar) throws RemoteException {
        C8690k.m45793e("setAdSize must be called on the main UI thread.");
        v61 v61Var = this.f57065d;
        if (v61Var != null) {
            v61Var.mo56850l(this.f57066e, zzrVar);
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: u */
    public final boolean mo47548u() throws RemoteException {
        return false;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: v1 */
    public final void mo47549v1(InterfaceC19415o2 interfaceC19415o2) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44183vd)).booleanValue()) {
            int i10 = C21183m1.f102850b;
            C0195o.m906e("setOnPaidEventListener is not supported in Ad Manager AdView returned by AdLoader.");
            return;
        }
        vm2 vm2Var = this.f57064c.f56826c;
        if (vm2Var != null) {
            try {
                if (!interfaceC19415o2.mo93556G0()) {
                    this.f57067f.m51084b();
                }
            } catch (RemoteException e10) {
                int i11 = C21183m1.f102850b;
                C0195o.m903b("Error in making CSI ping for reporting paid event callback", e10);
            }
            vm2Var.m57018Q(interfaceC19415o2);
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: x2 */
    public final void mo47550x2(InterfaceC19384j1 interfaceC19384j1) throws RemoteException {
        vm2 vm2Var = this.f57064c.f56826c;
        if (vm2Var != null) {
            vm2Var.m57017O(interfaceC19384j1);
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: y */
    public final InterfaceC19475y2 mo47551y() throws RemoteException {
        return this.f57065d.mo56851m();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: z */
    public final InterfaceC19371h0 mo47552z() throws RemoteException {
        return this.f57063b;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: z2 */
    public final void mo47553z2(zzee zzeeVar) throws RemoteException {
    }

    @Override // p680vd.InterfaceC19449u0
    public final boolean zzc() throws RemoteException {
        return false;
    }
}
