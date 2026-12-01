package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class y90 implements eb0 {
    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        JSONObject jSONObjectZzc;
        sv0 sv0Var = (sv0) obj;
        g70 g70VarMo54442p1 = sv0Var.mo54442p1();
        if (g70VarMo54442p1 == null || (jSONObjectZzc = g70VarMo54442p1.zzc()) == null) {
            sv0Var.mo54432j("nativeAdViewSignalsReady", new JSONObject());
        } else {
            sv0Var.mo54432j("nativeAdViewSignalsReady", jSONObjectZzc);
        }
    }
}
