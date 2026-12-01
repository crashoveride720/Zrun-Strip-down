package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.C8690k;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.InterfaceC19397l2;
import p680vd.InterfaceC19415o2;
import p680vd.InterfaceC19457v2;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class q43 extends dn0 {

    /* JADX INFO: renamed from: a */
    public final m43 f54801a;

    /* JADX INFO: renamed from: b */
    public final c43 f54802b;

    /* JADX INFO: renamed from: c */
    public final String f54803c;

    /* JADX INFO: renamed from: d */
    public final m53 f54804d;

    /* JADX INFO: renamed from: e */
    public final Context f54805e;

    /* JADX INFO: renamed from: f */
    public final VersionInfoParcel f54806f;

    /* JADX INFO: renamed from: g */
    public final C9017gs f54807g;

    /* JADX INFO: renamed from: h */
    public final j22 f54808h;

    /* JADX INFO: renamed from: i */
    public ey1 f54809i;

    /* JADX INFO: renamed from: j */
    public boolean f54810j;

    public q43(String str, m43 m43Var, Context context, c43 c43Var, m53 m53Var, VersionInfoParcel versionInfoParcel, C9017gs c9017gs, j22 j22Var) {
        this.f54803c = str;
        this.f54801a = m43Var;
        this.f54802b = c43Var;
        this.f54804d = m53Var;
        this.f54805e = context;
        this.f54806f = versionInfoParcel;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44225y1)).booleanValue() || Build.VERSION.SDK_INT < 35) {
            this.f54810j = ((Boolean) C19327a0.m93451c().m58502d(b40.f44207x1)).booleanValue();
        } else {
            this.f54810j = true;
        }
        this.f54807g = c9017gs;
        this.f54808h = j22Var;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: B2 */
    public final void mo48777B2(InterfaceC19415o2 interfaceC19415o2) {
        C8690k.m45793e("setOnPaidEventListener must be called on the main UI thread.");
        try {
            if (!interfaceC19415o2.mo93556G0()) {
                this.f54808h.m51084b();
            }
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m903b("Error in making CSI ping for reporting paid event callback", e10);
        }
        this.f54802b.m47616J(interfaceC19415o2);
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: C2 */
    public final synchronized void mo48778C2(InterfaceC19071a interfaceC19071a, boolean z10) throws RemoteException {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        if (this.f54809i == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Rewarded can not be shown before loaded");
            this.f54802b.mo47624h(w63.m57261d(9, null, null));
        } else {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43609P3)).booleanValue()) {
                this.f54807g.m49852b().mo47247g(new Throwable().getStackTrace());
            }
            this.f54809i.m48965k(z10, (Activity) BinderC19072b.m92463z0(interfaceC19071a));
        }
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: G0 */
    public final Bundle mo48779G0() {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        ey1 ey1Var = this.f54809i;
        return ey1Var != null ? ey1Var.m48970p() : new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: G5 */
    public final synchronized void mo48780G5(boolean z10) {
        C8690k.m45793e("setImmersiveMode must be called on the main UI thread.");
        this.f54810j = z10;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: H0 */
    public final boolean mo48781H0() {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        ey1 ey1Var = this.f54809i;
        return (ey1Var == null || ey1Var.m48966l()) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: J0 */
    public final bn0 mo48782J0() {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        ey1 ey1Var = this.f54809i;
        if (ey1Var != null) {
            return ey1Var.m48967m();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: K0 */
    public final InterfaceC19457v2 mo47862K0() {
        ey1 ey1Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43715V7)).booleanValue() && (ey1Var = this.f54809i) != null) {
            return ey1Var.m49146d();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: L0 */
    public final synchronized String mo48783L0() throws RemoteException {
        ey1 ey1Var = this.f54809i;
        if (ey1Var == null || ey1Var.m49146d() == null) {
            return null;
        }
        return ey1Var.m49146d().mo51281i();
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: M0 */
    public final String mo48784M0() {
        return this.f54803c;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: Q5 */
    public final void mo48785Q5(InterfaceC19397l2 interfaceC19397l2) {
        c43 c43Var = this.f54802b;
        if (interfaceC19397l2 == null) {
            c43Var.m47613F(null);
        } else {
            c43Var.m47613F(new o43(this, interfaceC19397l2));
        }
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: T3 */
    public final void mo47863T3(hn0 hn0Var) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        this.f54802b.m47611B(hn0Var);
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: T4 */
    public final synchronized void mo48786T4(long j10) {
        ey1 ey1Var = this.f54809i;
        if (ey1Var == null || ey1Var.m49147e() == null) {
            return;
        }
        ey1Var.m49147e().m51778b(j10);
    }

    /* JADX INFO: renamed from: b6 */
    public final void m54583b6(ke3 ke3Var) {
        this.f54802b.m47618M(ke3Var);
    }

    /* JADX INFO: renamed from: c6 */
    public final /* synthetic */ m53 m54584c6() {
        return this.f54804d;
    }

    /* JADX INFO: renamed from: d6 */
    public final /* synthetic */ ey1 m54585d6() {
        return this.f54809i;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: e1 */
    public final synchronized void mo47864e1(zzm zzmVar, ln0 ln0Var) throws RemoteException {
        m54587f6(zzmVar, ln0Var, 3);
    }

    /* JADX INFO: renamed from: e6 */
    public final /* synthetic */ void m54586e6(ey1 ey1Var) {
        this.f54809i = ey1Var;
    }

    /* JADX INFO: renamed from: f6 */
    public final synchronized void m54587f6(zzm zzmVar, ln0 ln0Var, int i10) throws RemoteException {
        try {
            if (!zzmVar.zzb()) {
                boolean z10 = false;
                if (((Boolean) c60.f45152k.m53280e()).booleanValue()) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                        z10 = true;
                    }
                }
                if (this.f54806f.clientJarVersion < ((Integer) C19327a0.m93451c().m58502d(b40.f43806ad)).intValue() || !z10) {
                    C8690k.m45793e("#008 Must be called on the main UI thread.");
                }
            }
            c43 c43Var = this.f54802b;
            c43Var.m47626j(ln0Var);
            C19070s.m92441g();
            if (C21148d2.m98832k(this.f54805e) && zzmVar.zzs == null) {
                int i11 = C21183m1.f102850b;
                C0195o.m904c("Failed to load the ad because app ID is missing.");
                c43Var.mo47630q(w63.m57261d(4, null, null));
            } else {
                if (this.f54809i != null) {
                    return;
                }
                e43 e43Var = new e43(null);
                m43 m43Var = this.f54801a;
                m43Var.m52638i(i10);
                m43Var.mo45996a(zzmVar, this.f54803c, e43Var, new p43(this));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: g */
    public final synchronized long mo48787g() {
        ey1 ey1Var = this.f54809i;
        if (ey1Var == null || ey1Var.m49147e() == null) {
            return 0L;
        }
        return ey1Var.m49147e().m51777a();
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: n0 */
    public final synchronized void mo47865n0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        mo48778C2(interfaceC19071a, this.f54810j);
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: o3 */
    public final void mo48788o3(mn0 mn0Var) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        this.f54802b.m47619N(mn0Var);
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: p3 */
    public final synchronized void mo48789p3(zzcea zzceaVar) {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        m53 m53Var = this.f54804d;
        m53Var.f52453a = zzceaVar.zza;
        m53Var.f52454b = zzceaVar.zzb;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: t1 */
    public final synchronized void mo47866t1(zzm zzmVar, ln0 ln0Var) throws RemoteException {
        m54587f6(zzmVar, ln0Var, 2);
    }
}
