package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class z90 implements eb0 {
    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        JSONObject jSONObjectMo48353j;
        sv0 sv0Var = (sv0) obj;
        g70 g70VarMo54442p1 = sv0Var.mo54442p1();
        if (g70VarMo54442p1 == null || (jSONObjectMo48353j = g70VarMo54442p1.mo48353j()) == null) {
            sv0Var.mo54432j("nativeClickMetaReady", new JSONObject());
        } else {
            sv0Var.mo54432j("nativeClickMetaReady", jSONObjectMo48353j);
        }
    }
}
