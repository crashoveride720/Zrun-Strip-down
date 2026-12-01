package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.p055ar.C3119f0;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class w31 implements z21 {

    /* JADX INFO: renamed from: a */
    public final y43 f58896a;

    public w31(y43 y43Var) {
        this.f58896a = y43Var;
    }

    @Override // com.google.android.gms.internal.ads.z21
    /* JADX INFO: renamed from: a */
    public final void mo46014a(Map map) {
        String str = (String) map.get("render_in_browser");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f58896a.m58126a(Boolean.parseBoolean(str));
        } catch (Exception e10) {
            C3119f0.m13693a("Invalid render_in_browser state", e10);
        }
    }
}
