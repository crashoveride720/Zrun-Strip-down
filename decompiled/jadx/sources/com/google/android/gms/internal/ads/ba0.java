package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ba0 implements eb0 {
    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        sv0 sv0Var = (sv0) obj;
        if (TextUtils.isEmpty((CharSequence) map.get("appId"))) {
            C21183m1.m98902k("Missing App Id, cannot show LMD Overlay without it");
            return;
        }
        n44 n44VarM53729m = o44.m53729m();
        n44VarM53729m.mo52133b((String) map.get("appId"));
        n44VarM53729m.mo52139h(sv0Var.getWidth());
        n44VarM53729m.mo52132a(sv0Var.mo54455y().getWindowToken());
        if (map.containsKey("gravityX") && map.containsKey("gravityY")) {
            n44VarM53729m.mo52134c(Integer.parseInt((String) map.get("gravityX")) | Integer.parseInt((String) map.get("gravityY")));
        } else {
            n44VarM53729m.mo52134c(81);
        }
        if (map.containsKey("verticalMargin")) {
            n44VarM53729m.mo52135d(Float.parseFloat((String) map.get("verticalMargin")));
        } else {
            n44VarM53729m.mo52135d(0.02f);
        }
        if (map.containsKey("enifd")) {
            n44VarM53729m.mo52140i((String) map.get("enifd"));
        }
        try {
            C19070s.m92458x().m97224c(sv0Var, n44VarM53729m.mo52141j());
        } catch (NullPointerException e10) {
            C19070s.m92446l().m57511l(e10, "DefaultGmsgHandlers.ShowLMDOverlay");
            C21183m1.m98902k("Missing parameters for LMD Overlay show request");
        }
    }
}
