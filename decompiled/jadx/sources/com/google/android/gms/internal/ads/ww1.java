package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ww1 implements g70 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f59397a = "_videoMediaView";

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xw1 f59398b;

    public ww1(xw1 xw1Var, String str) {
        Objects.requireNonNull(xw1Var);
        this.f59398b = xw1Var;
    }

    @Override // com.google.android.gms.internal.ads.g70
    /* JADX INFO: renamed from: a */
    public final void mo48352a(MotionEvent motionEvent) {
    }

    @Override // com.google.android.gms.internal.ads.g70
    /* JADX INFO: renamed from: j */
    public final JSONObject mo48353j() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.g70
    /* JADX INFO: renamed from: k */
    public final void mo48354k() {
        xw1 xw1Var = this.f59398b;
        if (xw1Var.m58012b6() != null) {
            xw1Var.m58012b6().m46515K(this.f59397a);
        }
    }

    @Override // com.google.android.gms.internal.ads.g70
    public final JSONObject zzc() {
        return null;
    }
}
