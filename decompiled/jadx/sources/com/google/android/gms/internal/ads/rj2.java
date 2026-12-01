package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import com.zijun.voicelib.llm.LlmConfig;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p756yd.C20656y;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class rj2 implements yp1 {

    /* JADX INFO: renamed from: a */
    public final Context f55642a;

    /* JADX INFO: renamed from: b */
    public final bz1 f55643b;

    /* JADX INFO: renamed from: c */
    public final t53 f55644c;

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel f55645d;

    /* JADX INFO: renamed from: e */
    public final z43 f55646e;

    /* JADX INFO: renamed from: f */
    public final InterfaceFutureC16850n f55647f;

    /* JADX INFO: renamed from: g */
    public final sv0 f55648g;

    /* JADX INFO: renamed from: h */
    public final hb0 f55649h;

    /* JADX INFO: renamed from: i */
    public final boolean f55650i;

    /* JADX INFO: renamed from: j */
    public final ce2 f55651j;

    /* JADX INFO: renamed from: k */
    public final e22 f55652k;

    /* JADX INFO: renamed from: l */
    public final j22 f55653l;

    public rj2(Context context, bz1 bz1Var, t53 t53Var, VersionInfoParcel versionInfoParcel, z43 z43Var, InterfaceFutureC16850n interfaceFutureC16850n, sv0 sv0Var, hb0 hb0Var, boolean z10, ce2 ce2Var, e22 e22Var, j22 j22Var) {
        this.f55642a = context;
        this.f55643b = bz1Var;
        this.f55644c = t53Var;
        this.f55645d = versionInfoParcel;
        this.f55646e = z43Var;
        this.f55647f = interfaceFutureC16850n;
        this.f55648g = sv0Var;
        this.f55649h = hb0Var;
        this.f55650i = z10;
        this.f55651j = ce2Var;
        this.f55652k = e22Var;
        this.f55653l = j22Var;
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: a */
    public final void mo48267a(boolean z10, Context context, ef1 ef1Var) {
        boolean z11;
        fy1 fy1Var = (fy1) jf4.m51338u(this.f55647f);
        try {
            z43 z43Var = this.f55646e;
            final sv0 sv0VarM47411a = this.f55648g;
            if (sv0VarM47411a.mo54435k1()) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43454G1)).booleanValue()) {
                    sv0VarM47411a = this.f55643b.m47411a(this.f55644c.f56829f, null, null);
                    ac0.m46162b(sv0VarM47411a, fy1Var.mo48477k());
                    final fz1 fz1Var = new fz1();
                    fy1Var.mo48478l().m46734i(sv0VarM47411a, true, this.f55650i ? this.f55649h : null, this.f55652k);
                    sv0VarM47411a.mo54418b0().mo48907R(new rx0(fz1Var, sv0VarM47411a) { // from class: com.google.android.gms.internal.ads.qj2

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ sv0 f55026a;

                        {
                            this.f55026a = sv0VarM47411a;
                        }

                        @Override // com.google.android.gms.internal.ads.rx0
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ void mo46580a(boolean z12, int i10, String str, String str2) {
                            sv0 sv0Var = this.f55026a;
                            sv0Var.mo54422d();
                            sv0Var.mo54418b0().mo48903N0();
                        }
                    });
                    sv0VarM47411a.mo54418b0().mo48898L(new sx0() { // from class: com.google.android.gms.internal.ads.pj2
                        @Override // com.google.android.gms.internal.ads.sx0
                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ void mo50464k() {
                            sv0VarM47411a.mo54402D();
                        }
                    });
                    e53 e53Var = z43Var.f60777s;
                    sv0VarM47411a.mo54431i1(e53Var.f46768b, e53Var.f46767a, null);
                }
            }
            sv0 sv0Var = sv0VarM47411a;
            sv0Var.mo54407T0(true);
            boolean z12 = this.f55650i;
            boolean z13 = false;
            boolean zM50285c = z12 ? this.f55649h.m50285c(false) : false;
            C19070s.m92441g();
            boolean zM98834l = C21148d2.m98834l(this.f55642a);
            if (!z12) {
                z11 = z13;
            } else if (this.f55649h.m50286d()) {
                z13 = true;
                z11 = z13;
            } else {
                z11 = false;
                z13 = true;
            }
            float fM50287e = z13 ? this.f55649h.m50287e() : LlmConfig.TEMPERATURE_MIN;
            z43 z43Var2 = this.f55646e;
            zzl zzlVar = new zzl(zM50285c, zM98834l, z11, fM50287e, -1, z10, z43Var2.f60729O, z43Var2.f60730P);
            if (ef1Var != null) {
                ef1Var.m48721R0();
            }
            C19070s.m92440f();
            np1 np1VarMo48476j = fy1Var.mo48476j();
            int i10 = z43Var2.f60731Q;
            VersionInfoParcel versionInfoParcel = this.f55645d;
            String str = z43Var2.f60705B;
            e53 e53Var2 = z43Var2.f60777s;
            C20656y.m97256a(context, new AdOverlayInfoParcel(null, np1VarMo48476j, null, sv0Var, i10, versionInfoParcel, str, zzlVar, e53Var2.f46768b, e53Var2.f46767a, this.f55644c.f56830g, ef1Var, z43Var2.m58515b() ? this.f55651j : null, sv0Var.mo50855O0()), true, this.f55653l);
        } catch (iw0 e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m905d("", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.yp1
    /* JADX INFO: renamed from: p */
    public final z43 mo48268p() {
        return this.f55646e;
    }
}
