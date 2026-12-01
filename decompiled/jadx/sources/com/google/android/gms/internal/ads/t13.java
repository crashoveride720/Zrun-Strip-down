package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzx;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class t13 implements d83 {

    /* JADX INFO: renamed from: a */
    public final n23 f56737a;

    /* JADX INFO: renamed from: b */
    public final p23 f56738b;

    /* JADX INFO: renamed from: c */
    public final zzm f56739c;

    /* JADX INFO: renamed from: d */
    public final String f56740d;

    /* JADX INFO: renamed from: e */
    public final Executor f56741e;

    /* JADX INFO: renamed from: f */
    public final zzx f56742f;

    /* JADX INFO: renamed from: g */
    public final t73 f56743g;

    public t13(n23 n23Var, p23 p23Var, zzm zzmVar, String str, Executor executor, zzx zzxVar, t73 t73Var) {
        this.f56737a = n23Var;
        this.f56738b = p23Var;
        this.f56739c = zzmVar;
        this.f56740d = str;
        this.f56741e = executor;
        this.f56742f = zzxVar;
        this.f56743g = t73Var;
    }

    @Override // com.google.android.gms.internal.ads.d83
    /* JADX INFO: renamed from: k */
    public final Executor mo48109k() {
        return this.f56741e;
    }

    @Override // com.google.android.gms.internal.ads.d83
    /* JADX INFO: renamed from: p */
    public final t73 mo48110p() {
        return this.f56743g;
    }
}
