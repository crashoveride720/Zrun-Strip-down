package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: loaded from: classes4.dex */
public final class v01 implements c33 {

    /* JADX INFO: renamed from: a */
    public final b01 f58265a;

    /* JADX INFO: renamed from: b */
    public Context f58266b;

    /* JADX INFO: renamed from: c */
    public String f58267c;

    /* JADX INFO: renamed from: d */
    public zzr f58268d;

    public /* synthetic */ v01(b01 b01Var, byte[] bArr) {
        this.f58265a = b01Var;
    }

    @Override // com.google.android.gms.internal.ads.c33
    /* JADX INFO: renamed from: F */
    public final /* bridge */ /* synthetic */ c33 mo47567F(String str) {
        str.getClass();
        this.f58267c = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.c33
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ c33 mo47568a(zzr zzrVar) {
        zzrVar.getClass();
        this.f58268d = zzrVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.c33
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ c33 mo47569b(Context context) {
        context.getClass();
        this.f58266b = context;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.c33
    /* JADX INFO: renamed from: k */
    public final d33 mo47570k() {
        ai5.m46274c(this.f58266b, Context.class);
        ai5.m46274c(this.f58267c, String.class);
        ai5.m46274c(this.f58268d, zzr.class);
        return new w01(this.f58265a, this.f58266b, this.f58267c, this.f58268d);
    }
}
