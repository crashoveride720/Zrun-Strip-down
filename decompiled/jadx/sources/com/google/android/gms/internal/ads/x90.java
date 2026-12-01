package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import java.util.HashMap;
import java.util.Map;
import p657ud.C19070s;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class x90 implements eb0 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        sv0 sv0Var = (sv0) obj;
        WindowManager windowManager = (WindowManager) sv0Var.getContext().getSystemService("window");
        C19070s.m92441g();
        DisplayMetrics displayMetricsM98825g0 = C21148d2.m98825g0(windowManager);
        int i10 = displayMetricsM98825g0.widthPixels;
        int i11 = displayMetricsM98825g0.heightPixels;
        int[] iArr = new int[2];
        HashMap map2 = new HashMap();
        ((View) sv0Var).getLocationInWindow(iArr);
        map2.put("xInPixels", Integer.valueOf(iArr[0]));
        map2.put("yInPixels", Integer.valueOf(iArr[1]));
        map2.put("windowWidthInPixels", Integer.valueOf(i10));
        map2.put("windowHeightInPixels", Integer.valueOf(i11));
        sv0Var.mo54430i("locationReady", map2);
        int i12 = C21183m1.f102850b;
        C0195o.m907f("GET LOCATION COMPILED");
    }
}
