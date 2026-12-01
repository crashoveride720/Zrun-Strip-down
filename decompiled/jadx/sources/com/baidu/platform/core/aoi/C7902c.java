package com.baidu.platform.core.aoi;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.aoi.AoiSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.platform.core.aoi.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7902c extends AbstractC7566c {
    public C7902c(AoiSearchOption aoiSearchOption) {
        m42519a(aoiSearchOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42519a(AoiSearchOption aoiSearchOption) {
        if (aoiSearchOption == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        ArrayList<LatLng> latLngList = aoiSearchOption.getLatLngList();
        if (latLngList != null && latLngList.size() > 0) {
            for (int i10 = 0; i10 < latLngList.size(); i10++) {
                LatLng latLngGcjToBaidu = latLngList.get(i10);
                if (latLngGcjToBaidu != null) {
                    if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                        latLngGcjToBaidu = CoordTrans.gcjToBaidu(latLngGcjToBaidu);
                    }
                    sb2.append(latLngGcjToBaidu.longitude);
                    sb2.append(SystemInfoUtil.COMMA);
                    sb2.append(latLngGcjToBaidu.latitude);
                    if (latLngList.size() - 1 == i10) {
                        break;
                    } else {
                        sb2.append(";");
                    }
                }
            }
        }
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f36397d.m42675a(C11869f.f67375B, string);
        this.f36397d.m42675a("coordtype", "bd09ll");
        this.f36397d.m42675a("from", "android_map_sdk");
        this.f36397d.m42675a("output", BodyData.TYPE_JSON);
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42670t();
    }
}
