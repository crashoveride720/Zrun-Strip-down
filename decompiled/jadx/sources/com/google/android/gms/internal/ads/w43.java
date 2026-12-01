package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C8690k;
import java.util.regex.Pattern;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.InterfaceC19457v2;
import p680vd.InterfaceC19473y0;

/* JADX INFO: loaded from: classes4.dex */
public final class w43 extends om0 {

    /* JADX INFO: renamed from: a */
    public final m43 f58902a;

    /* JADX INFO: renamed from: b */
    public final c43 f58903b;

    /* JADX INFO: renamed from: c */
    public final m53 f58904c;

    /* JADX INFO: renamed from: d */
    public ey1 f58905d;

    /* JADX INFO: renamed from: e */
    public boolean f58906e = false;

    public w43(m43 m43Var, c43 c43Var, m53 m53Var) {
        this.f58902a = m43Var;
        this.f58903b = c43Var;
        this.f58904c = m53Var;
    }

    /* JADX INFO: renamed from: R0 */
    private final synchronized boolean m57243R0() {
        ey1 ey1Var = this.f58905d;
        return (ey1Var == null || ey1Var.m48968n()) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: G0 */
    public final void mo54307G0() {
        mo54325x0(null);
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: J0 */
    public final synchronized String mo54308J0() throws RemoteException {
        ey1 ey1Var = this.f58905d;
        if (ey1Var == null || ey1Var.m49146d() == null) {
            return null;
        }
        return ey1Var.m49146d().mo51281i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        if (((java.lang.Boolean) p680vd.C19327a0.m93451c().m58502d(com.google.android.gms.internal.ads.b40.f43544L6)).booleanValue() == false) goto L18;
     */
    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: L3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void mo54309L3(zzcda zzcdaVar) throws RemoteException {
        C8690k.m45793e("loadAd must be called on the main UI thread.");
        String str = zzcdaVar.zzb;
        String str2 = (String) C19327a0.m93451c().m58502d(b40.f43510J6);
        if (str2 != null && str != null) {
            try {
                if (!Pattern.matches(str2, str)) {
                }
            } catch (RuntimeException e10) {
                C19070s.m92446l().m57511l(e10, "NonagonUtil.isPatternMatched");
            }
            return;
        }
        if (m57243R0()) {
        }
        e43 e43Var = new e43(null);
        this.f58905d = null;
        m43 m43Var = this.f58902a;
        m43Var.m52638i(1);
        m43Var.mo45996a(zzcdaVar.zza, zzcdaVar.zzb, e43Var, new u43(this));
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: O0 */
    public final Bundle mo54310O0() {
        C8690k.m45793e("getAdMetadata can only be called from the UI thread.");
        ey1 ey1Var = this.f58905d;
        return ey1Var != null ? ey1Var.m48970p() : new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: R4 */
    public final void mo54311R4(sm0 sm0Var) throws RemoteException {
        C8690k.m45793e("setRewardedVideoAdListener can only be called from the UI thread.");
        this.f58903b.m47617K(sm0Var);
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: T */
    public final synchronized void mo54312T(InterfaceC19071a interfaceC19071a) {
        C8690k.m45793e("pause must be called on the main UI thread.");
        if (this.f58905d != null) {
            this.f58905d.m49145c().m55111R0(interfaceC19071a == null ? null : (Context) BinderC19072b.m92463z0(interfaceC19071a));
        }
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: W */
    public final synchronized void mo54313W(InterfaceC19071a interfaceC19071a) {
        C8690k.m45793e("destroy must be called on the main UI thread.");
        Context context = null;
        this.f58903b.m47613F(null);
        if (this.f58905d != null) {
            if (interfaceC19071a != null) {
                context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
            }
            this.f58905d.m49145c().m55113u1(context);
        }
    }

    /* JADX INFO: renamed from: a6 */
    public final /* synthetic */ m53 m57244a6() {
        return this.f58904c;
    }

    /* JADX INFO: renamed from: b6 */
    public final /* synthetic */ ey1 m57245b6() {
        return this.f58905d;
    }

    /* JADX INFO: renamed from: c6 */
    public final /* synthetic */ void m57246c6(ey1 ey1Var) {
        this.f58905d = ey1Var;
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: e */
    public final void mo54314e() throws RemoteException {
        mo54313W(null);
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: f */
    public final synchronized InterfaceC19457v2 mo54315f() throws RemoteException {
        ey1 ey1Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43715V7)).booleanValue() && (ey1Var = this.f58905d) != null) {
            return ey1Var.m49146d();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: g0 */
    public final synchronized void mo54316g0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        try {
            C8690k.m45793e("showAd must be called on the main UI thread.");
            if (this.f58905d != null) {
                Activity activity = null;
                if (interfaceC19071a != null) {
                    Object objM92463z0 = BinderC19072b.m92463z0(interfaceC19071a);
                    if (objM92463z0 instanceof Activity) {
                        activity = (Activity) objM92463z0;
                    }
                }
                this.f58905d.m48965k(this.f58906e, activity);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: g1 */
    public final synchronized void mo54317g1(String str) throws RemoteException {
        C8690k.m45793e("setUserId must be called on the main UI thread.");
        this.f58904c.f52453a = str;
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: i */
    public final void mo54318i() {
        mo54312T(null);
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: j */
    public final boolean mo54319j() throws RemoteException {
        C8690k.m45793e("isLoaded must be called on the main UI thread.");
        return m57243R0();
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: l */
    public final boolean mo54320l() {
        ey1 ey1Var = this.f58905d;
        return ey1Var != null && ey1Var.m48969o();
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: l0 */
    public final synchronized void mo54321l0(String str) throws RemoteException {
        C8690k.m45793e("#008 Must be called on the main UI thread.: setCustomData");
        this.f58904c.f52454b = str;
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: p */
    public final synchronized void mo54322p() throws RemoteException {
        mo54316g0(null);
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: u3 */
    public final void mo54323u3(InterfaceC19473y0 interfaceC19473y0) {
        C8690k.m45793e("setAdMetadataListener can only be called from the UI thread.");
        c43 c43Var = this.f58903b;
        if (interfaceC19473y0 == null) {
            c43Var.m47613F(null);
        } else {
            c43Var.m47613F(new v43(this, interfaceC19473y0));
        }
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: w1 */
    public final void mo54324w1(nm0 nm0Var) {
        C8690k.m45793e("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
        this.f58903b.m47620O(nm0Var);
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: x0 */
    public final synchronized void mo54325x0(InterfaceC19071a interfaceC19071a) {
        C8690k.m45793e("resume must be called on the main UI thread.");
        if (this.f58905d != null) {
            this.f58905d.m49145c().m55112t1(interfaceC19071a == null ? null : (Context) BinderC19072b.m92463z0(interfaceC19071a));
        }
    }

    @Override // com.google.android.gms.internal.ads.pm0
    /* JADX INFO: renamed from: y0 */
    public final synchronized void mo54326y0(boolean z10) {
        C8690k.m45793e("setImmersiveMode must be called on the main UI thread.");
        this.f58906e = z10;
    }
}
