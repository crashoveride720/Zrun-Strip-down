package com.baidu.platform.comapi.wnplatform.p213g;

import android.os.Bundle;
import com.baidu.mapapi.bikenavi.model.BikeRouteDetailInfo;
import java.math.BigDecimal;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.g.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7807a {
    /* JADX INFO: renamed from: a */
    public static BikeRouteDetailInfo m42051a(Bundle bundle) {
        BikeRouteDetailInfo bikeRouteDetailInfo = new BikeRouteDetailInfo();
        try {
            bikeRouteDetailInfo.setSpeed(new BigDecimal((bundle.getFloat("curSpeed") * 3600.0f) / 1000.0f).setScale(1, 4).doubleValue());
            bikeRouteDetailInfo.setMaxSpeed(new BigDecimal((bundle.getFloat("maxSpeed") * 3600.0f) / 1000.0f).setScale(1, 4).doubleValue());
            bikeRouteDetailInfo.setAvSpeed(new BigDecimal((bundle.getFloat("avgSpeed") * 3600.0f) / 1000.0f).setScale(1, 4).doubleValue());
            float f10 = bundle.getFloat("altidiff");
            float f11 = bundle.getFloat("altitude");
            bikeRouteDetailInfo.setDiffAltitude(f10);
            bikeRouteDetailInfo.setAltitude(f11);
        } catch (Exception unused) {
        }
        return bikeRouteDetailInfo;
    }
}
