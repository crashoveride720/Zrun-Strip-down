package com.baidu.platform.comapi.walknavi.p199k.p201e;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.k.e.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7762a {
    /* JADX INFO: renamed from: a */
    public static Bundle m41666a(Bundle bundle, int i10, int i11, int i12) {
        bundle.putInt("updatetype", i10);
        if (i10 == 1) {
            return m41665a(bundle, i11, i12);
        }
        if (i10 == 2) {
            return m41667b(bundle, i11, i12);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static Bundle m41667b(Bundle bundle, int i10, int i11) {
        bundle.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist, i10);
        bundle.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime, i11);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    private static Bundle m41665a(Bundle bundle, int i10, int i11) {
        return bundle;
    }
}
