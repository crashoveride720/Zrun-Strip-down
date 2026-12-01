package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class cu2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Context f45540a;

    /* JADX INFO: renamed from: b */
    public final Intent f45541b;

    public cu2(Context context, Intent intent) {
        this.f45540a = context;
        this.f45541b = intent;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        C21183m1.m98902k("HsdpMigrationSignal.produce");
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43518Je)).booleanValue()) {
            return jf4.m51318a(new du2(null));
        }
        boolean z10 = false;
        try {
            if (this.f45541b.resolveActivity(this.f45540a.getPackageManager()) != null) {
                C21183m1.m98902k("HSDP intent is supported");
                z10 = true;
            }
        } catch (Exception e10) {
            C19070s.m92446l().m57511l(e10, "HsdpMigrationSignal.isHsdpMigrationSupported");
        }
        return jf4.m51318a(new du2(Boolean.valueOf(z10)));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 60;
    }
}
