package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import com.zijun.voicelib.llm.LlmConfig;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p756yd.C20656y;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class rf2 implements yp1 {

    /* JADX INFO: renamed from: a */
    public final VersionInfoParcel f55587a;

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n f55588b;

    /* JADX INFO: renamed from: c */
    public final z43 f55589c;

    /* JADX INFO: renamed from: d */
    public final sv0 f55590d;

    /* JADX INFO: renamed from: e */
    public final t53 f55591e;

    /* JADX INFO: renamed from: f */
    public final hb0 f55592f;

    /* JADX INFO: renamed from: g */
    public final boolean f55593g;

    /* JADX INFO: renamed from: h */
    public final ce2 f55594h;

    /* JADX INFO: renamed from: i */
    public final j22 f55595i;

    public rf2(VersionInfoParcel versionInfoParcel, InterfaceFutureC16850n interfaceFutureC16850n, z43 z43Var, sv0 sv0Var, t53 t53Var, boolean z10, hb0 hb0Var, ce2 ce2Var, j22 j22Var) {
        this.f55587a = versionInfoParcel;
        this.f55588b = interfaceFutureC16850n;
        this.f55589c = z43Var;
        this.f55590d = sv0Var;
        this.f55591e = t53Var;
        this.f55593g = z10;
        this.f55592f = hb0Var;
        this.f55594h = ce2Var;
        this.f55595i = j22Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: a */
    public final void mo48267a(boolean z10, Context context, ef1 ef1Var) {
        boolean z11;
        g61 g61Var = (g61) jf4.m51338u(this.f55588b);
        sv0 sv0Var = this.f55590d;
        sv0Var.mo54407T0(true);
        boolean z12 = this.f55593g;
        boolean zM50285c = z12 ? this.f55592f.m50285c(true) : true;
        boolean z13 = false;
        if (!z12) {
            z11 = z13;
        } else if (this.f55592f.m50286d()) {
            z13 = true;
            z11 = z13;
        } else {
            z11 = false;
            z13 = true;
        }
        float fM50287e = z13 ? this.f55592f.m50287e() : LlmConfig.TEMPERATURE_MIN;
        z43 z43Var = this.f55589c;
        zzl zzlVar = new zzl(zM50285c, true, z11, fM50287e, -1, z10, z43Var.f60729O, false);
        if (ef1Var != null) {
            ef1Var.m48721R0();
        }
        C19070s.m92440f();
        np1 np1VarMo47431j = g61Var.mo47431j();
        int i10 = z43Var.f60731Q;
        if (i10 == -1) {
            zzx zzxVar = this.f55591e.f56834k;
            if (zzxVar == null) {
                int i11 = C21183m1.f102850b;
                C0195o.m902a("Error setting app open orientation; no targeting orientation available.");
            } else {
                int i12 = zzxVar.zza;
                if (i12 == 1) {
                    i10 = 7;
                } else if (i12 == 2) {
                    i10 = 6;
                } else {
                    int i13 = C21183m1.f102850b;
                    C0195o.m902a("Error setting app open orientation; no targeting orientation available.");
                }
            }
        }
        VersionInfoParcel versionInfoParcel = this.f55587a;
        String str = z43Var.f60705B;
        e53 e53Var = z43Var.f60777s;
        C20656y.m97256a(context, new AdOverlayInfoParcel(null, np1VarMo47431j, null, sv0Var, i10, versionInfoParcel, str, zzlVar, e53Var.f46768b, e53Var.f46767a, this.f55591e.f56830g, ef1Var, z43Var.m58515b() ? this.f55594h : null, sv0Var.mo50855O0()), true, this.f55595i);
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: p */
    public final z43 mo48268p() {
        return this.f55589c;
    }
}
