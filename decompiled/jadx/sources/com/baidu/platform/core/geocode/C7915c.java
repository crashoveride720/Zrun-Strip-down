package com.baidu.platform.core.geocode;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;

/* JADX INFO: renamed from: com.baidu.platform.core.geocode.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7915c extends AbstractC7566c {
    public C7915c(GeoCodeOption geoCodeOption) {
        m42536a(geoCodeOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42536a(GeoCodeOption geoCodeOption) {
        this.f36397d.m42675a("city", geoCodeOption.mCity);
        this.f36397d.m42675a("address", geoCodeOption.mAddress);
        this.f36397d.m42675a("output", BodyData.TYPE_JSON);
        this.f36397d.m42675a("ret_coordtype", "bd09ll");
        this.f36397d.m42675a("from", "android_map_sdk");
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42663m();
    }
}
