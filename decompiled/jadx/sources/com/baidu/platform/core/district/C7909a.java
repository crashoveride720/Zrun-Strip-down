package com.baidu.platform.core.district;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.district.DistrictSearchOption;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.platform.core.district.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7909a extends AbstractC7566c {
    public C7909a(DistrictSearchOption districtSearchOption) {
        m42528a(districtSearchOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42528a(DistrictSearchOption districtSearchOption) {
        if (districtSearchOption == null) {
            return;
        }
        this.f36397d.m42675a("qt", "con");
        this.f36397d.m42675a("rp_format", BodyData.TYPE_JSON);
        this.f36397d.m42675a("rp_filter", "mobile");
        this.f36397d.m42675a("area_res", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        this.f36397d.m42675a("addr_identify", "1");
        this.f36397d.m42675a("ie", DataUtil.UTF8);
        this.f36397d.m42675a("pn", "0");
        this.f36397d.m42675a("rn", "10");
        this.f36397d.m42675a(C11807bt.f67028aL, districtSearchOption.mCityName);
        String str = districtSearchOption.mDistrictName;
        if (str == null || str.equals("")) {
            this.f36397d.m42675a("wd", districtSearchOption.mCityName);
        } else {
            this.f36397d.m42675a("wd", districtSearchOption.mDistrictName);
        }
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42660j();
    }
}
