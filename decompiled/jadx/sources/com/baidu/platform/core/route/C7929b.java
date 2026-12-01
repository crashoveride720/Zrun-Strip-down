package com.baidu.platform.core.route;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.route.BikingRoutePlanOption;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.baidu.platform.util.C7959a;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.core.route.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7929b extends AbstractC7566c {
    public C7929b(BikingRoutePlanOption bikingRoutePlanOption) {
        m42576a(bikingRoutePlanOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42576a(BikingRoutePlanOption bikingRoutePlanOption) {
        this.f36397d.m42675a("mode", "riding");
        PlanNode planNode = bikingRoutePlanOption.mFrom;
        PlanNode planNode2 = bikingRoutePlanOption.mTo;
        if (planNode == null || planNode2 == null) {
            return;
        }
        LatLng location = planNode.getLocation();
        if (location != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location = CoordTrans.gcjToBaidu(location);
            }
            if (location != null) {
                this.f36397d.m42675a("origin", location.latitude + SystemInfoUtil.COMMA + location.longitude);
            }
        } else {
            this.f36397d.m42675a("origin", planNode.getName());
            this.f36397d.m42675a("origin_region", planNode.getCity());
        }
        if (planNode.getPoiId() != null && planNode.getPoiId().length() > 0) {
            this.f36397d.m42675a("origin_uid", planNode.getPoiId());
        }
        LatLng location2 = planNode2.getLocation();
        if (location2 != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location2 = CoordTrans.gcjToBaidu(location2);
            }
            if (location2 != null) {
                this.f36397d.m42675a("destination", location2.latitude + SystemInfoUtil.COMMA + location2.longitude);
            }
        } else {
            this.f36397d.m42675a("destination", planNode2.getName());
            this.f36397d.m42675a("destination_region", planNode2.getCity());
        }
        if (planNode2.getPoiId() != null && planNode2.getPoiId().length() > 0) {
            this.f36397d.m42675a("destination_uid", planNode2.getPoiId());
        }
        int i10 = bikingRoutePlanOption.mRidingType;
        if (i10 == 1) {
            this.f36397d.m42675a("riding_type", String.valueOf(i10));
        }
        List<PlanNode> wayPoints = bikingRoutePlanOption.getWayPoints();
        if (wayPoints != null) {
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < wayPoints.size(); i11++) {
                PlanNode planNode3 = wayPoints.get(i11);
                if (i11 == 0) {
                    sb2.append(m42575a(planNode3, this.f36397d));
                } else {
                    sb2.append("|");
                    sb2.append(m42575a(planNode3, this.f36397d));
                }
            }
            this.f36397d.m42675a("waypoints", sb2.toString());
        }
        this.f36397d.m42675a("output", BodyData.TYPE_JSON);
        this.f36397d.m42675a("from", "android_map_sdk");
        this.f36397d.m42675a("road_prefer", bikingRoutePlanOption.mRoadPrefer);
    }

    /* JADX INFO: renamed from: a */
    private String m42575a(PlanNode planNode, C7959a c7959a) {
        if (planNode != null && c7959a != null) {
            LatLng location = planNode.getLocation();
            String poiId = planNode.getPoiId() != null ? planNode.getPoiId() : "";
            if (location != null) {
                if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                    location = CoordTrans.gcjToBaidu(location);
                }
                if (location != null) {
                    return location.latitude + SystemInfoUtil.COMMA + location.longitude + ";" + poiId;
                }
            } else {
                String cityCode = planNode.getCityCode() != null ? planNode.getCityCode() : "";
                String cityName = planNode.getCityName() != null ? planNode.getCityName() : "";
                if (planNode.getName() != null && planNode.getName().length() > 0) {
                    return planNode.getName() + ";" + poiId + ";" + cityName + ";" + cityCode;
                }
            }
        }
        return "";
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42652b();
    }
}
