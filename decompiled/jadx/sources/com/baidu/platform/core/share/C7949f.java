package com.baidu.platform.core.share;

import com.baidu.mapapi.search.share.LocationShareURLOption;
import com.baidu.mapapi.search.share.OnGetShareUrlResultListener;
import com.baidu.mapapi.search.share.PoiDetailShareURLOption;
import com.baidu.mapapi.search.share.RouteShareURLOption;
import com.baidu.platform.base.AbstractC7564a;
import com.baidu.platform.base.SearchType;

/* JADX INFO: renamed from: com.baidu.platform.core.share.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7949f extends AbstractC7564a implements IShareUrlSearch {

    /* JADX INFO: renamed from: g */
    OnGetShareUrlResultListener f38423g = null;

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public void destroy() {
        this.f36381c.lock();
        this.f38423g = null;
        this.f36381c.unlock();
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public boolean requestLocationShareUrl(LocationShareURLOption locationShareURLOption) {
        C7948e c7948e = new C7948e();
        c7948e.m40205a(SearchType.LOCATION_SEARCH_SHARE);
        return m40201a(new C7944a(locationShareURLOption), this.f38423g, c7948e);
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public boolean requestPoiDetailShareUrl(PoiDetailShareURLOption poiDetailShareURLOption) {
        C7948e c7948e = new C7948e();
        c7948e.m40205a(SearchType.POI_DETAIL_SHARE);
        return m40201a(new C7945b(poiDetailShareURLOption), this.f38423g, c7948e);
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public boolean requestRouteShareUrl(RouteShareURLOption routeShareURLOption) {
        C7946c c7946c = new C7946c();
        c7946c.m40205a(SearchType.ROUTE_PLAN_SHARE);
        return m40201a(new C7947d(routeShareURLOption), this.f38423g, c7946c);
    }

    @Override // com.baidu.platform.core.share.IShareUrlSearch
    public void setOnGetShareUrlResultListener(OnGetShareUrlResultListener onGetShareUrlResultListener) {
        this.f36381c.lock();
        this.f38423g = onGetShareUrlResultListener;
        this.f36381c.unlock();
    }
}
