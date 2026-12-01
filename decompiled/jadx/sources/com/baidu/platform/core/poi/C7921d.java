package com.baidu.platform.core.poi;

import android.util.Log;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.poi.PoiDetailSearchOption;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.baidu.platform.util.C7959a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.platform.core.poi.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7921d extends AbstractC7566c {
    public C7921d(PoiDetailSearchOption poiDetailSearchOption) {
        m42554a(poiDetailSearchOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42554a(PoiDetailSearchOption poiDetailSearchOption) {
        if (poiDetailSearchOption == null) {
            Log.e(C7921d.class.getSimpleName(), "Option is null");
            return;
        }
        if (!poiDetailSearchOption.isSearchByUids()) {
            poiDetailSearchOption.poiUids(poiDetailSearchOption.getUid());
        }
        if (poiDetailSearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f36397d.m42675a(C11807bt.f67003N, "en");
        }
        C7959a c7959a = this.f36397d;
        boolean zIsShowPhoto = poiDetailSearchOption.isShowPhoto();
        String str = SpeechSynthesizer.PARAM_CLOSE_UPLOG;
        c7959a.m42675a("photo_show", zIsShowPhoto ? SpeechSynthesizer.PARAM_OPEN_UPLOG : SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        this.f36397d.m42675a("uids", poiDetailSearchOption.getUids());
        C7959a c7959a2 = this.f36397d;
        if (poiDetailSearchOption.isExtendAdcode()) {
            str = SpeechSynthesizer.PARAM_OPEN_UPLOG;
        }
        c7959a2.m42675a("extensions_adcode", str);
        this.f36397d.m42675a("output", BodyData.TYPE_JSON);
        this.f36397d.m42675a("scope", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42672v();
    }
}
