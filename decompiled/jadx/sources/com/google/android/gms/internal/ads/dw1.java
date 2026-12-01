package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class dw1 {

    /* JADX INFO: renamed from: a */
    public final Executor f46233a;

    /* JADX INFO: renamed from: b */
    public final z51 f46234b;

    /* JADX INFO: renamed from: c */
    public final an1 f46235c;

    /* JADX INFO: renamed from: d */
    public final r41 f46236d;

    /* JADX INFO: renamed from: e */
    public final kd1 f46237e;

    public dw1(Executor executor, z51 z51Var, an1 an1Var, r41 r41Var, kd1 kd1Var) {
        this.f46233a = executor;
        this.f46235c = an1Var;
        this.f46234b = z51Var;
        this.f46236d = r41Var;
        this.f46237e = kd1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m48403a(final sv0 sv0Var) {
        if (sv0Var == null) {
            return;
        }
        an1 an1Var = this.f46235c;
        an1Var.m46347R0(sv0Var.mo54455y());
        InterfaceC9356pw interfaceC9356pw = new InterfaceC9356pw() { // from class: com.google.android.gms.internal.ads.cw1
            @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
            /* JADX INFO: renamed from: V */
            public final /* synthetic */ void mo46348V(C9318ow c9318ow) {
                Rect rect = c9318ow.f54086d;
                sv0Var.mo54418b0().mo48884C(rect.left, rect.top, false);
            }
        };
        Executor executor = this.f46233a;
        an1Var.m56994E0(interfaceC9356pw, executor);
        an1Var.m56994E0(new InterfaceC9356pw() { // from class: com.google.android.gms.internal.ads.zv1
            @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
            /* JADX INFO: renamed from: V */
            public final /* synthetic */ void mo46348V(C9318ow c9318ow) {
                HashMap map = new HashMap();
                map.put("isVisible", true != c9318ow.f54092j ? "0" : "1");
                sv0Var.mo54430i("onAdVisibilityChanged", map);
            }
        }, executor);
        z51 z51Var = this.f46234b;
        an1Var.m56994E0(z51Var, executor);
        z51Var.m58519a(sv0Var);
        tx0 tx0VarMo54418b0 = sv0Var.mo54418b0();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43702Ub)).booleanValue() && tx0VarMo54418b0 != null) {
            r41 r41Var = this.f46236d;
            tx0VarMo54418b0.mo48911W(r41Var);
            tx0VarMo54418b0.mo48912Y(r41Var, null, null);
        }
        sv0Var.mo54429h1("/trackActiveViewUnit", new eb0() { // from class: com.google.android.gms.internal.ads.aw1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                this.f43082a.m48404b((sv0) obj, map);
            }
        });
        sv0Var.mo54429h1("/untrackActiveViewUnit", new eb0() { // from class: com.google.android.gms.internal.ads.bw1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                this.f44755a.m48405c((sv0) obj, map);
            }
        });
        sv0Var.mo54418b0().mo48926m(this.f46237e);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m48404b(sv0 sv0Var, Map map) {
        this.f46234b.m58521g();
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m48405c(sv0 sv0Var, Map map) {
        this.f46234b.m58520e();
    }
}
