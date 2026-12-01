package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class uq1 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f58041a;

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        yq1 yq1Var = (yq1) this.f58041a.get();
        if (yq1Var != null && "_ac".equals((String) map.get("eventName"))) {
            yq1Var.m58341s().mo45060B();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43361Ac)).booleanValue()) {
                yq1Var.m58342v().mo47612E();
                if (TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                    return;
                }
                yq1Var.m58342v().mo47621T();
            }
        }
    }
}
