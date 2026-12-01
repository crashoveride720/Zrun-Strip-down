package com.baidu.platform.core.share;

import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.search.share.PoiDetailShareURLOption;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;

/* JADX INFO: renamed from: com.baidu.platform.core.share.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7945b extends AbstractC7566c {
    public C7945b(PoiDetailShareURLOption poiDetailShareURLOption) {
        m42630a(poiDetailShareURLOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42630a(PoiDetailShareURLOption poiDetailShareURLOption) {
        this.f36397d.m42675a("url", ("https://wapmap.baidu.com/s?tn=Detail&pid=" + poiDetailShareURLOption.mUid + "&smsf=3") + HttpClient.getPhoneInfo());
        m40215b(false);
        m40213a(false);
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42668r();
    }
}
