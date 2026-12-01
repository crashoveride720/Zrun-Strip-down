package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class l24 implements t14 {

    /* JADX INFO: renamed from: a */
    public final List f51788a = new ArrayList();

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: a */
    public final void mo49039a(Map map) {
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: b */
    public final void mo49040b(Map map) {
    }

    @Override // com.google.android.gms.internal.ads.t14
    /* JADX INFO: renamed from: c */
    public final synchronized void mo49041c(Map map, Context context, View view) {
        List list = this.f51788a;
        map.put("vst", new ArrayList(list));
        list.clear();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m52128d(List list) {
        List list2 = this.f51788a;
        list2.clear();
        list2.addAll(list);
    }
}
