package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.google.android.gms.common.internal.C8690k;
import java.util.Collections;
import java.util.Map;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19475y2;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class qw1 extends jd0 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, d70 {

    /* JADX INFO: renamed from: a */
    public View f55216a;

    /* JADX INFO: renamed from: b */
    public InterfaceC19475y2 f55217b;

    /* JADX INFO: renamed from: c */
    public as1 f55218c;

    /* JADX INFO: renamed from: d */
    public boolean f55219d = false;

    /* JADX INFO: renamed from: e */
    public boolean f55220e = false;

    public qw1(as1 as1Var, gs1 gs1Var) {
        this.f55216a = gs1Var.m49912j();
        this.f55217b = gs1Var.m49917l0();
        this.f55218c = as1Var;
        if (gs1Var.m49926t() != null) {
            gs1Var.m49926t().mo54428g1(this);
        }
    }

    /* JADX INFO: renamed from: H0 */
    private final void m54867H0() {
        View view;
        as1 as1Var = this.f55218c;
        if (as1Var == null || (view = this.f55216a) == null) {
            return;
        }
        Map map = Collections.EMPTY_MAP;
        as1Var.m46536d0(view, map, map, as1.m46504s(view));
    }

    /* JADX INFO: renamed from: a6 */
    public static final void m54868a6(nd0 nd0Var, int i10) {
        try {
            nd0Var.mo52269c(i10);
        } catch (RemoteException e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m54869e() {
        View view = this.f55216a;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f55216a);
        }
    }

    @Override // com.google.android.gms.internal.ads.kd0
    /* JADX INFO: renamed from: G */
    public final void mo51773G(InterfaceC19071a interfaceC19071a) throws RemoteException {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        mo51775j1(interfaceC19071a, new ow1(this));
    }

    @Override // com.google.android.gms.internal.ads.kd0
    /* JADX INFO: renamed from: G0 */
    public final q70 mo51774G0() {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        if (this.f55219d) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("getVideoController: Instream ad should not be used after destroyed");
            return null;
        }
        as1 as1Var = this.f55218c;
        if (as1Var == null || as1Var.m46556z() == null) {
            return null;
        }
        return as1Var.m46556z().m48343a();
    }

    @Override // com.google.android.gms.internal.ads.kd0
    /* JADX INFO: renamed from: j1 */
    public final void mo51775j1(InterfaceC19071a interfaceC19071a, nd0 nd0Var) throws RemoteException {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        if (this.f55219d) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Instream ad can not be shown after destroy().");
            m54868a6(nd0Var, 2);
            return;
        }
        View view = this.f55216a;
        if (view == null || this.f55217b == null) {
            String str = view == null ? "can not get video view." : "can not get video controller.";
            int i11 = C21183m1.f102850b;
            C0195o.m904c("Instream internal error: ".concat(str));
            m54868a6(nd0Var, 0);
            return;
        }
        if (this.f55220e) {
            int i12 = C21183m1.f102850b;
            C0195o.m904c("Instream ad should not be used again.");
            m54868a6(nd0Var, 1);
            return;
        }
        this.f55220e = true;
        m54869e();
        ((ViewGroup) BinderC19072b.m92463z0(interfaceC19071a)).addView(this.f55216a, new ViewGroup.LayoutParams(-1, -1));
        C19070s.m92437c();
        yq0.m58332a(this.f55216a, this);
        C19070s.m92437c();
        yq0.m58333b(this.f55216a, this);
        m54867H0();
        try {
            nd0Var.mo52270i();
        } catch (RemoteException e10) {
            int i13 = C21183m1.f102850b;
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.d70
    /* JADX INFO: renamed from: k */
    public final void mo48099k() {
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.pw1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    this.f54673a.zzc();
                } catch (RemoteException e10) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m910i("#007 Could not call remote method.", e10);
                }
            }
        });
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        m54867H0();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        m54867H0();
    }

    @Override // com.google.android.gms.internal.ads.kd0
    /* JADX INFO: renamed from: p */
    public final InterfaceC19475y2 mo51776p() throws RemoteException {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        if (!this.f55219d) {
            return this.f55217b;
        }
        int i10 = C21183m1.f102850b;
        C0195o.m904c("getVideoController: Instream ad should not be used after destroyed");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.kd0
    public final void zzc() throws RemoteException {
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        m54869e();
        as1 as1Var = this.f55218c;
        if (as1Var != null) {
            as1Var.mo46531a();
        }
        this.f55218c = null;
        this.f55216a = null;
        this.f55217b = null;
        this.f55219d = true;
    }
}
