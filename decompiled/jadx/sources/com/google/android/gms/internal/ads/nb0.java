package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class nb0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final n32 f53234a;

    public nb0(n32 n32Var) {
        this.f53234a = n32Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        if (map == null || !map.containsKey("id") || TextUtils.isEmpty((CharSequence) map.get("id")) || !map.containsKey("event_type") || TextUtils.isEmpty((CharSequence) map.get("event_type"))) {
            C21183m1.m98902k("Ignoring onDeviceStorageEvent GMSG: missing required parameters.");
            return;
        }
        try {
            this.f53234a.m53257a(Long.parseLong((String) map.get("id")), Integer.parseInt((String) map.get("event_type")), C19070s.m92449o().mo89628b());
        } catch (NumberFormatException e10) {
            C21183m1.m98903l("Ignoring onDeviceStorageEvent GMSG: invalid number format for ID or eventType.", e10);
        }
    }
}
