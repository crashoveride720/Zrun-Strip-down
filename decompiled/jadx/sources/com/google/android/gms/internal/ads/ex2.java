package com.google.android.gms.internal.ads;

import android.os.Bundle;
import p680vd.C19327a0;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes4.dex */
public final class ex2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final int f47211a;

    /* JADX INFO: renamed from: b */
    public final int f47212b;

    public ex2(int i10, int i11) {
        this.f47211a = i10;
        this.f47212b = i11;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        int i10;
        int i11 = this.f47211a;
        Bundle bundle = (Bundle) obj;
        if (i11 == -1 || (i10 = this.f47212b) == -1) {
            return;
        }
        bundle.putInt("sessions_without_flags", i11);
        bundle.putInt("crashes_without_flags", i10);
        C19466x c19466x = C19466x.f97904g;
        if (C19327a0.m93451c().m58501c()) {
            bundle.putBoolean("did_reset", true);
        }
    }
}
