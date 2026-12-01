package com.baidu.platform.core.poi;

import com.baidu.mapapi.search.poi.OnGetPoiSearchResultListener;
import com.baidu.mapapi.search.poi.PoiBoundSearchOption;
import com.baidu.mapapi.search.poi.PoiCitySearchOption;
import com.baidu.mapapi.search.poi.PoiDetailSearchOption;
import com.baidu.mapapi.search.poi.PoiIndoorOption;
import com.baidu.mapapi.search.poi.PoiNearbySearchOption;
import com.baidu.platform.base.AbstractC7564a;
import com.baidu.platform.base.SearchType;

/* JADX INFO: renamed from: com.baidu.platform.core.poi.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7922e extends AbstractC7564a implements IPoiSearch {

    /* JADX INFO: renamed from: g */
    private OnGetPoiSearchResultListener f38411g = null;

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public void destroy() {
        this.f36381c.lock();
        this.f38411g = null;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchInBound(PoiBoundSearchOption poiBoundSearchOption) {
        C7923f c7923f = new C7923f(poiBoundSearchOption.mPageNum, poiBoundSearchOption.mPageCapacity);
        c7923f.m40205a(SearchType.POI_IN_BOUND_SEARCH);
        return m40201a(new C7924g(poiBoundSearchOption), this.f38411g, c7923f);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchInCity(PoiCitySearchOption poiCitySearchOption) {
        C7923f c7923f = new C7923f(poiCitySearchOption.mPageNum, poiCitySearchOption.mPageCapacity);
        c7923f.m40205a(SearchType.POI_IN_CITY_SEARCH);
        return m40201a(new C7924g(poiCitySearchOption), this.f38411g, c7923f);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchNearby(PoiNearbySearchOption poiNearbySearchOption) {
        C7923f c7923f = new C7923f(poiNearbySearchOption.mPageNum, poiNearbySearchOption.mPageCapacity);
        c7923f.m40205a(SearchType.POI_NEAR_BY_SEARCH);
        return m40201a(new C7924g(poiNearbySearchOption), this.f38411g, c7923f);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchPoiDetail(PoiDetailSearchOption poiDetailSearchOption) {
        C7920c c7920c = new C7920c();
        if (poiDetailSearchOption != null) {
            c7920c.m42553a(poiDetailSearchOption.isSearchByUids());
        }
        c7920c.m40205a(SearchType.POI_DETAIL_SEARCH);
        return m40201a(new C7921d(poiDetailSearchOption), this.f38411g, c7920c);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public boolean searchPoiIndoor(PoiIndoorOption poiIndoorOption) {
        C7918a c7918a = new C7918a();
        c7918a.m40205a(SearchType.INDOOR_POI_SEARCH);
        return m40201a(new C7919b(poiIndoorOption), this.f38411g, c7918a);
    }

    @Override // com.baidu.platform.core.poi.IPoiSearch
    public void setOnPoiSearchListener(OnGetPoiSearchResultListener onGetPoiSearchResultListener) {
        this.f36381c.lock();
        this.f38411g = onGetPoiSearchResultListener;
        this.f36381c.unlock();
    }
}
