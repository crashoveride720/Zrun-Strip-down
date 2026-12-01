package com.baidu.platform.core.poi;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapapi.search.base.InputLanguageType;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.poi.PoiBoundSearchOption;
import com.baidu.mapapi.search.poi.PoiCitySearchOption;
import com.baidu.mapapi.search.poi.PoiFilter;
import com.baidu.mapapi.search.poi.PoiNearbySearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.baidu.platform.util.C7959a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.platform.core.poi.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7924g extends AbstractC7566c {
    public C7924g(PoiNearbySearchOption poiNearbySearchOption) {
        m42562a(poiNearbySearchOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42561a(PoiCitySearchOption poiCitySearchOption) {
        PoiFilter poiFilter;
        if (poiCitySearchOption == null) {
            return;
        }
        this.f36397d.m42675a("query", poiCitySearchOption.mKeyword);
        if (poiCitySearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f36397d.m42675a(C11807bt.f67003N, "en");
        }
        InputLanguageType inputLanguageType = poiCitySearchOption.mInputLanguageType;
        if (inputLanguageType != null) {
            this.f36397d.m42675a("from_language", inputLanguageType.getValue());
        }
        this.f36397d.m42675a("photo_show", poiCitySearchOption.isShowPhoto() ? SpeechSynthesizer.PARAM_OPEN_UPLOG : SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        this.f36397d.m42675a("region", poiCitySearchOption.mCity);
        this.f36397d.m42675a("output", BodyData.TYPE_JSON);
        this.f36397d.m42675a("extensions_adcode", poiCitySearchOption.isExtendAdcode() ? SpeechSynthesizer.PARAM_OPEN_UPLOG : SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        this.f36397d.m42675a("page_num", poiCitySearchOption.mPageNum + "");
        this.f36397d.m42675a("page_size", poiCitySearchOption.mPageCapacity + "");
        this.f36397d.m42675a("scope", poiCitySearchOption.mScope + "");
        this.f36397d.m42675a(MapItem.KEY_CLICK_TAG, poiCitySearchOption.mTag);
        if (poiCitySearchOption.getCenter() != null) {
            LatLng latLng = new LatLng(poiCitySearchOption.getCenter().latitude, poiCitySearchOption.getCenter().longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            if (latLng != null) {
                this.f36397d.m42675a("center", latLng.latitude + SystemInfoUtil.COMMA + latLng.longitude);
            }
        }
        if (poiCitySearchOption.getViewBound() != null && poiCitySearchOption.getViewBound().southwest != null && poiCitySearchOption.getViewBound().northeast != null) {
            LatLng latLng2 = new LatLng(poiCitySearchOption.getViewBound().southwest.latitude, poiCitySearchOption.getViewBound().southwest.longitude);
            LatLng latLng3 = new LatLng(poiCitySearchOption.getViewBound().northeast.latitude, poiCitySearchOption.getViewBound().northeast.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.gcjToBaidu(latLng2);
                latLng3 = CoordTrans.gcjToBaidu(latLng3);
            }
            if (latLng2 != null && latLng3 != null) {
                this.f36397d.m42675a("view_bound", latLng2.latitude + SystemInfoUtil.COMMA + latLng2.longitude + SystemInfoUtil.COMMA + latLng3.latitude + SystemInfoUtil.COMMA + latLng3.longitude);
            }
        }
        if (poiCitySearchOption.getSearchBound() != null && poiCitySearchOption.getSearchBound().southwest != null && poiCitySearchOption.getSearchBound().northeast != null) {
            LatLng latLng4 = new LatLng(poiCitySearchOption.getSearchBound().southwest.latitude, poiCitySearchOption.getSearchBound().southwest.longitude);
            LatLng latLng5 = new LatLng(poiCitySearchOption.getSearchBound().northeast.latitude, poiCitySearchOption.getSearchBound().northeast.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng4 = CoordTrans.gcjToBaidu(latLng4);
                latLng5 = CoordTrans.gcjToBaidu(latLng5);
            }
            if (latLng4 != null && latLng5 != null) {
                this.f36397d.m42675a("search_bound", latLng4.latitude + SystemInfoUtil.COMMA + latLng4.longitude + SystemInfoUtil.COMMA + latLng5.latitude + SystemInfoUtil.COMMA + latLng5.longitude);
            }
        }
        if (poiCitySearchOption.getFilterDistance() > 0) {
            this.f36397d.m42675a("view_distance", poiCitySearchOption.getFilterDistance() + "");
        }
        boolean z10 = poiCitySearchOption.mIsCityLimit;
        C7959a c7959a = this.f36397d;
        if (z10) {
            c7959a.m42675a("city_limit", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        } else {
            c7959a.m42675a("city_limit", SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        }
        if (poiCitySearchOption.mScope == 2 && (poiFilter = poiCitySearchOption.mPoiFilter) != null && !TextUtils.isEmpty(poiFilter.toString())) {
            this.f36397d.m42675a("filter", poiCitySearchOption.mPoiFilter.toString());
        }
        boolean zIsExtendChildPoi = poiCitySearchOption.isExtendChildPoi();
        C7959a c7959a2 = this.f36397d;
        if (zIsExtendChildPoi) {
            c7959a2.m42675a("extensions_child_poi", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        } else {
            c7959a2.m42675a("extensions_child_poi", SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        }
        this.f36396c = poiCitySearchOption.getCustomExtra();
    }

    public C7924g(PoiCitySearchOption poiCitySearchOption) {
        m42561a(poiCitySearchOption);
    }

    public C7924g(PoiBoundSearchOption poiBoundSearchOption) {
        m42560a(poiBoundSearchOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42562a(PoiNearbySearchOption poiNearbySearchOption) {
        PoiFilter poiFilter;
        if (poiNearbySearchOption == null) {
            return;
        }
        this.f36397d.m42675a("query", poiNearbySearchOption.mKeyword);
        if (poiNearbySearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f36397d.m42675a(C11807bt.f67003N, "en");
        }
        InputLanguageType inputLanguageType = poiNearbySearchOption.mInputLanguageType;
        if (inputLanguageType != null) {
            this.f36397d.m42675a("from_language", inputLanguageType.getValue());
        }
        LatLng latLng = poiNearbySearchOption.mLocation;
        if (latLng != null) {
            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.gcjToBaidu(latLng2);
            }
            if (latLng2 != null) {
                this.f36397d.m42675a("location", latLng2.latitude + SystemInfoUtil.COMMA + latLng2.longitude);
            }
        }
        this.f36397d.m42675a("photo_show", poiNearbySearchOption.isShowPhoto() ? SpeechSynthesizer.PARAM_OPEN_UPLOG : SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        this.f36397d.m42675a("radius", poiNearbySearchOption.mRadius + "");
        this.f36397d.m42675a("output", BodyData.TYPE_JSON);
        this.f36397d.m42675a("extensions_adcode", poiNearbySearchOption.isExtendAdcode() ? SpeechSynthesizer.PARAM_OPEN_UPLOG : SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        this.f36397d.m42675a("page_num", poiNearbySearchOption.mPageNum + "");
        this.f36397d.m42675a("page_size", poiNearbySearchOption.mPageCapacity + "");
        this.f36397d.m42675a("scope", poiNearbySearchOption.mScope + "");
        this.f36397d.m42675a(MapItem.KEY_CLICK_TAG, poiNearbySearchOption.mTag);
        boolean z10 = poiNearbySearchOption.mRadiusLimit;
        C7959a c7959a = this.f36397d;
        if (z10) {
            c7959a.m42675a("radius_limit", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        } else {
            c7959a.m42675a("radius_limit", SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        }
        if (poiNearbySearchOption.mScope == 2 && (poiFilter = poiNearbySearchOption.mPoiFilter) != null && !TextUtils.isEmpty(poiFilter.toString())) {
            this.f36397d.m42675a("filter", poiNearbySearchOption.mPoiFilter.toString());
        }
        boolean zIsExtendChildPoi = poiNearbySearchOption.isExtendChildPoi();
        C7959a c7959a2 = this.f36397d;
        if (zIsExtendChildPoi) {
            c7959a2.m42675a("extensions_child_poi", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        } else {
            c7959a2.m42675a("extensions_child_poi", SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        }
        this.f36396c = poiNearbySearchOption.getCustomExtra();
    }

    /* JADX INFO: renamed from: a */
    private void m42560a(PoiBoundSearchOption poiBoundSearchOption) {
        PoiFilter poiFilter;
        LatLng latLng;
        if (poiBoundSearchOption == null) {
            return;
        }
        this.f36397d.m42675a("query", poiBoundSearchOption.mKeyword);
        if (poiBoundSearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f36397d.m42675a(C11807bt.f67003N, "en");
        }
        InputLanguageType inputLanguageType = poiBoundSearchOption.mInputLanguageType;
        if (inputLanguageType != null) {
            this.f36397d.m42675a("from_language", inputLanguageType.getValue());
        }
        this.f36397d.m42675a("photo_show", poiBoundSearchOption.isShowPhoto() ? SpeechSynthesizer.PARAM_OPEN_UPLOG : SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        this.f36397d.m42675a(MapItem.KEY_CLICK_TAG, poiBoundSearchOption.mTag);
        LatLngBounds latLngBounds = poiBoundSearchOption.mBound;
        if (latLngBounds != null && (latLng = latLngBounds.southwest) != null && latLngBounds.northeast != null) {
            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
            LatLng latLng3 = poiBoundSearchOption.mBound.northeast;
            LatLng latLng4 = new LatLng(latLng3.latitude, latLng3.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.gcjToBaidu(latLng2);
                latLng4 = CoordTrans.gcjToBaidu(latLng4);
            }
            if (latLng2 != null && latLng4 != null) {
                this.f36397d.m42675a("bounds", latLng2.latitude + SystemInfoUtil.COMMA + latLng2.longitude + SystemInfoUtil.COMMA + latLng4.latitude + SystemInfoUtil.COMMA + latLng4.longitude);
            }
        }
        this.f36397d.m42675a("output", BodyData.TYPE_JSON);
        this.f36397d.m42675a("extensions_adcode", poiBoundSearchOption.isExtendAdcode() ? SpeechSynthesizer.PARAM_OPEN_UPLOG : SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        this.f36397d.m42675a("scope", poiBoundSearchOption.mScope + "");
        this.f36397d.m42675a("page_num", poiBoundSearchOption.mPageNum + "");
        this.f36397d.m42675a("page_size", poiBoundSearchOption.mPageCapacity + "");
        if (poiBoundSearchOption.mScope == 2 && (poiFilter = poiBoundSearchOption.mPoiFilter) != null && !TextUtils.isEmpty(poiFilter.toString())) {
            this.f36397d.m42675a("filter", poiBoundSearchOption.mPoiFilter.toString());
        }
        boolean zIsExtendChildPoi = poiBoundSearchOption.isExtendChildPoi();
        C7959a c7959a = this.f36397d;
        if (zIsExtendChildPoi) {
            c7959a.m42675a("extensions_child_poi", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        } else {
            c7959a.m42675a("extensions_child_poi", SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        }
        this.f36396c = poiBoundSearchOption.getCustomExtra();
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42671u();
    }
}
