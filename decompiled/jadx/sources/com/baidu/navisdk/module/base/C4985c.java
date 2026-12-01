package com.baidu.navisdk.module.base;

import com.baidu.navisdk.model.datastruct.C4904j;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.offlinedata.BNOfflineDataManager;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;

/* JADX INFO: renamed from: com.baidu.navisdk.module.base.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4985c {
    /* JADX INFO: renamed from: a */
    public static boolean m22814a() {
        GeoPoint geoPoint;
        if (!BNOfflineDataManager.getInstance().isProvinceDataDownload(0)) {
            return false;
        }
        for (RoutePlanNode routePlanNode : ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22519k()) {
            if (routePlanNode != null && routePlanNode.isNodeSettedData() && (geoPoint = routePlanNode.getGeoPoint()) != null && geoPoint.isValid()) {
                C4904j c4904jM26017a = C5412c.m26017a(geoPoint, 0);
                while (c4904jM26017a != null && c4904jM26017a.f23347a > 2) {
                    c4904jM26017a = C5412c.m26025b(c4904jM26017a.f23348b);
                }
                if (c4904jM26017a != null && !BNOfflineDataManager.getInstance().isProvinceDataDownload(c4904jM26017a.f23348b)) {
                    return false;
                }
            }
        }
        return true;
    }
}
