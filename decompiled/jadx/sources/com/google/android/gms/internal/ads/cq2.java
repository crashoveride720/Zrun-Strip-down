package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class cq2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final Context f45446a;

    /* JADX INFO: renamed from: b */
    public final Bundle f45447b;

    /* JADX INFO: renamed from: c */
    public final String f45448c;

    /* JADX INFO: renamed from: d */
    public final String f45449d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21190o1 f45450e;

    /* JADX INFO: renamed from: f */
    public final String f45451f;

    /* JADX INFO: renamed from: g */
    public final ob1 f45452g;

    public cq2(Context context, Bundle bundle, String str, String str2, InterfaceC21190o1 interfaceC21190o1, String str3, ob1 ob1Var) {
        this.f45446a = context;
        this.f45447b = bundle;
        this.f45448c = str;
        this.f45449d = str2;
        this.f45450e = interfaceC21190o1;
        this.f45451f = str3;
        this.f45452g = ob1Var;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putBundle("quality_signals", this.f45447b);
        bundle.putString("seq_num", this.f45448c);
        InterfaceC21190o1 interfaceC21190o1 = this.f45450e;
        if (!interfaceC21190o1.mo98918R0()) {
            bundle.putString("session_id", this.f45449d);
        }
        bundle.putBoolean("client_purpose_one", !interfaceC21190o1.mo98918R0());
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43663S6)).booleanValue()) {
            try {
                C19070s.m92441g();
                bundle.putString("_app_id", C21148d2.m98817c0(this.f45446a));
            } catch (RemoteException | RuntimeException e10) {
                C19070s.m92446l().m57511l(e10, "AppStatsSignal_AppId");
            }
        }
        String str = this.f45451f;
        if (str != null) {
            Bundle bundle2 = new Bundle();
            ob1 ob1Var = this.f45452g;
            bundle2.putLong("dload", ob1Var.m53784c(str));
            bundle2.putInt("pcc", ob1Var.m53783b(str));
            bundle.putBundle("ad_unit_quality_signals", bundle2);
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44253zb)).booleanValue() || C19070s.m92446l().m57518s() <= 0) {
            return;
        }
        bundle.putInt("nrwv", C19070s.m92446l().m57518s());
    }
}
