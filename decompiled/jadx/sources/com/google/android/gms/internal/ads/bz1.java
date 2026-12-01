package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import p657ud.C19052a;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class bz1 {

    /* JADX INFO: renamed from: a */
    public final Context f44808a;

    /* JADX INFO: renamed from: b */
    public final C9017gs f44809b;

    /* JADX INFO: renamed from: c */
    public final j50 f44810c;

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel f44811d;

    /* JADX INFO: renamed from: e */
    public final C19052a f44812e;

    /* JADX INFO: renamed from: f */
    public final C9396qz f44813f;

    /* JADX INFO: renamed from: g */
    public final vh1 f44814g;

    /* JADX INFO: renamed from: h */
    public final ce2 f44815h;

    /* JADX INFO: renamed from: i */
    public final x53 f44816i;

    /* JADX INFO: renamed from: j */
    public final j22 f44817j;

    /* JADX INFO: renamed from: k */
    public final ux0 f44818k;

    public bz1(jw0 jw0Var, Context context, C9017gs c9017gs, j50 j50Var, VersionInfoParcel versionInfoParcel, C19052a c19052a, C9396qz c9396qz, vh1 vh1Var, ce2 ce2Var, x53 x53Var, j22 j22Var, ux0 ux0Var) {
        this.f44808a = context;
        this.f44809b = c9017gs;
        this.f44810c = j50Var;
        this.f44811d = versionInfoParcel;
        this.f44812e = c19052a;
        this.f44813f = c9396qz;
        this.f44814g = vh1Var;
        this.f44815h = ce2Var;
        this.f44816i = x53Var;
        this.f44817j = j22Var;
        this.f44818k = ux0Var;
    }

    /* JADX INFO: renamed from: a */
    public final sv0 m47411a(zzr zzrVar, z43 z43Var, c53 c53Var) throws iw0 {
        gy0 gy0VarM50091a = gy0.m50091a(zzrVar);
        String str = zzrVar.zza;
        qy1 qy1Var = new qy1(this);
        C9017gs c9017gs = this.f44809b;
        ce2 ce2Var = this.f44815h;
        sv0 sv0VarM51503a = jw0.m51503a(this.f44808a, gy0VarM50091a, str, false, false, c9017gs, this.f44810c, this.f44811d, null, qy1Var, this.f44812e, this.f44813f, z43Var, c53Var, ce2Var, this.f44816i, this.f44817j);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43881eg)).booleanValue()) {
            this.f44818k.m56795a(sv0VarM51503a.mo54453x());
        }
        return sv0VarM51503a;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vh1 m47412b() {
        return this.f44814g;
    }
}
