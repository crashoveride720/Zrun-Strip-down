package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class r01 implements d42 {

    /* JADX INFO: renamed from: a */
    public final Context f55277a;

    /* JADX INFO: renamed from: b */
    public final hc0 f55278b;

    /* JADX INFO: renamed from: c */
    public final b01 f55279c;

    /* JADX INFO: renamed from: d */
    public final r01 f55280d = this;

    /* JADX INFO: renamed from: e */
    public final bi5 f55281e;

    /* JADX INFO: renamed from: f */
    public final bi5 f55282f;

    /* JADX INFO: renamed from: g */
    public final bi5 f55283g;

    /* JADX INFO: renamed from: h */
    public final bi5 f55284h;

    public r01(b01 b01Var, Context context, hc0 hc0Var) {
        this.f55279c = b01Var;
        this.f55277a = context;
        this.f55278b = hc0Var;
        sh5 sh5VarM56149a = th5.m56149a(this);
        this.f55281e = sh5VarM56149a;
        sh5 sh5VarM56149a2 = th5.m56149a(hc0Var);
        this.f55282f = sh5VarM56149a2;
        z32 z32VarM58507b = z32.m58507b(sh5VarM56149a2);
        this.f55283g = z32VarM58507b;
        this.f55284h = rh5.m55122a(b42.m46818a(sh5VarM56149a, z32VarM58507b));
    }

    /* JADX INFO: renamed from: a */
    public final y32 m54907a() {
        return z32.m58508c(this.f55278b);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context m54908b() {
        return this.f55277a;
    }

    @Override // com.google.android.gms.internal.ads.d42
    /* JADX INFO: renamed from: p */
    public final a42 mo48052p() {
        return (a42) this.f55284h.mo45900p();
    }

    @Override // com.google.android.gms.internal.ads.d42
    public final v32 zzc() {
        return new o01(this.f55279c, this.f55280d, null);
    }
}
