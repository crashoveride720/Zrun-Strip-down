package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import p781zd.C21183m1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class mt1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final px1 f52841a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18466e f52842b;

    /* JADX INFO: renamed from: c */
    public g90 f52843c;

    /* JADX INFO: renamed from: d */
    public eb0 f52844d;

    /* JADX INFO: renamed from: e */
    public String f52845e;

    /* JADX INFO: renamed from: f */
    public Long f52846f;

    /* JADX INFO: renamed from: g */
    public WeakReference f52847g;

    public mt1(px1 px1Var, InterfaceC18466e interfaceC18466e) {
        this.f52841a = px1Var;
        this.f52842b = interfaceC18466e;
    }

    /* JADX INFO: renamed from: a */
    public final void m53131a(final g90 g90Var) {
        this.f52843c = g90Var;
        eb0 eb0Var = this.f52844d;
        if (eb0Var != null) {
            this.f52841a.m54463e("/unconfirmedClick", eb0Var);
        }
        eb0 eb0Var2 = new eb0() { // from class: com.google.android.gms.internal.ads.lt1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                mt1 mt1Var = this.f52192a;
                try {
                    mt1Var.f52846f = Long.valueOf(Long.parseLong((String) map.get("timestamp")));
                } catch (NumberFormatException unused) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m904c("Failed to call parse unconfirmedClickTimestamp.");
                }
                g90 g90Var2 = g90Var;
                mt1Var.f52845e = (String) map.get("id");
                String str = (String) map.get("asset_id");
                if (g90Var2 == null) {
                    int i11 = C21183m1.f102850b;
                    C0195o.m902a("Received unconfirmed click but UnconfirmedClickListener is null.");
                } else {
                    try {
                        g90Var2.mo49143s(str);
                    } catch (RemoteException e10) {
                        C0195o.m910i("#007 Could not call remote method.", e10);
                    }
                }
            }
        };
        this.f52844d = eb0Var2;
        this.f52841a.m54462d("/unconfirmedClick", eb0Var2);
    }

    /* JADX INFO: renamed from: b */
    public final g90 m53132b() {
        return this.f52843c;
    }

    /* JADX INFO: renamed from: c */
    public final void m53133c() {
        if (this.f52843c == null || this.f52846f == null) {
            return;
        }
        m53134d();
        try {
            this.f52843c.mo49142G0();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m53134d() {
        View view;
        this.f52845e = null;
        this.f52846f = null;
        WeakReference weakReference = this.f52847g;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        view.setClickable(false);
        view.setOnClickListener(null);
        this.f52847g = null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WeakReference weakReference = this.f52847g;
        if (weakReference == null || weakReference.get() != view) {
            return;
        }
        if (this.f52845e != null && this.f52846f != null) {
            HashMap map = new HashMap();
            map.put("id", this.f52845e);
            map.put("time_interval", String.valueOf(this.f52842b.mo89628b() - this.f52846f.longValue()));
            map.put("messageType", "onePointFiveClick");
            this.f52841a.m54464f("sendMessageToNativeJs", map);
        }
        m53134d();
    }
}
