package com.baidu.platform.comapi.wnplatform.model;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.model.h */
/* JADX INFO: loaded from: classes3.dex */
class C7840h {

    /* JADX INFO: renamed from: a */
    private final Bundle f38202a;

    /* JADX INFO: renamed from: b */
    private final List<LatLng> f38203b = new ArrayList();

    public C7840h(Bundle bundle) {
        this.f38202a = bundle;
    }

    /* JADX INFO: renamed from: a */
    public List<LatLng> m42229a() {
        double[] doubleArray;
        double[] doubleArray2;
        if (this.f38203b.isEmpty() && (doubleArray = this.f38202a.getDoubleArray("pointsX")) != null && (doubleArray2 = this.f38202a.getDoubleArray("pointsY")) != null) {
            int length = doubleArray.length;
            int length2 = doubleArray2.length;
            if (length == 0 || length != length2) {
                return this.f38203b;
            }
            int i10 = 0;
            while (true) {
                List<LatLng> list = this.f38203b;
                if (i10 >= length) {
                    return list;
                }
                list.add(CoordTrans.gcjToBaidu(new LatLng(doubleArray2[i10], doubleArray[i10])));
                i10++;
            }
        }
        return this.f38203b;
    }
}
