package com.baidu.platform.core.route;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.route.MassTransitRoutePlanOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.platform.core.route.j */
/* JADX INFO: loaded from: classes3.dex */
public class C7937j extends AbstractC7566c {
    public C7937j(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        m42608a(massTransitRoutePlanOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42608a(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        LatLng location = massTransitRoutePlanOption.mFrom.getLocation();
        if (location != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location = CoordTrans.gcjToBaidu(location);
            }
            this.f36397d.m42675a("origin", location.latitude + SystemInfoUtil.COMMA + location.longitude);
        } else {
            this.f36397d.m42675a("origin", massTransitRoutePlanOption.mFrom.getName());
        }
        if (massTransitRoutePlanOption.mFrom.getCity() != null) {
            this.f36397d.m42675a("origin_region", massTransitRoutePlanOption.mFrom.getCity());
        }
        if (!TextUtils.isEmpty(massTransitRoutePlanOption.mFrom.getPoiId())) {
            this.f36397d.m42675a("origin_uid", massTransitRoutePlanOption.mFrom.getPoiId());
        }
        LatLng location2 = massTransitRoutePlanOption.mTo.getLocation();
        if (location2 != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location2 = CoordTrans.gcjToBaidu(location2);
            }
            this.f36397d.m42675a("destination", location2.latitude + SystemInfoUtil.COMMA + location2.longitude);
        } else {
            this.f36397d.m42675a("destination", massTransitRoutePlanOption.mTo.getName());
        }
        if (massTransitRoutePlanOption.mTo.getCity() != null) {
            this.f36397d.m42675a("destination_region", massTransitRoutePlanOption.mTo.getCity());
        }
        if (!TextUtils.isEmpty(massTransitRoutePlanOption.mTo.getPoiId())) {
            this.f36397d.m42675a("destination_uid", massTransitRoutePlanOption.mTo.getPoiId());
        }
        this.f36397d.m42675a("tactics_incity", massTransitRoutePlanOption.mTacticsIncity.getInt() + "");
        this.f36397d.m42675a("tactics_intercity", massTransitRoutePlanOption.mTacticsIntercity.getInt() + "");
        this.f36397d.m42675a("trans_type_intercity", massTransitRoutePlanOption.mTransTypeIntercity.getInt() + "");
        this.f36397d.m42675a("page_index", massTransitRoutePlanOption.mPageIndex + "");
        this.f36397d.m42675a("page_size", massTransitRoutePlanOption.mPageSize + "");
        this.f36397d.m42675a("coord_type", massTransitRoutePlanOption.mCoordType);
        this.f36397d.m42675a("output", BodyData.TYPE_JSON);
        this.f36397d.m42675a("from", "android_map_sdk");
        this.f36397d.m42675a("sub_version", "151100");
        if (massTransitRoutePlanOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f36397d.m42675a(C11807bt.f67003N, "en");
        }
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42664n();
    }
}
