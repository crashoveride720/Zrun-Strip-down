package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzx;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class op2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final zzx f54005a;

    /* JADX INFO: renamed from: b */
    public final boolean f54006b;

    public op2(zzx zzxVar, boolean z10) {
        this.f54005a = zzxVar;
        this.f54006b = z10;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43476H6)).booleanValue()) {
            bundle.putBoolean("app_switched", this.f54006b);
        }
        zzx zzxVar = this.f54005a;
        if (zzxVar != null) {
            int i10 = zzxVar.zza;
            if (i10 == 1) {
                bundle.putString("avo", "p");
            } else if (i10 == 2) {
                bundle.putString("avo", "l");
            }
        }
    }
}
