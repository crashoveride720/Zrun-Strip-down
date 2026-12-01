package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzee;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.C8690k;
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
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class dn2 extends AbstractBinderC19443t0 {

    /* JADX INFO: renamed from: a */
    public final zzr f46062a;

    /* JADX INFO: renamed from: b */
    public final Context f46063b;

    /* JADX INFO: renamed from: c */
    public final a33 f46064c;

    /* JADX INFO: renamed from: d */
    public final String f46065d;

    /* JADX INFO: renamed from: e */
    public final VersionInfoParcel f46066e;

    /* JADX INFO: renamed from: f */
    public final vm2 f46067f;

    /* JADX INFO: renamed from: g */
    public final c43 f46068g;

    /* JADX INFO: renamed from: h */
    public final C9017gs f46069h;

    /* JADX INFO: renamed from: i */
    public final j22 f46070i;

    /* JADX INFO: renamed from: j */
    public io1 f46071j;

    /* JADX INFO: renamed from: k */
    public boolean f46072k;

    public dn2(Context context, zzr zzrVar, String str, a33 a33Var, vm2 vm2Var, c43 c43Var, VersionInfoParcel versionInfoParcel, C9017gs c9017gs, j22 j22Var) {
        this.f46062a = zzrVar;
        this.f46065d = str;
        this.f46063b = context;
        this.f46064c = a33Var;
        this.f46067f = vm2Var;
        this.f46068g = c43Var;
        this.f46066e = versionInfoParcel;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44225y1)).booleanValue() || Build.VERSION.SDK_INT < 35) {
            this.f46072k = ((Boolean) C19327a0.m93451c().m58502d(b40.f44207x1)).booleanValue();
        } else {
            this.f46072k = true;
        }
        this.f46069h = c9017gs;
        this.f46070i = j22Var;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: B4 */
    public final void mo47505B4(sm0 sm0Var) {
        this.f46068g.m47617K(sm0Var);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: C4 */
    public final void mo47506C4(zzm zzmVar, InterfaceC19389k0 interfaceC19389k0) throws RemoteException {
        this.f46067f.m57019S(interfaceC19389k0);
        mo47507E2(zzmVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: E2 */
    public final synchronized boolean mo47507E2(zzm zzmVar) {
        boolean z10;
        try {
            if (!zzmVar.zzb()) {
                if (((Boolean) c60.f45150i.m53280e()).booleanValue()) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                if (this.f46066e.clientJarVersion < ((Integer) C19327a0.m93451c().m58502d(b40.f43806ad)).intValue() || !z10) {
                    C8690k.m45793e("loadAd must be called on the main UI thread.");
                }
            }
            C19070s.m92441g();
            Context context = this.f46063b;
            if (C21148d2.m98832k(context) && zzmVar.zzs == null) {
                int i10 = C21183m1.f102850b;
                C0195o.m904c("Failed to load the ad because app ID is missing.");
                vm2 vm2Var = this.f46067f;
                if (vm2Var != null) {
                    vm2Var.mo47630q(w63.m57261d(4, null, null));
                }
            } else if (!m48284d6()) {
                r63.m54973b(context, zzmVar.zzf);
                this.f46071j = null;
                return this.f46064c.mo45996a(zzmVar, this.f46065d, new t23(this.f46062a), new cn2(this));
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: G0 */
    public final synchronized void mo47508G0() {
        C8690k.m45793e("resume must be called on the main UI thread.");
        io1 io1Var = this.f46071j;
        if (io1Var != null) {
            io1Var.m49145c().m55112t1(null);
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I0 */
    public final Bundle mo47509I0() {
        C8690k.m45793e("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I3 */
    public final synchronized void mo47510I3(boolean z10) {
        C8690k.m45793e("setImmersiveMode must be called on the main UI thread.");
        this.f46072k = z10;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I4 */
    public final void mo47511I4(InterfaceC19473y0 interfaceC19473y0) {
        C8690k.m45793e("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: J0 */
    public final synchronized void mo47512J0() {
        C8690k.m45793e("showInterstitial must be called on the main UI thread.");
        if (this.f46071j == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Interstitial can not be shown before loaded.");
            this.f46067f.mo47624h(w63.m57261d(9, null, null));
        } else {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43609P3)).booleanValue()) {
                this.f46069h.m49852b().mo47247g(new Throwable().getStackTrace());
            }
            this.f46071j.m50798k(this.f46072k, null);
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: K0 */
    public final void mo47513K0() {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: K2 */
    public final void mo47514K2(zzx zzxVar) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: M0 */
    public final zzr mo47515M0() {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: M2 */
    public final void mo47516M2(mk0 mk0Var) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: N0 */
    public final synchronized String mo47517N0() {
        io1 io1Var = this.f46071j;
        if (io1Var == null || io1Var.m49146d() == null) {
            return null;
        }
        return io1Var.m49146d().mo51281i();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Q0 */
    public final synchronized String mo47518Q0() {
        return this.f46065d;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: R2 */
    public final synchronized void mo47519R2(InterfaceC19071a interfaceC19071a) {
        if (this.f46071j == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Interstitial can not be shown before loaded.");
            this.f46067f.mo47624h(w63.m57261d(9, null, null));
        } else {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43609P3)).booleanValue()) {
                this.f46069h.m49852b().mo47247g(new Throwable().getStackTrace());
            }
            this.f46071j.m50798k(this.f46072k, (Activity) BinderC19072b.m92463z0(interfaceC19071a));
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: V0 */
    public final void mo47520V0(pk0 pk0Var, String str) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: X0 */
    public final synchronized void mo47521X0(long j10) {
        io1 io1Var = this.f46071j;
        if (io1Var == null || io1Var.m49147e() == null) {
            return;
        }
        io1Var.m49147e().m51778b(j10);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Z3 */
    public final void mo47522Z3(InterfaceC19426q1 interfaceC19426q1) {
        this.f46067f.m57020U(interfaceC19426q1);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: a0 */
    public final synchronized long mo47523a0() {
        io1 io1Var = this.f46071j;
        if (io1Var == null || io1Var.m49147e() == null) {
            return 0L;
        }
        return io1Var.m49147e().m51777a();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: a3 */
    public final void mo47524a3(C19408n1 c19408n1) {
    }

    /* JADX INFO: renamed from: a6 */
    public final void m48281a6(ke3 ke3Var) {
        this.f46067f.m57016K(ke3Var);
    }

    /* JADX INFO: renamed from: b6 */
    public final /* synthetic */ io1 m48282b6() {
        return this.f46071j;
    }

    /* JADX INFO: renamed from: c6 */
    public final /* synthetic */ void m48283c6(io1 io1Var) {
        this.f46071j = io1Var;
    }

    /* JADX INFO: renamed from: d6 */
    public final synchronized boolean m48284d6() {
        io1 io1Var = this.f46071j;
        return (io1Var == null || io1Var.m50799l()) ? false : true;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: f */
    public final synchronized InterfaceC19457v2 mo47530f() {
        io1 io1Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43715V7)).booleanValue() && (io1Var = this.f46071j) != null) {
            return io1Var.m49146d();
        }
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: h1 */
    public final void mo47532h1(InterfaceC19353e0 interfaceC19353e0) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: h2 */
    public final synchronized void mo47533h2(x40 x40Var) {
        C8690k.m45793e("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f46064c.m45997b(x40Var);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: i */
    public final synchronized void mo47534i() {
        C8690k.m45793e("pause must be called on the main UI thread.");
        io1 io1Var = this.f46071j;
        if (io1Var != null) {
            io1Var.m49145c().m55111R0(null);
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: j4 */
    public final void mo47535j4(zzfw zzfwVar) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k */
    public final InterfaceC19071a mo47536k() {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k2 */
    public final void mo47537k2(InterfaceC9320oy interfaceC9320oy) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: l */
    public final synchronized String mo47538l() {
        io1 io1Var = this.f46071j;
        if (io1Var == null || io1Var.m49146d() == null) {
            return null;
        }
        return io1Var.m49146d().mo51281i();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m */
    public final InterfaceC19384j1 mo47539m() {
        return this.f46067f.m57022n();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m0 */
    public final void mo47540m0(boolean z10) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m5 */
    public final void mo47541m5(String str) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: n5 */
    public final void mo47542n5(InterfaceC19371h0 interfaceC19371h0) {
        C8690k.m45793e("setAdListener must be called on the main UI thread.");
        this.f46067f.m57015J(interfaceC19371h0);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: p */
    public final synchronized void mo47543p() {
        C8690k.m45793e("destroy must be called on the main UI thread.");
        io1 io1Var = this.f46071j;
        if (io1Var != null) {
            io1Var.m49145c().m55113u1(null);
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: p4 */
    public final void mo47544p4(String str) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: q */
    public final synchronized boolean mo47545q() {
        return false;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: s3 */
    public final void mo47547s3(zzr zzrVar) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: u */
    public final synchronized boolean mo47548u() {
        return this.f46064c.mo46004p();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: v1 */
    public final void mo47549v1(InterfaceC19415o2 interfaceC19415o2) {
        C8690k.m45793e("setPaidEventListener must be called on the main UI thread.");
        try {
            if (!interfaceC19415o2.mo93556G0()) {
                this.f46070i.m51084b();
            }
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m903b("Error in making CSI ping for reporting paid event callback", e10);
        }
        this.f46067f.m57018Q(interfaceC19415o2);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: x2 */
    public final void mo47550x2(InterfaceC19384j1 interfaceC19384j1) {
        C8690k.m45793e("setAppEventListener must be called on the main UI thread.");
        this.f46067f.m57017O(interfaceC19384j1);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: y */
    public final InterfaceC19475y2 mo47551y() {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: z */
    public final InterfaceC19371h0 mo47552z() {
        return this.f46067f.m57021a();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: z2 */
    public final void mo47553z2(zzee zzeeVar) {
    }

    @Override // p680vd.InterfaceC19449u0
    public final synchronized boolean zzc() {
        C8690k.m45793e("isLoaded must be called on the main UI thread.");
        return m48284d6();
    }
}
