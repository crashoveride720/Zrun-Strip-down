package com.google.android.gms.internal.ads;

import android.view.View;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ei3 implements bi3 {

    /* JADX INFO: renamed from: a */
    public final int[] f46963a = new int[2];

    @Override // com.google.android.gms.internal.ads.bi3
    /* JADX INFO: renamed from: a */
    public final JSONObject mo47004a(View view) {
        if (view == null) {
            return oi3.m53892b(0, 0, 0, 0);
        }
        int[] iArr = this.f46963a;
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(iArr);
        return oi3.m53892b(iArr[0], iArr[1], width, height);
    }

    @Override // com.google.android.gms.internal.ads.bi3
    /* JADX INFO: renamed from: b */
    public final void mo47005b(View view, JSONObject jSONObject, ai3 ai3Var, boolean z10, boolean z11) {
        throw null;
    }
}
