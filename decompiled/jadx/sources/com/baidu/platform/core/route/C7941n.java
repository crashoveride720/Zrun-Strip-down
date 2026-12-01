package com.baidu.platform.core.route;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.route.TransitRoutePlanOption;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.platform.core.route.n */
/* JADX INFO: loaded from: classes3.dex */
public class C7941n extends AbstractC7566c {
    public C7941n(TransitRoutePlanOption transitRoutePlanOption) {
        m42621a(transitRoutePlanOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42621a(TransitRoutePlanOption transitRoutePlanOption) {
        this.f36397d.m42675a("qt", "bus");
        this.f36397d.m42675a("sy", transitRoutePlanOption.mPolicy.getInt() + "");
        this.f36397d.m42675a("ie", DataUtil.UTF8);
        this.f36397d.m42675a("lrn", "20");
        this.f36397d.m42675a("version", "3");
        this.f36397d.m42675a("rp_format", BodyData.TYPE_JSON);
        this.f36397d.m42675a("rp_filter", "mobile");
        this.f36397d.m42675a("ic_info", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        this.f36397d.m42675a("exptype", "depall");
        this.f36397d.m42675a("sn", m40211a(transitRoutePlanOption.mFrom));
        this.f36397d.m42675a("en", m40211a(transitRoutePlanOption.mTo));
        String str = transitRoutePlanOption.mCityName;
        if (str != null) {
            this.f36397d.m42675a(C11807bt.f67028aL, str);
        }
        if (TransitRoutePlanOption.TransitPolicy.EBUS_NO_SUBWAY == transitRoutePlanOption.mPolicy) {
            this.f36397d.m42675a("f", "[0,2,4,7,5,8,9,10,11]");
        }
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42673w();
    }
}
