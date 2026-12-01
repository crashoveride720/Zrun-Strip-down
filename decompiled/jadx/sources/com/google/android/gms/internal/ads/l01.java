package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: loaded from: classes4.dex */
public final class l01 implements m13 {

    /* JADX INFO: renamed from: a */
    public final Context f51759a;

    /* JADX INFO: renamed from: b */
    public final zzr f51760b;

    /* JADX INFO: renamed from: c */
    public final String f51761c;

    /* JADX INFO: renamed from: d */
    public final b01 f51762d;

    /* JADX INFO: renamed from: e */
    public final bi5 f51763e;

    /* JADX INFO: renamed from: f */
    public final bi5 f51764f;

    /* JADX INFO: renamed from: g */
    public final bi5 f51765g;

    /* JADX INFO: renamed from: h */
    public final bi5 f51766h;

    /* JADX INFO: renamed from: i */
    public final bi5 f51767i;

    /* JADX INFO: renamed from: j */
    public final bi5 f51768j;

    public l01(b01 b01Var, Context context, String str, zzr zzrVar) {
        this.f51762d = b01Var;
        this.f51759a = context;
        this.f51760b = zzrVar;
        this.f51761c = str;
        sh5 sh5VarM56149a = th5.m56149a(context);
        this.f51763e = sh5VarM56149a;
        sh5 sh5VarM56149a2 = th5.m56149a(zzrVar);
        this.f51764f = sh5VarM56149a2;
        bi5 bi5VarM55122a = rh5.m55122a(wm2.m57483a(b01Var.f43274s));
        this.f51765g = bi5VarM55122a;
        bi5 bi5VarM55122a2 = rh5.m55122a(bn2.m47162a());
        this.f51766h = bi5VarM55122a2;
        bi5 bi5VarM55122a3 = rh5.m55122a(ek1.m48753a());
        this.f51767i = bi5VarM55122a3;
        this.f51768j = rh5.m55122a(k13.m51586a(sh5VarM56149a, b01Var.f43229d, sh5VarM56149a2, b01Var.f43245i0, bi5VarM55122a, bi5VarM55122a2, v53.m56844a(), bi5VarM55122a3));
    }

    @Override // com.google.android.gms.internal.ads.m13
    /* JADX INFO: renamed from: k */
    public final yl2 mo52110k() {
        j13 j13Var = (j13) this.f51768j.mo45900p();
        vm2 vm2Var = (vm2) this.f51765g.mo45900p();
        b01 b01Var = this.f51762d;
        bi5 bi5Var = b01Var.f43274s;
        return new yl2(this.f51759a, this.f51760b, this.f51761c, j13Var, vm2Var, lz0.m52553c(b01Var.m46764J()), (j22) bi5Var.mo45900p());
    }
}
