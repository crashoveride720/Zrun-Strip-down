package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: loaded from: classes4.dex */
public final class w01 implements d33 {

    /* JADX INFO: renamed from: a */
    public final b01 f58836a;

    /* JADX INFO: renamed from: b */
    public final bi5 f58837b;

    /* JADX INFO: renamed from: c */
    public final bi5 f58838c;

    /* JADX INFO: renamed from: d */
    public final bi5 f58839d;

    /* JADX INFO: renamed from: e */
    public final bi5 f58840e;

    /* JADX INFO: renamed from: f */
    public final bi5 f58841f;

    /* JADX INFO: renamed from: g */
    public final bi5 f58842g;

    /* JADX INFO: renamed from: h */
    public final bi5 f58843h;

    public w01(b01 b01Var, Context context, String str, zzr zzrVar) {
        this.f58836a = b01Var;
        sh5 sh5VarM56149a = th5.m56149a(context);
        this.f58837b = sh5VarM56149a;
        sh5 sh5VarM56149a2 = th5.m56149a(zzrVar);
        this.f58838c = sh5VarM56149a2;
        sh5 sh5VarM56149a3 = th5.m56149a(str);
        this.f58839d = sh5VarM56149a3;
        bi5 bi5Var = b01Var.f43274s;
        bi5 bi5VarM55122a = rh5.m55122a(wm2.m57483a(bi5Var));
        this.f58840e = bi5VarM55122a;
        bi5 bi5VarM55122a2 = rh5.m55122a(d43.m48053a(b01Var.f43169C1));
        this.f58841f = bi5VarM55122a2;
        bi5 bi5VarM55122a3 = rh5.m55122a(b33.m46810a(sh5VarM56149a, b01Var.f43229d, b01Var.f43245i0, bi5VarM55122a, bi5VarM55122a2, v53.m56844a()));
        this.f58842g = bi5VarM55122a3;
        this.f58843h = rh5.m55122a(en2.m48790a(sh5VarM56149a, sh5VarM56149a2, sh5VarM56149a3, bi5VarM55122a3, bi5VarM55122a, bi5VarM55122a2, b01Var.f43253l, b01Var.f43254l0, bi5Var));
    }

    @Override // com.google.android.gms.internal.ads.d33
    /* JADX INFO: renamed from: k */
    public final dn2 mo48036k() {
        return (dn2) this.f58843h.mo45900p();
    }
}
