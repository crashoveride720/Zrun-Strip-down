package com.google.android.gms.internal.ads;

import ae.C0202v;
import android.text.TextUtils;
import com.umeng.analytics.pro.C11807bt;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class xq1 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f59842a;

    /* JADX INFO: renamed from: b */
    public final nd3 f59843b;

    /* JADX INFO: renamed from: c */
    public final C0202v f59844c;

    /* JADX INFO: renamed from: d */
    public final hb3 f59845d;

    public /* synthetic */ xq1(yq1 yq1Var, nd3 nd3Var, C0202v c0202v, hb3 hb3Var, byte[] bArr) {
        this.f59842a = new WeakReference(yq1Var);
        this.f59843b = nd3Var;
        this.f59844c = c0202v;
        this.f59845d = hb3Var;
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final void mo46122a(Object obj, Map map) {
        yq1 yq1Var = (yq1) this.f59842a.get();
        String str = (String) map.get(C11807bt.f67030aN);
        if (yq1Var == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f59843b.m53395b(str, this.f59844c, this.f59845d, yq1Var.m58343w());
    }
}
