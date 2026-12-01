package com.baidu.platform.core.sug;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.baidu.platform.util.C7959a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.platform.core.sug.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7952c extends AbstractC7566c {
    public C7952c(SuggestionSearchOption suggestionSearchOption) {
        m42637a(suggestionSearchOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42637a(SuggestionSearchOption suggestionSearchOption) {
        this.f36397d.m42675a("query", suggestionSearchOption.mKeyword);
        this.f36397d.m42675a("region", suggestionSearchOption.mCity);
        LatLng latLng = suggestionSearchOption.mLocation;
        if (latLng != null) {
            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.gcjToBaidu(latLng2);
            }
            this.f36397d.m42675a("location", latLng2.latitude + SystemInfoUtil.COMMA + latLng2.longitude);
        }
        boolean zBooleanValue = suggestionSearchOption.mCityLimit.booleanValue();
        C7959a c7959a = this.f36397d;
        String str = SpeechSynthesizer.PARAM_CLOSE_UPLOG;
        if (zBooleanValue) {
            c7959a.m42675a("city_limit", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        } else {
            c7959a.m42675a("city_limit", SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        }
        if (suggestionSearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f36397d.m42675a(C11807bt.f67003N, "en");
        }
        boolean z10 = suggestionSearchOption.mHotWord;
        C7959a c7959a2 = this.f36397d;
        if (z10) {
            c7959a2.m42675a("hotword", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        } else {
            c7959a2.m42675a("hotword", SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        }
        this.f36397d.m42675a("from", "android_map_sdk");
        this.f36397d.m42675a("output", BodyData.TYPE_JSON);
        C7959a c7959a3 = this.f36397d;
        if (suggestionSearchOption.isExtendAdcode()) {
            str = SpeechSynthesizer.PARAM_OPEN_UPLOG;
        }
        c7959a3.m42675a("extensions_adcode", str);
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42662l();
    }
}
