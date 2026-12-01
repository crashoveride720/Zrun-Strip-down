package com.baidu.platform.core.building;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.building.BuildingSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;

/* JADX INFO: renamed from: com.baidu.platform.core.building.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7905c extends AbstractC7566c {
    public C7905c(BuildingSearchOption buildingSearchOption) {
        m42523a(buildingSearchOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42523a(BuildingSearchOption buildingSearchOption) {
        if (buildingSearchOption == null) {
            return;
        }
        LatLng latLng = buildingSearchOption.getLatLng();
        if (latLng != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            this.f36397d.m42675a("latitude", latLng.latitude + "");
            this.f36397d.m42675a("longitude", latLng.longitude + "");
        }
        this.f36397d.m42675a("coord_type", "bd09ll");
        this.f36397d.m42675a("from", "android_map_sdk");
        this.f36397d.m42675a("output", BodyData.TYPE_JSON);
        this.f36397d.m42675a("data_set", "building");
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42655e();
    }
}
