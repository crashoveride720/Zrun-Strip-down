package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.umeng.ccg.C11902a;
import java.util.concurrent.Executor;
import p501o.C16619d;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class sg2 implements ef2 {

    /* JADX INFO: renamed from: a */
    public final Context f56431a;

    /* JADX INFO: renamed from: b */
    public final qp1 f56432b;

    /* JADX INFO: renamed from: c */
    public final Executor f56433c;

    /* JADX INFO: renamed from: d */
    public final y43 f56434d;

    /* JADX INFO: renamed from: e */
    public final j22 f56435e;

    public sg2(Context context, Executor executor, qp1 qp1Var, y43 y43Var, j22 j22Var) {
        this.f56431a = context;
        this.f56432b = qp1Var;
        this.f56433c = executor;
        this.f56434d = y43Var;
        this.f56435e = j22Var;
    }

    /* JADX INFO: renamed from: e */
    public static String m55659e(z43 z43Var) {
        try {
            return z43Var.f60783v.getString("tab_url");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46986a(final l53 l53Var, final z43 z43Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43934hf)).booleanValue()) {
            i22 i22VarM51083a = this.f56435e.m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, "cstm_tbs_rndr");
            i22VarM51083a.m50571d();
        }
        String strM55659e = m55659e(z43Var);
        final Uri uri = strM55659e != null ? Uri.parse(strM55659e) : null;
        final c53 c53Var = l53Var.f51866b.f51171b;
        return jf4.m51327j(jf4.m51318a(null), new pe4() { // from class: com.google.android.gms.internal.ads.rg2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f55613a.m55660c(uri, l53Var, z43Var, c53Var, obj);
            }
        }, this.f56433c);
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: b */
    public final boolean mo46987b(l53 l53Var, z43 z43Var) {
        Context context = this.f56431a;
        return (context instanceof Activity) && d50.m48062a(context) && !TextUtils.isEmpty(m55659e(z43Var));
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m55660c(Uri uri, l53 l53Var, z43 z43Var, c53 c53Var, Object obj) {
        try {
            C16619d c16619dM83286a = new C16619d.d().m83286a();
            c16619dM83286a.f86409a.setData(uri);
            zzc zzcVar = new zzc(c16619dM83286a.f86409a, null);
            qq0 qq0Var = new qq0();
            jo1 jo1VarMo54782d = this.f56432b.mo54782d(new w91(l53Var, z43Var, null), new mo1(new qg2(this, qq0Var, z43Var), null));
            qq0Var.m54791c(new AdOverlayInfoParcel(zzcVar, null, jo1VarMo54782d.mo51444i(), null, new VersionInfoParcel(0, 0, false), null, null, c53Var.f45117b));
            this.f56434d.m58129d();
            return jf4.m51318a(jo1VarMo54782d.mo51443h());
        } catch (Throwable th2) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error in CustomTabsAdRenderer", th2);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ j22 m55661d() {
        return this.f56435e;
    }
}
