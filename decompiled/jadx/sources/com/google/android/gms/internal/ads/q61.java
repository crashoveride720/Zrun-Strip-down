package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.os.Build;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C8690k;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.InterfaceC19415o2;
import p680vd.InterfaceC19449u0;
import p680vd.InterfaceC19457v2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class q61 extends AbstractBinderC9170ky {

    /* JADX INFO: renamed from: a */
    public final p61 f54833a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19449u0 f54834b;

    /* JADX INFO: renamed from: c */
    public final u03 f54835c;

    /* JADX INFO: renamed from: d */
    public boolean f54836d;

    /* JADX INFO: renamed from: e */
    public final j22 f54837e;

    public q61(p61 p61Var, InterfaceC19449u0 interfaceC19449u0, u03 u03Var, j22 j22Var) {
        this.f54833a = p61Var;
        this.f54834b = interfaceC19449u0;
        this.f54835c = u03Var;
        this.f54837e = j22Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44225y1)).booleanValue() && Build.VERSION.SDK_INT >= 35) {
            this.f54836d = true;
        } else {
            this.f54836d = ((Boolean) C19327a0.m93451c().m58502d(b40.f44243z1)).booleanValue();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9208ly
    /* JADX INFO: renamed from: C3 */
    public final void mo51532C3(InterfaceC19071a interfaceC19071a, InterfaceC9469sy interfaceC9469sy) {
        try {
            this.f54835c.m56391j(interfaceC9469sy);
            this.f54833a.m54121l((Activity) BinderC19072b.m92463z0(interfaceC19071a), interfaceC9469sy, this.f54836d);
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9208ly
    /* JADX INFO: renamed from: I0 */
    public final String mo52532I0() {
        try {
            return this.f54834b.mo47518Q0();
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m910i("#007 Could not call remote method.", e10);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9208ly
    /* JADX INFO: renamed from: J0 */
    public final long mo52533J0() {
        p61 p61Var = this.f54833a;
        if (p61Var == null || p61Var.m49147e() == null) {
            return 0L;
        }
        return p61Var.m49147e().m51777a();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9208ly
    /* JADX INFO: renamed from: K3 */
    public final void mo52534K3(InterfaceC19415o2 interfaceC19415o2) {
        C8690k.m45793e("setOnPaidEventListener must be called on the main UI thread.");
        if (this.f54835c != null) {
            try {
                if (!interfaceC19415o2.mo93556G0()) {
                    this.f54837e.m51084b();
                }
            } catch (RemoteException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m903b("Error in making CSI ping for reporting paid event callback", e10);
            }
            this.f54835c.m56393n(interfaceC19415o2);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9208ly
    /* JADX INFO: renamed from: T0 */
    public final void mo52535T0(boolean z10) {
        this.f54836d = z10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9208ly
    /* JADX INFO: renamed from: e */
    public final InterfaceC19457v2 mo51533e() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43715V7)).booleanValue()) {
            return this.f54833a.m49146d();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9208ly
    /* JADX INFO: renamed from: i */
    public final InterfaceC19449u0 mo52536i() {
        return this.f54834b;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9208ly
    /* JADX INFO: renamed from: w0 */
    public final void mo52537w0(long j10) {
        p61 p61Var = this.f54833a;
        if (p61Var == null || p61Var.m49147e() == null) {
            return;
        }
        p61Var.m49147e().m51778b(j10);
    }
}
