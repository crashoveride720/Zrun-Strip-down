package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import com.zijun.voicelib.llm.LlmConfig;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p756yd.C20656y;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class zg2 implements yp1 {

    /* JADX INFO: renamed from: a */
    public final Context f61069a;

    /* JADX INFO: renamed from: b */
    public final VersionInfoParcel f61070b;

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n f61071c;

    /* JADX INFO: renamed from: d */
    public final z43 f61072d;

    /* JADX INFO: renamed from: e */
    public final sv0 f61073e;

    /* JADX INFO: renamed from: f */
    public final t53 f61074f;

    /* JADX INFO: renamed from: g */
    public final hb0 f61075g;

    /* JADX INFO: renamed from: h */
    public final boolean f61076h;

    /* JADX INFO: renamed from: i */
    public final ce2 f61077i;

    /* JADX INFO: renamed from: j */
    public final j22 f61078j;

    public zg2(Context context, VersionInfoParcel versionInfoParcel, InterfaceFutureC16850n interfaceFutureC16850n, z43 z43Var, sv0 sv0Var, t53 t53Var, boolean z10, hb0 hb0Var, ce2 ce2Var, j22 j22Var) {
        this.f61069a = context;
        this.f61070b = versionInfoParcel;
        this.f61071c = interfaceFutureC16850n;
        this.f61072d = z43Var;
        this.f61073e = sv0Var;
        this.f61074f = t53Var;
        this.f61075g = hb0Var;
        this.f61076h = z10;
        this.f61077i = ce2Var;
        this.f61078j = j22Var;
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: a */
    public final void mo48267a(boolean z10, Context context, ef1 ef1Var) {
        boolean z11;
        jo1 jo1Var = (jo1) jf4.m51338u(this.f61071c);
        sv0 sv0Var = this.f61073e;
        sv0Var.mo54407T0(true);
        boolean z12 = this.f61076h;
        boolean z13 = false;
        boolean zM50285c = z12 ? this.f61075g.m50285c(false) : false;
        C19070s.m92441g();
        boolean zM98834l = C21148d2.m98834l(this.f61069a);
        if (!z12) {
            z11 = z13;
        } else if (this.f61075g.m50286d()) {
            z13 = true;
            z11 = z13;
        } else {
            z11 = false;
            z13 = true;
        }
        float fM50287e = z13 ? this.f61075g.m50287e() : LlmConfig.TEMPERATURE_MIN;
        z43 z43Var = this.f61072d;
        zzl zzlVar = new zzl(zM50285c, zM98834l, z11, fM50287e, -1, z10, z43Var.f60729O, false);
        if (ef1Var != null) {
            ef1Var.m48721R0();
        }
        C19070s.m92440f();
        np1 np1VarMo51445j = jo1Var.mo51445j();
        int i10 = z43Var.f60731Q;
        VersionInfoParcel versionInfoParcel = this.f61070b;
        String str = z43Var.f60705B;
        e53 e53Var = z43Var.f60777s;
        C20656y.m97256a(context, new AdOverlayInfoParcel(null, np1VarMo51445j, null, sv0Var, i10, versionInfoParcel, str, zzlVar, e53Var.f46768b, e53Var.f46767a, this.f61074f.f56830g, ef1Var, z43Var.m58515b() ? this.f61077i : null, sv0Var.mo50855O0()), true, this.f61078j);
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: p */
    public final z43 mo48268p() {
        return this.f61072d;
    }
}
