package com.baidu.platform.core.geocode;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.baidu.platform.util.C7959a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.platform.core.geocode.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7917e extends AbstractC7566c {
    public C7917e(ReverseGeoCodeOption reverseGeoCodeOption) {
        m42546a(reverseGeoCodeOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42546a(ReverseGeoCodeOption reverseGeoCodeOption) {
        if (reverseGeoCodeOption.getLocation() != null) {
            LatLng latLng = new LatLng(reverseGeoCodeOption.getLocation().latitude, reverseGeoCodeOption.getLocation().longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            this.f36397d.m42675a("location", latLng.latitude + SystemInfoUtil.COMMA + latLng.longitude);
        }
        LanguageType language = reverseGeoCodeOption.getLanguage();
        LanguageType languageType = LanguageType.LanguageTypeEnglish;
        C7959a c7959a = this.f36397d;
        if (language == languageType) {
            c7959a.m42675a(C11807bt.f67003N, "en");
        } else {
            c7959a.m42675a(C11807bt.f67003N, "zh-CN");
        }
        this.f36397d.m42675a("coordtype", "bd09ll");
        this.f36397d.m42675a("page_index", String.valueOf(reverseGeoCodeOption.getPageNum()));
        this.f36397d.m42675a("page_size", String.valueOf(reverseGeoCodeOption.getPageSize()));
        this.f36397d.m42675a("pois", "1");
        this.f36397d.m42675a("extensions_poi", "1");
        this.f36397d.m42675a("extensions_town", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        boolean extensionsRoad = reverseGeoCodeOption.getExtensionsRoad();
        C7959a c7959a2 = this.f36397d;
        if (extensionsRoad) {
            c7959a2.m42675a("extensions_road", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        } else {
            c7959a2.m42675a("extensions_road", SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        }
        String poiType = reverseGeoCodeOption.getPoiType();
        if (!TextUtils.isEmpty(poiType)) {
            this.f36397d.m42675a("poi_types", poiType);
        }
        this.f36397d.m42675a("output", "jsonaes");
        this.f36397d.m42675a("from", "android_map_sdk");
        this.f36397d.m42675a("latest_admin", String.valueOf(reverseGeoCodeOption.getLatestAdmin()));
        this.f36397d.m42675a("radius", String.valueOf(reverseGeoCodeOption.getRadius()));
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42669s();
    }
}
