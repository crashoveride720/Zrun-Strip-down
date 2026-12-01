package com.baidu.platform.core.recommendstop;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.recommendstop.RecommendStopSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;

/* JADX INFO: renamed from: com.baidu.platform.core.recommendstop.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7927c extends AbstractC7566c {
    public C7927c(RecommendStopSearchOption recommendStopSearchOption) {
        m42567a(recommendStopSearchOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42567a(RecommendStopSearchOption recommendStopSearchOption) {
        if (recommendStopSearchOption != null && recommendStopSearchOption.mLocation != null) {
            LatLng latLng = new LatLng(recommendStopSearchOption.getLocation().latitude, recommendStopSearchOption.getLocation().longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            this.f36397d.m42675a("location", latLng.longitude + SystemInfoUtil.COMMA + latLng.latitude);
            this.f36397d.m42675a("station_info", recommendStopSearchOption.isNeedStationInfo() ? "1" : "0");
        }
        this.f36397d.m42675a("coordtype", "bd09ll");
        this.f36397d.m42675a("from", "android_map_sdk");
        this.f36397d.m42675a("output", BodyData.TYPE_JSON);
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42654d();
    }
}
