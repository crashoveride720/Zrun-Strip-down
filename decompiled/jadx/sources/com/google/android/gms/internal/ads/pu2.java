package com.google.android.gms.internal.ads;

import android.os.Bundle;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class pu2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final y43 f54658a;

    public pu2(y43 y43Var) {
        this.f54658a = y43Var;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        y43 y43Var = this.f54658a;
        if (y43Var != null) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43619Pd)).booleanValue()) {
                return;
            }
            bundle.putBoolean("render_in_browser", y43Var.m58127b());
            bundle.putBoolean("disable_ml", y43Var.m58128c());
        }
    }
}
