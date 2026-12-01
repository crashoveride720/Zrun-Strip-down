package com.baidu.platform.core.poi;

import com.baidu.mapapi.search.poi.PoiIndoorOption;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.domain.InterfaceC7957b;

/* JADX INFO: renamed from: com.baidu.platform.core.poi.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7919b extends AbstractC7566c {
    public C7919b(PoiIndoorOption poiIndoorOption) {
        m42548a(poiIndoorOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42548a(PoiIndoorOption poiIndoorOption) {
        this.f36397d.m42675a("qt", "indoor_s");
        this.f36397d.m42675a("x", "0");
        this.f36397d.m42675a("y", "0");
        this.f36397d.m42675a("from", "android_map_sdk");
        String str = poiIndoorOption.bid;
        if (str != null && !str.equals("")) {
            this.f36397d.m42675a(MapBundleKey.MapObjKey.OBJ_BID, str);
        }
        String str2 = poiIndoorOption.f19485wd;
        if (str2 != null && !str2.equals("")) {
            this.f36397d.m42675a("wd", str2);
        }
        String str3 = poiIndoorOption.floor;
        if (str3 != null && !str3.equals("")) {
            this.f36397d.m42675a("floor", str3);
        }
        this.f36397d.m42675a("current", poiIndoorOption.currentPage + "");
        this.f36397d.m42675a("pageSize", poiIndoorOption.pageSize + "");
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42653c();
    }
}
