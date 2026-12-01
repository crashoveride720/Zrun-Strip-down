package com.baidu.navisdk.module.asr.busi;

import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.model.datastruct.C4904j;
import com.baidu.navisdk.module.base.C4984b;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4969c {
    /* JADX INFO: renamed from: a */
    public static int m22764a() {
        GeoPoint geoPointM22015e = C4864a.m22006g().m22015e();
        C4904j c4904jM26017a = geoPointM22015e != null ? C5412c.m26017a(geoPointM22015e, 0) : null;
        return c4904jM26017a == null ? C4984b.m22813a() : c4904jM26017a.f23350d;
    }

    /* JADX INFO: renamed from: a */
    public static int m22765a(float f10) {
        return (int) ((f10 * JarUtils.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
