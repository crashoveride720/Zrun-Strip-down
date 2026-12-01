package com.baidu.mapapi.search.poi;

import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.search.core.C3868b;
import com.baidu.platform.core.poi.C7922e;
import com.baidu.platform.core.poi.IPoiSearch;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class PoiSearch extends C3868b {

    /* JADX INFO: renamed from: b */
    private boolean f19501b = false;

    /* JADX INFO: renamed from: a */
    private IPoiSearch f19500a = new C7922e();

    public static PoiSearch newInstance() {
        BMapManager.init();
        return new PoiSearch();
    }

    public void destroy() {
        if (this.f19501b) {
            return;
        }
        this.f19501b = true;
        this.f19500a.destroy();
        BMapManager.destroy();
    }

    public boolean searchInBound(PoiBoundSearchOption poiBoundSearchOption) {
        IPoiSearch iPoiSearch = this.f19500a;
        if (iPoiSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
            return false;
        }
        if (poiBoundSearchOption != null && poiBoundSearchOption.mBound != null && poiBoundSearchOption.mKeyword != null) {
            return iPoiSearch.searchInBound(poiBoundSearchOption);
        }
        C16412h0.m82600a("BDMapSDKException: option or bound or keyworld can not be null");
        return false;
    }

    public boolean searchInCity(PoiCitySearchOption poiCitySearchOption) {
        IPoiSearch iPoiSearch = this.f19500a;
        if (iPoiSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
            return false;
        }
        if (poiCitySearchOption != null && poiCitySearchOption.mCity != null && poiCitySearchOption.mKeyword != null) {
            return iPoiSearch.searchInCity(poiCitySearchOption);
        }
        C16412h0.m82600a("BDMapSDKException: option or city or keyworld can not be null");
        return false;
    }

    public boolean searchNearby(PoiNearbySearchOption poiNearbySearchOption) {
        IPoiSearch iPoiSearch = this.f19500a;
        if (iPoiSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
            return false;
        }
        if (poiNearbySearchOption == null || poiNearbySearchOption.mLocation == null || poiNearbySearchOption.mKeyword == null) {
            C16412h0.m82600a("BDMapSDKException: option or location or keyworld can not be null");
            return false;
        }
        if (poiNearbySearchOption.mRadius <= 0) {
            return false;
        }
        return iPoiSearch.searchNearby(poiNearbySearchOption);
    }

    public boolean searchPoiDetail(PoiDetailSearchOption poiDetailSearchOption) {
        if (this.f19500a == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
            return false;
        }
        if (poiDetailSearchOption != null && poiDetailSearchOption.getUid() != null) {
            return this.f19500a.searchPoiDetail(poiDetailSearchOption);
        }
        C16412h0.m82600a("BDMapSDKException: option or uid can not be null");
        return false;
    }

    public boolean searchPoiIndoor(PoiIndoorOption poiIndoorOption) {
        IPoiSearch iPoiSearch = this.f19500a;
        if (iPoiSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
            return false;
        }
        if (poiIndoorOption != null && poiIndoorOption.bid != null && poiIndoorOption.f19485wd != null) {
            return iPoiSearch.searchPoiIndoor(poiIndoorOption);
        }
        C16412h0.m82600a("BDMapSDKException: option or indoor bid or keyword can not be null");
        return false;
    }

    public void setOnGetPoiSearchResultListener(OnGetPoiSearchResultListener onGetPoiSearchResultListener) {
        IPoiSearch iPoiSearch = this.f19500a;
        if (iPoiSearch == null) {
            C18248r0.m88772a("BDMapSDKException: searcher is null, please call newInstance first.");
        } else if (onGetPoiSearchResultListener != null) {
            iPoiSearch.setOnPoiSearchListener(onGetPoiSearchResultListener);
        } else {
            C16412h0.m82600a("BDMapSDKException: listener can not be null");
        }
    }
}
