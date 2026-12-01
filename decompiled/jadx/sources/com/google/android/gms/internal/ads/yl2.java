package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzee;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.C8690k;
import java.util.Collections;
import java.util.concurrent.ExecutionException;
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
public final class yl2 extends AbstractBinderC19443t0 implements ph1 {

    /* JADX INFO: renamed from: a */
    public final Context f60339a;

    /* JADX INFO: renamed from: b */
    public final j13 f60340b;

    /* JADX INFO: renamed from: c */
    public final String f60341c;

    /* JADX INFO: renamed from: d */
    public final vm2 f60342d;

    /* JADX INFO: renamed from: e */
    public zzr f60343e;

    /* JADX INFO: renamed from: f */
    public final s53 f60344f;

    /* JADX INFO: renamed from: g */
    public final VersionInfoParcel f60345g;

    /* JADX INFO: renamed from: h */
    public final j22 f60346h;

    /* JADX INFO: renamed from: i */
    public v61 f60347i;

    public yl2(Context context, zzr zzrVar, String str, j13 j13Var, vm2 vm2Var, VersionInfoParcel versionInfoParcel, j22 j22Var) {
        this.f60339a = context;
        this.f60340b = j13Var;
        this.f60343e = zzrVar;
        this.f60341c = str;
        this.f60342d = vm2Var;
        this.f60344f = j13Var.m51066f();
        this.f60345g = versionInfoParcel;
        this.f60346h = j22Var;
        j13Var.m51068h(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX INFO: renamed from: e6 */
    private final boolean m58275e6() {
        boolean z10;
        if (((Boolean) c60.f45147f.m53280e()).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return this.f60345g.clientJarVersion < ((Integer) C19327a0.m93451c().m58502d(b40.f43806ad)).intValue() || !z10;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: B4 */
    public final void mo47505B4(sm0 sm0Var) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: C4 */
    public final void mo47506C4(zzm zzmVar, InterfaceC19389k0 interfaceC19389k0) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: E2 */
    public final synchronized boolean mo47507E2(zzm zzmVar) throws RemoteException {
        m58278c6(this.f60343e);
        return m58279d6(zzmVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003f, B:15:0x0043, B:12:0x003a), top: B:22:0x0001 }] */
    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: G0 */
    public final synchronized void mo47508G0() {
        try {
            if (((Boolean) c60.f45149h.m53280e()).booleanValue()) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43720Vc)).booleanValue()) {
                    if (this.f60345g.clientJarVersion < ((Integer) C19327a0.m93451c().m58502d(b40.f43824bd)).intValue()) {
                        C8690k.m45793e("resume must be called on the main UI thread.");
                    }
                } else {
                    C8690k.m45793e("resume must be called on the main UI thread.");
                }
            } else {
                C8690k.m45793e("resume must be called on the main UI thread.");
            }
            v61 v61Var = this.f60347i;
            if (v61Var != null) {
                v61Var.m49145c().m55112t1(null);
            }
        } catch (Throwable th2) {
            throw th2;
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
    public final void mo47510I3(boolean z10) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I4 */
    public final void mo47511I4(InterfaceC19473y0 interfaceC19473y0) {
        C8690k.m45793e("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: J0 */
    public final void mo47512J0() {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: K0 */
    public final synchronized void mo47513K0() {
        C8690k.m45793e("recordManualImpression must be called on the main UI thread.");
        v61 v61Var = this.f60347i;
        if (v61Var != null) {
            v61Var.mo56856r();
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: K2 */
    public final void mo47514K2(zzx zzxVar) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: M0 */
    public final synchronized zzr mo47515M0() {
        C8690k.m45793e("getAdSize must be called on the main UI thread.");
        v61 v61Var = this.f60347i;
        if (v61Var != null) {
            return z53.m58525a(this.f60339a, Collections.singletonList(v61Var.mo56852n()));
        }
        return this.f60344f.m55458I();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: M2 */
    public final void mo47516M2(mk0 mk0Var) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: N0 */
    public final synchronized String mo47517N0() {
        v61 v61Var = this.f60347i;
        if (v61Var == null || v61Var.m49146d() == null) {
            return null;
        }
        return v61Var.m49146d().mo51281i();
    }

    @Override // com.google.android.gms.internal.ads.ph1
    /* JADX INFO: renamed from: P */
    public final synchronized void mo54265P() throws ExecutionException, InterruptedException {
        j13 j13Var = this.f60340b;
        if (j13Var.m51067g()) {
            j13Var.m51062b();
        } else {
            j13Var.m51070j();
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Q0 */
    public final synchronized String mo47518Q0() {
        return this.f60341c;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: R2 */
    public final void mo47519R2(InterfaceC19071a interfaceC19071a) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: V0 */
    public final void mo47520V0(pk0 pk0Var, String str) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: X0 */
    public final synchronized void mo47521X0(long j10) {
        this.f60344f.m55477a0(j10);
        v61 v61Var = this.f60347i;
        if (v61Var == null || v61Var.m49147e() == null) {
            return;
        }
        v61Var.m49147e().m51778b(j10);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Z3 */
    public final void mo47522Z3(InterfaceC19426q1 interfaceC19426q1) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: a0 */
    public final synchronized long mo47523a0() {
        v61 v61Var = this.f60347i;
        if (v61Var == null || v61Var.m49147e() == null) {
            return this.f60344f.m55475Z();
        }
        return v61Var.m49147e().m51777a();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: a3 */
    public final synchronized void mo47524a3(C19408n1 c19408n1) {
        C8690k.m45793e("setCorrelationIdProvider must be called on the main UI thread");
        this.f60344f.m55452C(c19408n1);
    }

    /* JADX INFO: renamed from: a6 */
    public final /* synthetic */ v61 m58276a6() {
        return this.f60347i;
    }

    /* JADX INFO: renamed from: b6 */
    public final /* synthetic */ void m58277b6(v61 v61Var) {
        this.f60347i = v61Var;
    }

    /* JADX INFO: renamed from: c6 */
    public final synchronized void m58278c6(zzr zzrVar) {
        s53 s53Var = this.f60344f;
        s53Var.m55455F(zzrVar);
        s53Var.m55457H(this.f60343e.zzn);
    }

    /* JADX INFO: renamed from: d6 */
    public final synchronized boolean m58279d6(zzm zzmVar) throws RemoteException {
        try {
            if (m58275e6()) {
                C8690k.m45793e("loadAd must be called on the main UI thread.");
            }
            C19070s.m92441g();
            Context context = this.f60339a;
            if (!C21148d2.m98832k(context) || zzmVar.zzs != null) {
                r63.m54973b(context, zzmVar.zzf);
                return this.f60340b.mo45996a(zzmVar, this.f60341c, null, new xl2(this));
            }
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Failed to load the ad because app ID is missing.");
            vm2 vm2Var = this.f60342d;
            if (vm2Var != null) {
                vm2Var.mo47630q(w63.m57261d(4, null, null));
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: f */
    public final synchronized InterfaceC19457v2 mo47530f() {
        v61 v61Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43715V7)).booleanValue() && (v61Var = this.f60347i) != null) {
            return v61Var.m49146d();
        }
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: h1 */
    public final void mo47532h1(InterfaceC19353e0 interfaceC19353e0) {
        if (m58275e6()) {
            C8690k.m45793e("setAdListener must be called on the main UI thread.");
        }
        this.f60340b.m51065e(interfaceC19353e0);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: h2 */
    public final synchronized void mo47533h2(x40 x40Var) {
        C8690k.m45793e("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f60340b.m51064d(x40Var);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003f, B:15:0x0043, B:12:0x003a), top: B:22:0x0001 }] */
    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: i */
    public final synchronized void mo47534i() {
        try {
            if (((Boolean) c60.f45148g.m53280e()).booleanValue()) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43754Xc)).booleanValue()) {
                    if (this.f60345g.clientJarVersion < ((Integer) C19327a0.m93451c().m58502d(b40.f43824bd)).intValue()) {
                        C8690k.m45793e("pause must be called on the main UI thread.");
                    }
                } else {
                    C8690k.m45793e("pause must be called on the main UI thread.");
                }
            } else {
                C8690k.m45793e("pause must be called on the main UI thread.");
            }
            v61 v61Var = this.f60347i;
            if (v61Var != null) {
                v61Var.m49145c().m55111R0(null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: j4 */
    public final synchronized void mo47535j4(zzfw zzfwVar) {
        try {
            if (m58275e6()) {
                C8690k.m45793e("setVideoOptions must be called on the main UI thread.");
            }
            this.f60344f.m55461L(zzfwVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k */
    public final InterfaceC19071a mo47536k() {
        if (m58275e6()) {
            C8690k.m45793e("getAdFrame must be called on the main UI thread.");
        }
        return BinderC19072b.m92462n1(this.f60340b.m51063c());
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k2 */
    public final void mo47537k2(InterfaceC9320oy interfaceC9320oy) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: l */
    public final synchronized String mo47538l() {
        v61 v61Var = this.f60347i;
        if (v61Var == null || v61Var.m49146d() == null) {
            return null;
        }
        return v61Var.m49146d().mo51281i();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m */
    public final InterfaceC19384j1 mo47539m() {
        return this.f60342d.m57022n();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m0 */
    public final synchronized void mo47540m0(boolean z10) {
        try {
            if (m58275e6()) {
                C8690k.m45793e("setManualImpressionsEnabled must be called from the main thread.");
            }
            this.f60344f.m55463N(z10);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m5 */
    public final void mo47541m5(String str) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: n5 */
    public final void mo47542n5(InterfaceC19371h0 interfaceC19371h0) {
        if (m58275e6()) {
            C8690k.m45793e("setAdListener must be called on the main UI thread.");
        }
        this.f60342d.m57015J(interfaceC19371h0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003f, B:15:0x0043, B:12:0x003a), top: B:22:0x0001 }] */
    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: p */
    public final synchronized void mo47543p() {
        try {
            if (((Boolean) c60.f45146e.m53280e()).booleanValue()) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43737Wc)).booleanValue()) {
                    if (this.f60345g.clientJarVersion < ((Integer) C19327a0.m93451c().m58502d(b40.f43824bd)).intValue()) {
                        C8690k.m45793e("destroy must be called on the main UI thread.");
                    }
                } else {
                    C8690k.m45793e("destroy must be called on the main UI thread.");
                }
            } else {
                C8690k.m45793e("destroy must be called on the main UI thread.");
            }
            v61 v61Var = this.f60347i;
            if (v61Var != null) {
                v61Var.mo46531a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: p4 */
    public final void mo47544p4(String str) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: q */
    public final synchronized boolean mo47545q() {
        v61 v61Var = this.f60347i;
        return v61Var != null && v61Var.m49151i();
    }

    @Override // com.google.android.gms.internal.ads.ph1
    /* JADX INFO: renamed from: r */
    public final synchronized void mo54266r() {
        try {
            if (!this.f60340b.m51067g()) {
                this.f60340b.m51069i();
                return;
            }
            s53 s53Var = this.f60344f;
            zzr zzrVarM55458I = s53Var.m55458I();
            if (this.f60347i != null && s53Var.m55482d()) {
                zzrVarM55458I = z53.m58525a(this.f60339a, Collections.singletonList(this.f60347i.mo56853o()));
            }
            m58278c6(zzrVarM55458I);
            s53Var.m55456G(true);
            try {
                m58279d6(s53Var.m55454E());
            } catch (RemoteException unused) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("Failed to refresh the banner ad.");
            }
            this.f60344f.m55456G(false);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: s3 */
    public final synchronized void mo47547s3(zzr zzrVar) {
        C8690k.m45793e("setAdSize must be called on the main UI thread.");
        this.f60344f.m55455F(zzrVar);
        this.f60343e = zzrVar;
        v61 v61Var = this.f60347i;
        if (v61Var != null) {
            v61Var.mo56850l(this.f60340b.m51063c(), zzrVar);
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: u */
    public final synchronized boolean mo47548u() {
        return this.f60340b.mo46004p();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: v1 */
    public final void mo47549v1(InterfaceC19415o2 interfaceC19415o2) {
        if (m58275e6()) {
            C8690k.m45793e("setPaidEventListener must be called on the main UI thread.");
        }
        try {
            if (!interfaceC19415o2.mo93556G0()) {
                this.f60346h.m51084b();
            }
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m903b("Error in making CSI ping for reporting paid event callback", e10);
        }
        this.f60342d.m57018Q(interfaceC19415o2);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: x2 */
    public final void mo47550x2(InterfaceC19384j1 interfaceC19384j1) {
        if (m58275e6()) {
            C8690k.m45793e("setAppEventListener must be called on the main UI thread.");
        }
        this.f60342d.m57017O(interfaceC19384j1);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: y */
    public final synchronized InterfaceC19475y2 mo47551y() {
        C8690k.m45793e("getVideoController must be called from the main thread.");
        v61 v61Var = this.f60347i;
        if (v61Var == null) {
            return null;
        }
        return v61Var.mo56851m();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: z */
    public final InterfaceC19371h0 mo47552z() {
        return this.f60342d.m57021a();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: z2 */
    public final void mo47553z2(zzee zzeeVar) {
    }

    @Override // p680vd.InterfaceC19449u0
    public final boolean zzc() {
        return false;
    }
}
