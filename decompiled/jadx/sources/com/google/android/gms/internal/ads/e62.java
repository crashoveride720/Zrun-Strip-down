package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.InterfaceC19379i2;
import p756yd.C20656y;
import p756yd.InterfaceC20626c0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class e62 implements InterfaceC20626c0, rx0 {

    /* JADX INFO: renamed from: a */
    public final Context f46789a;

    /* JADX INFO: renamed from: b */
    public final VersionInfoParcel f46790b;

    /* JADX INFO: renamed from: c */
    public t52 f46791c;

    /* JADX INFO: renamed from: d */
    public sv0 f46792d;

    /* JADX INFO: renamed from: e */
    public boolean f46793e;

    /* JADX INFO: renamed from: f */
    public boolean f46794f;

    /* JADX INFO: renamed from: g */
    public long f46795g;

    /* JADX INFO: renamed from: h */
    public InterfaceC19379i2 f46796h;

    /* JADX INFO: renamed from: i */
    public boolean f46797i;

    public e62(Context context, VersionInfoParcel versionInfoParcel) {
        this.f46789a = context;
        this.f46790b = versionInfoParcel;
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: H0 */
    public final synchronized void mo46410H0() {
        this.f46794f = true;
        m48565d();
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: K4 */
    public final void mo46411K4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Q3 */
    public final void mo46412Q3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: R1 */
    public final void mo46413R1() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: U3 */
    public final void mo46414U3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Z4 */
    public final synchronized void mo46415Z4(int i10) {
        this.f46792d.destroy();
        if (!this.f46797i) {
            C21183m1.m98902k("Inspector closed.");
            InterfaceC19379i2 interfaceC19379i2 = this.f46796h;
            if (interfaceC19379i2 != null) {
                try {
                    interfaceC19379i2.mo54116Y1(null);
                } catch (RemoteException unused) {
                }
            }
        }
        this.f46794f = false;
        this.f46793e = false;
        this.f46795g = 0L;
        this.f46797i = false;
        this.f46796h = null;
    }

    @Override // com.google.android.gms.internal.ads.rx0
    /* JADX INFO: renamed from: a */
    public final synchronized void mo46580a(boolean z10, int i10, String str, String str2) {
        if (z10) {
            C21183m1.m98902k("Ad inspector loaded.");
            this.f46793e = true;
            m48565d();
            return;
        }
        int i11 = C21183m1.f102850b;
        C0195o.m907f("Ad inspector failed to load.");
        try {
            wp0 wp0VarM92446l = C19070s.m92446l();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 46 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
            sb2.append("Failed to load UI. Error code: ");
            sb2.append(i10);
            sb2.append(", Description: ");
            sb2.append(str);
            sb2.append(", Failing URL: ");
            sb2.append(str2);
            wp0VarM92446l.m57511l(new Exception(sb2.toString()), "InspectorUi.onAdWebViewFinishedLoading 0");
            InterfaceC19379i2 interfaceC19379i2 = this.f46796h;
            if (interfaceC19379i2 != null) {
                interfaceC19379i2.mo54116Y1(w63.m57261d(17, null, null));
            }
        } catch (RemoteException e10) {
            C19070s.m92446l().m57511l(e10, "InspectorUi.onAdWebViewFinishedLoading 1");
        }
        this.f46797i = true;
        this.f46792d.destroy();
    }

    /* JADX INFO: renamed from: b */
    public final void m48563b(t52 t52Var) {
        this.f46791c = t52Var;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m48564c(InterfaceC19379i2 interfaceC19379i2, cc0 cc0Var, ub0 ub0Var, fb0 fb0Var) {
        if (m48568g(interfaceC19379i2)) {
            try {
                C19070s.m92442h();
                sv0 sv0VarM51503a = jw0.m51503a(this.f46789a, gy0.m50092b(), "", false, false, null, null, this.f46790b, null, null, null, C9396qz.m54890a(), null, null, null, null, null);
                this.f46792d = sv0VarM51503a;
                tx0 tx0VarMo54418b0 = sv0VarM51503a.mo54418b0();
                if (tx0VarMo54418b0 == null) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("Failed to obtain a web view for the ad inspector");
                    try {
                        C19070s.m92446l().m57511l(new NullPointerException("Failed to obtain a web view for the ad inspector"), "InspectorUi.openInspector 2");
                        interfaceC19379i2.mo54116Y1(w63.m57261d(17, "Failed to obtain a web view for the ad inspector", null));
                        return;
                    } catch (RemoteException e10) {
                        C19070s.m92446l().m57511l(e10, "InspectorUi.openInspector 3");
                        return;
                    }
                }
                this.f46796h = interfaceC19379i2;
                Context context = this.f46789a;
                tx0VarMo54418b0.mo48893I(null, null, null, null, null, false, null, null, null, null, null, null, null, cc0Var, null, new bc0(context), ub0Var, fb0Var, null, null, null, null, null);
                tx0VarMo54418b0.mo48907R(this);
                this.f46792d.loadUrl((String) C19327a0.m93451c().m58502d(b40.f43429Ea));
                C19070s.m92440f();
                C20656y.m97256a(context, new AdOverlayInfoParcel(this, this.f46792d, 1, this.f46790b), true, null);
                this.f46795g = C19070s.m92449o().mo89628b();
            } catch (iw0 e11) {
                int i11 = C21183m1.f102850b;
                C0195o.m908g("Failed to obtain a web view for the ad inspector", e11);
                try {
                    C19070s.m92446l().m57511l(e11, "InspectorUi.openInspector 0");
                    interfaceC19379i2.mo54116Y1(w63.m57261d(17, "Failed to obtain a web view for the ad inspector", null));
                } catch (RemoteException e12) {
                    C19070s.m92446l().m57511l(e12, "InspectorUi.openInspector 1");
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m48565d() {
        if (this.f46793e && this.f46794f) {
            kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.d62
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f45756a.m48567f();
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public final Activity m48566e() {
        sv0 sv0Var = this.f46792d;
        if (sv0Var == null || sv0Var.mo54439o0()) {
            return null;
        }
        return this.f46792d.mo50473I0();
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m48567f() {
        this.f46792d.mo49203a("window.inspectorInfo", this.f46791c.m56008s().toString());
    }

    /* JADX INFO: renamed from: g */
    public final synchronized boolean m48568g(InterfaceC19379i2 interfaceC19379i2) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue()) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Ad inspector had an internal error.");
            try {
                interfaceC19379i2.mo54116Y1(w63.m57261d(16, null, null));
            } catch (RemoteException unused) {
            }
            return false;
        }
        if (this.f46791c == null) {
            int i11 = C21183m1.f102850b;
            C0195o.m907f("Ad inspector had an internal error.");
            try {
                C19070s.m92446l().m57511l(new NullPointerException("InspectorManager null"), "InspectorUi.shouldOpenUi");
                interfaceC19379i2.mo54116Y1(w63.m57261d(16, null, null));
            } catch (RemoteException unused2) {
            }
            return false;
        }
        if (!this.f46793e && !this.f46794f) {
            if (C19070s.m92449o().mo89628b() >= this.f46795g + ((long) ((Integer) C19327a0.m93451c().m58502d(b40.f43463Ga)).intValue())) {
                return true;
            }
        }
        int i12 = C21183m1.f102850b;
        C0195o.m907f("Ad inspector cannot be opened because it is already open.");
        try {
            interfaceC19379i2.mo54116Y1(w63.m57261d(19, null, null));
        } catch (RemoteException unused3) {
        }
        return false;
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: i4 */
    public final void mo46417i4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: n1 */
    public final void mo46418n1() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v3 */
    public final void mo46419v3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v4 */
    public final void mo46420v4() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: z0 */
    public final void mo46421z0() {
    }
}
