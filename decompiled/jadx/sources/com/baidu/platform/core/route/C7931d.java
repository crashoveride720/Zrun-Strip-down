package com.baidu.platform.core.route;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.route.DrivingRoutePlanOption;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.core.route.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7931d extends AbstractC7566c {
    public C7931d(DrivingRoutePlanOption drivingRoutePlanOption) {
        m42586a(drivingRoutePlanOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42586a(DrivingRoutePlanOption drivingRoutePlanOption) {
        this.f36397d.m42675a("qt", "cars");
        this.f36397d.m42675a("sy", drivingRoutePlanOption.mPolicy.getInt() + "");
        this.f36397d.m42675a("ie", DataUtil.UTF8);
        this.f36397d.m42675a("lrn", "20");
        this.f36397d.m42675a("version", "6");
        this.f36397d.m42675a("extinfo", "32");
        this.f36397d.m42675a("mrs", "1");
        this.f36397d.m42675a("rp_format", BodyData.TYPE_JSON);
        this.f36397d.m42675a("rp_filter", "mobile");
        this.f36397d.m42675a("route_traffic", drivingRoutePlanOption.mtrafficPolicy.getInt() + "");
        this.f36397d.m42675a("sn", m40211a(drivingRoutePlanOption.mFrom));
        this.f36397d.m42675a("en", m40211a(drivingRoutePlanOption.mTo));
        String str = drivingRoutePlanOption.mCityName;
        if (str != null) {
            this.f36397d.m42675a(C11807bt.f67028aL, str);
        }
        PlanNode planNode = drivingRoutePlanOption.mFrom;
        if (planNode != null) {
            this.f36397d.m42675a("sc", planNode.getCity());
        }
        PlanNode planNode2 = drivingRoutePlanOption.mTo;
        if (planNode2 != null) {
            this.f36397d.m42675a("ec", planNode2.getCity());
        }
        List<PlanNode> list = drivingRoutePlanOption.mWayPoints;
        String str2 = new String();
        String str3 = new String();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                PlanNode planNode3 = list.get(i10);
                if (planNode3 != null) {
                    str2 = str2 + m40211a(planNode3);
                    str3 = str3 + planNode3.getCity();
                    if (i10 != list.size() - 1) {
                        str2 = str2.concat("|");
                        str3 = str3.concat("|");
                    }
                }
            }
            this.f36397d.m42675a("wp", str2);
            this.f36397d.m42675a("wpc", str3);
        }
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42651a();
    }
}
