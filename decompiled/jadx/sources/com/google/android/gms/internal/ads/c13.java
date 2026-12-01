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
import java.util.concurrent.atomic.AtomicBoolean;
import p657ud.C19070s;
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
import p756yd.InterfaceC20626c0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class c13 extends AbstractBinderC19443t0 implements InterfaceC20626c0, InterfaceC8985fy {

    /* JADX INFO: renamed from: a */
    public final ly0 f45033a;

    /* JADX INFO: renamed from: b */
    public final Context f45034b;

    /* JADX INFO: renamed from: d */
    public final String f45036d;

    /* JADX INFO: renamed from: e */
    public final w03 f45037e;

    /* JADX INFO: renamed from: f */
    public final u03 f45038f;

    /* JADX INFO: renamed from: g */
    public final VersionInfoParcel f45039g;

    /* JADX INFO: renamed from: h */
    public final j22 f45040h;

    /* JADX INFO: renamed from: j */
    public b61 f45042j;

    /* JADX INFO: renamed from: k */
    public p61 f45043k;

    /* JADX INFO: renamed from: c */
    public AtomicBoolean f45035c = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    public long f45041i = -1;

    public c13(ly0 ly0Var, Context context, String str, w03 w03Var, u03 u03Var, VersionInfoParcel versionInfoParcel, j22 j22Var) {
        this.f45033a = ly0Var;
        this.f45034b = context;
        this.f45036d = str;
        this.f45037e = w03Var;
        this.f45038f = u03Var;
        this.f45039g = versionInfoParcel;
        this.f45040h = j22Var;
        u03Var.m56392k(this);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: B4 */
    public final void mo47505B4(sm0 sm0Var) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: C4 */
    public final void mo47506C4(zzm zzmVar, InterfaceC19389k0 interfaceC19389k0) {
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: E2 */
    public final synchronized boolean mo47507E2(zzm zzmVar) throws RemoteException {
        boolean z10;
        try {
            if (!zzmVar.zzb()) {
                if (((Boolean) c60.f45145d.m53280e()).booleanValue()) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                if (this.f45039g.clientJarVersion < ((Integer) C19327a0.m93451c().m58502d(b40.f43806ad)).intValue() || !z10) {
                    C8690k.m45793e("loadAd must be called on the main UI thread.");
                }
            }
            C19070s.m92441g();
            if (C21148d2.m98832k(this.f45034b) && zzmVar.zzs == null) {
                int i10 = C21183m1.f102850b;
                C0195o.m904c("Failed to load the ad because app ID is missing.");
                this.f45038f.mo47630q(w63.m57261d(4, null, null));
                return false;
            }
            if (mo47548u()) {
                return false;
            }
            this.f45035c = new AtomicBoolean();
            return this.f45037e.mo45996a(zzmVar, this.f45036d, new y03(this), new z03(this));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: G0 */
    public final synchronized void mo47508G0() {
        C8690k.m45793e("resume must be called on the main UI thread.");
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: H0 */
    public final synchronized void mo46410H0() {
        if (this.f45043k != null) {
            this.f45041i = C19070s.m92449o().mo89627a();
            int iM54122m = this.f45043k.m54122m();
            if (iM54122m > 0) {
                b61 b61Var = new b61(this.f45033a.mo46772k(), C19070s.m92449o());
                this.f45042j = b61Var;
                b61Var.m46844a(iM54122m, new Runnable() { // from class: com.google.android.gms.internal.ads.a13
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f42490a.m47527c6();
                    }
                });
            }
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I0 */
    public final Bundle mo47509I0() {
        return new Bundle();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I3 */
    public final void mo47510I3(boolean z10) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: I4 */
    public final void mo47511I4(InterfaceC19473y0 interfaceC19473y0) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: J0 */
    public final synchronized void mo47512J0() {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: K0 */
    public final synchronized void mo47513K0() {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: K2 */
    public final void mo47514K2(zzx zzxVar) {
        this.f45037e.m47442c(zzxVar);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: K4 */
    public final void mo46411K4() {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: M0 */
    public final synchronized zzr mo47515M0() {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: M2 */
    public final void mo47516M2(mk0 mk0Var) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: N0 */
    public final synchronized String mo47517N0() {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Q0 */
    public final synchronized String mo47518Q0() {
        return this.f45036d;
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Q3 */
    public final void mo46412Q3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: R1 */
    public final void mo46413R1() {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: R2 */
    public final void mo47519R2(InterfaceC19071a interfaceC19071a) {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: U3 */
    public final void mo46414U3() {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: V0 */
    public final void mo47520V0(pk0 pk0Var, String str) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: X0 */
    public final void mo47521X0(long j10) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: Z3 */
    public final void mo47522Z3(InterfaceC19426q1 interfaceC19426q1) {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Z4 */
    public final void mo46415Z4(int i10) {
        if (i10 == 0) {
            throw null;
        }
        int i11 = i10 - 1;
        if (i11 == 0) {
            m47531f6(2);
            return;
        }
        if (i11 == 1) {
            m47531f6(4);
        } else if (i11 != 2) {
            m47531f6(6);
        } else {
            m47531f6(3);
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: a0 */
    public final long mo47523a0() {
        return 0L;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: a3 */
    public final synchronized void mo47524a3(C19408n1 c19408n1) {
    }

    /* JADX INFO: renamed from: a6 */
    public final void m47525a6(ke3 ke3Var) {
        this.f45038f.m56394o(ke3Var);
    }

    /* JADX INFO: renamed from: b6 */
    public final /* synthetic */ void m47526b6() {
        m47531f6(5);
    }

    /* JADX INFO: renamed from: c6 */
    public final /* synthetic */ void m47527c6() {
        this.f45033a.mo46771j().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.b13
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f43307a.m47526b6();
            }
        });
    }

    /* JADX INFO: renamed from: d6 */
    public final /* synthetic */ u03 m47528d6() {
        return this.f45038f;
    }

    /* JADX INFO: renamed from: e6 */
    public final /* synthetic */ j22 m47529e6() {
        return this.f45040h;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: f */
    public final synchronized InterfaceC19457v2 mo47530f() {
        return null;
    }

    /* JADX INFO: renamed from: f6 */
    public final synchronized void m47531f6(int i10) {
        try {
            if (this.f45035c.compareAndSet(false, true)) {
                this.f45038f.m56389B();
                b61 b61Var = this.f45042j;
                if (b61Var != null) {
                    C19070s.m92445k().m52518c(b61Var);
                }
                if (this.f45043k != null) {
                    long jMo89627a = -1;
                    if (this.f45041i != -1) {
                        jMo89627a = C19070s.m92449o().mo89627a() - this.f45041i;
                    }
                    this.f45043k.m54123n(jMo89627a, i10);
                }
                mo47543p();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: h1 */
    public final void mo47532h1(InterfaceC19353e0 interfaceC19353e0) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: h2 */
    public final synchronized void mo47533h2(x40 x40Var) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: i */
    public final synchronized void mo47534i() {
        C8690k.m45793e("pause must be called on the main UI thread.");
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: i4 */
    public final void mo46417i4() {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: j4 */
    public final synchronized void mo47535j4(zzfw zzfwVar) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k */
    public final InterfaceC19071a mo47536k() {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: k2 */
    public final void mo47537k2(InterfaceC9320oy interfaceC9320oy) {
        this.f45038f.m56390i(interfaceC9320oy);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: l */
    public final synchronized String mo47538l() {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m */
    public final InterfaceC19384j1 mo47539m() {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m0 */
    public final synchronized void mo47540m0(boolean z10) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: m5 */
    public final void mo47541m5(String str) {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: n1 */
    public final void mo46418n1() {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: n5 */
    public final void mo47542n5(InterfaceC19371h0 interfaceC19371h0) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: p */
    public final synchronized void mo47543p() {
        C8690k.m45793e("destroy must be called on the main UI thread.");
        p61 p61Var = this.f45043k;
        if (p61Var != null) {
            p61Var.mo46531a();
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

    @Override // com.google.android.gms.internal.ads.InterfaceC8985fy
    /* JADX INFO: renamed from: r */
    public final void mo47546r() {
        m47531f6(3);
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: s3 */
    public final synchronized void mo47547s3(zzr zzrVar) {
        C8690k.m45793e("setAdSize must be called on the main UI thread.");
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: u */
    public final synchronized boolean mo47548u() {
        return this.f45037e.mo46004p();
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: v1 */
    public final void mo47549v1(InterfaceC19415o2 interfaceC19415o2) {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v3 */
    public final void mo46419v3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v4 */
    public final synchronized void mo46420v4() {
        p61 p61Var = this.f45043k;
        if (p61Var != null) {
            p61Var.m54123n(C19070s.m92449o().mo89627a() - this.f45041i, 1);
        }
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: x2 */
    public final void mo47550x2(InterfaceC19384j1 interfaceC19384j1) {
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: y */
    public final synchronized InterfaceC19475y2 mo47551y() {
        return null;
    }

    @Override // p680vd.InterfaceC19449u0
    /* JADX INFO: renamed from: z */
    public final InterfaceC19371h0 mo47552z() {
        return null;
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: z0 */
    public final void mo46421z0() {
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
