package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import java.util.concurrent.ExecutionException;
import p518og.InterfaceFutureC16850n;
import p658ue.BinderC19072b;
import p680vd.C19327a0;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class og2 implements kf2 {

    /* JADX INFO: renamed from: a */
    public final Context f53877a;

    /* JADX INFO: renamed from: b */
    public final b81 f53878b;

    /* JADX INFO: renamed from: c */
    public View f53879c;

    /* JADX INFO: renamed from: d */
    public vg0 f53880d;

    public og2(Context context, b81 b81Var) {
        this.f53877a = context;
        this.f53878b = b81Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo47031a(l53 l53Var, final z43 z43Var, final hf2 hf2Var) throws wi2, a63 {
        final View view;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44017m9)).booleanValue() && z43Var.f60754g0) {
            try {
                view = (View) BinderC19072b.m92463z0(this.f53880d.mo56129i());
                boolean zMo56128G0 = this.f53880d.mo56128G0();
                if (view == null) {
                    throw new a63(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                }
                if (zMo56128G0) {
                    try {
                        view = (View) jf4.m51327j(jf4.m51318a(null), new pe4() { // from class: com.google.android.gms.internal.ads.lg2
                            @Override // com.google.android.gms.internal.ads.pe4
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                                return this.f51974a.m53878c(view, z43Var, obj);
                            }
                        }, kq0.f51522f).get();
                    } catch (InterruptedException | ExecutionException e10) {
                        wz1.m57650a(e10);
                        return null;
                    }
                }
            } catch (RemoteException e11) {
                wz1.m57650a(e11);
                return null;
            }
        } else {
            view = this.f53879c;
        }
        w61 w61VarMo46870e = this.f53878b.mo46870e(new w91(l53Var, z43Var, hf2Var.f49242a), new c71(view, null, new d91() { // from class: com.google.android.gms.internal.ads.mg2
            @Override // com.google.android.gms.internal.ads.d91
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC19475y2 mo48119k() throws a63 {
                try {
                    return ((ji0) hf2Var.f49243b).mo50351H0();
                } catch (RemoteException e12) {
                    wz1.m57650a(e12);
                    return null;
                }
            }
        }, (a53) z43Var.f60781u.get(0)));
        w61VarMo46870e.mo50132j().m46347R0(view);
        ((ug2) hf2Var.f49244c).m56591b6(w61VarMo46870e.mo47428g());
        return w61VarMo46870e.mo50130h();
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: b */
    public final void mo47032b(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        try {
            ji0 ji0Var = (ji0) hf2Var.f49243b;
            ji0Var.mo50359o0(z43Var.f60740Z);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44017m9)).booleanValue() && z43Var.f60754g0) {
                String str = z43Var.f60735U;
                String string = z43Var.f60783v.toString();
                t53 t53Var = l53Var.f51865a.f49108a;
                ji0Var.mo50354M5(str, string, t53Var.f56827d, BinderC19072b.m92462n1(this.f53877a), new ng2(this, hf2Var, null), (sg0) hf2Var.f49244c, t53Var.f56829f);
                return;
            }
            String str2 = z43Var.f60735U;
            String string2 = z43Var.f60783v.toString();
            t53 t53Var2 = l53Var.f51865a.f49108a;
            ji0Var.mo50349D3(str2, string2, t53Var2.f56827d, BinderC19072b.m92462n1(this.f53877a), new ng2(this, hf2Var, null), (sg0) hf2Var.f49244c, t53Var2.f56829f);
        } catch (RemoteException e10) {
            wz1.m57650a(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m53878c(View view, z43 z43Var, Object obj) {
        return jf4.m51318a(r81.m55002a(this.f53877a, view, z43Var));
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m53879d(View view) {
        this.f53879c = view;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m53880e(vg0 vg0Var) {
        this.f53880d = vg0Var;
    }
}
